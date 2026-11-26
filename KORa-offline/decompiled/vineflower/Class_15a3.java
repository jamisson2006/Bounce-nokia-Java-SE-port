import java.io.IOException;
import java.io.InputStream;

public final class Class_15a3 extends Class_1022 {
    private Class_1773 var_26 = null;
    private float var_203 = 0.0F;
    private float var_253 = 0.0F;
    private Class_1773 var_292 = null;
    private Class_1773 var_2e3 = null;
    private Class_f86 var_315 = null;
    private boolean var_375 = false;
    private float var_388 = 0.0F;
    private float var_3dc = 0.0F;

    public Class_15a3(Class_d5e var1, InputStream var2, int var3, Class_a04 var4, int var5) {
        super(var1, var2, var3, var4, var5);
        this.var_54 = 10526880;
        this.var_66 = 13684944;
        new Class_1773(0.0F, 0.0F);
        this.var_26 = new Class_1773(0.0F, 0.0F);
        new Class_1773(0.0F, 0.0F);
        new Class_1773(0.0F, 0.0F);
        this.var_292 = new Class_1773(0.0F, 0.0F);
        this.var_2e3 = new Class_1773(0.0F, 0.0F);
        this.var_315 = new Class_f86(this.var_97a);
    }

    protected final void sub_9c() {
        this.var_102 = new Class_582();
    }

    public final void sub_163(Class_d5e var1) {
        if (this.var_9c5 != Class_2b1.sub_5d5()) {
            this.sub_229(var1, true);
        }
    }

    public final void sub_229(Class_d5e var1, boolean var2) {
        if (Class_2b1.sub_5d5() > 1) {
            Class_4c3.var_8f = true;
        }

        if (this.var_9c5 != Class_2b1.sub_5d5()) {
            this.var_9c5 = Class_2b1.sub_5d5();
        }

        this.var_1cb = Class_670.var_1bd.sub_111("/models/" + (this.var_9c5 > 0 ? this.var_a1b : this.var_a31), "/tex/" + this.var_a88, false);
        if (Class_2b1.sub_5d5() > 0 && Class_2b1.sub_883() && var_132f == null) {
            try {
                var_132f = new Class_1253(var1.sub_18d("/tex/shadow.png", true), true, true);
            } catch (IOException var3) {
            }
        }

        this.var_1cb.sub_b5(this.var_75.sub_89(), this.var_75.sub_a2(), this.var_75.sub_136());
        this.sub_96f();
    }

    public final boolean sub_50a(Class_1022 var1, boolean var2) {
        Class_b7e var3;
        if (!this.sub_598()) {
            var3 = this.sub_6b4();
        } else {
            var3 = this.sub_63b().sub_140();
        }

        Class_b7e var4;
        if (!var1.sub_598()) {
            var4 = var1.sub_6b4();
        } else {
            var4 = var1.sub_63b().sub_140();
        }

        float var6;
        if ((var6 = Class_1773.sub_53c(var3, var4)) < 0.8F) {
            this.sub_115();
            var1.sub_115();
            this.sub_5be();
            var1.sub_5be();
            if (!var2) {
                return true;
            } else {
                float var5 = Class_b7e.sub_41f(this.sub_63b().sub_140(), var1.sub_63b().sub_140());
                float var7 = (0.8F - var6) / (var5 - var6);
                this.var_ea9.sub_47e(this.sub_6b4(), this.sub_63b().sub_140(), var7);
                this.var_ed3.sub_47e(var1.sub_6b4(), var1.sub_63b().sub_140(), var7);
                this.var_f6e.sub_26(this.var_ed3, this.var_ea9);
                if (var5 - var6 < 0.01F) {
                    this.sub_4f9(this.var_f6e, this.var_ea9, 0.5F, 0.4F, var1.sub_6f3());
                    var1.sub_4f9(this.var_f6e, this.var_ed3, 0.5F, 0.4F, this.sub_6f3());
                } else {
                    this.sub_4f9(this.var_f6e, this.var_ea9, 0.2F, 0.4F, var1.sub_6f3());
                    var1.sub_4f9(this.var_f6e, this.var_ed3, 0.2F, 0.4F, this.sub_6f3());
                }

                return true;
            }
        } else {
            return false;
        }
    }

    public final void sub_33() {
        this.var_375 = true;
    }

