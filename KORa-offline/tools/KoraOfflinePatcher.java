import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/**
 * Builds an offline version of "K.O. Racing 3D" (KORa, Jollybox, MIDP 2.0 + M3G/JSR-184)
 * from the original JAR, by patching the original bytecode in place.
 *
 * Why bytecode patching and not recompiling the decompiled sources:
 *  - only ~10 methods/statements need to change; every other byte of the game (including the
 *    whole M3G 3D engine, physics and AI) stays exactly as shipped by the developer;
 *  - the classes are CLDC-preverified (class version 47 + "StackMap" attributes). Each patch here
 *    is either (a) a whole-method replacement by straight-line code (no branches, so no StackMap
 *    frames are needed) or (b) a same-length replacement of a stack-neutral statement by NOPs,
 *    which keeps every existing StackMap frame valid. Both conditions are asserted below.
 *
 * Every patch checks the exact original bytes first (length + CRC32 for whole methods, the exact
 * byte sequence for NOP ranges). If the input JAR is not the expected one, the tool aborts.
 *
 * Usage: java KoraOfflinePatcher.java <original.jar> <output.jar> <output.jad>
 */
public class KoraOfflinePatcher {

    // ------------------------------------------------------------------ minimal class-file model

    static final class Attr {
        int start;      // offset of attribute_name_index
        int infoStart;  // offset of info[]
        int length;     // attribute_length
        String name;
    }

    static final class Member {
        String name, desc;
        int accessFlags;
        List<Attr> attrs = new ArrayList<>();
    }

    static final class ClassFile {
        final byte[] b;
        int major;
        Object[] cp;      // String for Utf8, int[] for refs, null otherwise
        int[] cpTag;
        String thisClass;
        List<Member> methods = new ArrayList<>();

        ClassFile(byte[] b) {
            this.b = b;
            parse();
        }

        int u1(int p) { return b[p] & 0xff; }
        int u2(int p) { return ((b[p] & 0xff) << 8) | (b[p + 1] & 0xff); }
        int u4(int p) { return (u2(p) << 16) | u2(p + 2); }

        private void parse() {
            if (u4(0) != 0xCAFEBABE) throw new IllegalStateException("not a class file");
            major = u2(6);
            int n = u2(8);
            cp = new Object[n];
            cpTag = new int[n];
            int p = 10;
            for (int i = 1; i < n; i++) {
                int tag = u1(p);
                cpTag[i] = tag;
                switch (tag) {
                    case 1: { int len = u2(p + 1); cp[i] = new String(b, p + 3, len, StandardCharsets.UTF_8); p += 3 + len; break; }
                    case 3: case 4: p += 5; break;
                    case 5: case 6: p += 9; i++; break;
                    case 7: case 8: cp[i] = new int[]{u2(p + 1)}; p += 3; break;
                    case 9: case 10: case 11: case 12: cp[i] = new int[]{u2(p + 1), u2(p + 3)}; p += 5; break;
                    default: throw new IllegalStateException("unsupported constant pool tag " + tag + " (pre-Java 7 class expected)");
                }
            }
            p += 2; // access_flags
            thisClass = utf8(((int[]) cp[u2(p)])[0]);
            p += 4; // this_class, super_class
            int ifaces = u2(p); p += 2 + 2 * ifaces;
            int fields = u2(p); p += 2;
            for (int i = 0; i < fields; i++) p = readMember(p, null);
            int methodsCount = u2(p); p += 2;
            for (int i = 0; i < methodsCount; i++) p = readMember(p, methods);
        }

        private int readMember(int p, List<Member> out) {
            Member m = new Member();
            m.accessFlags = u2(p);
            m.name = utf8(u2(p + 2));
            m.desc = utf8(u2(p + 4));
            int ac = u2(p + 6);
            p += 8;
            for (int j = 0; j < ac; j++) {
                Attr a = new Attr();
                a.start = p;
                a.name = utf8(u2(p));
                a.length = u4(p + 2);
                a.infoStart = p + 6;
                m.attrs.add(a);
                p = a.infoStart + a.length;
            }
            if (out != null) out.add(m);
            return p;
        }

        String utf8(int i) { return (String) cp[i]; }

        String className(int classIdx) { return utf8(((int[]) cp[classIdx])[0]); }

