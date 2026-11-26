/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.m3g.Background;
import javax.microedition.m3g.Node;
import javax.microedition.m3g.Transform;

public final class Class_1164 {
    private static Image[] var_9f = new Image[]{null, null};
    private static boolean var_ac = false;
    private static boolean var_143 = false;
    private static byte[] var_1ac = new byte[]{48, 28, 38, 40, 34, 34};
    private static int[] var_21a = new int[]{0, 48, 76, 114, 154, 188};
    private static int var_274 = var_1ac.length;
    private static float[][] var_284 = new float[][]{{0.15f, 0.15f, 0.15f, 0.15f, 0.15f, 0.15f}, {0.15f, 0.15f, 0.15f, 0.15f, 0.15f, 0.15f}, {2.0f, 4.0f, 1.5f}, {2.0f, 4.5f, 1.5f}, {2.5f, 2.2f}};
    private static int[][] var_2ce = new int[][]{{1, 2, 1, 5, 3, 5}, {var_274 + 1, var_274 + 2, var_274 + 1, var_274 + 5, var_274 + 3, var_274 + 5}, {4, 0, 4}, {var_274 + 4, var_274, var_274 + 4}, {4, var_274 + 4}};
    private static int[][] var_344 = new int[][]{{7, 7, 7, 7, 7, 7}, {-7, -7, -7, -7, -7, -7}, {0, 0, 0}, {0, 0, 0}, {0, 0}};
    private static int var_386 = 2;
    private static int var_390 = 0;
    private static float var_3d7 = 0.0f;
    private static float var_416 = 0.0f;
    private static float var_45f = 140.0f;
    private static float var_4a4 = 10.0f;
    private static Class_1288 var_4f0 = null;
    private static int var_543 = 200;
    private static int var_5a1 = 160;
    private static float var_5eb = 0.3f;
    private static float var_627 = 0.3f;
    private static boolean var_63b = false;
    private static String var_6b9 = "";
    private static int[] var_70a = new int[15];
    private static int var_76e = 0;
    private static int var_77d = 0;
    private static boolean var_7a6 = false;
    private static boolean var_7dc = true;
    private static boolean var_7fc = false;
    private static boolean var_83e = false;
    private static Image var_877 = null;
    private static Class_2e4 var_889 = null;
    private static Class_1253 var_8d3 = null;
    private static Transform var_8ec = null;
    private static Image var_94b = null;
    private static Image var_975 = null;
    private static Image var_9d5 = null;
    private static Image var_9fd = null;
    private static Image var_a3a = null;
    private static Image var_a65 = null;
    private static int var_a72 = 0;
    private static boolean var_aab = false;
    private static boolean var_ae2 = false;
    private static Background var_afb = null;
    private static boolean var_b49 = false;

    private static void sub_65() {
        if (var_ac) {
            return;
        }
        try {
            if (var_9f[0] == null) {
                Class_1164.var_9f[0] = Image.createImage((InputStream)Class_869.sub_2a("/images/bob_full.png"));
            }
            if (var_9f[1] == null) {
                Class_1164.var_9f[1] = Class_410.sub_2be(var_9f[0]);
            }
            if (var_877 == null) {
                var_877 = Image.createImage((InputStream)Class_869.sub_2a("/images/garage.png"));
            }
            var_45f = Class_410.var_a97 / 2 - 8;
            var_4f0 = new Class_1288(var_543, var_5a1);
            var_ac = true;
            var_afb = new Background();
            var_afb.setColor(0);
            return;
        }
        catch (IOException iOException) {
            return;
        }
    }

    public static void sub_77(boolean bl) {
        var_7dc = bl;
    }

    public static boolean sub_cc() {
        return var_7a6;
    }

    public static void sub_e6(boolean bl) {
        var_7a6 = bl;
    }

    public static boolean sub_10d() {
        return var_7dc;
    }

    public static void sub_1ca() {
        if (var_889 != null) {
            KORa.var_230.sub_11().sub_d1(var_afb);
            KORa.var_230.sub_11().sub_198((Node)var_889.sub_16c(), var_8ec);
        }
    }

