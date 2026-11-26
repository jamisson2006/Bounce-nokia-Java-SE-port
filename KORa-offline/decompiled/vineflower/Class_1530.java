import javax.microedition.lcdui.Graphics;

public final class Class_1530 {
    private static int[] var_29;
    private static int var_118;
    private static int var_1b1;
    private static int var_322;
    private static int var_3f6 = 0;
    private static boolean var_434;
    private static int var_46f;
    private static byte var_4c7 = -1;
    private static boolean var_51f = false;
    private static int var_547 = 20;

    private static void sub_15() {
        var_322 = 20;
        var_118 = var_547;
        var_1b1 = var_547;
        var_29 = new int[var_118 * var_1b1];
        var_4c7 = 1;
        sub_12b((byte)1);
        var_51f = true;
    }

    public static void sub_24() {
        if (!var_51f) {
            sub_15();
        }

        if (!var_434) {
            int var2;
            switch (var_4c7) {
                case 0:
                    int var13 = 0;

                    for (int var16 = 0; var16 < var_46f; var16++) {
                        if (++var13 == var_46f * 5) {
                            return;
                        }

                        int var9 = Math.abs(KORa.var_38f.nextInt() % var_29.length);
                        if (var_29[var9] != 0) {
                            var_29[var9] = 0;
                        } else {
                            var16--;
                        }
                    }
                    break;
                case 1:
                    for (int var15 = 0; var15 < var_29.length; var15++) {
                        int var6 = var_29[var15] >>> 24;
                        int var11 = var_29[var15] & 16777215;
                        if ((var6 = var6 - var_46f) < 0) {
                            var6 = 0;
                        }

                        var6 <<= 24;
                        var11 += var6;
                        var_29[var15] = var11;
                    }
                    break;
                case 2:
                    for (int var14 = 0; var14 < var_29.length; var14++) {
                        int var3;
                        if ((var3 = var_29[var14] >>> 24) != 0) {
                            int var1 = var_29[var14] & 16777215;
                            if ((var3 = var3 + var_46f) > 255) {
                                var3 = 255;
                            }

                            var3 <<= 24;
                            var1 += var3;
                            var_29[var14] = var1;
                        }
                    }
                    break;
                case 3:
                    for (int var0 = var2 = var_3f6 * var_118 * var_46f; var0 < var2 + var_118 * var_46f && var0 < var_29.length; var0++) {
                        var_29[var0] = 0;
                    }
            }

            if (++var_3f6 == var_322) {
                var_434 = true;
            }
        }
    }

    public static void sub_5f(Graphics var0, int var1, int var2) {
        if (!var_51f) {
            sub_15();
        }

        for (int var3 = 0; var3 <= Class_410.var_aa9 / var_547; var3++) {
            for (int var4 = 0; var4 <= Class_410.var_a97 / var_547; var4++) {
                var0.drawRGB(var_29, 0, var_118, 0 + var4 * var_547, 0 + var3 * var_547, var_118, var_1b1, true);
            }
        }
    }

    public static boolean sub_f2() {
        return var_434;
    }

    public static void sub_12b(byte var0) {
        if (!var_51f) {
            sub_15();
        }

        var_434 = false;
        var_3f6 = 0;
        var_4c7 = var0;

        for (int var3 = 0; var3 < var_29.length; var3++) {
            var_29[var3] = -16777216;
        }

        switch (var_4c7) {
            case 0:
                var_46f = var_29.length / var_322;
                return;
            case 1:
                var_46f = 255 / var_322 + 1;
                return;
            case 2:
                for (int var5 = 0; var5 < var_29.length; var5++) {
                    if (var_29[var5] >>> 24 != 0) {
                        int var8 = (var_29[var5] & 16777215) + 16777216;
                        var_29[var5] = var8;
                    }
                }

                var_46f = 255 / var_322 + 1;
                var_322 += 5;
                return;
            case 3:
                if ((var_46f = var_1b1 / var_322) * var_322 < var_1b1) {
                    var_46f++;
                    return;
                }
                break;
            case 4:
                for (int var4 = 0; var4 < var_29.length; var4++) {
                    if (var_29[var4] >>> 24 != 0) {
                        int var2 = var_29[var4] & 16777215;
                        int var1 = var_322;
                        var1 = var_322 << 24;
                        var2 += var1;
                        var_29[var4] = var2;
                    }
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
}