        Member method(String name, String desc) {
            for (Member m : methods) if (m.name.equals(name) && m.desc.equals(desc)) return m;
            throw new IllegalStateException(thisClass + "." + name + desc + " not found");
        }

        Attr code(Member m) {
            for (Attr a : m.attrs) if (a.name.equals("Code")) return a;
            throw new IllegalStateException("no Code attribute in " + m.name);
        }

        /** Index of a Methodref/Fieldref constant (owner, name, desc). */
        int memberRef(int tag, String owner, String name, String desc) {
            for (int i = 1; i < cp.length; i++) {
                if (cpTag[i] != tag) continue;
                int[] r = (int[]) cp[i];
                int[] nat = (int[]) cp[r[1]];
                if (className(r[0]).equals(owner) && utf8(nat[0]).equals(name) && utf8(nat[1]).equals(desc)) return i;
            }
            throw new IllegalStateException("constant not found: " + owner + "." + name + desc);
        }
    }

    /** Parsed view of a Code attribute. */
    static final class CodeInfo {
        int codeStart, codeLength;
        List<int[]> handlers = new ArrayList<>(); // start, end, handler
        List<Integer> stackMapOffsets = new ArrayList<>();
    }

    static CodeInfo codeInfo(ClassFile cf, Attr code) {
        CodeInfo ci = new CodeInfo();
        int p = code.infoStart;
        ci.codeLength = cf.u4(p + 4);
        ci.codeStart = p + 8;
        p = ci.codeStart + ci.codeLength;
        int ex = cf.u2(p); p += 2;
        for (int i = 0; i < ex; i++, p += 8) ci.handlers.add(new int[]{cf.u2(p), cf.u2(p + 2), cf.u2(p + 4)});
        int ac = cf.u2(p); p += 2;
        for (int i = 0; i < ac; i++) {
            String name = cf.utf8(cf.u2(p));
            int len = cf.u4(p + 2);
            int q = p + 6;
            if (name.equals("StackMap")) {
                // CLDC StackMap: u2 n; { u2 offset; u2 nLocals; types; u2 nStack; types }
                int n = cf.u2(q); q += 2;
                for (int k = 0; k < n; k++) {
                    ci.stackMapOffsets.add(cf.u2(q)); q += 2;
                    for (int part = 0; part < 2; part++) {
                        int cnt = cf.u2(q); q += 2;
                        for (int t = 0; t < cnt; t++) {
                            int tag = cf.u1(q); q += 1;
                            if (tag == 7 || tag == 8) q += 2; // Object(cp index) / Uninitialized(offset)
                        }
                    }
                }
                if (q != p + 6 + len) throw new IllegalStateException("StackMap parse mismatch");
            } else if (name.equals("StackMapTable")) {
                throw new IllegalStateException("unexpected StackMapTable (Java 6+ class)");
            }
            p += 6 + len;
        }
        return ci;
    }

    static long crc(byte[] b, int off, int len) {
        CRC32 c = new CRC32();
        c.update(b, off, len);
        return c.getValue();
    }

    // ------------------------------------------------------------------ patch primitives

    /**
     * Replaces the whole body of a method with straight-line code. The new Code attribute has
     * no exception table and no sub-attributes (no StackMap is needed: there are no branches).
     */
    static byte[] replaceMethodBody(byte[] cls, String name, String desc, int expectedLen, long expectedCrc,
                                    int maxStack, int maxLocals, byte[] newCode) {
        ClassFile cf = new ClassFile(cls);
        Member m = cf.method(name, desc);
        Attr code = cf.code(m);
        CodeInfo ci = codeInfo(cf, code);
        long c = crc(cls, ci.codeStart, ci.codeLength);
        if (ci.codeLength != expectedLen || c != expectedCrc) {
            throw new IllegalStateException(String.format("%s.%s%s: unexpected original code (len=%d crc=%08x)",
                    cf.thisClass, name, desc, ci.codeLength, c));
        }
        ByteArrayOutputStream attr = new ByteArrayOutputStream();
        int nameIdx = ((cls[code.start] & 0xff) << 8) | (cls[code.start + 1] & 0xff);
        int attrLen = 2 + 2 + 4 + newCode.length + 2 + 2;
        writeU2(attr, nameIdx);
        writeU4(attr, attrLen);
        writeU2(attr, maxStack);
        writeU2(attr, maxLocals);
        writeU4(attr, newCode.length);
        attr.write(newCode, 0, newCode.length);
        writeU2(attr, 0); // exception_table_length
        writeU2(attr, 0); // attributes_count (drops LineNumberTable / StackMap of the old body)
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        out.write(cls, 0, code.start);
        byte[] a = attr.toByteArray();
        out.write(a, 0, a.length);
        int after = code.infoStart + code.length;
        out.write(cls, after, cls.length - after);
        byte[] result = out.toByteArray();
        new ClassFile(result); // re-parse as a sanity check
        System.out.printf("  [method] %s.%s%s replaced (%d -> %d bytes of code)%n",
                cf.thisClass, name, desc, ci.codeLength, newCode.length);
        return result;
    }

