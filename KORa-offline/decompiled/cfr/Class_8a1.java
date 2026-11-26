/*
 * Decompiled with CFR 0.152.
 */
public final class Class_8a1 {
    private Class_46d var_1d = null;
    private int var_3c = 0;
    public int var_161 = 0;
    private float var_184 = 0.0f;
    private float var_1b4 = 0.0f;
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

    public Class_8a1(Class_730 class_730, int n, int n2, int n3, int n4) {
        this.var_2cf = new Class_1773(-1000.0f, -1000.0f);
        this.var_1d = class_730.sub_da(n);
        this.var_1d.sub_287();
        this.var_3c = n;
        this.var_161 = n2;
        this.var_184 = (float)n3 * Class_46d.var_cc;
        this.var_1b4 = (float)n4 * Class_46d.var_cc;
        this.var_257 = new byte[4];
        for (int i = 0; i < 4; ++i) {
            this.var_257[i] = 0;
        }
        Class_8a1 class_8a1 = this;
        float f = 0.0f;
        f = 0.0f;
        Class_8a1 class_8a12 = class_8a1;
        class_8a12 = class_8a1;
        class_8a1.var_2cf.sub_86(0.0f, 0.0f);
    }

    public final void sub_41(Class_da class_da, int n, int n2) {
        if (Class_14d3.var_7d6 == 3 && (n < 19 || n == 22 || n == 28 || n == 29 || n == 30 || n >= 32 && n <= 36)) {
            n = 0;
        }
        this.var_3ea = class_da.sub_64(n);
        this.var_42a = n2;
        this.var_437 = n;
    }

    public final void sub_4d(Class_da class_da, int n, int n2) {
        if (Class_14d3.var_7d6 == 3 && (n < 19 || n == 22 || n == 28 || n == 29 || n == 30 || n >= 32 && n <= 36)) {
            n = 0;
        }
        this.var_483 = class_da.sub_64(n);
        this.var_4bf = n2;
        this.var_4f6 = n;
    }

    public final void sub_77(Class_da class_da, int n, int n2) {
        if (Class_14d3.var_7d6 == 3 && (n < 19 || n == 22 || n == 28 || n == 29 || n == 30 || n >= 32 && n <= 36)) {
            n = 0;
        }
        this.var_507 = class_da.sub_64(n);
        this.var_562 = n2;
        this.var_5c5 = n;
    }

    public final void sub_b4(Class_3b4 class_3b4, int n, int n2) {
        this.var_60a = class_3b4.sub_61(n);
        this.var_651 = n2;
        this.var_690 = n;
    }

    public final void sub_c3(Class_3b4 class_3b4, int n, int n2) {
        this.var_6cf = class_3b4.sub_61(n);
        this.var_6f5 = n2;
        this.var_74b = n;
    }

    public final void sub_ed(Class_3b4 class_3b4, int n, int n2) {
        this.var_7fe = class_3b4.sub_61(n);
        this.var_811 = n2;
        this.var_849 = n;
    }

    public final void sub_10a(Class_994 class_994) {
        if (this.var_3c == 0) {
            return;
        }
        if (Class_2b1.sub_669() > 0) {
            if (this.var_3ea == null) {
                this.var_3ea = Class_670.var_99.sub_64(this.var_437);
            }
            if (this.var_3ea != null) {
                this.var_3ea.sub_c1(class_994, this.var_42a, this.var_184, this.var_1b4, 0.0f);
            }
        }
        if (Class_2b1.sub_669() > 0) {
            if (this.var_483 == null) {
                this.var_483 = Class_670.var_99.sub_64(this.var_4f6);
            }
            if (this.var_483 != null) {
                this.var_483.sub_c1(class_994, this.var_4bf, this.var_184, this.var_1b4, 0.0f);
            }
        }
        if (Class_2b1.sub_669() > 0) {
            if (this.var_507 == null) {
                this.var_507 = Class_670.var_99.sub_64(this.var_5c5);
            }
            if (this.var_507 != null) {
                this.var_507.sub_c1(class_994, this.var_562, this.var_184, this.var_1b4, 0.0f);
            }
        }
    }

    public final void sub_15b(Class_994 class_994, Class_1022[] class_1022Array, Class_10df class_10df) {
        this.var_1d.sub_e4(class_994, this.var_161, this.var_184, this.var_1b4, 0.0f);
        if (Class_2b1.sub_669() > 1) {
            if (this.var_60a == null) {
                this.var_60a = Class_670.var_13e.sub_61(this.var_690);
            }
            if (this.var_60a != null) {
                this.var_60a.sub_e1(class_994, class_10df, this.var_651, this.var_184, this.var_1b4, 0.0f);
            }
        }
        if (Class_2b1.sub_669() > 1) {
            if (this.var_6cf == null) {
                this.var_6cf = Class_670.var_13e.sub_61(this.var_74b);
            }
            if (this.var_6cf != null) {
                this.var_6cf.sub_e1(class_994, class_10df, this.var_6f5, this.var_184, this.var_1b4, 0.0f);
            }
        }
        if (Class_2b1.sub_669() > 1) {
            if (this.var_7fe == null) {
                this.var_7fe = Class_670.var_13e.sub_61(this.var_849);
            }
            if (this.var_7fe != null) {
                this.var_7fe.sub_e1(class_994, class_10df, this.var_811, this.var_184, this.var_1b4, 0.0f);
            }
        }
        float f = 0.0f;
        int n = 0;
        for (int i = 0; i < 5; ++i) {
            f = -100000.0f;
            n = -1;
            for (int j = 0; j < 5; ++j) {
                if (!this.var_38c[j] || !(class_1022Array[j + 1].sub_914() > f)) continue;
                f = class_1022Array[j + 1].sub_914();
                n = j;
            }
            if (n < 0) {
                return;
            }
            class_1022Array[n + 1].sub_247(class_994);
            this.var_38c[n] = false;
        }
    }