    public static void sub_208(Graphics graphics) {
        float f;
        Graphics graphics2;
        if (!Class_1164.sub_605() && !var_7a6) {
            return;
        }
        if (!var_ac) {
            Class_1164.sub_65();
        }
        if (var_7dc) {
            graphics2 = graphics;
            if (var_889 == null && var_a72 == 0) {
                graphics2.setColor(0);
                graphics2.fillRect(0, 0, graphics2.getClipWidth(), graphics2.getClipHeight());
                graphics2.drawImage(var_877, (Class_410.var_a97 - var_877.getWidth()) / 2, (Class_410.var_aa9 - var_877.getHeight()) / 2, 20);
            } else if (var_a72 > 0) {
                graphics2.setColor(0);
                graphics2.fillRect(0, 0, graphics2.getClipWidth(), graphics2.getClipHeight());
                if (var_70a[var_77d] == 51) {
                    graphics2.drawImage(Class_1164.sub_3b1(), (Class_410.var_a97 - Class_1164.sub_3b1().getWidth()) / 2, (Class_410.var_aa9 - Class_1164.sub_3b1().getHeight()) / 2 - 20, 20);
                } else if (var_70a[var_77d] == 53) {
                    graphics2.drawImage(Class_1164.sub_45b(), (Class_410.var_a97 - Class_1164.sub_45b().getWidth()) / 2, (Class_410.var_aa9 - Class_1164.sub_45b().getHeight()) / 2 + 10, 20);
                } else if (var_70a[var_77d] == 52) {
                    graphics2.drawImage(Class_1164.sub_3f7(), (Class_410.var_a97 - Class_1164.sub_3f7().getWidth()) / 2, (Class_410.var_aa9 - Class_1164.sub_3f7().getHeight()) / 2, 20);
                } else if (var_70a[var_77d] == 65) {
                    graphics2.drawImage(Class_1164.sub_393(), (Class_410.var_a97 - Class_1164.sub_393().getWidth()) / 2 - 60, (Class_410.var_aa9 - Class_1164.sub_393().getHeight()) / 2 + 20, 20);
                    graphics2.drawImage(Class_1164.sub_393(), (Class_410.var_a97 - Class_1164.sub_393().getWidth()) / 2 + 60, (Class_410.var_aa9 - Class_1164.sub_393().getHeight()) / 2 + 20, 20);
                    graphics2.drawImage(Class_1164.sub_364(), (Class_410.var_a97 - Class_1164.sub_364().getWidth()) / 2, (Class_410.var_aa9 - Class_1164.sub_364().getHeight()) / 2 + 20, 20);
                } else {
                    graphics2.drawImage(Class_1164.sub_351(), (Class_410.var_a97 - Class_1164.sub_351().getWidth()) / 2 - 30, (Class_410.var_aa9 - Class_1164.sub_351().getHeight()) / 2 + 10, 20);
                }
            }
        }
        var_4a4 = (float)Class_410.var_aa9 / 2.0f - (float)var_9f[0].getHeight() / 4.0f;
        if (f + (float)var_9f[0].getHeight() + 4.0f > (float)Class_410.var_aa9) {
            var_4a4 = Class_410.var_aa9 - var_9f[0].getHeight() - 4;
        }
        int n = (int)(var_5eb * (float)var_5a1);
        int n2 = (int)(var_5eb * (float)var_543);
        graphics2 = graphics;
        float f2 = var_45f / (float)Class_410.var_a97;
        int n3 = (int)((float)(Class_410.var_a97 / 2) - (float)var_543 * var_627);
        int n4 = (int)(var_4a4 - (float)(var_5a1 + 20) * var_5eb - 10.0f);
        if (n4 < 5) {
            n4 = 5;
        }
        if (n3 < 10) {
            n3 = 10;
        }
        if (n3 + var_543 > Class_410.var_a97 - 10) {
            n3 = Class_410.var_a97 - var_543 - 10;
        }
        var_4f0.sub_47(n2, n);
        int n5 = n4;
        n4 = var_4f0.sub_25() > 80 ? (n4 += (var_4f0.sub_25() - var_4f0.sub_8f()) / 4) : (n4 += var_4f0.sub_25() - var_4f0.sub_8f());
        n = var_4f0.sub_8f();
        int n6 = (int)(var_5eb * 20.0f);
        for (int i = 0; i < n6; ++i) {
            graphics2.setColor(0xF2F2F2);
            graphics2.drawLine((int)(var_45f + (1.0f - f2) * 24.0f * ((float)(n3 + var_543 / 2) / (float)Class_410.var_a97)) + 3, (int)var_4a4 - 7, n3 + (int)(f2 * (float)n2) + i - n6 / 2, n4 + n - 1);
        }
        graphics2.setColor(0x4C4C4C);
        graphics2.drawLine((int)(var_45f + (1.0f - f2) * 24.0f * ((float)(n3 + var_543 / 2) / (float)Class_410.var_a97)) + 3, (int)var_4a4 - 7, n3 + (int)(f2 * (float)n2) - n6 / 2, n4 + n - 1);
        graphics2.drawLine((int)(var_45f + (1.0f - f2) * 24.0f * ((float)(n3 + var_543 / 2) / (float)Class_410.var_a97)) + 3, (int)var_4a4 - 7, n3 + (int)(f2 * (float)n2) + n6 / 2, n4 + n - 1);
        var_4f0.sub_109(graphics2, n3, n5);
        if (n4 + n - 1 < (int)var_4a4 - 7) {
            graphics2.setColor(0xF2F2F2);
            graphics2.drawLine(n3 + (int)(f2 * (float)n2) - n6 / 2, n4 + n - 1, n3 + (int)(f2 * (float)n2) + n6 / 2, n4 + n - 1);
        }
        n = (int)var_4a4;
        n2 = (int)var_45f;
        graphics2 = graphics;
        if (var_2ce[var_386][var_390] < var_21a.length) {
            graphics2.setClip(n2, n, (int)var_1ac[var_2ce[var_386][var_390]], var_9f[0].getHeight());
            graphics2.drawImage(var_9f[0], n2 - var_21a[var_2ce[var_386][var_390]], n, 20);
            graphics2.setClip(0, 0, Class_410.var_a97, Class_410.var_aa9);
        } else {
            graphics2.setClip(n2 + 16 - var_1ac[var_2ce[var_386][var_390] % var_21a.length], n, (int)var_1ac[var_2ce[var_386][var_390] % var_21a.length], var_9f[0].getHeight());
            graphics2.drawImage(var_9f[1], n2 + 16 - var_9f[1].getWidth() + var_21a[var_2ce[var_386][var_390] % var_21a.length], n, 20);
            graphics2.setClip(0, 0, Class_410.var_a97, Class_410.var_aa9);
        }
        if (var_7fc) {
            Class_1530.sub_5f(graphics, 0, 0);
        }
    }

