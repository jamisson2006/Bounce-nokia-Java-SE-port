import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * Extracts the resources packed in the "data" archive of K.O. Racing 3D.
 *
 * Format, as read by the game itself (decompiled classes Class_869 + Class_6fa):
 *   file "data":   u2 count (big-endian), u4 divisor D,
 *                  then count x { u1 nameLength, name bytes, u4 location }
 *   file "data.N": an independent chunk holding one or more resources back to back.
 *   A resource "/name" lives in chunk N = location / D, starting at byte location % D.
 *   The game opens that chunk and skips to the start; decoders (PNG, JPEG, models...) read
 *   only what they need, so the pack stores no sizes. Here an entry ends where the next
 *   entry of the same chunk starts, or at the end of the chunk.
 *
 * Usage: java KoraDataUnpacker.java <game.jar> <outputDir>
 */
public class KoraDataUnpacker {
    public static void main(String[] args) throws IOException {
        if (args.length != 2) {
            System.err.println("usage: java KoraDataUnpacker.java <game.jar> <outputDir>");
            System.exit(2);
        }
        Path out = Paths.get(args[1]);
        try (ZipFile zf = new ZipFile(args[0])) {
            ZipEntry idx = zf.getEntry("data");
            if (idx == null) throw new IOException("no 'data' index in jar");
            String[] names;
            long[] offsets;
            long chunkSize;
            try (DataInputStream in = new DataInputStream(zf.getInputStream(idx))) {
                int count = in.readUnsignedShort();
                chunkSize = in.readInt() & 0xffffffffL;
                names = new String[count];
                offsets = new long[count];
                for (int i = 0; i < count; i++) {
                    int len = in.readUnsignedByte();
                    byte[] nb = new byte[len];
                    in.readFully(nb);
                    names[i] = new String(nb, "ISO-8859-1");
                    offsets[i] = in.readInt() & 0xffffffffL;
                }
            }
            long divisor = chunkSize;
            Integer[] order = new Integer[names.length];
            for (int i = 0; i < order.length; i++) order[i] = i;
            java.util.Arrays.sort(order, (x, y) -> Long.compare(offsets[x], offsets[y]));
            System.out.printf("%d resources, divisor %d%n", names.length, divisor);
            for (int k = 0; k < order.length; k++) {
                int i = order[k];
                int chunk = (int) (offsets[i] / divisor);
                int start = (int) (offsets[i] % divisor);
                byte[] c = readAll(zf, "data." + chunk);
                int end = c.length;
                if (k + 1 < order.length && offsets[order[k + 1]] / divisor == chunk) {
                    end = (int) (offsets[order[k + 1]] % divisor);
                }
                Path p = out.resolve(names[i].replaceFirst("^/+", ""));
                Files.createDirectories(p.getParent() == null ? out : p.getParent());
                Files.write(p, java.util.Arrays.copyOfRange(c, start, end));
                System.out.printf("  %-28s data.%-3d @%-5d size %7d%n", names[i], chunk, start, end - start);
            }
        }
    }

    static byte[] readAll(ZipFile zf, String name) throws IOException {
        try (InputStream in = zf.getInputStream(zf.getEntry(name))) {
            return in.readAllBytes();
        }
    }
}