    public final void sub_1b5(int n) {
        this.var_1cd = n;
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
        }
        if ((Math.abs(Class_4d8.var_5f.sub_29d().sub_10b() - this.var_184) > Class_46d.var_6b + 0.3f || Math.abs(Class_4d8.var_5f.sub_29d().sub_188() - this.var_1b4) > Class_46d.var_6b + 0.3f) && (Math.abs(Class_4d8.var_5f.sub_2b4().sub_10b() - this.var_184) > Class_46d.var_6b + 0.3f || Math.abs(Class_4d8.var_5f.sub_2b4().sub_188() - this.var_1b4) > Class_46d.var_6b + 0.3f)) {
            return false;
        }
        return this.var_1d.sub_13c(this.var_161, this.var_184 - Class_46d.var_6b, this.var_1b4 - Class_46d.var_6b);
    }

    public final boolean sub_221(int n) {
        return this.var_1d.sub_177((n + this.var_161) % 4);
    }

    public final boolean sub_268(int n) {
        return this.var_1d.sub_1d7((n + this.var_161) % 4);
    }

    public final boolean sub_27d(int n) {
        return this.var_257[n] == 2;
    }

    public final void sub_2d2(int n, boolean bl) {
        if (n == 1000) {
            return;
        }
        this.var_257[n % 4] = 2;
    }

    public final float sub_301(float f, float f2) {
        Class_8a1 class_8a1 = this;
        int n = class_8a1.var_161 % 4;
        if (n != 0) {
            if (n == 1) {
                float f3 = f;
                f = f2;
                f2 = 1.0f - f3;
            } else if (n == 2) {
                f = 1.0f - f;
                f2 = 1.0f - f2;
            } else if (n == 3) {
                float f4 = f;
                f = 1.0f - f2;
                f2 = f4;
            }
        }
        return this.var_1d.sub_218(f, f2);
    }

    public final Class_7b5 sub_321(float f, float f2) {
        Class_7b5 class_7b5;
        Class_8a1 class_8a1 = this;
        int n = class_8a1.var_161 % 4;
        if (n != 0) {
            if (n == 1) {
                float f3 = f;
                f = f2;
                f2 = 1.0f - f3;
            } else if (n == 2) {
                f = 1.0f - f;
                f2 = 1.0f - f2;
            } else if (n == 3) {
                float f4 = f;
                f = 1.0f - f2;
                f2 = f4;
            }
        }
        if ((class_7b5 = this.var_1d.sub_259(f, f2)) == null) {
            return null;
        }
        Class_8a1 class_8a12 = this;
        if (class_8a12.var_161 == 1) {
            class_7b5.sub_19d(-class_7b5.sub_b1(), class_7b5.sub_92());
        } else {
            class_8a12 = this;
            if (class_8a12.var_161 == 2) {
                class_7b5.sub_19d(-class_7b5.sub_92(), -class_7b5.sub_b1());
            } else {
                class_8a12 = this;
                if (class_8a12.var_161 == 3) {
                    class_7b5.sub_19d(class_7b5.sub_b1(), -class_7b5.sub_92());
                }
            }
        }
        return class_7b5;
    }

    public final void sub_361(int n) {
        this.var_28f[0] = true;
    }

    public final void sub_3a6(int n) {
        if (this.var_329 > 0) {
            System.out.println(this.var_329);
        }
        this.var_329 = n;
    }

    public final int sub_42b() {
        return this.var_329;
    }

    public final void sub_45d(int n) {
        this.var_36b = n;
    }

    public final int sub_48b() {
        return this.var_36b;
    }

    public final void sub_4bf(int n) {
        this.var_38c[n - 1] = true;
    }

    public final void sub_4df() {
        for (int i = 0; i < 5; ++i) {
            this.var_38c[i] = false;
        }
    }

    public final void sub_508(Class_d5e class_d5e) {
        this.sub_565(class_d5e);
        if (this.var_3ea != null) {
            this.var_3ea.sub_4f(true);
        }
        if (this.var_60a != null) {
            this.var_60a.sub_88(class_d5e);
        }
    }

    public final void sub_565(Class_d5e class_d5e) {
        this.var_1d.sub_40(true);
    }
}