    public static void sub_230() {
        if (var_76e > 0) {
            var_b49 = true;
            return;
        }
        var_ac = false;
        if (!Class_2b1.sub_193()) {
            Class_1164.var_9f[0] = null;
            Class_1164.var_9f[1] = null;
            var_877 = null;
            var_94b = null;
            var_975 = null;
            var_9d5 = null;
            var_9fd = null;
            var_a3a = null;
            var_a65 = null;
        }
        var_8d3 = null;
        var_afb = null;
        if (var_4f0 != null) {
            var_4f0.sub_39d();
        }
        Class_1530.sub_15b();
        var_b49 = false;
        System.gc();
    }

    public static int sub_24c() {
        return var_76e;
    }

    public static void sub_29b(float f) {
        if (!Class_1164.sub_605() && !var_7a6) {
            return;
        }
        if (!var_ac) {
            Class_1164.sub_65();
        }
        if (var_7fc) {
            Class_1530.sub_24();
            if (Class_1530.sub_f2()) {
                var_7fc = false;
                if (!Class_1164.sub_605()) {
                    boolean bl = false;
                    var_7a6 = false;
                    Class_1530.sub_15b();
                }
            }
        }
        var_3d7 += f;
        var_416 += f;
        if (var_5eb < 1.0f) {
            float f2;
            var_5eb += f * 2.0f;
            if (f2 >= 1.0f) {
                var_4f0.sub_24(true);
                var_5eb = 1.0f;
            }
        }
        if (var_416 > var_284[var_386][var_390] / 2.0f) {
            float f3;
            var_45f -= (float)var_344[var_386][var_390] * var_416 / var_284[var_386][var_390];
            if (f3 < (float)((int)((float)Class_410.var_a97 * 0.3f))) {
                var_386 = KORa.var_38f.nextInt(var_2ce.length);
                var_390 = 0;
                var_45f = (int)((float)Class_410.var_a97 * 0.3f);
                if (var_aab && var_386 == 0) {
                    var_386 = 2;
                }
                var_ae2 = false;
            } else if (!var_aab && var_45f > (float)((int)((float)Class_410.var_a97 * 0.7f - 16.0f)) || var_45f > (float)((int)((float)Class_410.var_a97 - 46.0f))) {
                var_386 = KORa.var_38f.nextInt(var_2ce.length);
                if (!var_aab) {
                    if (var_45f > (float)((int)((float)Class_410.var_a97 * 0.7f - 15.0f))) {
                        var_386 = 0;
                    } else {
                        var_45f = (int)((float)Class_410.var_a97 * 0.7f - 16.0f);
                        var_390 = 0;
                    }
                } else {
                    var_45f = (int)((float)Class_410.var_a97 - 46.0f);
                    var_390 = 0;
                }
                if (var_aab && var_386 == 0) {
                    var_386 = 2;
                }
                var_ae2 = false;
            }
            var_416 = 0.0f;
        }
        if (var_3d7 > var_284[var_386][var_390]) {
            var_3d7 = 0.0f;
            var_416 = 0.0f;
            if (++var_390 >= var_2ce[var_386].length) {
                var_386 = KORa.var_38f.nextInt(var_2ce.length);
                var_390 = 0;
                if (var_ae2) {
                    var_386 = 1;
                    return;
                }
                if (var_aab && var_386 == 0) {
                    var_386 = 2;
                }
            }
        }
    }