    public final boolean sub_43() {
        return this.var_375;
    }

    public final void sub_72(float var1) {
        if (!this.sub_9f5()) {
            if (this.var_1247 > 0.0F) {
                this.var_1247 -= var1;
            } else {
                this.var_13cf = true;
                this.sub_13a();
                if (this.var_253 > 0.0F) {
                    this.sub_7f(var1);
                    this.var_253 -= var1;
                } else {
                    this.var_26 = this.var_315.sub_ab(this.var_8cd, this.var_102.sub_631());
                    Class_1773 var2 = this.sub_785();
                    this.var_f6e.sub_8a(this.sub_63b().sub_140(), var2.sub_10b(), var2.sub_188());
                    float var5 = this.var_f6e.sub_39b(this.var_26);
                    this.var_292.sub_397(this.var_26, this.sub_63b().sub_140());
                    this.var_2e3.sub_86(-this.sub_63b().sub_7b7().sub_135(), this.sub_63b().sub_7b7().sub_12b());
                    this.var_2e3.sub_294();
                    int var3 = Class_c8c.sub_e4(Class_1773.sub_3f3(this.var_2e3, this.var_26) - Class_1773.sub_475(this.sub_63b().sub_140(), this.var_2e3));
                    float var4 = Class_1773.sub_500(this.var_292, this.sub_63b().sub_7b7());
                    var4 = (float)var3 * (float)Class_c8c.sub_283((double)var4);
                    this.sub_63b().sub_3c2(0.0F);
                    this.var_292.sub_1fe();
                    if ((var4 = 1.5F * var4 * Math.abs(var4)) > 1.5F) {
                        var4 = 1.5F;
                    }

                    if (var4 < -1.5F) {
                        var4 = -1.5F;
                    }

                    if (var4 < -0.0F) {
                        this.sub_dd(-var4);
                    } else if (var4 > 0.0F) {
                        this.sub_10e(var4);
                    }

                    this.var_2bc = false;
                    float var6 = 0.0F;
                    if (var5 > 0.0F) {
                        if (var5 < 1.0F) {
                            var5 = 1.0F;
                        }

                        var6 = (var4 + 0.0F) / var5;
                    }

                    if (7.0F * var6 > this.sub_63b().sub_6a7() && this.sub_63b().sub_6a7() > 1.2F) {
                        this.sub_7f(var1);
                    } else {
                        if (var6 < 0.1F && Math.abs(var4) < 1.0F || this.sub_63b().sub_6a7() < 0.4F) {
                            this.sub_55(var1);
                        }
                    }
                }
            }
        }
    }

    public final void sub_749(float var1) {
        this.var_95c += var1;
        if (this.var_95c > 1.0F) {
            this.var_95c = 0.0F;
            this.var_253 = 1.5F;
            this.sub_63b().sub_847(0.0F);
            this.sub_63b().sub_7f6(0.0F, 0.0F, 0.0F);
            this.sub_63b().sub_2b2(0.0F);
        }
    }

    protected final void sub_4ac() {
    }

    protected final void sub_97c() {
        Class_4d8.var_1a4 = true;
    }

    public final void sub_195(Class_994 var1) {
        if (this.var_9f8 && Class_2b1.sub_5d5() > 0) {
            this.sub_1da(var1);
        }
    }

    protected final void sub_405() {
        super.sub_405();
        if (Class_2b1.var_b25 != 1 && this.var_102.sub_631() < 2) {
            super.var_454.sub_7c(super.var_454.sub_12b(), (super.var_454.sub_135() + this.var_388) / 2.0F, super.var_454.sub_19d());
            this.var_388 = super.var_454.sub_135();
        }
    }

    protected final void sub_96f() {
        float var1 = (this.var_75.sub_74f() + this.var_3dc) / 2.0F;
        this.var_3dc = this.var_75.sub_74f();
        this.var_1cb.sub_d7(-var1 / (float) Math.PI * 180.0F, 0.0F, 0.0F, 1.0F);
        this.var_1cb.sub_f7(this.var_75.sub_528() / (float) Math.PI * 180.0F, 1.0F, 0.0F, 0.0F);
        this.var_1cb.sub_f7(-this.var_75.sub_615() / (float) Math.PI * 180.0F + this.sub_63b().var_8a2, 0.0F, 1.0F, 0.0F);
    }
}
