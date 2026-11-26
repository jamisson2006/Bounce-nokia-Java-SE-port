/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Hashtable;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.game.GameCanvas;
import javax.microedition.m3g.Graphics3D;
import javax.microedition.m3g.Transform;
import javax.microedition.midlet.MIDlet;

public final class Class_14e6
extends GameCanvas
implements Runnable {
    private boolean var_132 = false;
    private Class_994 var_1d9 = null;
    private Class_33f var_25a = null;
    private Class_14d3 var_2c2 = null;
    private Class_172d var_2e5 = null;
    private Class_172d var_3a6 = null;
    private Thread var_406 = null;
    private boolean var_466 = false;
    private Graphics var_48a = null;
    private Class_15e0 var_4a3 = null;
    private boolean var_53e = false;
    private int var_59f = 0;
    private boolean var_5c4 = false;
    public static volatile int var_616 = 0;
    private boolean var_64f = false;
    private boolean var_6a6 = false;
    private boolean var_6fe = false;
    private boolean var_74c = false;
    private boolean var_768 = false;
    private String var_786 = null;
    private String var_7e0 = null;
    private String var_836 = null;
    private Image var_892 = null;
    private Class_9a6 var_8b2 = null;
    public static boolean var_8c7 = false;
    private boolean var_8fb = false;
    private Image var_94f = null;
    private boolean var_974 = false;
    private int var_9d0 = 0;
    private int var_a16 = 0;
    static int var_a28;
    static Hashtable var_a41;
    static MIDlet var_a94;
    static boolean var_ad5;

    public Class_14e6() {
        super(false);
    }

    public final Class_994 sub_11() {
        return this.var_1d9;
    }

    public final Graphics sub_48() {
        return this.var_48a;
    }

    private void sub_e4() {
        if (var_616 > 0) {
            this.var_48a.setColor(0x777777);
            this.var_48a.fillRect(this.var_48a.getClipWidth() / 2 - 50, this.var_48a.getClipHeight() / 2 - 7, 100, 16);
            this.var_48a.setColor(0x555555);
            this.var_48a.drawRect(this.var_48a.getClipWidth() / 2 - 50, this.var_48a.getClipHeight() / 2 - 7, 100, 16);
            if (var_616 == 0) {
                return;
            }
            byte[] byArray = Class_410.sub_129(182 + var_616);
            Class_410.var_d0.sub_47f(this.var_48a, byArray, (this.var_48a.getClipWidth() - Class_410.var_d0.sub_277(byArray)) / 2, this.var_48a.getClipHeight() / 2 - 5);
            return;
        }
        if (this.var_974) {
            return;
        }
        this.var_974 = true;
        this.var_48a.setClip(0, 0, this.getWidth(), this.getHeight());
        if (Class_2b1.sub_9fc() % 2 == 1 && this.var_3a6 != this.var_2c2) {
            if (this.var_892 == null || this.var_892.getWidth() != this.var_48a.getClipHeight()) {
                this.var_892 = Image.createImage((int)this.var_48a.getClipHeight(), (int)this.var_48a.getClipWidth());
            }
            this.var_48a = this.var_892.getGraphics();
        }
        if (this.getHeight() != Class_410.var_aa9 || this.getWidth() != Class_410.var_a97) {
            Class_410.var_aa9 = this.getHeight();
            Class_410.var_a97 = this.getWidth();
            this.sub_209(this.getWidth(), this.getHeight());
        }
        if (!(this.var_3a6 == null || Class_1164.sub_605() && Class_1164.sub_10d() || this.var_6fe || var_616 != 0)) {
            this.var_3a6.sub_17e(this.var_48a);
        }
        if (Class_14d3.var_3ab != 25 || this.var_8fb || Class_2b1.sub_9fc() == 0) {
            try {
                if (Class_14d3.var_3ab == 25 && this.var_8fb && Class_2b1.sub_9fc() != 0) {
                    if (this.var_94f == null) {
                        this.var_94f = Image.createImage((int)this.var_48a.getClipWidth(), (int)this.var_48a.getClipHeight());
                    }
                    this.var_1d9.sub_74(this.var_94f.getGraphics());
                } else {
                    this.var_1d9.sub_74(this.var_48a);
                }
                if (Class_14d3.var_3ab == 25 && Class_2b1.sub_9fc() != 0 && var_616 == 0) {
                    this.var_2c2.sub_e8();
                } else if (this.var_3a6 != null && this.var_3a6 == this.var_2c2 && var_616 == 0) {
                    this.var_3a6.sub_e8();
                } else {
                    if (!(this.var_3a6 == null || var_616 != 0 || Class_1164.sub_605() && Class_1164.sub_10d())) {
                        this.var_3a6.sub_e8();
                    }
                    if (Class_1164.sub_605() && var_616 == 0) {
                        Class_1164.sub_1ca();
                    }
                }
            }
            catch (Exception exception) {
                Exception exception2 = exception;
                exception2 = exception;
                System.out.println(exception2.getMessage());
                System.out.println(exception2);
                exception2.printStackTrace();
            }
            finally {
                this.var_1d9.sub_153();
            }
        }
        if (Class_14d3.var_3ab == 25 && Class_2b1.sub_9fc() != 0) {
            this.var_48a.drawRegion(this.var_94f, 0, 0, this.var_94f.getWidth(), this.var_94f.getHeight(), 6, 0, 0, 20);
        }
        if (this.var_3a6 != null && this.var_3a6 == this.var_2c2 && !this.var_6fe && var_616 == 0) {
            this.var_3a6.sub_1ab(this.var_48a);
        } else {
            if (!Class_1164.sub_605() && Class_1164.sub_cc()) {
                Class_1164.sub_208(this.var_48a);
            }
            if (!(this.var_3a6 == null || Class_1164.sub_605() && Class_1164.sub_10d() || this.var_6fe || var_616 != 0)) {
                this.var_3a6.sub_1ab(this.var_48a);
            }
            if (Class_1164.sub_605() && var_616 == 0) {
                Class_1164.sub_208(this.var_48a);
            }
        }
        if (this.var_6fe && !this.var_74c && var_616 == 0) {
            Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
            Class_170.sub_20d().sub_dc(Class_170.var_c1, -7);
            Class_170.sub_1b5(this.var_48a, 0, Class_410.var_aa9 - 28);
        }
        if (Class_2b1.sub_9fc() % 2 == 1 && this.var_3a6 != this.var_2c2) {
            try {
                this.var_48a.drawRegion(this.var_892, 0, 0, this.var_892.getWidth(), this.var_892.getHeight(), 5, 0, 0, 20);
            }
            catch (Exception exception) {}
        }
        this.var_974 = false;
    }

    public static void sub_155() {
        KORa.var_230.sub_e4();
        KORa.var_230.flushGraphics();
    }

    /*
     * Unable to fully structure code
     */
    public final void run() {
        while (true) {
            var1_1 = this;
            if (!var1_1.var_132) break;
            try {
                this.var_25a.sub_1a();
                var1_1 = this;
                if (var1_1.var_74c && !Class_1164.sub_605()) {
                    Class_1164.sub_e6(true);
                    if (!var1_1.var_768) {
                        Class_1164.sub_48e(67);
                    } else {
                        Class_1164.sub_52d(69);
                    }
                    Class_1164.sub_616(false);
                    var1_1.var_74c = false;
                }
                var2_3 = var1_1.var_25a;
                var2_2 = (float)var2_3.var_48 / 1000.0f;
                if (var1_1.var_3a6 == null || Class_1164.sub_605() || var1_1.var_6fe) ** GOTO lbl23
                if (var1_1.var_3a6 == var1_1.var_2c2 && Class_14d3.sub_17a() == 24 && var2_2 > 1.0f) {
                    var1_1.sub_a34();
                } else {
                    var1_1.var_3a6.sub_2f1(var2_2);
                    var1_1.var_3a6.sub_2c2();
lbl23:
                    // 2 sources

                    Class_1164.sub_29b(var2_2);
                    if (var1_1.var_6a6) {
                        var1_1.sub_4bf();
                    }
                }
                if (!this.var_466) {
                    this.sub_e4();
                    this.flushGraphics();
                }
                this.var_466 = false;
                Thread.sleep(1L);
                Thread.yield();
            }
            catch (Exception v0) {
                var1_1 = v0;
                v0.printStackTrace();
            }
        }
        v1 = this;
        var1_1 = v1;
        var1_1 = v1;
        v1.var_132 = false;
        KORa.sub_a1();
    }

    public final void sub_1b2(int n, int n2) {
        if (Class_2b1.sub_9fc() % 2 == 1 && this.var_3a6 != this.var_2c2) {
            Class_410.sub_234(n2, n);
            this.sub_209(n2, n);
            return;
        }
        Class_410.sub_234(n, n2);
        this.sub_209(n, n2);
    }

    private void sub_209(int n, int n2) {
        this.var_1d9.sub_5a(n, n2, 90.0f);
    }

    public final void sub_236() {
        try {
            KORa.var_339.getAppProperty("Key");
        }
        catch (Exception exception) {}
        this.var_132 = true;
        Class_410.sub_63((Canvas)this);
        this.var_1d9 = new Class_994();
        Class_410.var_ab4 = (Integer)Graphics3D.getProperties().get("numTextureUnits");
        this.setFullScreenMode(true);
        this.var_48a = this.getGraphics();
        this.var_25a = new Class_33f();
        this.sub_ae9(this.var_48a.getClipWidth(), this.var_48a.getClipHeight());
        Object object = this;
        try {
            Class_14e6 class_14e6 = object;
            ((Class_14e6)object).var_2e5 = new Class_6af(class_14e6);
            class_14e6.var_3a6 = class_14e6.var_2e5;
            class_14e6.sub_209(Class_410.var_a97, Class_410.var_aa9);
            v1.var_4a3 = new Class_15e0(class_14e6, "/campaign/campaign");
            var_8c7 = false;
            if (!Class_2b1.sub_cde()) {
                Class_1164.sub_52d(0);
                Class_1164.sub_52d(1);
                Class_1164.sub_e6(true);
                ((Class_6af)((Class_14e6)object).var_2e5).sub_5af();
            }
        }
        catch (Exception exception) {
            object = exception;
            exception.printStackTrace();
        }
        this.var_406 = new Thread(this);
        this.var_406.start();
    }

    public final void sub_285() {
        int n = -1;
        if (System.getProperty("wireless.messaging.sms.smsc").startsWith("+420")) {
            n = 0;
        } else if (System.getProperty("wireless.messaging.sms.smsc").startsWith("+421")) {
            n = 1;
        } else if (System.getProperty("wireless.messaging.sms.smsc").startsWith("+48")) {
            n = 2;
        }
        if (n >= 0) {
            this.var_3a6 = this.var_2e5;
            this.var_7e0 = Class_410.var_b1c[n][1];
            this.var_786 = Class_410.var_b1c[n][2];
            int n2 = KORa.var_38f.nextInt();
            int n3 = KORa.var_38f.nextInt();
            int n4 = KORa.var_38f.nextInt();
            if (n2 < 0) {
                n2 = -n2;
            }
            if (n3 < 0) {
                n3 = -n3;
            }
            if (n4 < 0) {
                n4 = -n4;
            }
            this.var_836 = n2 + "" + n3 + "" + n4;
            this.var_786 = this.var_786 + " " + this.var_836;
            Class_1164.sub_4e1(Class_410.var_b1c[n][0]);
            this.var_6fe = true;
            this.var_74c = true;
            return;
        }
        this.var_3a6 = this.var_2e5;
        Class_1164.sub_e6(true);
        Class_1164.sub_48e(66);
        ((Class_6af)this.var_2e5).sub_574();
    }

    public final void sub_29a() {
        Class_1164.sub_e6(false);
        ((Class_6af)this.var_2e5).sub_5e4();
    }

    public final void sub_2ae() {
        this.var_6fe = true;
        this.var_74c = true;
        this.var_768 = true;
    }

    public final void sub_2dc(String object) {
        Object object2 = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream((OutputStream)object2);
        try {
            dataOutputStream.writeByte(111);
            dataOutputStream.writeUTF((String)object);
            dataOutputStream.writeUTF(System.getProperty("wireless.messaging.sms.smsc"));
            object = Class_1977.sub_107(Class_2b1.var_807, true, Class_e06.sub_606(((ByteArrayOutputStream)object2).toByteArray()));
            dataOutputStream.close();
            ((ByteArrayOutputStream)object2).close();
            object = new ByteArrayInputStream((byte[])object);
            object = new DataInputStream((InputStream)object);
            if (Class_2b1.sub_dbb((DataInputStream)object).compareTo("OK") != 0) {
                Class_1164.sub_52d(15);
                return;
            }
            object2 = Class_2b1.sub_e0e((DataInputStream)object);
            this.var_7e0 = Class_2b1.sub_dbb((DataInputStream)object);
            this.var_786 = Class_2b1.sub_dbb((DataInputStream)object);
            this.var_836 = Class_2b1.sub_dbb((DataInputStream)object);
            Class_1164.sub_4e1((String)object2);
            if (this.var_7e0.length() <= 1) {
                this.sub_29a();
                return;
            }
            this.var_6fe = true;
            this.var_74c = true;
        }
        catch (Exception exception) {
            Class_1164.sub_52d(15);
            this.sub_29a();
        }
    }

    public final void sub_2fb() {
        if (this.var_4a3 != null) {
            this.var_4a3.sub_62d();
            Class_1164.sub_52d(26);
        }
    }

    protected final void keyPressed(int n) {
        if (this.var_64f) {
            return;
        }
        if (!Class_1164.sub_605() && this.var_6fe) {
            if (Class_780.sub_299(n) == -11) {
                this.var_6fe = false;
                this.sub_29a();
                return;
            }
            if (Class_410.sub_18b(n) == -5 || Class_410.sub_18b(n) == -6 || Class_410.sub_1e4(n) == 8) {
                Class_1164.sub_e6(false);
                if (!this.var_768) {
                    if (Class_410.sub_96(this.var_7e0, this.var_786)) {
                        Class_2b1.sub_d7e(this.var_836);
                        Class_1164.sub_52d(68);
                        this.sub_2ae();
                        return;
                    }
                    Class_1164.sub_52d(72);
                    this.var_6fe = false;
                    ((Class_6af)this.var_2e5).sub_5e4();
                    return;
                }
                this.var_6fe = false;
                this.sub_29a();
                if (Class_2b1.sub_e8b()) {
                    this.sub_9ff();
                    this.var_4a3.sub_18b();
                    ((Class_6af)this.var_2e5).sub_7b1();
                }
            }
            return;
        }
        if (Class_1164.sub_605()) {
            Class_1164.sub_65d(n);
            return;
        }
        if (this.var_3a6 != null) {
            this.var_3a6.sub_1ef(n);
        }
    }

    protected final void keyReleased(int n) {
        if (Class_1164.sub_605()) {
            Class_1164.sub_68d(n);
            return;
        }
        if (this.var_3a6 != null) {
            this.var_3a6.sub_314(n);
        }
    }

    public final void sub_339() {
        this.var_132 = false;
    }

    public final void sub_385() {
        this.var_2e5.sub_3d7();
        this.var_466 = true;
        this.var_4a3.sub_28b();
        this.var_3a6 = this.var_4a3;
        this.var_25a.sub_1a();
    }

    public final void sub_3c6() {
        this.var_2e5.sub_3d7();
        this.var_466 = true;
        this.var_4a3.sub_16();
        this.var_8b2 = new Class_9a6(this, "/campaign/deluxe");
        this.var_8b2.sub_28b();
        this.var_3a6 = this.var_8b2;
        this.var_25a.sub_1a();
        var_8c7 = true;
    }

    public final void sub_462() {
        this.var_8b2.sub_16();
        this.var_8b2.sub_419();
        this.var_8b2 = null;
        var_8c7 = false;
        System.gc();
        this.var_4a3.sub_151();
        this.var_3a6 = this.var_2e5;
    }

    public final void sub_4bf() {
        try {
            if (!this.var_53e) {
                if (this.var_3a6 == this.var_4a3 && !Class_2b1.sub_161()) {
                    Class_1164.sub_52d(33);
                    Class_1164.sub_52d(63);
                    Class_1164.sub_52d(41);
                    Class_1164.sub_52d(Class_2b1.sub_9b3() < 3 ? 34 : 35);
                    Class_1164.sub_52d(36);
                    Class_1164.sub_52d(37);
                    if (Class_2b1.sub_9b3() < 2) {
                        Class_1164.sub_52d(46);
                    }
                    Class_1164.sub_52d(38);
                    this.var_6a6 = true;
                    Class_2b1.sub_201();
                    return;
                }
                if (this.var_6a6) {
                    if (Class_1164.sub_24c() > 0) {
                        return;
                    }
                    this.var_6a6 = false;
                }
                Class_14e6.sub_155();
            }
            this.var_59f = 0;
            this.var_3a6 = null;
            try {
                Thread.sleep(100L);
            }
            catch (Exception exception) {}
            this.var_2e5.sub_3d7();
            this.var_466 = true;
            if (!this.var_53e) {
                Class_1164.sub_230();
                this.var_4a3.sub_16();
                if (this.var_8b2 != null) {
                    this.var_8b2.sub_16();
                }
                this.var_2e5.sub_419();
                this.var_2e5 = null;
                if (!Class_2b1.var_610) {
                    System.gc();
                }
                this.var_2e5 = new Class_780(this);
            }
            if (Class_14d3.var_685 == 0) {
                this.var_2c2 = new Class_148b(this);
            } else if (Class_14d3.var_685 == 1) {
                this.var_2c2 = new Class_14d3(this);
            } else if (Class_14d3.var_685 == 2) {
                this.var_2c2 = new Class_19b4(this);
            } else if (Class_14d3.var_685 == 3) {
                this.var_2c2 = new Class_c7f(this);
            } else if (Class_14d3.var_685 == 4) {
                this.var_2c2 = new Class_93(this);
            } else if (Class_14d3.var_685 == 5) {
                this.var_2c2 = new Class_a94(this);
            } else if (Class_14d3.var_685 == 6) {
                this.var_2c2 = new Class_da5(this);
            }
            this.var_2c2.sub_3b6();
            this.var_466 = false;
            this.var_25a.sub_1a();
            this.var_3a6 = this.var_2c2;
            this.sub_209(Class_410.var_a97, Class_410.var_aa9);
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public static void sub_512() {
        Class_1164.sub_5a6();
        Class_1164.sub_e6(true);
    }

    public final void sub_549() {
        ((Class_6af)this.var_2e5).sub_656();
        Class_1164.sub_52d(4);
        ((Class_6af)this.var_2e5).sub_622();
    }

    public final void sub_581() {
        Class_1164.sub_52d(45);
        ((Class_6af)this.var_2e5).sub_633();
    }

    public final void sub_5a2() {
        this.sub_618();
    }

    public final void sub_5d2() {
        Class_1164.sub_52d(45);
        ((Class_6af)this.var_2e5).sub_633();
    }

    public final void sub_618() {
        Class_1164.sub_52d(10);
        Class_1164.sub_e6(false);
        if (!Class_2b1.sub_cde()) {
            Class_2b1.sub_c9e(true);
            Class_2b1.sub_279();
            this.sub_9ff();
        }
    }

    public final void sub_65a() {
        Class_1164.sub_52d(9);
        this.sub_618();
    }

    public final void sub_665() {
        this.var_2e5.sub_2c2();
        this.var_2e5.sub_3d7();
        this.var_3a6 = this.var_2c2;
        this.var_3a6.sub_28b();
    }

    public final void sub_687() {
        try {
            this.var_64f = true;
            if (this.var_59f == 1) {
                ((Class_a89)this.var_2c2).sub_61();
            } else if (this.var_59f == 0 || this.var_59f == 2 || this.var_59f == 3) {
                this.var_53e = true;
                this.sub_73d();
                if (this.var_59f == 0) {
                    this.sub_4bf();
                } else if (this.var_59f == 2) {
                    this.sub_897();
                } else if (this.var_59f == 3) {
                    this.sub_916();
                }
                this.var_53e = false;
            }
            this.var_64f = false;
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public final void sub_696() {
        this.var_64f = true;
        this.var_53e = true;
        this.var_3a6 = null;
        try {
            Thread.sleep(100L);
        }
        catch (Exception exception) {}
        ((Class_780)this.var_2e5).sub_369(null);
        ((Class_a89)this.var_2c2).sub_cf();
        if (!Class_2b1.var_610) {
            System.gc();
        }
        this.var_25a.sub_1a();
        this.var_3a6 = this.var_2c2;
        this.var_64f = false;
    }

    public final void sub_6e1() {
        this.var_5c4 = true;
        this.sub_73d();
        this.var_5c4 = false;
    }

    public final void sub_73d() {
        Class_14d3.var_3ab = (byte)21;
        this.var_64f = true;
        if (this.var_59f == 1) {
            this.sub_765();
            return;
        }
        this.var_3a6 = null;
        try {
            Thread.sleep(100L);
        }
        catch (Exception exception) {}
        ((Class_780)this.var_2e5).sub_369(null);
        int n = 0;
        if (!this.var_53e && !this.var_5c4) {
            if (this.var_59f == 0) {
                n = var_8c7 ? this.var_8b2.sub_568(this.var_2c2) : this.var_4a3.sub_568(this.var_2c2);
            } else if (this.var_59f == 3) {
                Class_16a1.var_219.sub_6e2(this.var_2c2);
            }
        }
        this.var_2c2.sub_40a();
        if (!this.var_53e) {
            this.var_2e5.sub_419();
            this.var_2e5 = null;
            System.gc();
            if (var_8c7 && this.var_59f == 0) {
                this.var_8b2.sub_151();
            } else {
                this.var_4a3.sub_151();
            }
            this.var_2e5 = new Class_6af(this);
            if (this.var_59f == 0) {
                if (!var_8c7) {
                    ((Class_6af)this.var_2e5).sub_463();
                }
                if (n != 0) {
                    if (n > 0) {
                        Class_1164.sub_52d(n);
                    } else if (n == -1) {
                        Transform transform = new Transform();
                        transform.setIdentity();
                        transform.postTranslate(0.0f, -0.55f, -2.0f);
                        transform.postRotate(180.0f, 0.0f, 1.0f, 0.0f);
                        transform.postRotate(90.0f, 1.0f, 0.0f, 0.0f);
                        transform.postRotate(300.0f, 0.0f, 0.0f, 1.0f);
                        Class_1164.sub_2f9(47, Class_6af.var_ee9.sub_b2(0, 0.0f), transform);
                        Class_1164.sub_2f9(48, Class_6af.var_ee9.sub_b2(0, 0.0f), transform);
                    } else if (n == -2) {
                        Transform transform = new Transform();
                        transform.setIdentity();
                        transform.postTranslate(0.0f, -0.55f, -1.8f);
                        transform.postRotate(180.0f, 0.0f, 1.0f, 0.0f);
                        transform.postRotate(90.0f, 1.0f, 0.0f, 0.0f);
                        transform.postRotate(235.0f, 0.0f, 0.0f, 1.0f);
                        transform.postScale(0.8f, 1.0f, 1.0f);
                        Class_1164.sub_2f9(39, Class_6af.var_ee9.sub_b2(2, 0.0f), transform);
                        Class_1164.sub_2f9(42, Class_6af.var_ee9.sub_b2(2, 0.0f), transform);
                    } else if (n == -3) {
                        Transform transform = new Transform();
                        transform.setIdentity();
                        transform.postTranslate(0.0f, -0.55f, -1.9f);
                        transform.postRotate(180.0f, 0.0f, 1.0f, 0.0f);
                        transform.postRotate(90.0f, 1.0f, 0.0f, 0.0f);
                        transform.postRotate(125.0f, 0.0f, 0.0f, 1.0f);
                        Class_1164.sub_2f9(43, Class_6af.var_ee9.sub_b2(3, 0.0f), transform);
                    } else if (n == -4) {
                        Transform transform = new Transform();
                        transform.setIdentity();
                        transform.postTranslate(0.0f, -0.55f, -1.9f);
                        transform.postRotate(180.0f, 0.0f, 1.0f, 0.0f);
                        transform.postRotate(90.0f, 1.0f, 0.0f, 0.0f);
                        transform.postRotate(125.0f, 0.0f, 0.0f, 1.0f);
                        Class_1164.sub_2f9(73, Class_6af.var_ee9.sub_b2(5, 0.0f), transform);
                    } else if (n == -5) {
                        Transform transform = new Transform();
                        transform.setIdentity();
                        transform.postTranslate(0.0f, -0.55f, -1.9f);
                        transform.postRotate(180.0f, 0.0f, 1.0f, 0.0f);
                        transform.postRotate(90.0f, 1.0f, 0.0f, 0.0f);
                        transform.postRotate(125.0f, 0.0f, 0.0f, 1.0f);
                        Class_1164.sub_2f9(74, Class_6af.var_ee9.sub_b2(6, 0.0f), transform);
                    }
                    Class_14e6.sub_155();
                }
                this.var_3a6 = var_8c7 ? this.var_8b2 : this.var_4a3;
            } else {
                if (this.var_59f == 3) {
                    ((Class_6af)this.var_2e5).sub_312();
                }
                this.var_3a6 = this.var_2e5;
            }
        }
        this.var_64f = false;
    }

    public final void sub_765() {
        this.var_64f = true;
        this.var_3a6 = null;
        try {
            Thread.sleep(100L);
        }
        catch (Exception exception) {}
        ((Class_780)this.var_2e5).sub_369(null);
        this.var_2c2.sub_40a();
        this.var_2e5.sub_419();
        this.var_2e5 = null;
        System.gc();
        this.var_2e5 = new Class_6af(this);
        this.var_4a3.sub_151();
        this.var_3a6 = this.var_2e5;
        this.var_64f = false;
    }

    public final void sub_770() {
        ((Class_780)this.var_2e5).sub_369(null);
        ((Class_6af)this.var_2e5).sub_132();
        this.var_3a6 = this.var_2e5;
        this.var_2c2.sub_40a();
        System.gc();
    }

    public final void sub_7c7() {
        this.var_3a6.sub_3d7();
        this.var_8fb = true;
        if (Class_2b1.sub_9fc() == 0) {
            ((Class_780)this.var_2e5).sub_369(this.var_2c2);
        } else {
            ((Class_780)this.var_2e5).sub_369(null);
        }
        this.var_3a6 = this.var_2e5;
        this.var_3a6.sub_28b();
    }

    public final void sub_81e() {
        this.var_3a6.sub_2c2();
        this.var_3a6.sub_3d7();
        this.var_3a6 = this.var_2e5;
        this.var_3a6.sub_28b();
    }

    public final Class_15e0 sub_86e() {
        if (var_8c7) {
            return this.var_8b2;
        }
        return this.var_4a3;
    }

    public final void sub_897() {
        this.var_59f = 2;
        this.var_3a6 = null;
        try {
            Thread.sleep(100L);
        }
        catch (Exception exception) {}
        this.var_2e5.sub_3d7();
        this.var_466 = true;
        if (!this.var_53e) {
            this.var_4a3.sub_16();
            this.var_2e5.sub_419();
            this.var_2e5 = null;
            if (!Class_2b1.var_610) {
                System.gc();
            }
            this.var_2e5 = new Class_780(this);
        }
        this.var_2c2 = new Class_fda(this);
        if (this.var_53e) {
            ((Class_fda)this.var_2c2).sub_88();
        }
        this.var_2c2.sub_3b6();
        this.var_466 = false;
        this.var_25a.sub_1a();
        this.var_3a6 = this.var_2c2;
    }

    public final void sub_8d6(boolean bl) {
        this.var_59f = 1;
        this.var_3a6 = null;
        this.var_2c2 = new Class_a89(this, bl);
        this.var_2c2.sub_3b6();
        this.var_466 = false;
        this.var_25a.sub_1a();
        this.var_3a6 = this.var_2c2;
    }

    public final void sub_916() {
        this.var_59f = 3;
        this.var_3a6 = null;
        try {
            Thread.sleep(100L);
        }
        catch (Exception exception) {}
        if (!this.var_53e) {
            this.var_4a3.sub_16();
            this.var_2e5.sub_419();
            this.var_2e5 = null;
            if (!Class_2b1.var_610) {
                System.gc();
            }
            this.var_2e5 = new Class_780(this);
        }
        if (Class_16a1.var_685 == 0) {
            this.var_2c2 = new Class_16a1(this, 0);
        } else if (Class_16a1.var_685 == 1) {
            this.var_2c2 = new Class_16a1(this, 1);
        } else if (Class_16a1.var_685 == 2) {
            this.var_2c2 = new Class_164c(this);
        }
        this.var_2c2.sub_3b6();
        this.var_466 = false;
        this.var_25a.sub_1a();
        this.var_3a6 = this.var_2c2;
    }

    public final Class_172d sub_94f() {
        return this.var_2e5;
    }

    public final void sub_968() {
        try {
            Thread.sleep(100L);
        }
        catch (Exception exception) {}
        if (!this.var_53e) {
            this.var_2e5.sub_3d7();
            this.var_466 = true;
            this.var_4a3.sub_16();
            this.var_2e5.sub_419();
            this.var_2e5 = null;
            if (!Class_2b1.var_610) {
                System.gc();
            }
            this.var_2e5 = new Class_780(this);
        }
        this.var_53e = false;
    }

    public final void sub_9cb(String string) {
        if (Class_2b1.sub_e95(string)) {
            this.sub_9ff();
            this.var_4a3.sub_18b();
            ((Class_6af)this.var_2e5).sub_7b1();
        }
    }

    public final void sub_9ff() {
        this.var_3a6 = null;
        this.var_2e5.sub_419();
        this.var_2e5 = null;
        if (!Class_2b1.var_610) {
            System.gc();
        }
        this.var_3a6 = this.var_2e5 = new Class_6af(this);
    }

    protected final void pointerDragged(int n, int n2) {
        if (Math.abs(n - this.var_9d0) < 20 && Math.abs(n2 - this.var_a16) < 20) {
            return;
        }
        if (Class_2b1.sub_9fc() % 2 == 1 && this.var_3a6 != this.var_2c2) {
            int n3 = n;
            n = n2;
            n2 = this.var_48a.getClipWidth() - n3;
        }
        if (this.var_6fe && !this.var_74c) {
            return;
        }
        if (Class_1164.sub_605()) {
            Class_1164.sub_6b7(n, n2);
            return;
        }
        if (this.var_3a6 != null) {
            this.var_3a6.sub_72d(n, n2);
        }
    }

    protected final void pointerPressed(int n, int n2) {
        this.var_9d0 = n;
        this.var_a16 = n2;
        if (Class_2b1.sub_9fc() % 2 == 1 && this.var_3a6 != this.var_2c2) {
            int n3 = n;
            n = n2;
            n2 = this.var_48a.getClipWidth() - n3;
        }
        if (this.var_6fe && !this.var_74c) {
            return;
        }
        Class_2b1.sub_4d6();
        if (!Class_1164.sub_605() && this.var_3a6 != null) {
            this.var_3a6.sub_6fa(n, n2);
        }
    }

    protected final void pointerReleased(int n, int n2) {
        if (Class_2b1.sub_9fc() % 2 == 1 && this.var_3a6 != this.var_2c2) {
            int n3 = n;
            n = n2;
            n2 = this.var_48a.getClipWidth() - n3;
        }
        if (this.var_6fe && !this.var_74c) {
            if (n < 50 && n2 > Class_410.var_aa9 - 50) {
                this.keyPressed(-202);
            }
            if (n > Class_410.var_a97 - 50 && n2 > Class_410.var_aa9 - 50) {
                this.keyPressed(-203);
            }
            return;
        }
        if (Class_1164.sub_605()) {
            Class_1164.sub_715(n, n2);
            return;
        }
        if (this.var_3a6 != null) {
            this.var_3a6.sub_762(n, n2);
        }
    }

    public final void sub_a34() {
        if (this.var_3a6 == this.var_2c2 && Class_14d3.sub_17a() == 24) {
            this.sub_7c7();
        }
    }

    protected final void hideNotify() {
        this.sub_a34();
    }

    public static void sub_a89() {
    }

    public final void sub_ae9(int n, int n2) {
        if (++var_a28 == 2) {
            return;
        }
        this.sub_1b2(n, n2);
    }
}