    public static void sub_2f9(int n, Class_2e4 class_2e4, Transform transform) {
        Class_1164.sub_52d(n);
        Class_2e4 class_2e42 = class_2e4;
        class_2e4 = transform;
        Class_2e4 class_2e43 = class_2e42;
        var_889 = class_2e42;
        var_8ec = class_2e4;
    }

    private static Image sub_351() {
        if (var_94b == null) {
            try {
                var_94b = Image.createImage((InputStream)Class_869.sub_2a("/images/box.png"));
            }
            catch (IOException iOException) {}
        }
        return var_94b;
    }

    private static Image sub_364() {
        if (var_9fd == null) {
            try {
                var_9fd = Image.createImage((InputStream)Class_869.sub_2a("/images/bt.png"));
            }
            catch (IOException iOException) {}
        }
        return var_9fd;
    }

    private static Image sub_393() {
        if (var_9fd == null) {
            try {
                var_9d5 = Image.createImage((InputStream)Class_869.sub_2a("/images/pho.png"));
            }
            catch (IOException iOException) {}
        }
        return var_9d5;
    }

    private static Image sub_3b1() {
        if (var_975 == null) {
            try {
                var_975 = Image.createImage((InputStream)Class_869.sub_2a("/images/full.png"));
            }
            catch (IOException iOException) {}
        }
        return var_975;
    }

    private static Image sub_3f7() {
        if (var_a3a == null) {
            try {
                var_a3a = Image.createImage((InputStream)Class_869.sub_2a("/images/ea.png"));
            }
            catch (IOException iOException) {}
        }
        return var_a3a;
    }

    private static Image sub_45b() {
        if (var_a65 == null) {
            try {
                var_a65 = Image.createImage((InputStream)Class_869.sub_2a("/images/add.png"));
            }
            catch (IOException iOException) {}
        }
        return var_a65;
    }

    public static void sub_48e(int n) {
        Class_1164.sub_52d(n);
        var_a72 = 1;
    }

    public static void sub_4e1(String string) {
        var_a72 = 1;
        if (!var_ac) {
            Class_1164.sub_65();
        }
        var_aab = false;
        var_ae2 = false;
        var_889 = null;
        var_8d3 = null;
        var_8ec = null;
        boolean bl = true;
        var_7dc = true;
        if (var_76e != var_70a.length) {
            Class_1164.var_70a[(Class_1164.var_77d + Class_1164.var_76e) % Class_1164.var_70a.length] = -1000;
            var_6b9 = string;
            if (var_76e == 0) {
                var_543 = 200;
                var_5a1 = 160;
                var_4f0.sub_2db(new Class_1545(var_543 - 24, string));
                var_4f0.sub_24(false);
                var_5eb = 0.3f;
                if (var_627 == 0.3f) {
                    var_627 = 0.7f;
                } else if (var_627 == 0.7f) {
                    var_627 = 0.3f;
                }
            }
            var_a72 = 0;
            ++var_76e;
            var_63b = true;
        }
        var_a72 = 1;
        var_aab = true;
        var_ae2 = true;
        var_3d7 = 1000.0f;
    }

    public static void sub_511(int n) {
        Class_1164.sub_52d(n);
        var_a72 = 2;
    }