    /**
     * Overwrites code[start, end) with NOPs after checking the exact original bytes.
     * Preconditions asserted: no StackMap frame and no exception-table boundary strictly inside
     * the range, so all existing verification data stays valid. The caller guarantees that the
     * removed bytes form complete, stack-neutral statements.
     */
    static byte[] nopRange(byte[] cls, String name, String desc, int start, int end, int[] expected, String what) {
        ClassFile cf = new ClassFile(cls);
        Member m = cf.method(name, desc);
        CodeInfo ci = codeInfo(cf, cf.code(m));
        if (end - start != expected.length) throw new IllegalStateException("bad range for " + what);
        for (int i = 0; i < expected.length; i++) {
            int actual = cls[ci.codeStart + start + i] & 0xff;
            if (actual != expected[i]) {
                throw new IllegalStateException(String.format("%s: byte %d is %02x, expected %02x", what, start + i, actual, expected[i]));
            }
        }
        for (int off : ci.stackMapOffsets) {
            if (off > start && off < end) throw new IllegalStateException(what + ": StackMap frame inside range at " + off);
        }
        for (int[] h : ci.handlers) {
            for (int v : h) if (v > start && v < end) throw new IllegalStateException(what + ": exception range boundary inside range");
        }
        byte[] r = cls.clone();
        for (int i = start; i < end; i++) r[ci.codeStart + i] = 0; // NOP
        System.out.printf("  [nop]    %s.%s%s code[%d..%d) -> NOP  (%s)%n", cf.thisClass, name, desc, start, end, what);
        return r;
    }

    static void writeU2(OutputStream o, int v) { try { o.write(v >>> 8); o.write(v); } catch (IOException e) { throw new RuntimeException(e); } }
    static void writeU4(OutputStream o, int v) { writeU2(o, v >>> 16); writeU2(o, v & 0xffff); }

    static int[] bytes(String hex) {
        String[] parts = hex.trim().split("\\s+");
        int[] r = new int[parts.length];
        for (int i = 0; i < parts.length; i++) r[i] = Integer.parseInt(parts[i], 16);
        return r;
    }

    static byte[] replaceText(byte[] data, String file, String from, String to) {
        String s = new String(data, StandardCharsets.ISO_8859_1);
        int i = s.indexOf(from);
        if (i < 0 || s.indexOf(from, i + 1) >= 0) throw new IllegalStateException(file + ": text to replace not found exactly once");
        System.out.printf("  [text]   %s: removed %d chars%n", file, from.length() - to.length());
        return s.replace(from, to).getBytes(StandardCharsets.ISO_8859_1);
    }

    // ------------------------------------------------------------------ the KORa patches

