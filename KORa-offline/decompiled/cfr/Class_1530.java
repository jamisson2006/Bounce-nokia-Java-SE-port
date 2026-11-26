/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class Class_1530 {
    private static int[] var_29;
    private static int var_118;
    private static int var_1b1;
    private static int var_322;
    private static int var_3f6;
    private static boolean var_434;
    private static int var_46f;
    private static byte var_4c7;
    private static boolean var_51f;
    private static int var_547;

    private static void sub_15() {
        var_322 = 20;
        var_118 = var_547;
        var_1b1 = var_547;
        var_29 = new int[var_118 * var_1b1];
        var_4c7 = 1;
        Class_1530.sub_12b((byte)1);
        var_51f = true;
    }

    public static void sub_24() {
        if (!var_51f) {
            Class_1530.sub_15();
        }
        if (var_434) {
            return;
        }
        switch (var_4c7) {
            case 0: {
                int n = 0;
                for (int i = 0; i < var_46f; ++i) {
                    if (++n == var_46f * 5) {
                        return;
                    }
                    int n2 = Math.abs(KORa.var_38f.nextInt() % var_29.length);
                    if (var_29[n2] != 0) {
                        Class_1530.var_29[n2] = 0;
                        continue;
                    }
                    --i;
                }
                break;
            }
            case 1: {
                for (int i = 0; i < var_29.length; ++i) {
                    int n = var_29[i] >>> 24;
                    int n3 = var_29[i] & 0xFFFFFF;
                    if ((n -= var_46f) < 0) {
                        n = 0;
                    }
                    Class_1530.var_29[i] = n3 += (n <<= 24);
                }
                break;
            }
            case 2: {
                for (int i = 0; i < var_29.length; ++i) {
                    int n = var_29[i] >>> 24;
                    if (n == 0) continue;
                    int n4 = var_29[i] & 0xFFFFFF;
                    if ((n += var_46f) > 255) {
                        n = 255;
                    }
                    Class_1530.var_29[i] = n4 += (n <<= 24);
                }
                break;
            }
            case 3: {
                int n;
                for (int i = n = var_3f6 * var_118 * var_46f; i < n + var_118 * var_46f && i < var_29.length; ++i) {
                    Class_1530.var_29[i] = 0;
                }
                break;
            }
        }
        if (++var_3f6 == var_322) {
            var_434 = true;
        }
    }

    public static void sub_5f(Graphics graphics, int n, int n2) {
        if (!var_51f) {
            Class_1530.sub_15();
        }
        for (n = 0; n <= Class_410.var_aa9 / var_547; ++n) {
            for (n2 = 0; n2 <= Class_410.var_a97 / var_547; ++n2) {
                graphics.drawRGB(var_29, 0, var_118, 0 + n2 * var_547, 0 + n * var_547, var_118, var_1b1, true);
            }
        }
    }

    public static boolean sub_f2() {
        return var_434;
    }

    public static void sub_12b(byte by) {
        if (!var_51f) {
            Class_1530.sub_15();
        }
        var_434 = false;
        var_3f6 = 0;
        var_4c7 = by;
        for (by = 0; by < var_29.length; by = (byte)(by + 1)) {
            Class_1530.var_29[by] = -16777216;
        }
        switch (var_4c7) {
            case 0: {
                var_46f = var_29.length / var_322;
                return;
            }
            case 1: {
                var_46f = 255 / var_322 + 1;
                return;
            }
            case 2: {
                for (by = 0; by < var_29.length; by = (byte)(by + 1)) {
                    int n = var_29[by] >>> 24;
                    if (n == 0) continue;
                    int n2 = var_29[by] & 0xFFFFFF;
                    Class_1530.var_29[by] = n2 += 0x1000000;
                }
                var_46f = 255 / var_322 + 1;
                var_322 += 5;
                return;
            }
            case 3: {
                var_46f = var_1b1 / var_322;
                if (var_46f * var_322 >= var_1b1) break;
                ++var_46f;
                return;
            }
            case 4: {
                for (by = 0; by < var_29.length; by = (byte)(by + 1)) {
                    int n = var_29[by] >>> 24;
                    if (n == 0) continue;
                    int n3 = var_29[by] & 0xFFFFFF;
                    n = var_322;
                    Class_1530.var_29[by] = n3 += (n <<= 24);
                }
                break;
            }
        }
    }

    public static void sub_15b() {
        var_29 = null;
        if (!Class_2b1.var_610) {
            System.gc();
        }
        var_51f = false;
    }

    static {
        var_3f6 = 0;
        var_4c7 = (byte)-1;
        var_51f = false;
        var_547 = 20;
    }
}

