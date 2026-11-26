public final class Class_f86 {
    private Class_1773[] var_59 = null;
    private float[] var_105 = null;
    private Class_a04 var_151 = null;

    public Class_f86(Class_a04 var1) {
        this(var1, false);
    }

    public Class_f86(Class_a04 var1, boolean var2) {
        this.var_151 = var1;
        this.sub_5e(var2);
    }

    private void sub_5e(boolean var1) {
        try {
            this.var_59 = new Class_1773[this.var_151.sub_51b()];

            for (int var3 = 0; var3 < this.var_151.sub_56f(); var3++) {
                for (int var4 = 0; var4 < this.var_151.sub_57a(); var4++) {
                    Class_8a1 var2;
                    if ((var2 = this.var_151.sub_231(var3, var4)) != null && var2.sub_42b() >= 0) {
                        this.var_59[var2.sub_42b()] = new Class_1773();
                        this.var_151.sub_32a(var3, var4, this.var_59[var2.sub_42b()]);
                        if (var2.sub_48b() >= 0) {
                            this.var_59[var2.sub_48b()] = new Class_1773();
                            this.var_151.sub_32a(var3, var4, this.var_59[var2.sub_48b()]);
                        }
                    }
                }
            }

            if (!var1) {
                for (int var10 = 0; var10 < this.var_59.length; var10++) {
                    if (this.var_59[var10] != null) {
                        float var11 = 0.07F;
                        if (Class_2b1.sub_2d5() == 0) {
                            var11 = 0.1F;
                        }

                        float var10002 = this.var_59[var10].sub_10b() + (var11 - KORa.var_38f.nextFloat() * var11 * 2.0F) * Class_46d.var_cc;
                        float var5 = this.var_59[var10].sub_188() + (var11 - KORa.var_38f.nextFloat() * var11 * 2.0F) * Class_46d.var_cc;
                        var11 = var10002;
                        this.var_59[var10].sub_86(var11, var5);
                    }
                }
            }

            Class_f86 var7 = this;
            this.var_105 = new float[this.var_59.length];

            for (int var8 = 0; var8 < var7.var_59.length; var8++) {
                if (var7.var_59[var8] == null && var8 > 0) {
                    var7.var_105[var8] = var7.var_105[var8 - 1] + 1.0E-6F;
                } else {
                    var7.var_105[var8] = var7.var_151.sub_49a(var7.var_59[var8].sub_10b(), var7.var_59[var8].sub_188(), true);
                }
            }

            for (int var9 = 0; var9 < var7.var_59.length; var9++) {
                if (var9 > 0 && var7.var_105[var9] < var7.var_105[var9 - 1]) {
                    if (var9 < var7.var_59.length - 1) {
                        var7.var_105[var9] = (var7.var_105[var9 - 1] + var7.var_105[var9 + 1]) / 2.0F;
                    } else {
                        var7.var_105[var9]++;
                    }
                }
            }
        } catch (Exception var6) {
            var6.printStackTrace();
        }
    }

    public final Class_1773 sub_ab(float var1, int var2) {
        int var3 = 0;
        float var4 = 0.025F;
        if (var2 == 0) {
            var4 = 0.012F;
        } else if (var2 == 1) {
            var4 = 0.018F;
        } else if (var2 == 2) {
            var4 = 0.02F;
        }

        while (var3 < this.var_59.length && this.var_105[var3] < var1 + var4 * 42.0F / (float)this.var_59.length) {
            var3++;
        }

        if (var3 >= this.var_59.length) {
            var3 -= this.var_59.length;
        }

        return this.var_59[var3];
    }

    public final Class_1773 sub_c3(float var1) {
        int var2 = 0;

        while (var2 < this.var_59.length && this.var_105[var2] < var1 + 1.0500001F / (float)this.var_59.length) {
            var2++;
        }

        if (var2 >= this.var_59.length) {
            var2 -= this.var_59.length;
        }

        return this.var_59[var2];
    }
}
