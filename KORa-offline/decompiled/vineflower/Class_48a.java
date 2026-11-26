public final class Class_48a implements Runnable {
    private static Thread var_33 = null;
    private static Class_48a var_78 = null;
    private static boolean var_d7 = false;
    private static volatile boolean var_13a = false;
    private static boolean var_164 = false;
    private static boolean var_1bc = false;
    private static boolean var_1d1 = false;
    private static float var_225 = 0.0F;
    private static int var_278 = 0;
    private static volatile int var_286 = 0;
    private static volatile boolean var_2c8 = false;
    private static volatile long var_2e2 = 0L;
    private static String[] var_308 = new String[]{
        "/sounds/acc_8k.amr",
        "/sounds/acc2_8k.amr",
        "/sounds/dec_8k.amr",
        "/sounds/fade_8k.amr",
        "/sounds/slide_8k.amr",
        "/sounds/l0_8k.amr",
        "/sounds/l1_8k.amr",
        "/sounds/acc3_8k.amr"
    };
    private static String var_35d = "/sounds/theme.mid";
    private static int[] var_3c3 = new int[]{11272, 5314, 2350, 4005, 2709, 3502, 7721, 5072};
    private static int var_405 = -1;
    private static volatile boolean var_418 = false;
    private static Class_15ea var_455 = null;
    private static int var_4af = -1;
    private static long var_4f5 = 0L;

    public Class_48a() {
        (var_33 = new Thread(this)).setPriority(1);
        var_33.start();
        var_13a = false;
    }

    public static void sub_5a() {
        if (var_78 == null) {
            var_78 = new Class_48a();
        }
    }

    private static void sub_ae() {
        if (var_455 == null) {
            if (Class_2b1.sub_f1a() == 0) {
                var_455 = new Class_15ea();
            } else if (Class_2b1.sub_f1a() == 1) {
                var_455 = new Class_aff();
            } else if (Class_2b1.sub_f1a() == 2) {
                var_455 = new Class_1900();
            }

            if (Class_2b1.sub_bc9() != 0) {
                sub_ff();
            }
        }
    }

    private static void sub_ff() {
        try {
            if (Class_2b1.sub_220() == 0) {
                var_455.sub_45(var_308[0]);
                var_455.sub_45(var_308[1]);
                var_455.sub_45(var_308[2]);
                var_455.sub_45(var_308[5]);
                var_455.sub_45(var_308[6]);
            } else if (Class_2b1.sub_220() == 1) {
                for (int var0 = 0; var0 < var_308.length; var0++) {
                    var_455.sub_45(var_308[var0]);
                }
            }

            var_4af = Class_2b1.sub_220();
        } catch (Exception var1) {
            var1.printStackTrace();
        }
    }

    private static void sub_11c() {
        if (var_405 >= 0) {
            int var0 = var_405;
            String var1;
            if (var_405 == 100) {
                var1 = var_35d;
            } else {
                var1 = var_308[var0];
            }

            if (var_455.sub_a6(var1, var0)) {
                var_4f5 = System.currentTimeMillis();
                if (var0 == 100) {
                    var_2e2 = var_4f5 + 10000000L;
                } else {
                    var_2e2 = var_4f5 + (long)var_3c3[var0] - 100L;
                }

                var_405 = -1;
                var_455.sub_55();
            }
        }
    }

    public final void run() {
        while (true) {
            try {
                if (Thread.currentThread() == var_33 && !var_d7) {
                    if (var_286 > 0) {
                        KORa.var_27a.vibrate(var_286);
                        var_286 = 0;
                    }

                    if (!var_2c8 && Class_2b1.sub_bc9() > 0) {
                        if (var_455 == null) {
                            sub_ae();
                        }

                        if (var_4af != Class_2b1.sub_220()) {
                            sub_ff();
                        }

                        var_d7 = true;
                        if (var_418) {
                            var_455.sub_158();
                        } else if (var_455.sub_7c() != Class_2b1.sub_bc9()) {
                            var_455.sub_55();
                        }

                        label166:
                        if (!var_418) {
                            if (Class_2b1.sub_220() == 2) {
                                if (Class_15ea.sub_102() == 100) {
                                    break label166;
                                }

                                var_405 = 100;
                            } else {
                                if (Class_2b1.sub_bc9() <= 0) {
                                    break label166;
                                }

                                boolean var1 = false;
                                if (var_278 != 0) {
                                    if (var_278 == 1) {
                                        var_405 = 5;
                                        var1 = true;
                                    }

                                    if (var_278 == 50) {
                                        var_405 = 0;
                                        var1 = true;
                                    }

                                    if (!var1 && var_278 > 2) {
                                        if (Class_15ea.sub_102() != 2 && Class_15ea.sub_102() != 5) {
                                            var_405 = 2;
                                        }

                                        var1 = true;
                                    }

                                    if (!var1 && var_164) {
                                        var_405 = 4;
                                        var1 = true;
                                    }

                                    if (!var1 && var_1d1) {
                                        if (Class_15ea.sub_102() != 2 && Class_15ea.sub_102() != 5) {
                                            var_405 = 2;
                                        }

                                        var1 = true;
                                    }

                                    if (!var1) {
                                        if (!var_1bc) {
                                            if ((
                                                    Class_15ea.sub_102() == 0
                                                        || Class_15ea.sub_102() == 1
                                                        || Class_15ea.sub_102() == 7
                                                        || Class_15ea.sub_102() == 6
                                                )
                                                && System.currentTimeMillis() - var_4f5 > 1000L) {
                                                var_405 = 2;
                                                var1 = true;
                                            }
                                        } else {
                                            label151: {
                                                if (var_225 <= 2.0F) {
                                                    var_405 = 0;
                                                } else {
                                                    if (Class_15ea.sub_102() == 0
                                                        || Class_15ea.sub_102() == 1
                                                        || Class_15ea.sub_102() == 7
                                                        || Class_15ea.sub_102() == 6) {
                                                        break label151;
                                                    }

                                                    if (Class_15ea.sub_102() == 4) {
                                                        if (KORa.var_38f.nextInt(2) == 0) {
                                                            var_405 = 7;
                                                        } else {
                                                            var_405 = 1;
                                                        }
                                                    } else {
                                                        var_405 = 1;
                                                    }
                                                }

                                                var1 = true;
                                            }

                                            var_4f5 = System.currentTimeMillis();
                                        }
                                    }

                                    if (!var1 && !var_164 && Class_15ea.sub_102() == 4) {
                                        var_405 = 2;
                                    }

                                    if (var_405 == -1
                                        && Class_2b1.sub_f1a() == 0
                                        && Class_2b1.sub_220() < 2
                                        && var_2e2 > 0L
                                        && System.currentTimeMillis() >= var_2e2) {
                                        sub_1d6();
                                    }
                                }
                            }

                            sub_11c();
                        }

                        var_d7 = false;
                    } else if (var_455 != null && var_455.sub_7c() != 0) {
                        var_455.sub_129();
                    }

                    try {
                        Thread.sleep(50L);
                    } catch (Exception var2) {
                    }
                }
            } catch (Exception var3) {
            }
        }
    }

    public static void sub_179() {
        var_2c8 = false;
    }

    private static void sub_1d6() {
        if (Class_15ea.sub_102() == 100) {
            var_405 = 100;
        }

        if (Class_15ea.sub_102() == 4) {
            if (var_164) {
                var_405 = 4;
            } else {
                var_405 = 7;
            }
        }

        if (Class_15ea.sub_102() == 0) {
            if (var_1bc) {
                var_405 = 1;
            } else {
                var_405 = 6;
            }
        }

        if (Class_15ea.sub_102() == 1) {
            var_405 = 6;
        }

        if (Class_15ea.sub_102() == 7) {
            var_405 = 6;
        }

        if (Class_15ea.sub_102() == 6) {
            var_405 = 6;
        }

        if (Class_15ea.sub_102() == 2) {
            var_405 = 5;
        }

        if (Class_15ea.sub_102() == 5) {
            var_405 = 5;
        }
    }

    public static void sub_22e() {
        sub_1d6();
        sub_11c();
    }

    public static void sub_240() {
        var_418 = true;
    }

    public static void sub_281() {
        var_418 = false;
        if (var_455 != null) {
            var_455.sub_144();
        }
    }

    public static void sub_2b0() {
        var_2c8 = true;
        if (var_455 != null) {
            var_455.sub_129();
        }
    }

    public static void sub_308(int var0) {
        if (var_78 == null) {
            sub_ae();
        }

        var_286 = var0;
    }

    public static void sub_369(boolean var0) {
        var_164 = var0;
    }

    public static void sub_376(boolean var0) {
        var_1d1 = var0;
    }

    public static void sub_393(boolean var0) {
        var_1bc = var0;
    }

    public static void sub_3e2(float var0) {
        var_225 = var0;
    }

    public static void sub_438(int var0) {
        var_278 = var0;
    }
}