    static byte[] patchClass(String entry, byte[] cls) {
        switch (entry) {
            case "KORa.class": {
                // startApp(): original = `if (true) { sub_18(); return; }` followed by unreachable code that
                // configured and launched an ad SDK (class Class_29, zoneId 12791, "showAds"...).
                // New body: { this.sub_18(); }   (sub_18 = real game start-up: creates Display + game canvas)
                ClassFile cf = new ClassFile(cls);
                int sub18 = cf.memberRef(10, "KORa", "sub_18", "()V");
                byte[] code = {0x2a, (byte) 0xb6, (byte) (sub18 >> 8), (byte) sub18, (byte) 0xb1}; // aload_0; invokevirtual; return
                return replaceMethodBody(cls, "startApp", "()V", 137, 0x240301f6L, 1, 1, code);
            }
            case "Class_1977.class": {
                // sub_107(url, decrypt, postBody): the ONLY HttpConnection in the game. Every online feature
                // (Online Tour, activation, settings download, career backup, "test connection", trial e-mail)
                // goes through it. New body: return null;  -> every caller already treats null as
                // "could not connect" and shows the game's own error message.
                return replaceMethodBody(cls, "sub_107", "(Ljava/lang/String;Z[B)[B", 176, 0x4100081aL, 1, 3,
                        new byte[]{0x01, (byte) 0xb0}); // aconst_null; areturn
            }
            case "Class_410.class": {
                // sub_96(number, text): sends a premium SMS through javax.wireless.messaging (old paid
                // "full version" flow for CZ/SK/PL). New body: return false; (= "SMS not sent").
                return replaceMethodBody(cls, "sub_96", "(Ljava/lang/String;Ljava/lang/String;)Z", 110, 0xb179dfd3L, 1, 2,
                        new byte[]{0x03, (byte) 0xac}); // iconst_0; ireturn
            }
            case "Class_14e6.class": {
                // sub_a89(): former ad hook (called when confirming a dialog in the career map). In the input
                // jar its body was already neutralised by someone (return + 147 NOPs), but the Code attribute
                // was left MALFORMED: attribute_length says 197 bytes, its content only takes 160 (37 stray
                // bytes). Strict verifiers (HotSpot, Fernflower/Vineflower) reject the whole class with
                // "Code segment has wrong length". Rewritten as a well-formed empty method: { return; }
                return replaceMethodBody(cls, "sub_a89", "()V", 148, 0xa386c0c8L, 0, 0, new byte[]{(byte) 0xb1});
            }
            case "Class_6af.class": {
                // Main menu: do not create/add the "ONLINE TOUR" entry (ui string 157). var_43c stays null;
                // every later use is guarded by `var_43c != null`.
                //   270 aload_1; new Class_14f3; dup; aconst_null; iconst_0; iconst_0; sipush 157;
                //       getstatic Class_410.var_f7; invokespecial <init>; putfield var_43c;
                //   290 aload_1; getfield var_60; aload_1; getfield var_43c; iconst_1; invokevirtual sub_108
                byte[] r = nopRange(cls, "sub_8d", "()V", 270, 302,
                        bytes("2b bb 00 3d 59 01 03 03 11 00 9d b2 00 7b b7 01 4c b5 00 b4"
                            + " 2b b4 00 ba 2b b4 00 b4 04 b6 00 fa"),
                        "main menu: ONLINE TOUR");
                // Options menu: do not add the "TEST CONNECTION" entry (ui string 227). The item object is
                // still created (sub_4f9 calls var_735.sub_6c() without a null check) but, not being in the
                // menu, it can never be selected.
                //   90 aload_0; getfield var_232; aload_0; getfield var_735; iconst_0; invokevirtual sub_108
                r = nopRange(r, "sub_4c9", "()V", 90, 102,
                        bytes("2a b4 00 a7 2a b4 00 c4 03 b6 00 fa"),
                        "options menu: TEST CONNECTION");
                return r;
            }
            default:
                return cls;
        }
    }

    // ------------------------------------------------------------------ manifest / jad

    static String newManifest(String original) {
        // Unfold continuation lines, then rewrite the permission attributes.
        String unfolded = original.replace("\r\n", "\n").replace("\n ", "");
        StringBuilder out = new StringBuilder();
        for (String line : unfolded.split("\n")) {
            if (line.isEmpty()) continue;
            String key = line.substring(0, line.indexOf(':'));
            if (key.equals("MIDlet-Permissions")) {
                // Only Bluetooth remains (local 2-player mode); http/socket/obex/sms are no longer used.
                line = "MIDlet-Permissions: javax.microedition.io.Connector.bluetooth.client,javax.microedition.io.Connector.bluetooth.server";
            } else if (key.equals("MIDlet-Permissions-Opt")) {
                continue; // SMS permissions removed
            }
            out.append(fold(line));
        }
        out.append("\r\n");
        return out.toString();
    }

    static String fold(String line) {
        StringBuilder sb = new StringBuilder();
        byte[] b = line.getBytes(StandardCharsets.UTF_8);
        int pos = 0, width = 72;
        while (b.length - pos > width) {
            sb.append(new String(b, pos, width, StandardCharsets.UTF_8)).append("\r\n ");
            pos += width;
            width = 71;
        }
        sb.append(new String(b, pos, b.length - pos, StandardCharsets.UTF_8)).append("\r\n");
        return sb.toString();
    }

