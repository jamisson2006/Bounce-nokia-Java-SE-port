/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;

public final class Class_92a
extends Class_1022 {
    private Class_1773 var_91 = null;
    private float var_e6 = 0.0f;
    private float var_1e3 = 0.0f;
    private Class_1773 var_21d = null;
    private Class_1773 var_264 = null;
    private Class_f86 var_2c7 = null;
    private Class_16cd var_325 = new Class_528();
    private boolean var_374 = false;

    public Class_92a(Class_d5e class_d5e, InputStream inputStream, int n, Class_a04 class_a04, int n2) {
        super(class_d5e, inputStream, n, class_a04, n2);
        this.var_325.sub_5fa(1);
        new Class_1773(0.0f, 0.0f);
        this.var_91 = new Class_1773(0.0f, 0.0f);
        new Class_1773(0.0f, 0.0f);
        new Class_1773(0.0f, 0.0f);
        this.var_21d = new Class_1773(0.0f, 0.0f);
        this.var_264 = new Class_1773(0.0f, 0.0f);
        this.var_2c7 = new Class_f86(this.var_97a, true);
    }

    public final void sub_33() {
        this.var_374 = true;
    }

    public final boolean sub_43() {
        return this.var_374;
    }

    public final void sub_72(float f) {
        float f2;
        if (this.sub_9f5()) {
            return;
        }
        if (this.var_1247 > 0.0f) {
            this.var_1247 -= f;
            return;
        }
        this.var_13cf = true;
        this.sub_13a();
        if (this.var_1e3 > 0.0f) {
            this.sub_7f(f);
            this.var_1e3 -= f;
            return;
        }
        this.var_91 = this.var_2c7.sub_c3(this.var_8cd);
        Class_1773 class_1773 = this.sub_785();
        this.var_f6e.sub_8a(this.sub_63b().sub_140(), class_1773.sub_10b(), class_1773.sub_188());
        float f3 = this.var_f6e.sub_39b(this.var_91);
        this.var_21d.sub_397(this.var_91, this.sub_63b().sub_140());
        this.var_264.sub_86(-this.sub_63b().sub_7b7().sub_135(), this.sub_63b().sub_7b7().sub_12b());
        this.var_264.sub_294();
        int n = Class_c8c.sub_e4(Class_1773.sub_3f3(this.var_264, this.var_91) - Class_1773.sub_475(this.sub_63b().sub_140(), this.var_264));
        float f4 = Class_1773.sub_500(this.var_21d, this.sub_63b().sub_7b7());
        f4 = (float)n * (float)Class_c8c.sub_283(f4);
        this.sub_63b().sub_3c2(0.0f);
        this.var_21d.sub_1fe();
        f4 = 2.6f * f4 * Math.abs(f4);
        if (f2 > 2.6f) {
            f4 = 2.6f;
        }
        if (f4 < -2.6f) {
            f4 = -2.6f;
        }
        if (f4 < -0.0f) {
            this.sub_dd(-f4);
        } else if (f4 > 0.0f) {
            this.sub_10e(f4);
        }
        this.var_2bc = false;
        float f5 = 0.0f;
        if (f3 > 0.0f) {
            if (f3 < 1.0f) {
                f3 = 1.0f;
            }
            f5 = (f4 + 0.0f) / f3;
        }
        if (7.0f * f5 > this.sub_63b().sub_6a7() && this.sub_63b().sub_6a7() > 1.2f) {
            this.sub_7f(f);
            return;
        }
        if (f5 < 0.1f && Math.abs(f4) < 1.0f || this.sub_63b().sub_6a7() < 0.4f) {
            this.sub_55(f);
        }
    }

    public final Class_16cd sub_b6() {
        if (!this.var_12e8) {
            return this.var_325;
        }
        return this.var_102;
    }
}

