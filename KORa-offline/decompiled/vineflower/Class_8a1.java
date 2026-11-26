public final class Class_8a1 {
    private Class_46d var_1d = null;
    private int var_3c = 0;
    public int var_161 = 0;
    private float var_184 = 0.0F;
    private float var_1b4 = 0.0F;
    private int var_1cd = 0;
    private byte[] var_257 = null;
    private boolean[] var_28f = new boolean[]{false, false, false, false};
    private Class_1773 var_2cf = null;
    private int var_329 = -1;
    private int var_36b = -1;
    private boolean[] var_38c = new boolean[]{false, false, false, false, false};
    private Class_695 var_3ea = null;
    private int var_42a = 0;
    private int var_437 = 0;
    private Class_695 var_483 = null;
    private int var_4bf = 0;
    private int var_4f6 = 0;
    private Class_695 var_507 = null;
    private int var_562 = 0;
    private int var_5c5 = 0;
    private Class_94a var_60a = null;
    private int var_651 = 0;
    private int var_690 = 0;
    private Class_94a var_6cf = null;
    private int var_6f5 = 0;
    private int var_74b = 0;
    private Class_94a var_7fe = null;
    private int var_811 = 0;
    private int var_849 = 0;

    public Class_8a1(Class_730 var1, int var2, int var3, int var4, int var5) {
        this.var_2cf = new Class_1773(-1000.0F, -1000.0F);
        this.var_1d = var1.sub_da(var2);
        this.var_1d.sub_287();
        this.var_3c = var2;
        this.var_161 = var3;
        this.var_184 = (float)var4 * Class_46d.var_cc;
        this.var_1b4 = (float)var5 * Class_46d.var_cc;
        this.var_257 = new byte[4];

        for (int var6 = 0; var6 < 4; var6++) {
            this.var_257[var6] = 0;
        }

        float var7 = 0.0F;
        float var8 = 0.0F;
        this.var_2cf.sub_86(0.0F, 0.0F);
    }

    public final void sub_41(Class_da var1, int var2, int var3) {
        if (Class_14d3.var_7d6 == 3 && (var2 < 19 || var2 == 22 || var2 == 28 || var2 == 29 || var2 == 30 || var2 >= 32 && var2 <= 36)) {
            var2 = 0;
        }

        this.var_3ea = var1.sub_64(var2);
        this.var_42a = var3;
        this.var_437 = var2;
    }

    public final void sub_4d(Class_da var1, int var2, int var3) {
        if (Class_14d3.var_7d6 == 3 && (var2 < 19 || var2 == 22 || var2 == 28 || var2 == 29 || var2 == 30 || var2 >= 32 && var2 <= 36)) {
            var2 = 0;
        }

        this.var_483 = var1.sub_64(var2);
        this.var_4bf = var3;
        this.var_4f6 = var2;
    }

    public final void sub_77(Class_da var1, int var2, int var3) {
        if (Class_14d3.var_7d6 == 3 && (var2 < 19 || var2 == 22 || var2 == 28 || var2 == 29 || var2 == 30 || var2 >= 32 && var2 <= 36)) {
            var2 = 0;
        }

        this.var_507 = var1.sub_64(var2);
        this.var_562 = var3;
        this.var_5c5 = var2;
    }

    public final void sub_b4(Class_3b4 var1, int var2, int var3) {
        this.var_60a = var1.sub_61(var2);
        this.var_651 = var3;
        this.var_690 = var2;
    }

    public final void sub_c3(Class_3b4 var1, int var2, int var3) {
        this.var_6cf = var1.sub_61(var2);
        this.var_6f5 = var3;
        this.var_74b = var2;
    }

    public final void sub_ed(Class_3b4 var1, int var2, int var3) {
        this.var_7fe = var1.sub_61(var2);
        this.var_811 = var3;
        this.var_849 = var2;
    }

    public final void sub_10a(Class_994 var1) {
        if (this.var_3c != 0) {
            if (Class_2b1.sub_669() > 0) {
                if (this.var_3ea == null) {
                    this.var_3ea = Class_670.var_99.sub_64(this.var_437);
                }

                if (this.var_3ea != null) {
                    this.var_3ea.sub_c1(var1, this.var_42a, this.var_184, this.var_1b4, 0.0F);
                }
            }

            if (Class_2b1.sub_669() > 0) {
                if (this.var_483 == null) {
                    this.var_483 = Class_670.var_99.sub_64(this.var_4f6);
                }

                if (this.var_483 != null) {
                    this.var_483.sub_c1(var1, this.var_4bf, this.var_184, this.var_1b4, 0.0F);
                }
            }

            if (Class_2b1.sub_669() > 0) {
                if (this.var_507 == null) {
                    this.var_507 = Class_670.var_99.sub_64(this.var_5c5);
                }

                if (this.var_507 != null) {
                    this.var_507.sub_c1(var1, this.var_562, this.var_184, this.var_1b4, 0.0F);
                }
            }
        }
    }

    public final void sub_15b(Class_994 var1, Class_1022[] var2, Class_10df var3) {
        this.var_1d.sub_e4(var1, this.var_161, this.var_184, this.var_1b4, 0.0F);
        if (Class_2b1.sub_669() > 1) {
            if (this.var_60a == null) {
                this.var_60a = Class_670.var_13e.sub_61(this.var_690);
            }

            if (this.var_60a != null) {
                this.var_60a.sub_e1(var1, var3, this.var_651, this.var_184, this.var_1b4, 0.0F);
            }
        }

        if (Class_2b1.sub_669() > 1) {
            if (this.var_6cf == null) {
                this.var_6cf = Class_670.var_13e.sub_61(this.var_74b);
            }

            if (this.var_6cf != null) {
                this.var_6cf.sub_e1(var1, var3, this.var_6f5, this.var_184, this.var_1b4, 0.0F);
            }
        }

        if (Class_2b1.sub_669() > 1) {
            if (this.var_7fe == null) {
                this.var_7fe = Class_670.var_13e.sub_61(this.var_849);
            }

            if (this.var_7fe != null) {
                this.var_7fe.sub_e1(var1, var3, this.var_811, this.var_184, this.var_1b4, 0.0F);
            }
        }

        float var7 = 0.0F;
        int var4 = 0;

        for (int var5 = 0; var5 < 5; var5++) {
            float var8 = -100000.0F;
            var4 = -1;

            for (int var6 = 0; var6 < 5; var6++) {
                if (this.var_38c[var6] && var2[var6 + 1].sub_914() > var8) {
                    var8 = var2[var6 + 1].sub_914();
                    var4 = var6;
                }
            }

            if (var4 < 0) {
                return;
            }

            var2[var4 + 1].sub_247(var1);
            this.var_38c[var4] = false;
        }
    }

    public final void sub_1b5(int var1) {
        this.var_1cd = var1;
    }

    public final int sub_1bf() {
        return this.var_1cd;
    }

    public final int sub_1d1() {
        return this.var_3c;
    }

    public final boolean sub_1fd() {
        if (this.var_3c == 0) {
            return false;
        } else {
            return !(Math.abs(Class_4d8.var_5f.sub_29d().sub_10b() - this.var_184) > Class_46d.var_6b + 0.3F)
                        && !(Math.abs(Class_4d8.var_5f.sub_29d().sub_188() - this.var_1b4) > Class_46d.var_6b + 0.3F)
                    || !(Math.abs(Class_4d8.var_5f.sub_2b4().sub_10b() - this.var_184) > Class_46d.var_6b + 0.3F)
                        && !(Math.abs(Class_4d8.var_5f.sub_2b4().sub_188() - this.var_1b4) > Class_46d.var_6b + 0.3F)
                ? this.var_1d.sub_13c(this.var_161, this.var_184 - Class_46d.var_6b, this.var_1b4 - Class_46d.var_6b)
                : false;
        }
    }

    public final boolean sub_221(int var1) {
        return this.var_1d.sub_177((var1 + this.var_161) % 4);
    }

    public final boolean sub_268(int var1) {
        return this.var_1d.sub_1d7((var1 + this.var_161) % 4);
    }

    public final boolean sub_27d(int var1) {
        return this.var_257[var1] == 2;
    }

    public final void sub_2d2(int var1, boolean var2) {
        if (var1 != 1000) {
            this.var_257[var1 % 4] = 2;
        }
    }

    public final float sub_301(float var1, float var2) {
        int var3;
        if ((var3 = this.var_161 % 4) != 0) {
            if (var3 == 1) {
                float var4 = var1;
                var1 = var2;
                var2 = 1.0F - var4;
            } else if (var3 == 2) {
                var1 = 1.0F - var1;
                var2 = 1.0F - var2;
            } else if (var3 == 3) {
                float var5 = var1;
                var1 = 1.0F - var2;
                var2 = var5;
            }
        }

        return this.var_1d.sub_218(var1, var2);
    }

    public final Class_7b5 sub_321(float var1, float var2) {
        int var3;
        if ((var3 = this.var_161 % 4) != 0) {
            if (var3 == 1) {
                float var5 = var1;
                var1 = var2;
                var2 = 1.0F - var5;
            } else if (var3 == 2) {
                var1 = 1.0F - var1;
                var2 = 1.0F - var2;
            } else if (var3 == 3) {
                float var6 = var1;
                var1 = 1.0F - var2;
                var2 = var6;
            }
        }

        Class_7b5 var4;
        if ((var4 = this.var_1d.sub_259(var1, var2)) == null) {
            return null;
        } else {
            if (this.var_161 == 1) {
                var4.sub_19d(-var4.sub_b1(), var4.sub_92());
            } else if (this.var_161 == 2) {
                var4.sub_19d(-var4.sub_92(), -var4.sub_b1());
            } else if (this.var_161 == 3) {
                var4.sub_19d(var4.sub_b1(), -var4.sub_92());
            }

            return var4;
        }
    }

    public final void sub_361(int var1) {
        this.var_28f[0] = true;
    }

    public final void sub_3a6(int var1) {
        if (this.var_329 > 0) {
            System.out.println(this.var_329);
        }

        this.var_329 = var1;
    }

    public final int sub_42b() {
        return this.var_329;
    }

    public final void sub_45d(int var1) {
        this.var_36b = var1;
    }

    public final int sub_48b() {
        return this.var_36b;
    }

    public final void sub_4bf(int var1) {
        this.var_38c[var1 - 1] = true;
    }

    public final void sub_4df() {
        for (int var1 = 0; var1 < 5; var1++) {
            this.var_38c[var1] = false;
        }
    }

    public final void sub_508(Class_d5e var1) {
        this.sub_565(var1);
        if (this.var_3ea != null) {
            this.var_3ea.sub_4f(true);
        }

        if (this.var_60a != null) {
            this.var_60a.sub_88(var1);
        }
    }

    public final void sub_565(Class_d5e var1) {
        this.var_1d.sub_40(true);
    }
}
