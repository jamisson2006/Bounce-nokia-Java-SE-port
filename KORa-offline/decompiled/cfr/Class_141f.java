/*
 * Decompiled with CFR 0.152.
 */
public final class Class_141f {
    private Class_1773 var_7b = new Class_1773(0.0f, 0.0f);
    private float var_121 = 0.0f;
    private Class_1773 var_251 = new Class_1773(0.0f, 0.0f);
    private Class_1773 var_2ae = new Class_1773(0.0f, 0.0f);
    private static Class_1773 var_2bd = new Class_1773(0.0f, 0.0f);
    private static Class_1773 var_336 = new Class_1773(0.0f, 0.0f);

    public Class_141f() {
    }

    public final void sub_26(Class_b7e class_b7e, Class_b7e class_b7e2) {
        this.sub_e3(class_b7e.sub_12b(), class_b7e.sub_135(), class_b7e2.sub_12b(), class_b7e2.sub_135());
    }

    public Class_141f(float f, float f2, float f3, float f4) {
        this();
        this.sub_e3(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public final void sub_8a(Class_b7e class_b7e, float f, float f2) {
        this.var_251.sub_86(class_b7e.sub_12b(), class_b7e.sub_135());
        this.var_7b.sub_86(f, f2);
        Class_141f class_141f = this;
        Class_141f class_141f2 = class_141f;
        class_141f2 = this;
        this.var_121 = -(class_b7e.sub_12b() * class_141f.var_7b.sub_10b() + class_b7e.sub_135() * class_141f2.var_7b.sub_188());
    }

    public final void sub_e3(float f, float f2, float f3, float f4) {
        this.var_7b.sub_86(f4 - f2, f - f3);
        this.var_7b.sub_294();
        Class_141f class_141f = this;
        Class_141f class_141f2 = class_141f;
        class_141f2 = this;
        this.var_121 = -(f * class_141f.var_7b.sub_10b() + f2 * class_141f2.var_7b.sub_188());
        this.var_251.sub_86(f, f2);
        this.var_2ae.sub_86(f3, f4);
    }

    public final float sub_189() {
        return this.var_7b.sub_10b();
    }

    public final float sub_21b() {
        return this.var_7b.sub_188();
    }

    public final Class_1773 sub_251() {
        return this.var_7b;
    }

    public final Class_1773 sub_29d() {
        return this.var_251;
    }

    public final Class_1773 sub_2b4() {
        return this.var_2ae;
    }

    public static boolean sub_30e() {
        float f;
        Class_141f class_141f = Class_4d8.var_93;
        Class_141f class_141f2 = class_141f;
        Class_141f class_141f3 = Class_4d8.var_5f;
        class_141f2 = class_141f3;
        class_141f2 = Class_4d8.var_93;
        float f2 = Class_1773.sub_3f3(class_141f.var_7b, class_141f3.var_251) + class_141f2.var_121;
        if (f > 0.6f) {
            Class_141f class_141f4;
            Class_141f class_141f5 = Class_4d8.var_5f;
            if (Class_4d8.var_93.sub_39b(class_141f4.var_2ae) < 0.6f && Class_4d8.var_b7.sub_135() < Class_4d8.var_b7.sub_19d()) {
                return true;
            }
        }
        return false;
    }

    public static boolean sub_34c() {
        float f;
        Class_141f class_141f = Class_4d8.var_93;
        Class_141f class_141f2 = class_141f;
        Class_141f class_141f3 = Class_4d8.var_5f;
        class_141f2 = class_141f3;
        class_141f2 = Class_4d8.var_93;
        float f2 = Class_1773.sub_3f3(class_141f.var_7b, class_141f3.var_251) + class_141f2.var_121;
        if (f > 0.3f) {
            Class_141f class_141f4;
            class_141f2 = Class_4d8.var_5f;
            if (Class_4d8.var_93.sub_39b(class_141f4.var_2ae) < 0.3f && Class_4d8.var_b7.sub_135() < Class_4d8.var_b7.sub_19d()) {
                return true;
            }
        }
        int n = Class_c8c.sub_e4(f2);
        Class_141f class_141f5 = Class_4d8.var_93;
        class_141f2 = class_141f5;
        Class_141f class_141f6 = Class_4d8.var_5f;
        class_141f2 = class_141f6;
        class_141f2 = Class_4d8.var_93;
        int n2 = Class_c8c.sub_e4(Class_1773.sub_3f3(class_141f5.var_7b, class_141f6.var_2ae) + class_141f2.var_121);
        Class_141f class_141f7 = Class_4d8.var_5f;
        class_141f2 = class_141f7;
        Class_141f class_141f8 = Class_4d8.var_93;
        class_141f2 = class_141f8;
        class_141f2 = Class_4d8.var_5f;
        int n3 = Class_c8c.sub_e4(Class_1773.sub_3f3(class_141f7.var_7b, class_141f8.var_251) + class_141f2.var_121);
        Class_141f class_141f9 = Class_4d8.var_5f;
        class_141f2 = class_141f9;
        Class_141f class_141f10 = Class_4d8.var_93;
        class_141f2 = class_141f10;
        class_141f2 = Class_4d8.var_5f;
        int n4 = Class_c8c.sub_e4(Class_1773.sub_3f3(class_141f9.var_7b, class_141f10.var_2ae) + class_141f2.var_121);
        if (n3 == n4 || n == n2 || (float)n2 > 0.001f) {
            return false;
        }
        Class_141f class_141f11 = Class_4d8.var_5f;
        class_141f2 = class_141f11;
        class_141f2 = Class_4d8.var_5f;
        float f3 = class_141f11.var_2ae.sub_10b() - class_141f2.var_251.sub_10b();
        Class_141f class_141f12 = Class_4d8.var_5f;
        class_141f2 = class_141f12;
        class_141f2 = Class_4d8.var_5f;
        float f4 = class_141f12.var_2ae.sub_188() - class_141f2.var_251.sub_188();
        Class_141f class_141f13 = Class_4d8.var_93;
        class_141f2 = class_141f13;
        class_141f2 = Class_4d8.var_93;
        float f5 = class_141f13.var_2ae.sub_10b() - class_141f2.var_251.sub_10b();
        Class_141f class_141f14 = Class_4d8.var_93;
        class_141f2 = class_141f14;
        class_141f2 = Class_4d8.var_93;
        float f6 = class_141f14.var_2ae.sub_188() - class_141f2.var_251.sub_188();
        float f7 = f5 * f4 - f6 * f3;
        if (f7 == 0.0f && Class_4d8.var_b7.sub_135() < Class_4d8.var_b7.sub_19d()) {
            return true;
        }
        Class_141f class_141f15 = Class_4d8.var_93;
        class_141f2 = class_141f15;
        Class_141f class_141f16 = Class_4d8.var_5f;
        class_141f2 = class_141f16;
        Class_141f class_141f17 = Class_4d8.var_5f;
        class_141f2 = class_141f17;
        class_141f2 = Class_4d8.var_93;
        f3 = (f3 * (class_141f15.var_251.sub_188() - class_141f16.var_251.sub_188()) + f4 * (class_141f17.var_251.sub_10b() - class_141f2.var_251.sub_10b())) / f7;
        Class_141f class_141f18 = Class_4d8.var_5f;
        class_141f2 = class_141f18;
        Class_141f class_141f19 = Class_4d8.var_93;
        class_141f2 = class_141f19;
        Class_141f class_141f20 = Class_4d8.var_93;
        class_141f2 = class_141f20;
        class_141f2 = Class_4d8.var_5f;
        f4 = (f5 * (class_141f18.var_251.sub_188() - class_141f19.var_251.sub_188()) + f6 * (class_141f20.var_251.sub_10b() - class_141f2.var_251.sub_10b())) / -f7;
        return f3 >= -0.001f && f3 <= 1.001f && f4 >= -0.001f && f4 <= 1.001f && Class_4d8.var_b7.sub_12b() + f4 * (Class_4d8.var_b7.sub_135() - Class_4d8.var_b7.sub_12b()) < Class_4d8.var_b7.sub_19d();
    }

    public final float sub_39b(Class_1773 class_1773) {
        float f;
        Class_141f class_141f = this;
        Class_141f class_141f2 = class_141f;
        class_141f2 = this;
        var_2bd.sub_333(class_141f.var_2ae, class_141f2.var_251);
        class_141f2 = this;
        var_336.sub_333(class_1773, class_141f2.var_251);
        float f2 = Class_1773.sub_3f3(var_336, var_2bd) / Class_1773.sub_3f3(var_2bd, var_2bd);
        if (f < 0.0f) {
            return var_336.sub_1fe();
        }
        if (f2 > 1.0f) {
            Class_141f class_141f3 = this;
            Class_141f class_141f4 = class_141f3;
            class_141f4 = this;
            var_336.sub_86(class_1773.sub_10b() - class_141f3.var_2ae.sub_10b(), class_1773.sub_188() - class_141f4.var_2ae.sub_188());
            return var_336.sub_1fe();
        }
        Class_141f class_141f5 = this;
        Class_141f class_141f6 = class_141f5;
        class_141f6 = this;
        return Math.abs(Class_1773.sub_3f3(class_141f5.var_7b, class_1773) + class_141f6.var_121);
    }

    public final float sub_3a7(Class_b7e class_b7e) {
        Class_141f class_141f = this;
        Class_141f class_141f2 = class_141f;
        class_141f2 = this;
        return Class_1773.sub_4ba(class_141f.var_7b, class_b7e) + class_141f2.var_121;
    }
}

