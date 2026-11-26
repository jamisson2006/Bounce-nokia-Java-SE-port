/*
 * Decompiled with CFR 0.152.
 */
public final class Class_f86 {
    private Class_1773[] var_59 = null;
    private float[] var_105 = null;
    private Class_a04 var_151 = null;

    public Class_f86(Class_a04 class_a04) {
        this(class_a04, false);
    }

    public Class_f86(Class_a04 class_a04, boolean bl) {
        this.var_151 = class_a04;
        this.sub_5e(bl);
    }

    private void sub_5e(boolean bl) {
        try {
            int n;
            int n2;
            this.var_59 = new Class_1773[this.var_151.sub_51b()];
            for (n2 = 0; n2 < this.var_151.sub_56f(); ++n2) {
                for (int i = 0; i < this.var_151.sub_57a(); ++i) {
                    Class_8a1 class_8a1 = this.var_151.sub_231(n2, i);
                    if (class_8a1 == null || class_8a1.sub_42b() < 0) continue;
                    this.var_59[class_8a1.sub_42b()] = new Class_1773();
                    this.var_151.sub_32a(n2, i, this.var_59[class_8a1.sub_42b()]);
                    if (class_8a1.sub_48b() < 0) continue;
                    this.var_59[class_8a1.sub_48b()] = new Class_1773();
                    this.var_151.sub_32a(n2, i, this.var_59[class_8a1.sub_48b()]);
                }
            }
            if (!bl) {
                for (n2 = 0; n2 < this.var_59.length; ++n2) {
                    int n3 = n2;
                    Class_f86 class_f86 = this;
                    if (class_f86.var_59[n3] == null) continue;
                    float f = 0.07f;
                    if (Class_2b1.sub_2d5() == 0) {
                        f = 0.1f;
                    }
                    float f2 = class_f86.var_59[n3].sub_188() + (f - KORa.var_38f.nextFloat() * f * 2.0f) * Class_46d.var_cc;
                    f = class_f86.var_59[n3].sub_10b() + (f - KORa.var_38f.nextFloat() * f * 2.0f) * Class_46d.var_cc;
                    class_f86.var_59[n3].sub_86(f, f2);
                }
            }
            Class_f86 class_f86 = this;
            this.var_105 = new float[class_f86.var_59.length];
            for (n = 0; n < class_f86.var_59.length; ++n) {
                class_f86.var_105[n] = class_f86.var_59[n] == null && n > 0 ? class_f86.var_105[n - 1] + 1.0E-6f : class_f86.var_151.sub_49a(class_f86.var_59[n].sub_10b(), class_f86.var_59[n].sub_188(), true);
            }
            for (n = 0; n < class_f86.var_59.length; ++n) {
                if (n <= 0 || !(class_f86.var_105[n] < class_f86.var_105[n - 1])) continue;
                if (n < class_f86.var_59.length - 1) {
                    class_f86.var_105[n] = (class_f86.var_105[n - 1] + class_f86.var_105[n + 1]) / 2.0f;
                    continue;
                }
                int n4 = n;
                class_f86.var_105[n4] = class_f86.var_105[n4] + 1.0f;
            }
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public final Class_1773 sub_ab(float f, int n) {
        int n2 = 0;
        float f2 = 0.025f;
        if (n == 0) {
            f2 = 0.012f;
        } else if (n == 1) {
            f2 = 0.018f;
        } else if (n == 2) {
            f2 = 0.02f;
        }
        while (n2 < this.var_59.length && this.var_105[n2] < f + f2 * 42.0f / (float)this.var_59.length) {
            ++n2;
        }
        if (n2 >= this.var_59.length) {
            n2 -= this.var_59.length;
        }
        return this.var_59[n2];
    }

    public final Class_1773 sub_c3(float f) {
        int n;
        for (n = 0; n < this.var_59.length && this.var_105[n] < f + 1.0500001f / (float)this.var_59.length; ++n) {
        }
        if (n >= this.var_59.length) {
            n -= this.var_59.length;
        }
        return this.var_59[n];
    }
}

