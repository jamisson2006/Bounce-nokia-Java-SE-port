import javax.microedition.lcdui.Graphics;

public class Class_594 extends Class_8d4 {
    private int var_63 = 0;
    protected Class_13d4 var_77 = null;
    private boolean var_92 = true;
    protected int var_bc = 0;

    public Class_594(Class_8d4 var1, int var2, int var3, int var4, Class_13d4 var5) {
        this(var1, var2, var3, var4, var5, true);
    }

    public Class_594(Class_8d4 var1, int var2, int var3, int var4, Class_13d4 var5, boolean var6) {
        super(var1, var2, var3, 0, 0);
        this.var_77 = var5;
        this.var_92 = var6;
        if (!this.var_92) {
            this.var_bc = 3;
        }

        this.var_63 = var4;
        if (Class_410.sub_129(this.var_63).length == 0) {
            this.sub_11a(0);
        } else {
            this.sub_11a(this.var_77.sub_57b(this.var_92) + this.var_bc);
        }

        this.sub_ed(128);
        this.sub_20f(false);
    }

    public final int sub_3f() {
        return this.var_63;
    }

    public boolean sub_139(int var1) {
        return false;
    }

    public void sub_109(Graphics var1, int var2, int var3) {
        this.sub_c3(var1, var2, var3, this.var_3f3.sub_106() - (this.var_10a << 1), this.var_92);
    }

    public void sub_88(Graphics var1, int var2, int var3, boolean var4) {
        this.sub_c3(var1, var2, var3, this.var_3f3.sub_106() - (this.var_10a << 1), var4);
    }

    protected void sub_93(Graphics var1, int var2, int var3) {
        if (this.var_343) {
            if (Class_2b1.sub_9db() == 0) {
                Class_410.sub_2cf(var1, 0, var3 + this.sub_147() - 1, var1.getClipWidth(), this.sub_8f(), 11184810, 8947848, true);
            } else if (Class_2b1.sub_9db() == 1) {
                Class_410.sub_2cf(
                    var1, Class_410.var_a97 - (var3 + this.sub_147() - 1) - this.sub_8f(), 0, this.sub_8f(), var1.getClipHeight(), 10066329, 7829367, true
                );
            } else {
                if (Class_2b1.sub_9db() == 3) {
                    Class_410.sub_2cf(var1, var3 + this.sub_147(), 0, this.sub_8f(), var1.getClipHeight(), 10066329, 7829367, true);
                }
            }
        }
    }

    public void sub_a0(Graphics var1, int var2, int var3, int var4) {
        this.sub_c3(var1, var2, var3, var4, true);
    }

    public final void sub_c3(Graphics var1, int var2, int var3, int var4, boolean var5) {
        this.sub_93(var1, var2, var3);
        byte[] var6 = Class_410.sub_129(this.var_63);
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        if (var5) {
            this.var_77.sub_14();
        }

        for (int var12 = 0; var12 <= var6.length; var12++) {
            if (var12 != var6.length && var6[var12] != Class_410.var_d0.sub_50(' ')) {
                var8 += this.var_77.sub_2f6(var6[var12]);
                var11 += this.var_77.sub_2f6(var6[var12]);
            } else {
                if (var4 >= 0 && var8 > var4 && (var12 < var6.length || var9 > 0)) {
                    var10++;
                    var9 = 0;
                    var8 = var11;
                }

                if (var12 < var6.length) {
                    var8 += this.var_77.sub_2f6(var6[var12]);
                }

                if (Class_2b1.sub_9db() == 0) {
                    this.var_77
                        .sub_4c4(
                            var1,
                            var6,
                            var7,
                            var12 - var7,
                            var9 + var2 + this.sub_130(),
                            var3 + this.sub_147() + var10 * (this.var_77.sub_57b(var5) + 1 + this.var_bc),
                            0
                        );
                } else if (Class_2b1.sub_9db() == 1) {
                    this.var_77
                        .sub_4c4(
                            var1,
                            var6,
                            var7,
                            var12 - var7,
                            Class_410.var_a97 - (var3 + this.sub_147() + var10 * (this.var_77.sub_57b(var5) + 1 + this.var_bc)),
                            var9 + var2 + this.sub_130() - 2,
                            0
                        );
                } else if (Class_2b1.sub_9db() == 3) {
                    this.var_77
                        .sub_4c4(
                            var1,
                            var6,
                            var7,
                            var12 - var7,
                            var3 + this.sub_147() + var10 * (this.var_77.sub_57b(var5) + 1 + this.var_bc) + 1,
                            var1.getClipHeight() - (var9 + var2 + this.sub_130()),
                            0
                        );
                }

                var7 = var12 + 1;
                var9 = var8;
                var11 = 0;
            }
        }

        if (var5) {
            this.var_77.sub_35();
        }
    }

    public int sub_106() {
        return this.var_77.sub_277(Class_410.sub_129(this.var_63));
    }

    public int sub_dd(int var1) {
        if (var1 < 0) {
            return this.sub_106();
        } else {
            byte[] var2 = Class_410.sub_129(this.var_63);
            int var3 = 0;
            int var4 = 0;
            int var5 = 0;
            int var6 = 0;

            for (int var7 = 0; var7 <= var2.length; var7++) {
                if (var7 != var2.length && var2[var7] != Class_410.var_d0.sub_50(' ')) {
                    var3 += this.var_77.sub_2f6(var2[var7]);
                    var5 += this.var_77.sub_2f6(var2[var7]);
                } else {
                    if (var3 > var1 && (var7 < var2.length || var4 > 0)) {
                        if (var4 > var6) {
                            var6 = var4;
                        }

                        var3 = var5;
                    }

                    if (var7 < var2.length) {
                        var3 += this.var_77.sub_2f6(var2[var7]);
                    }

                    var4 = var3;
                    var5 = 0;
                }
            }

            if (var3 > var6) {
                var6 = var3;
            }

            return var6;
        }
    }

    public final int sub_130() {
        return super.sub_130() > 0 ? super.sub_130() : this.var_10a;
    }

    public final void sub_de(int var1) {
        byte[] var2 = Class_410.sub_129(this.var_63);
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;

        for (int var7 = 0; var7 <= var2.length; var7++) {
            if (var7 != var2.length && var2[var7] != Class_410.var_d0.sub_50(' ')) {
                var3 += this.var_77.sub_2f6(var2[var7]);
                var6 += this.var_77.sub_2f6(var2[var7]);
            } else {
                if (var1 >= 0 && var3 > var1 && (var7 < var2.length || var4 > 0)) {
                    var5++;
                    var3 = var6;
                }

                if (var7 < var2.length) {
                    var3 += this.var_77.sub_2f6(var2[var7]);
                }

                var4 = var3;
                var6 = 0;
            }
        }

        if (Class_410.sub_129(this.var_63).length == 0) {
            this.sub_11a(0);
        } else {
            this.sub_11a((var5 + 1) * (this.var_77.sub_57b(this.var_92) + 1 + this.var_bc));
        }
    }

    public int sub_176() {
        return -1;
    }

    public final void sub_151(int var1) {
        this.var_63 = var1;
    }

    public boolean sub_28c(int var1, int var2) {
        return false;
    }

    public final boolean sub_15c(int var1, int var2) {
        return super.sub_28c(var1, var2);
    }
}
