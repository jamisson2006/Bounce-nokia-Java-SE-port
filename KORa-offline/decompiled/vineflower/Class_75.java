import javax.microedition.lcdui.Graphics;

public final class Class_75 extends Class_1545 {
    private byte[][][] var_57 = null;
    private boolean[] var_90 = null;
    private boolean[] var_bf = null;
    private int[] var_101 = null;

    public Class_75(int var1, Class_1204 var2) {
        super(var1, Class_410.var_f7);
        this.var_57 = new byte[127][][];
        this.var_bf = new boolean[127];
        this.var_90 = new boolean[127];
        this.var_101 = new int[127];
        var2 = var2;
        Class_75 var8 = this;
        this.sub_d2(Class_410.sub_129(210));
        this.sub_45();
        this.sub_45();
        this.var_90[this.var_c5] = true;
        this.sub_d2(Class_410.sub_129(Class_1204.var_c37 <= 0 ? 175 : 223));
        this.sub_45();
        if (var2.sub_942() == 0) {
            this.sub_45();
            this.sub_15f(Class_410.sub_129(177), false);
        } else {
            for (int var3 = 0; var3 < var2.sub_942(); var3++) {
                if (var2.sub_8d2() != var3 + 1) {
                    var8.sub_4d(var3 + 1 + ".", var2.sub_7c4(var3), var2.sub_821(var3) + " PTS");
                } else {
                    var8.sub_82(">> " + (var3 + 1) + ".", var2.sub_7c4(var3), var2.sub_821(var3) + " PTS", " <<");
                }
            }
        }

        if (var2.sub_8d2() > 3) {
            String var10 = Class_2b1.var_8f9;
            if (Class_2b1.var_8f9.length() > 5) {
                var10 = var10.substring(0, 5);
            }

            var8.sub_82(">> " + var2.sub_8d2() + ".", var10, var2.sub_8e8() + " PTS", " <<");
        }

        var8.sub_45();
        var8.sub_45();
        var8.sub_45();
        var8.sub_45();

        try {
            for (int var11 = 0; var11 < var2.sub_951(); var11++) {
                var8.var_90[var8.var_c5] = true;
                byte[] var10001 = Class_410.sub_129(var11 + 179);
                String var6 = var2.sub_a53(var11) + " PTS";
                byte[] var5 = var10001;
                var8.var_bf[var8.var_c5] = true;
                var8.var_57[var8.var_c5] = new byte[4][];
                var8.var_57[var8.var_c5][0] = var5;
                var8.var_57[var8.var_c5][2] = var8.var_17d.sub_365(var6);
                var8.sub_45();
                var8.sub_45();
                if (Class_1204.var_c37 <= 0) {
                    if (var2.sub_858(var11, 0) > 0) {
                        if (var2.sub_9f5(var11) != 1) {
                            if (var2.sub_6a7(var11) < 2) {
                                var8.var_101[var8.var_c5] = var2.sub_858(var11, 0);
                            }

                            var8.sub_4d("1.", var2.sub_844(var11, 0), var2.sub_858(var11, 0) + "");
                        }

                        if (var2.sub_9f5(var11) > 0) {
                            String var12 = Class_2b1.var_8f9;
                            if (Class_2b1.var_8f9.length() > 5) {
                                var12 = var12.substring(0, 5);
                            }

                            if (var2.sub_6a7(var11) < 2) {
                                var8.var_101[var8.var_c5] = var2.sub_9b3(var11);
                            }

                            var8.sub_82(">> " + var2.sub_9f5(var11) + ".", var12, var2.sub_9b3(var11) + "", " <<");
                        }
                    } else {
                        var8.sub_45();
                        var8.sub_15f(Class_410.sub_129(177), false);
                    }
                } else {
                    for (int var4 = 0; var4 < var2.sub_898(var11); var4++) {
                        if (var2.sub_6a7(var11) < 2) {
                            var8.var_101[var8.var_c5] = var2.sub_858(var11, var4);
                        }

                        if (var2.sub_9b3(var11) == var2.sub_858(var11, var4) && Class_2b1.var_8f9.indexOf(var2.sub_844(var11, var4)) == 0) {
                            var8.sub_82(">> " + (var4 + 1) + ".", var2.sub_844(var11, var4), var2.sub_9b3(var11) + "", " <<");
                        } else {
                            var8.sub_4d(var4 + 1 + ".", var2.sub_844(var11, var4), var2.sub_858(var11, var4) + "");
                        }
                    }
                }

                var8.sub_45();
                var8.sub_45();
                var8.sub_45();
                var8.sub_45();
            }
        } catch (Exception var7) {
            var7.getMessage();
        }
    }

    private void sub_4d(String var1, String var2, String var3) {
        this.var_bf[this.var_c5] = true;
        this.var_57[this.var_c5] = new byte[4][];
        this.var_57[this.var_c5][0] = this.var_17d.sub_365(var1);
        this.var_57[this.var_c5][1] = this.var_17d.sub_365(var2);
        this.var_57[this.var_c5][2] = this.var_17d.sub_365(var3);
        this.sub_45();
    }

    private void sub_82(String var1, String var2, String var3, String var4) {
        this.var_bf[this.var_c5] = true;
        this.var_57[this.var_c5] = new byte[4][];
        this.var_57[this.var_c5][0] = this.var_17d.sub_365(var1);
        this.var_57[this.var_c5][1] = this.var_17d.sub_365(var2);
        this.var_57[this.var_c5][2] = this.var_17d.sub_365(var3);
        this.var_57[this.var_c5][3] = this.var_17d.sub_365(var4);
        this.sub_45();
    }

    public final void sub_c2(Graphics var1, int var2, int var3, int var4) {
        if (this.var_90[var2]) {
            var1.setColor(8947848);
            var1.fillRect(var3, var4 - 1, this.var_11d, this.var_17d.sub_54e() + 2);
            var1.setColor(11184810);
            var1.drawRect(var3, var4 - 1, this.var_11d, this.var_17d.sub_54e() + 2);
        }

        if (!this.var_bf[var2]) {
            this.var_17d.sub_47f(var1, this.sub_155(var2), var3, var4);
        } else {
            if (!this.var_90[var2]) {
                var1.setColor(128 + ((var2 + 1) % 2 << 5), 128 + ((var2 + 1) % 2 << 5), 128 + ((var2 + 1) % 2 << 5));
                var1.fillRect(var3, var4 - 1, this.var_11d, this.var_17d.sub_54e() + 2);
                this.var_17d.sub_47f(var1, this.var_57[var2][0], var3 + this.var_11d / 4 - this.var_17d.sub_277(this.var_57[var2][0]), var4);
            } else {
                this.var_17d.sub_47f(var1, this.var_57[var2][0], var3, var4);
            }

            this.var_17d.sub_47f(var1, this.var_57[var2][1], var3 + 1 * this.var_11d / 4 + 7, var4);
            if (this.var_101[var2] == 0) {
                this.var_17d.sub_47f(var1, this.var_57[var2][2], var3 + 7 * this.var_11d / 8 - this.var_17d.sub_277(this.var_57[var2][2]), var4);
            } else {
                this.var_17d.sub_668(var1, (long)this.var_101[var2], var3 + 7 * this.var_11d / 8 - this.var_17d.sub_6fe((long)this.var_101[var2]), var4);
            }

            if (this.var_57[var2].length > 3) {
                this.var_17d.sub_47f(var1, this.var_57[var2][3], var3 + 7 * this.var_11d / 8, var4);
            }
        }
    }
}