    // ------------------------------------------------------------------ main

    public static void main(String[] args) throws Exception {
        if (args.length != 3) {
            System.err.println("usage: java KoraOfflinePatcher.java <original.jar> <output.jar> <output.jad>");
            System.exit(2);
        }
        Map<String, byte[]> entries = new LinkedHashMap<>();
        try (ZipFile zf = new ZipFile(args[0])) {
            Enumeration<? extends ZipEntry> en = zf.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                if (e.isDirectory()) continue;
                try (InputStream in = zf.getInputStream(e)) {
                    entries.put(e.getName(), in.readAllBytes());
                }
            }
        }
        String manifest = new String(entries.get("META-INF/MANIFEST.MF"), StandardCharsets.UTF_8);
        if (!manifest.contains("MIDlet-1: K.O. Racing 3D,/images/icon.png,KORa")) {
            throw new IllegalStateException("input is not the expected K.O. Racing 3D jar");
        }

        System.out.println("Patching classes:");
        Map<String, byte[]> out = new LinkedHashMap<>();
        out.put("META-INF/MANIFEST.MF", newManifest(manifest).getBytes(StandardCharsets.UTF_8));
        for (Map.Entry<String, byte[]> e : entries.entrySet()) {
            String name = e.getKey();
            byte[] data = e.getValue();
            if (name.equals("META-INF/MANIFEST.MF")) continue;
            if (name.startsWith("vParser/")) {
                // JSON parser library used only by the removed ad SDK; no game class references it
                // (checked below). Dropped from the jar.
                System.out.println("  [drop]   " + name);
                continue;
            }
            if (name.endsWith(".class")) {
                data = patchClass(name, data);
            } else if (name.equals("ui/help.txt")) {
                data = replaceText(data, name,
                        "The game features four game modes - CAREER, ONLINE TOUR, BLUETOOTH MULTIPLAYER and TRAINING.",
                        "The game features three game modes - CAREER, BLUETOOTH MULTIPLAYER and TRAINING.");
                data = replaceText(data, name,
                        "ONLINE TOUR\nYou should definitely try Online Tour. Each week start new tournaments, in which you can download new tracks and compare your skills with players from all over the world! You can also win valueable prices such as mobile phones or a track editor. Visit HTTP://KORAGAME.COM for more info.\n\n",
                        "");
            } else if (name.equals("ui/full.txt")) {
                // Career-completion screen: drop the paragraph advertising the (removed) Online Tour.
                String s = new String(data, StandardCharsets.ISO_8859_1);
                int i = s.indexOf("\r\n\r\nIF YOU LIKE THIS TRACK, YOU MIGHT ALSO LIKE ONLINE TOUR");
                if (i < 0) throw new IllegalStateException("ui/full.txt: promo paragraph not found");
                data = replaceText(data, name, s.substring(i), "");
            }
            out.put(name, data);
        }

        // Post-conditions on the produced classes.
        System.out.println("Checking result:");
        for (Map.Entry<String, byte[]> e : out.entrySet()) {
            if (!e.getKey().endsWith(".class")) continue;
            ClassFile cf = new ClassFile(e.getValue());
            for (Member m : cf.methods) {
                for (Attr a : m.attrs) if (a.name.equals("Code")) codeInfo(cf, a); // StackMap re-parse
            }
            for (int i = 1; i < cf.cp.length; i++) {
                if (cf.cpTag[i] == 7 && cf.className(i).startsWith("vParser/")) {
                    throw new IllegalStateException(e.getKey() + " still references " + cf.className(i));
                }
            }
        }
        List<String> users = connectorOpenUsers(out);
        System.out.println("  classes whose code calls Connector.open(): " + users);
        if (!users.equals(List.of("Class_1944.class"))) {
            throw new IllegalStateException("unexpected Connector.open users: " + users);
        }