    public static void sub_52d(int n) {
        if (!var_ac) {
            Class_1164.sub_65();
        }
        var_aab = false;
        var_ae2 = false;
        var_889 = null;
        var_8d3 = null;
        var_8ec = null;
        var_a72 = 0;
        boolean bl = true;
        var_7dc = true;
        if (var_76e == var_70a.length) {
            return;
        }
        Class_1164.var_70a[(Class_1164.var_77d + Class_1164.var_76e) % Class_1164.var_70a.length] = n;
        if (var_76e == 0) {
            var_543 = 200;
            var_5a1 = 160;
            var_4f0.sub_2db(new Class_1103(var_543 - 24, var_70a[var_77d]));
            var_4f0.sub_24(false);
            var_5eb = 0.3f;
            if (var_627 == 0.3f) {
                var_627 = 0.7f;
            } else if (var_627 == 0.7f) {
                var_627 = 0.3f;
            }
        }
        ++var_76e;
        var_63b = true;
    }

    private static void sub_575() {
        if (var_76e == 0) {
            return;
        }
        var_77d = (var_77d + 1) % var_70a.length;
        --var_76e;
    }

    public static void sub_5a6() {
        var_77d = (var_77d - 1 + var_70a.length) % var_70a.length;
        ++var_76e;
        var_4f0.sub_2db(new Class_1103(var_543 - 24, var_70a[var_77d]));
        var_63b = true;
    }

    public static boolean sub_605() {
        return var_63b || var_7fc;
    }

    public static void sub_616(boolean bl) {
        Class_1164.sub_575();
        var_63b = false;
    }

    public static void sub_65d(int n) {
        if (!Class_1164.sub_605() || var_5eb < 1.0f) {
            return;
        }
        if (!var_4f0.sub_139(n)) {
            Class_1164.sub_575();
            if (var_a72 != 1 || var_70a[var_77d] != -1000) {
                var_543 = 200;
                var_5a1 = 160;
            } else {
                var_543 = 200;
                var_5a1 = 160;
            }
            if (var_76e == 0) {
                var_63b = false;
                if (var_b49) {
                    Class_1164.sub_230();
                }
            }
            if (!var_7a6 && var_76e == 0 || var_76e > 0) {
                if (var_70a[var_77d] == -1000) {
                    var_4f0.sub_2db(new Class_1545(var_543 - 24, var_6b9));
                } else {
                    var_4f0.sub_2db(new Class_1103(var_543 - 24, var_70a[var_77d]));
                }
                var_4f0.sub_24(false);
                var_5eb = 0.3f;
                if (var_627 == 0.3f) {
                    var_627 = 0.7f;
                    return;
                }
                if (var_627 == 0.7f) {
                    var_627 = 0.3f;
                }
            }
        }
    }

    public static void sub_68d(int n) {
        if (!Class_1164.sub_605()) {
            return;
        }
        if (var_4f0 != null) {
            var_4f0.sub_139(n);
        }
    }

    public static void sub_6b7(int n, int n2) {
        int n3;
        int n4 = (int)(var_4a4 - (float)(var_5a1 + 20) * var_5eb - 10.0f);
        if (n4 < -10) {
            n4 = -10;
        }
        if ((n3 = (int)((float)(Class_410.var_a97 / 2) - (float)var_543 * var_627)) < 10) {
            n3 = 10;
        }
        if (n3 + var_543 > Class_410.var_a97 - 10) {
            n3 = Class_410.var_a97 - var_543 - 10;
        }
        if (var_4f0.sub_31d(n - n3, n2 - n4)) {
            var_143 = true;
        }
    }

    public static void sub_715(int n, int n2) {
        int n3;
        var_4f0.sub_2f0(n, n2);
        if (var_143) {
            var_143 = false;
            return;
        }
        int n4 = (int)(var_4a4 - (float)(var_5a1 + 20) * var_5eb - 10.0f);
        if (n4 < -10) {
            n4 = -10;
        }
        if ((n3 = (int)((float)(Class_410.var_a97 / 2) - (float)var_543 * var_627)) < 10) {
            n3 = 10;
        }
        if (n3 + var_543 > Class_410.var_a97 - 10) {
            n3 = Class_410.var_a97 - var_543 - 10;
        }
        if (var_4f0.sub_28c(n - n3, n2 - n4)) {
            return;
        }
        Class_1164.sub_65d(-201);
        Class_1164.sub_68d(0);
    }
}

