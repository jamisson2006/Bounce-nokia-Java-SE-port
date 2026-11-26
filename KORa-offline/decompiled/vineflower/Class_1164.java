import java.io.IOException;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.m3g.Background;
import javax.microedition.m3g.Transform;

public final class Class_1164 {
    private static Image[] var_9f = new Image[]{null, null};
    private static boolean var_ac = false;
    private static boolean var_143 = false;
    private static byte[] var_1ac = new byte[]{48, 28, 38, 40, 34, 34};
    private static int[] var_21a = new int[]{0, 48, 76, 114, 154, 188};
    private static int var_274 = var_1ac.length;
    private static float[][] var_284 = new float[][]{
        {0.15F, 0.15F, 0.15F, 0.15F, 0.15F, 0.15F}, {0.15F, 0.15F, 0.15F, 0.15F, 0.15F, 0.15F}, {2.0F, 4.0F, 1.5F}, {2.0F, 4.5F, 1.5F}, {2.5F, 2.2F}
    };
    private static int[][] var_2ce = new int[][]{
        {1, 2, 1, 5, 3, 5},
        {var_274 + 1, var_274 + 2, var_274 + 1, var_274 + 5, var_274 + 3, var_274 + 5},
        {4, 0, 4},
        {var_274 + 4, var_274, var_274 + 4},
        {4, var_274 + 4}
    };
    private static int[][] var_344 = new int[][]{{7, 7, 7, 7, 7, 7}, {-7, -7, -7, -7, -7, -7}, {0, 0, 0}, {0, 0, 0}, {0, 0}};
    private static int var_386 = 2;
    private static int var_390 = 0;
    private static float var_3d7 = 0.0F;
    private static float var_416 = 0.0F;
    private static float var_45f = 140.0F;
    private static float var_4a4 = 10.0F;
    private static Class_1288 var_4f0 = null;
    private static int var_543 = 200;
    private static int var_5a1 = 160;
    private static float var_5eb = 0.3F;
    private static float var_627 = 0.3F;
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
        if (!var_ac) {
            try {
                if (var_9f[0] == null) {
                    var_9f[0] = Image.createImage(Class_869.sub_2a("/images/bob_full.png"));
                }

                if (var_9f[1] == null) {
                    var_9f[1] = Class_410.sub_2be(var_9f[0]);
                }

                if (var_877 == null) {
                    var_877 = Image.createImage(Class_869.sub_2a("/images/garage.png"));
                }

                var_45f = (float)(Class_410.var_a97 / 2 - 8);
                var_4f0 = new Class_1288(var_543, var_5a1);
                var_ac = true;
                (var_afb = new Background()).setColor(0);
            } catch (IOException var0) {
            }
        }
    }

    public static void sub_77(boolean var0) {
        var_7dc = var0;
    }

    public static boolean sub_cc() {
        return var_7a6;
    }

    public static void sub_e6(boolean var0) {
        var_7a6 = var0;
    }

    public static boolean sub_10d() {
        return var_7dc;
    }

    public static void sub_1ca() {
        if (var_889 != null) {
            KORa.var_230.sub_11().sub_d1(var_afb);
            KORa.var_230.sub_11().sub_198(var_889.sub_16c(), var_8ec);
        }
    }

    public static void sub_208(Graphics var0) {
        if (sub_605() || var_7a6) {
            if (!var_ac) {
                sub_65();
            }

            if (var_7dc) {
                if (var_889 == null && var_a72 == 0) {
                    var0.setColor(0);
                    var0.fillRect(0, 0, var0.getClipWidth(), var0.getClipHeight());
                    var0.drawImage(var_877, (Class_410.var_a97 - var_877.getWidth()) / 2, (Class_410.var_aa9 - var_877.getHeight()) / 2, 20);
                } else if (var_a72 > 0) {
                    var0.setColor(0);
                    var0.fillRect(0, 0, var0.getClipWidth(), var0.getClipHeight());
                    if (var_70a[var_77d] == 51) {
                        var0.drawImage(sub_3b1(), (Class_410.var_a97 - sub_3b1().getWidth()) / 2, (Class_410.var_aa9 - sub_3b1().getHeight()) / 2 - 20, 20);
                    } else if (var_70a[var_77d] == 53) {
                        var0.drawImage(sub_45b(), (Class_410.var_a97 - sub_45b().getWidth()) / 2, (Class_410.var_aa9 - sub_45b().getHeight()) / 2 + 10, 20);
                    } else if (var_70a[var_77d] == 52) {
                        var0.drawImage(sub_3f7(), (Class_410.var_a97 - sub_3f7().getWidth()) / 2, (Class_410.var_aa9 - sub_3f7().getHeight()) / 2, 20);
                    } else if (var_70a[var_77d] == 65) {
                        var0.drawImage(sub_393(), (Class_410.var_a97 - sub_393().getWidth()) / 2 - 60, (Class_410.var_aa9 - sub_393().getHeight()) / 2 + 20, 20);
                        var0.drawImage(sub_393(), (Class_410.var_a97 - sub_393().getWidth()) / 2 + 60, (Class_410.var_aa9 - sub_393().getHeight()) / 2 + 20, 20);
                        var0.drawImage(sub_364(), (Class_410.var_a97 - sub_364().getWidth()) / 2, (Class_410.var_aa9 - sub_364().getHeight()) / 2 + 20, 20);
                    } else {
                        var0.drawImage(sub_351(), (Class_410.var_a97 - sub_351().getWidth()) / 2 - 30, (Class_410.var_aa9 - sub_351().getHeight()) / 2 + 10, 20);
                    }
                }
            }

            if ((var_4a4 = (float)Class_410.var_aa9 / 2.0F - (float)var_9f[0].getHeight() / 4.0F) + (float)var_9f[0].getHeight() + 4.0F
                > (float)Class_410.var_aa9) {
                var_4a4 = (float)(Class_410.var_aa9 - var_9f[0].getHeight() - 4);
            }

            int var10001 = (int)(var_5eb * (float)var_543);
            int var3 = (int)(var_5eb * (float)var_5a1);
            int var2 = var10001;
            Graphics var1 = var0;
            float var4 = var_45f / (float)Class_410.var_a97;
            int var5 = (int)((float)(Class_410.var_a97 / 2) - (float)var_543 * var_627);
            int var6;
            if ((var6 = (int)(var_4a4 - (float)(var_5a1 + 20) * var_5eb - 10.0F)) < 5) {
                var6 = 5;
            }

            if (var5 < 10) {
                var5 = 10;
            }

            if (var5 + var_543 > Class_410.var_a97 - 10) {
                var5 = Class_410.var_a97 - var_543 - 10;
            }

            var_4f0.sub_47(var2, var3);
            if (var_4f0.sub_25() > 80) {
                var6 += (var_4f0.sub_25() - var_4f0.sub_8f()) / 4;
            } else {
                var6 += var_4f0.sub_25() - var_4f0.sub_8f();
            }

            var3 = var_4f0.sub_8f();
            int var8 = (int)(var_5eb * 20.0F);

            for (int var9 = 0; var9 < var8; var9++) {
                var1.setColor(15921906);
                var1.drawLine(
                    (int)(var_45f + (1.0F - var4) * 24.0F * ((float)(var5 + var_543 / 2) / (float)Class_410.var_a97)) + 3,
                    (int)var_4a4 - 7,
                    var5 + (int)(var4 * (float)var2) + var9 - var8 / 2,
                    var6 + var3 - 1
                );
            }

            var1.setColor(5000268);
            var1.drawLine(
                (int)(var_45f + (1.0F - var4) * 24.0F * ((float)(var5 + var_543 / 2) / (float)Class_410.var_a97)) + 3,
                (int)var_4a4 - 7,
                var5 + (int)(var4 * (float)var2) - var8 / 2,
                var6 + var3 - 1
            );
            var1.drawLine(
                (int)(var_45f + (1.0F - var4) * 24.0F * ((float)(var5 + var_543 / 2) / (float)Class_410.var_a97)) + 3,
                (int)var_4a4 - 7,
                var5 + (int)(var4 * (float)var2) + var8 / 2,
                var6 + var3 - 1
            );
            var_4f0.sub_109(var1, var5, var6);
            if (var6 + var3 - 1 < (int)var_4a4 - 7) {
                var1.setColor(15921906);
                var1.drawLine(var5 + (int)(var4 * (float)var2) - var8 / 2, var6 + var3 - 1, var5 + (int)(var4 * (float)var2) + var8 / 2, var6 + var3 - 1);
            }

            var10001 = (int)var_45f;
            var3 = (int)var_4a4;
            var2 = var10001;
            if (var_2ce[var_386][var_390] < var_21a.length) {
                var0.setClip(var2, var3, var_1ac[var_2ce[var_386][var_390]], var_9f[0].getHeight());
                var0.drawImage(var_9f[0], var2 - var_21a[var_2ce[var_386][var_390]], var3, 20);
                var0.setClip(0, 0, Class_410.var_a97, Class_410.var_aa9);
            } else {
                var0.setClip(
                    var2 + 16 - var_1ac[var_2ce[var_386][var_390] % var_21a.length],
                    var3,
                    var_1ac[var_2ce[var_386][var_390] % var_21a.length],
                    var_9f[0].getHeight()
                );
                var0.drawImage(var_9f[1], var2 + 16 - var_9f[1].getWidth() + var_21a[var_2ce[var_386][var_390] % var_21a.length], var3, 20);
                var0.setClip(0, 0, Class_410.var_a97, Class_410.var_aa9);
            }

            if (var_7fc) {
                Class_1530.sub_5f(var0, 0, 0);
            }
        }
    }

    public static void sub_230() {
        if (var_76e > 0) {
            var_b49 = true;
        } else {
            var_ac = false;
            if (!Class_2b1.sub_193()) {
                var_9f[0] = null;
                var_9f[1] = null;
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
    }

    public static int sub_24c() {
        return var_76e;
    }

    public static void sub_29b(float var0) {
        if (sub_605() || var_7a6) {
            if (!var_ac) {
                sub_65();
            }

            if (var_7fc) {
                Class_1530.sub_24();
                if (Class_1530.sub_f2()) {
                    var_7fc = false;
                    if (!sub_605()) {
                        boolean var1 = false;
                        var_7a6 = false;
                        Class_1530.sub_15b();
                    }
                }
            }

            var_3d7 += var0;
            var_416 += var0;
            if (var_5eb < 1.0F && (var_5eb += var0 * 2.0F) >= 1.0F) {
                var_4f0.sub_24(true);
                var_5eb = 1.0F;
            }

            if (var_416 > var_284[var_386][var_390] / 2.0F) {
                if ((var_45f = var_45f - (float)var_344[var_386][var_390] * var_416 / var_284[var_386][var_390])
                    < (float)((int)((float)Class_410.var_a97 * 0.3F))) {
                    var_386 = KORa.var_38f.nextInt(var_2ce.length);
                    var_390 = 0;
                    var_45f = (float)((int)((float)Class_410.var_a97 * 0.3F));
                    if (var_aab && var_386 == 0) {
                        var_386 = 2;
                    }

                    var_ae2 = false;
                } else if (!var_aab && var_45f > (float)((int)((float)Class_410.var_a97 * 0.7F - 16.0F))
                    || var_45f > (float)((int)((float)Class_410.var_a97 - 46.0F))) {
                    var_386 = KORa.var_38f.nextInt(var_2ce.length);
                    if (!var_aab) {
                        if (var_45f > (float)((int)((float)Class_410.var_a97 * 0.7F - 15.0F))) {
                            var_386 = 0;
                        } else {
                            var_45f = (float)((int)((float)Class_410.var_a97 * 0.7F - 16.0F));
                            var_390 = 0;
                        }
                    } else {
                        var_45f = (float)((int)((float)Class_410.var_a97 - 46.0F));
                        var_390 = 0;
                    }

                    if (var_aab && var_386 == 0) {
                        var_386 = 2;
                    }

                    var_ae2 = false;
                }

                var_416 = 0.0F;
            }

            if (var_3d7 > var_284[var_386][var_390]) {
                var_3d7 = 0.0F;
                var_416 = 0.0F;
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
    }

    public static void sub_2f9(int var0, Class_2e4 var1, Transform var2) {
        sub_52d(var0);
        var_889 = var1;
        var_8ec = var2;
    }

    private static Image sub_351() {
        if (var_94b == null) {
            try {
                var_94b = Image.createImage(Class_869.sub_2a("/images/box.png"));
            } catch (IOException var0) {
            }
        }

        return var_94b;
    }

    private static Image sub_364() {
        if (var_9fd == null) {
            try {
                var_9fd = Image.createImage(Class_869.sub_2a("/images/bt.png"));
            } catch (IOException var0) {
            }
        }

        return var_9fd;
    }

    private static Image sub_393() {
        if (var_9fd == null) {
            try {
                var_9d5 = Image.createImage(Class_869.sub_2a("/images/pho.png"));
            } catch (IOException var0) {
            }
        }

        return var_9d5;
    }

    private static Image sub_3b1() {
        if (var_975 == null) {
            try {
                var_975 = Image.createImage(Class_869.sub_2a("/images/full.png"));
            } catch (IOException var0) {
            }
        }

        return var_975;
    }

    private static Image sub_3f7() {
        if (var_a3a == null) {
            try {
                var_a3a = Image.createImage(Class_869.sub_2a("/images/ea.png"));
            } catch (IOException var0) {
            }
        }

        return var_a3a;
    }

    private static Image sub_45b() {
        if (var_a65 == null) {
            try {
                var_a65 = Image.createImage(Class_869.sub_2a("/images/add.png"));
            } catch (IOException var0) {
            }
        }

        return var_a65;
    }

    public static void sub_48e(int var0) {
        sub_52d(var0);
        var_a72 = 1;
    }

    public static void sub_4e1(String var0) {
        var_a72 = 1;
        if (!var_ac) {
            sub_65();
        }

        var_aab = false;
        var_ae2 = false;
        var_889 = null;
        var_8d3 = null;
        var_8ec = null;
        boolean var1 = true;
        var_7dc = true;
        if (var_76e != var_70a.length) {
            var_70a[(var_77d + var_76e) % var_70a.length] = -1000;
            var_6b9 = var0;
            if (var_76e == 0) {
                boolean var10001 = true;
                var_543 = 200;
                var_5a1 = 160;
                var_4f0.sub_2db(new Class_1545(var_543 - 24, var0));
                var_4f0.sub_24(false);
                var_5eb = 0.3F;
                if (var_627 == 0.3F) {
                    var_627 = 0.7F;
                } else if (var_627 == 0.7F) {
                    var_627 = 0.3F;
                }
            }

            var_a72 = 0;
            var_76e++;
            var_63b = true;
        }

        var_a72 = 1;
        var_aab = true;
        var_ae2 = true;
        var_3d7 = 1000.0F;
    }

    public static void sub_511(int var0) {
        sub_52d(var0);
        var_a72 = 2;
    }

    public static void sub_52d(int var0) {
        if (!var_ac) {
            sub_65();
        }

        var_aab = false;
        var_ae2 = false;
        var_889 = null;
        var_8d3 = null;
        var_8ec = null;
        var_a72 = 0;
        boolean var1 = true;
        var_7dc = true;
        if (var_76e != var_70a.length) {
            var_70a[(var_77d + var_76e) % var_70a.length] = var0;
            if (var_76e == 0) {
                var_543 = 200;
                var_5a1 = 160;
                var_4f0.sub_2db(new Class_1103(var_543 - 24, var_70a[var_77d]));
                var_4f0.sub_24(false);
                var_5eb = 0.3F;
                if (var_627 == 0.3F) {
                    var_627 = 0.7F;
                } else if (var_627 == 0.7F) {
                    var_627 = 0.3F;
                }
            }

            var_76e++;
            var_63b = true;
        }
    }

    private static void sub_575() {
        if (var_76e != 0) {
            var_77d = (var_77d + 1) % var_70a.length;
            var_76e--;
        }
    }

    public static void sub_5a6() {
        var_77d = (var_77d - 1 + var_70a.length) % var_70a.length;
        var_76e++;
        var_4f0.sub_2db(new Class_1103(var_543 - 24, var_70a[var_77d]));
        var_63b = true;
    }

    public static boolean sub_605() {
        return var_63b || var_7fc;
    }

    public static void sub_616(boolean var0) {
        sub_575();
        var_63b = false;
    }

    public static void sub_65d(int var0) {
        if (sub_605() && !(var_5eb < 1.0F)) {
            if (!var_4f0.sub_139(var0)) {
                sub_575();
                if (var_a72 == 1 && var_70a[var_77d] == -1000) {
                    var_543 = 200;
                    var_5a1 = 160;
                } else {
                    var_543 = 200;
                    var_5a1 = 160;
                }

                if (var_76e == 0) {
                    var_63b = false;
                    if (var_b49) {
                        sub_230();
                    }
                }

                if (!var_7a6 && var_76e == 0 || var_76e > 0) {
                    if (var_70a[var_77d] == -1000) {
                        var_4f0.sub_2db(new Class_1545(var_543 - 24, var_6b9));
                    } else {
                        var_4f0.sub_2db(new Class_1103(var_543 - 24, var_70a[var_77d]));
                    }

                    var_4f0.sub_24(false);
                    var_5eb = 0.3F;
                    if (var_627 == 0.3F) {
                        var_627 = 0.7F;
                        return;
                    }

                    if (var_627 == 0.7F) {
                        var_627 = 0.3F;
                    }
                }
            }
        }
    }

    public static void sub_68d(int var0) {
        if (sub_605()) {
            if (var_4f0 != null) {
                var_4f0.sub_139(var0);
            }
        }
    }

    public static void sub_6b7(int var0, int var1) {
        int var2;
        if ((var2 = (int)(var_4a4 - (float)(var_5a1 + 20) * var_5eb - 10.0F)) < -10) {
            var2 = -10;
        }

        int var3;
        if ((var3 = (int)((float)(Class_410.var_a97 / 2) - (float)var_543 * var_627)) < 10) {
            var3 = 10;
        }

        if (var3 + var_543 > Class_410.var_a97 - 10) {
            var3 = Class_410.var_a97 - var_543 - 10;
        }

        if (var_4f0.sub_31d(var0 - var3, var1 - var2)) {
            var_143 = true;
        }
    }

    public static void sub_715(int var0, int var1) {
        var_4f0.sub_2f0(var0, var1);
        if (var_143) {
            var_143 = false;
        } else {
            int var2;
            if ((var2 = (int)(var_4a4 - (float)(var_5a1 + 20) * var_5eb - 10.0F)) < -10) {
                var2 = -10;
            }

            int var3;
            if ((var3 = (int)((float)(Class_410.var_a97 / 2) - (float)var_543 * var_627)) < 10) {
                var3 = 10;
            }

            if (var3 + var_543 > Class_410.var_a97 - 10) {
                var3 = Class_410.var_a97 - var_543 - 10;
            }

            if (!var_4f0.sub_28c(var0 - var3, var1 - var2)) {
                sub_65d(-201);
                sub_68d(0);
            }
        }
    }
}