        writeJar(args[1], out);
        long jarSize = Files.size(Paths.get(args[1]));
        writeJad(args[2], new String(out.get("META-INF/MANIFEST.MF"), StandardCharsets.UTF_8),
                Paths.get(args[1]).getFileName().toString(), jarSize);
        System.out.println("Wrote " + args[1] + " (" + jarSize + " bytes) and " + args[2]);
    }

    /** Scans method bodies for invokestatic of javax/microedition/io/Connector.open*. */
    static List<String> connectorOpenUsers(Map<String, byte[]> classes) {
        List<String> r = new ArrayList<>();
        for (Map.Entry<String, byte[]> e : classes.entrySet()) {
            if (!e.getKey().endsWith(".class")) continue;
            ClassFile cf = new ClassFile(e.getValue());
            boolean uses = false;
            for (Member m : cf.methods) {
                for (Attr a : m.attrs) {
                    if (!a.name.equals("Code")) continue;
                    CodeInfo ci = codeInfo(cf, a);
                    uses |= codeCallsConnectorOpen(cf, ci);
                }
            }
            if (uses) r.add(e.getKey());
        }
        return r;
    }

    static boolean codeCallsConnectorOpen(ClassFile cf, CodeInfo ci) {
        int pc = 0;
        while (pc < ci.codeLength) {
            int op = cf.u1(ci.codeStart + pc);
            if (op == 0xb8) { // invokestatic
                int idx = cf.u2(ci.codeStart + pc + 1);
                int[] ref = (int[]) cf.cp[idx];
                int[] nat = (int[]) cf.cp[ref[1]];
                if (cf.className(ref[0]).equals("javax/microedition/io/Connector") && cf.utf8(nat[0]).startsWith("open")) return true;
            }
            pc += insnLength(cf, ci, pc);
        }
        return false;
    }

    /** Length of the JVM instruction at pc (full opcode table, incl. switches and wide). */
    static int insnLength(ClassFile cf, CodeInfo ci, int pc) {
        int op = cf.u1(ci.codeStart + pc);
        switch (op) {
            case 0x10: case 0x12: case 0x15: case 0x16: case 0x17: case 0x18: case 0x19:
            case 0x36: case 0x37: case 0x38: case 0x39: case 0x3a: case 0xa9: case 0xbc:
                return 2;
            case 0x11: case 0x13: case 0x14: case 0x84: case 0xb2: case 0xb3: case 0xb4: case 0xb5:
            case 0xb6: case 0xb7: case 0xb8: case 0xbb: case 0xbd: case 0xc0: case 0xc1: case 0xc6: case 0xc7:
                return 3;
            case 0xc5: return 4;
            case 0xb9: case 0xba: case 0xc8: case 0xc9: return 5;
            case 0xc4: return cf.u1(ci.codeStart + pc + 1) == 0x84 ? 6 : 4;
            case 0xaa: {
                int p = (pc + 4) & ~3;
                int lo = cf.u4(ci.codeStart + p + 4), hi = cf.u4(ci.codeStart + p + 8);
                return p - pc + 12 + 4 * (hi - lo + 1);
            }
            case 0xab: {
                int p = (pc + 4) & ~3;
                int n = cf.u4(ci.codeStart + p + 4);
                return p - pc + 8 + 8 * n;
            }
            default:
                if (op >= 0x99 && op <= 0xa8) return 3; // if*, goto, jsr
                return 1;
        }
    }

    static void writeJar(String path, Map<String, byte[]> entries) throws IOException {
        try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(path))) {
            zos.setLevel(9);
            ZipEntry dir = new ZipEntry("META-INF/");
            dir.setTime(0L); // fixed timestamps => byte-identical output on every build
            zos.putNextEntry(dir);
            zos.closeEntry();
            for (Map.Entry<String, byte[]> e : entries.entrySet()) { // MANIFEST.MF is first
                ZipEntry z = new ZipEntry(e.getKey());
                z.setTime(0L);
                zos.putNextEntry(z);
                zos.write(e.getValue());
                zos.closeEntry();
            }
        }
    }

    static void writeJad(String path, String manifest, String jarName, long jarSize) throws IOException {
        String unfolded = manifest.replace("\r\n ", "").replace("\r\n", "\n");
        StringBuilder sb = new StringBuilder();
        for (String line : unfolded.split("\n")) {
            if (line.isEmpty()) continue;
            String key = line.substring(0, line.indexOf(':'));
            if (key.startsWith("MIDlet-") || key.startsWith("MicroEdition-") || key.startsWith("Nokia-")) {
                sb.append(line).append("\r\n");
            }
        }
        sb.append("MIDlet-Jar-URL: ").append(jarName).append("\r\n");
        sb.append("MIDlet-Jar-Size: ").append(jarSize).append("\r\n");
        Files.write(Paths.get(path), sb.toString().getBytes(StandardCharsets.UTF_8));
    }
}
