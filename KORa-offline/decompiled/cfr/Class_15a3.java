/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;

public final class Class_15a3
extends Class_1022 {
    private Class_1773 var_26 = null;
    private float var_203 = 0.0f;
    private float var_253 = 0.0f;
    private Class_1773 var_292 = null;
    private Class_1773 var_2e3 = null;
    private Class_f86 var_315 = null;
    private boolean var_375 = false;
    private float var_388 = 0.0f;
    private float var_3dc = 0.0f;

    public Class_15a3(Class_d5e class_d5e, InputStream inputStream, int n, Class_a04 class_a04, int n2) {
        super(class_d5e, inputStream, n, class_a04, n2);
        this.var_54 = 0xA0A0A0;
        this.var_66 = 0xD0D0D0;
        new Class_1773(0.0f, 0.0f);
        this.var_26 = new Class_1773(0.0f, 0.0f);
        new Class_1773(0.0f, 0.0f);
        new Class_1773(0.0f, 0.0f);
        this.var_292 = new Class_1773(0.0f, 0.0f);
        this.var_2e3 = new Class_1773(0.0f, 0.0f);
        this.var_315 = new Class_f86(this.var_97a);
    }

    protected final void sub_9c() {
        this.var_102 = new Class_582();
    }

    public final void sub_163(Class_d5e class_d5e) {
        if (this.var_9c5 == Class_2b1.sub_5d5()) {
            return;
        }
        this.sub_229(class_d5e, true);
    }

    public final void sub_229(Class_d5e class_d5e, boolean bl) {
        if (Class_2b1.sub_5d5() > 1) {
            Class_4c3.var_8f = true;
        }
        if (this.var_9c5 != Class_2b1.sub_5d5()) {
            this.var_9c5 = Class_2b1.sub_5d5();
        }
        this.var_1cb = Class_670.var_1bd.sub_111("/models/" + (this.var_9c5 > 0 ? this.var_a1b : this.var_a31), "/tex/" + this.var_a88, false);
        if (Class_2b1.sub_5d5() > 0 && Class_2b1.sub_883() && var_132f == null) {
            try {
                var_132f = new Class_1253(class_d5e.sub_18d("/tex/shadow.png", true), true, true);
            }
            catch (IOException iOException) {}
        }
        this.var_1cb.sub_b5(this.var_75.sub_89(), this.var_75.sub_a2(), this.var_75.sub_136());
        this.sub_96f();
    }

    public final boolean sub_50a(Class_1022 class_1022, boolean bl) {
        float f;
        Class_b7e class_b7e = !this.sub_598() ? this.sub_6b4() : this.sub_63b().sub_140();
        Class_b7e class_b7e2 = !class_1022.sub_598() ? class_1022.sub_6b4() : class_1022.sub_63b().sub_140();
        float f2 = Class_1773.sub_53c(class_b7e, class_b7e2);
        if (f < 0.8f) {
            this.sub_115();
            class_1022.sub_115();
            this.sub_5be();
            class_1022.sub_5be();
            if (!bl) {
                return true;
            }
            float f3 = Class_b7e.sub_41f(this.sub_63b().sub_140(), class_1022.sub_63b().sub_140());
            float f4 = (0.8f - f2) / (f3 - f2);
            this.var_ea9.sub_47e(this.sub_6b4(), this.sub_63b().sub_140(), f4);
            this.var_ed3.sub_47e(class_1022.sub_6b4(), class_1022.sub_63b().sub_140(), f4);
            this.var_f6e.sub_26(this.var_ed3, this.var_ea9);
            if (f3 - f2 < 0.01f) {
                this.sub_4f9(this.var_f6e, this.var_ea9, 0.5f, 0.4f, class_1022.sub_6f3());
                class_1022.sub_4f9(this.var_f6e, this.var_ed3, 0.5f, 0.4f, this.sub_6f3());
            } else {
                this.sub_4f9(this.var_f6e, this.var_ea9, 0.2f, 0.4f, class_1022.sub_6f3());
                class_1022.sub_4f9(this.var_f6e, this.var_ed3, 0.2f, 0.4f, this.sub_6f3());
            }
            return true;
        }
        return false;
    }

    public final void sub_33() {
        this.var_375 = true;
    }

    public final boolean sub_43() {
        return this.var_375;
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
        if (this.var_253 > 0.0f) {
            this.sub_7f(f);
            this.var_253 -= f;
            return;
        }
        this.var_26 = this.var_315.sub_ab(this.var_8cd, this.var_102.sub_631());
        Class_1773 class_1773 = this.sub_785();
        this.var_f6e.sub_8a(this.sub_63b().sub_140(), class_1773.sub_10b(), class_1773.sub_188());
        float f3 = this.var_f6e.sub_39b(this.var_26);
        this.var_292.sub_397(this.var_26, this.sub_63b().sub_140());
        this.var_2e3.sub_86(-this.sub_63b().sub_7b7().sub_135(), this.sub_63b().sub_7b7().sub_12b());
        this.var_2e3.sub_294();
        int n = Class_c8c.sub_e4(Class_1773.sub_3f3(this.var_2e3, this.var_26) - Class_1773.sub_475(this.sub_63b().sub_140(), this.var_2e3));
        float f4 = Class_1773.sub_500(this.var_292, this.sub_63b().sub_7b7());
        f4 = (float)n * (float)Class_c8c.sub_283(f4);
        this.sub_63b().sub_3c2(0.0f);
        this.var_292.sub_1fe();
        f4 = 1.5f * f4 * Math.abs(f4);
        if (f2 > 1.5f) {
            f4 = 1.5f;
        }
        if (f4 < -1.5f) {
            f4 = -1.5f;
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

    public final void sub_749(float f) {
        this.var_95c += f;
        if (this.var_95c > 1.0f) {
            this.var_95c = 0.0f;
            this.var_253 = 1.5f;
            this.sub_63b().sub_847(0.0f);
            this.sub_63b().sub_7f6(0.0f, 0.0f, 0.0f);
            this.sub_63b().sub_2b2(0.0f);
        }
    }

    protected final void sub_4ac() {
    }

    protected final void sub_97c() {
        Class_4d8.var_1a4 = true;
    }

    public final void sub_195(Class_994 class_994) {
        if (!this.var_9f8 || Class_2b1.sub_5d5() <= 0) {
            return;
        }
        this.sub_1da(class_994);
    }

    protected final void sub_405() {
        super.sub_405();
        if (Class_2b1.var_b25 != 1 && this.var_102.sub_631() < 2) {
            this.var_454.sub_7c(this.var_454.sub_12b(), (this.var_454.sub_135() + this.var_388) / 2.0f, this.var_454.sub_19d());
            this.var_388 = this.var_454.sub_135();
        }
    }

    protected final void sub_96f() {
        float f = (this.var_75.sub_74f() + this.var_3dc) / 2.0f;
        this.var_3dc = this.var_75.sub_74f();
        this.var_1cb.sub_d7(-f / (float)Math.PI * 180.0f, 0.0f, 0.0f, 1.0f);
        this.var_1cb.sub_f7(this.var_75.sub_528() / (float)Math.PI * 180.0f, 1.0f, 0.0f, 0.0f);
        this.var_1cb.sub_f7(-this.var_75.sub_615() / (float)Math.PI * 180.0f + this.sub_63b().var_8a2, 0.0f, 1.0f, 0.0f);
    }
}

