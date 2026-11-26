import java.io.InputStream;

public final class Class_92a extends Class_1022 {
    private Class_1773 var_91 = null;
    private float var_e6 = 0.0F;
    private float var_1e3 = 0.0F;
    private Class_1773 var_21d = null;
    private Class_1773 var_264 = null;
    private Class_f86 var_2c7 = null;
    private Class_16cd var_325 = null;
    private boolean var_374 = false;

    public Class_92a(Class_d5e var1, InputStream var2, int var3, Class_a04 var4, int var5) {
        super(var1, var2, var3, var4, var5);
        this.var_325 = new Class_528();
        this.var_325.sub_5fa(1);
        new Class_1773(0.0F, 0.0F);
        this.var_91 = new Class_1773(0.0F, 0.0F);
        new Class_1773(0.0F, 0.0F);
        new Class_1773(0.0F, 0.0F);
        this.var_21d = new Class_1773(0.0F, 0.0F);
        this.var_264 = new Class_1773(0.0F, 0.0F);
        this.var_2c7 = new Class_f86(this.var_97a, true);
    }

    public final void sub_33() {
        this.var_374 = true;
    }

    public final boolean sub_43() {
        return this.var_374;
    }

    public final void sub_72(float var1) {
        if (!this.sub_9f5()) {
            if (this.var_1247 > 0.0F) {
                this.var_1247 -= var1;
            } else {
                this.var_13cf = true;
                this.sub_13a();
                if (this.var_1e3 > 0.0F) {
                    this.sub_7f(var1);
                    this.var_1e3 -= var1;
                } else {
                    this.var_91 = this.var_2c7.sub_c3(this.var_8cd);
                    Class_1773 var2 = this.sub_785();
                    this.var_f6e.sub_8a(this.sub_63b().sub_140(), var2.sub_10b(), var2.sub_188());
                    float var5 = this.var_f6e.sub_39b(this.var_91);
                    this.var_21d.sub_397(this.var_91, this.sub_63b().sub_140());
                    this.var_264.sub_86(-this.sub_63b().sub_7b7().sub_135(), this.sub_63b().sub_7b7().sub_12b());
                    this.var_264.sub_294();
                    int var3 = Class_c8c.sub_e4(Class_1773.sub_3f3(this.var_264, this.var_91) - Class_1773.sub_475(this.sub_63b().sub_140(), this.var_264));
                    float var4 = Class_1773.sub_500(this.var_21d, this.sub_63b().sub_7b7());
                    var4 = (float)var3 * (float)Class_c8c.sub_283((double)var4);
                    this.sub_63b().sub_3c2(0.0F);
                    this.var_21d.sub_1fe();
                    if ((var4 = 2.6F * var4 * Math.abs(var4)) > 2.6F) {
                        var4 = 2.6F;
                    }

                    if (var4 < -2.6F) {
                        var4 = -2.6F;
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

    public final Class_16cd sub_b6() {
        return !this.var_12e8 ? this.var_325 : this.var_102;
    }
}
