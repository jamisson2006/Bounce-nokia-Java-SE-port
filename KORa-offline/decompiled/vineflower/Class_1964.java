public final class Class_1964 {
    private Class_b7e var_7e = null;
    private Class_b7e var_9a = null;
    private Class_1773 var_212 = null;
    private Class_1773 var_28a = null;
    private float var_414 = 0.0F;
    private Class_1773 var_47e = null;
    private float var_4d0 = 0.0F;
    private float var_530 = 0.0F;
    private float var_58c = 0.0F;
    private float var_597 = 0.0F;
    private float var_5d2 = 0.0F;
    private float var_66f = 0.0F;
    private float var_68d = 0.7F;
    private float var_6a2 = 0.0F;
    private float var_6fb = 0.0F;
    private float var_716 = 0.0F;
    private boolean var_76a = false;
    private boolean var_78a = true;
    private float var_7d1 = 0.0F;
    public float var_8a2 = 0.0F;

    public Class_1964() {
        new Class_b7e(0.0F, 0.0F, 1.0F);
        this.var_7e = new Class_b7e(0.0F, 0.0F, 0.0F);
        this.var_9a = new Class_b7e(0.0F, 0.0F, 0.0F);
        new Class_1773(0.0F, 0.0F);
        this.var_212 = new Class_1773(0.0F, 0.0F);
        this.var_28a = new Class_1773(0.0F, 0.0F);
        this.var_47e = new Class_1773(0.0F, 0.0F);
    }

    public final void sub_10(float var1) {
        this.var_7d1 = var1;
    }

    public final float sub_40() {
        return this.var_7d1;
    }

    public final float sub_89() {
        return this.var_7e.sub_12b();
    }

    public final float sub_a2() {
        return this.var_7e.sub_135();
    }

    public final float sub_136() {
        return this.var_7e.sub_19d();
    }

    public final Class_b7e sub_140() {
        return this.var_7e;
    }

    public final void sub_188(float var1, float var2, float var3) {
        this.sub_1d7(var1, var2, 0.0F, true);
    }

    public final void sub_1d7(float var1, float var2, float var3, boolean var4) {
        this.var_78a = var4;
        this.var_7e.sub_7c(var1, var2, var3);
    }

    public final float sub_261() {
        return this.var_6a2;
    }

    public final void sub_2b2(float var1) {
        this.var_6a2 = var1;
    }

    public final void sub_2e1(float var1) {
        this.var_6a2 += var1;
    }

    public final void sub_34b() {
        this.var_6a2 = 0.0F;
        this.var_6fb = 100.0F;
    }

    public final void sub_356() {
        this.var_6fb = 0.0F;
    }

    public final float sub_394() {
        return this.var_6fb;
    }

    public final void sub_3c2(float var1) {
        this.var_530 = var1;
    }

    public final void sub_3e9(float var1) {
        this.var_530 += var1;
    }

    public final float sub_3f8() {
        return this.var_4d0 / (float) Math.PI * 180.0F;
    }

    public final void sub_409(double var1) {
        if (var1 != -100000.0) {
            this.var_66f = (float)var1;
        }
    }

    public final void sub_460(double var1) {
        this.var_66f += (float)var1;
    }

    public final void sub_49c(float var1) {
        if (this.var_597 < this.var_66f) {
            this.var_597 = this.var_597 + this.var_68d * var1;
            if (this.var_597 > this.var_66f) {
                this.var_597 = this.var_66f;
                return;
            }
        } else if (this.var_597 > this.var_66f) {
            this.var_597 = this.var_597 - this.var_68d * var1;
            if (this.var_597 < this.var_66f) {
                this.var_597 = this.var_66f;
            }
        }
    }

    public final float sub_528() {
        return this.var_597;
    }

    public final void sub_553(double var1) {
        if (var1 != -100000.0) {
            this.var_5d2 = (float)var1;
        }
    }

    public final void sub_588(float var1) {
        this.var_5d2 += var1;
    }

    public final float sub_615() {
        return this.var_5d2;
    }

    public final float sub_6a7() {
        return this.var_716;
    }

    public final void sub_709(float var1) {
        this.var_4d0 = var1;
    }

    public final float sub_74f() {
        return this.var_4d0;
    }

    public final float sub_797() {
        return this.var_530;
    }

    public final Class_b7e sub_7b7() {
        return this.var_9a;
    }

    public final float sub_7e9() {
        return this.var_58c;
    }

    public final void sub_7f6(float var1, float var2, float var3) {
        if (var3 < -50.0F) {
            var3 = 0.0F;
        }

        this.var_9a.sub_7c(var1, var2, var3);
        this.var_47e.sub_86(var1, var2);
        this.var_716 = this.var_9a.sub_232() / 10.0F;
    }

    public final void sub_847(float var1) {
        if (Math.abs(var1) > 0.001F) {
            this.var_58c = var1;
        } else {
            this.var_58c = 0.0F;
        }
    }

    public final void sub_885(float var1) {
        if (Math.abs(var1) > 0.001F) {
            this.var_58c += var1;
        }

        if (Math.abs(this.var_58c) < 0.001F) {
            this.var_58c = 0.0F;
        }
    }

    public final void sub_8a3(float var1) {
        this.var_4d0 += var1;
    }

    public final void sub_8fb(float var1, float var2) {
        this.var_212.sub_86(var1, var2);
        this.var_28a.sub_86(var1, var2);
        this.sub_9e1();
    }

    public final void sub_952(float var1, float var2) {
        this.var_212.sub_31(var1, var2);
        this.var_28a.sub_86(this.var_212.sub_10b(), this.var_212.sub_188());
        this.sub_9e1();
    }

    public final void sub_968(float var1) {
        this.var_212.sub_31(-this.var_28a.sub_10b() * var1, -this.var_28a.sub_188() * var1);
        if (Class_c8c.sub_e4(this.var_212.sub_10b()) != Class_c8c.sub_e4(this.var_28a.sub_10b())) {
            this.sub_8fb(0.0F, 0.0F);
        }
    }

    public final Class_1773 sub_99f() {
        return this.var_212;
    }

    public final float sub_9d3() {
        return this.var_212.sub_1fe();
    }

    private void sub_9e1() {
        float var1;
        if ((var1 = this.var_212.sub_1fe()) > 0.0F) {
            this.var_414 = this.var_212.sub_188() / var1;
        } else {
            this.var_414 = 0.0F;
        }
    }

    public final float sub_a3b() {
        return this.var_414;
    }

    public final boolean sub_a61() {
        return this.var_78a;
    }

    public final void sub_ac4(boolean var1) {
        this.var_76a = var1;
    }

    public final boolean sub_ad8() {
        return this.var_76a;
    }
}
