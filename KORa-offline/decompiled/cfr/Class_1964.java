/*
 * Decompiled with CFR 0.152.
 */
public final class Class_1964 {
    private Class_b7e var_7e = null;
    private Class_b7e var_9a = null;
    private Class_1773 var_212 = null;
    private Class_1773 var_28a = null;
    private float var_414 = 0.0f;
    private Class_1773 var_47e = null;
    private float var_4d0 = 0.0f;
    private float var_530 = 0.0f;
    private float var_58c = 0.0f;
    private float var_597 = 0.0f;
    private float var_5d2 = 0.0f;
    private float var_66f = 0.0f;
    private float var_68d = 0.7f;
    private float var_6a2 = 0.0f;
    private float var_6fb = 0.0f;
    private float var_716 = 0.0f;
    private boolean var_76a = false;
    private boolean var_78a = true;
    private float var_7d1 = 0.0f;
    public float var_8a2 = 0.0f;

    public Class_1964() {
        new Class_b7e(0.0f, 0.0f, 1.0f);
        this.var_7e = new Class_b7e(0.0f, 0.0f, 0.0f);
        this.var_9a = new Class_b7e(0.0f, 0.0f, 0.0f);
        new Class_1773(0.0f, 0.0f);
        this.var_212 = new Class_1773(0.0f, 0.0f);
        this.var_28a = new Class_1773(0.0f, 0.0f);
        this.var_47e = new Class_1773(0.0f, 0.0f);
    }

    public final void sub_10(float f) {
        this.var_7d1 = f;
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

    public final void sub_188(float f, float f2, float f3) {
        this.sub_1d7(f, f2, 0.0f, true);
    }

    public final void sub_1d7(float f, float f2, float f3, boolean bl) {
        this.var_78a = bl;
        this.var_7e.sub_7c(f, f2, f3);
    }

    public final float sub_261() {
        return this.var_6a2;
    }

    public final void sub_2b2(float f) {
        this.var_6a2 = f;
    }

    public final void sub_2e1(float f) {
        this.var_6a2 += f;
    }

    public final void sub_34b() {
        this.var_6a2 = 0.0f;
        this.var_6fb = 100.0f;
    }

    public final void sub_356() {
        this.var_6fb = 0.0f;
    }

    public final float sub_394() {
        return this.var_6fb;
    }

    public final void sub_3c2(float f) {
        this.var_530 = f;
    }

    public final void sub_3e9(float f) {
        this.var_530 += f;
    }

    public final float sub_3f8() {
        return this.var_4d0 / (float)Math.PI * 180.0f;
    }

    public final void sub_409(double d) {
        if (d == -100000.0) {
            return;
        }
        this.var_66f = (float)d;
    }

    public final void sub_460(double d) {
        this.var_66f += (float)d;
    }

    public final void sub_49c(float f) {
        if (this.var_597 < this.var_66f) {
            this.var_597 += this.var_68d * f;
            if (this.var_597 > this.var_66f) {
                this.var_597 = this.var_66f;
                return;
            }
        } else if (this.var_597 > this.var_66f) {
            this.var_597 -= this.var_68d * f;
            if (this.var_597 < this.var_66f) {
                this.var_597 = this.var_66f;
            }
        }
    }

    public final float sub_528() {
        return this.var_597;
    }

    public final void sub_553(double d) {
        if (d == -100000.0) {
            return;
        }
        this.var_5d2 = (float)d;
    }

    public final void sub_588(float f) {
        this.var_5d2 += f;
    }

    public final float sub_615() {
        return this.var_5d2;
    }

    public final float sub_6a7() {
        return this.var_716;
    }

    public final void sub_709(float f) {
        this.var_4d0 = f;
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

    public final void sub_7f6(float f, float f2, float f3) {
        if (f3 < -50.0f) {
            f3 = 0.0f;
        }
        this.var_9a.sub_7c(f, f2, f3);
        this.var_47e.sub_86(f, f2);
        Class_1964 class_1964 = this;
        this.var_716 = class_1964.var_9a.sub_232() / 10.0f;
    }

    public final void sub_847(float f) {
        if (Math.abs(f) > 0.001f) {
            this.var_58c = f;
            return;
        }
        this.var_58c = 0.0f;
    }

    public final void sub_885(float f) {
        if (Math.abs(f) > 0.001f) {
            this.var_58c += f;
        }
        if (Math.abs(this.var_58c) < 0.001f) {
            this.var_58c = 0.0f;
        }
    }

    public final void sub_8a3(float f) {
        this.var_4d0 += f;
    }

    public final void sub_8fb(float f, float f2) {
        this.var_212.sub_86(f, f2);
        this.var_28a.sub_86(f, f2);
        this.sub_9e1();
    }

    public final void sub_952(float f, float f2) {
        this.var_212.sub_31(f, f2);
        this.var_28a.sub_86(this.var_212.sub_10b(), this.var_212.sub_188());
        this.sub_9e1();
    }

    public final void sub_968(float f) {
        this.var_212.sub_31(-this.var_28a.sub_10b() * f, -this.var_28a.sub_188() * f);
        if (Class_c8c.sub_e4(this.var_212.sub_10b()) != Class_c8c.sub_e4(this.var_28a.sub_10b())) {
            this.sub_8fb(0.0f, 0.0f);
        }
    }

    public final Class_1773 sub_99f() {
        return this.var_212;
    }

    public final float sub_9d3() {
        return this.var_212.sub_1fe();
    }

    private void sub_9e1() {
        float f;
        float f2 = this.var_212.sub_1fe();
        if (f > 0.0f) {
            this.var_414 = this.var_212.sub_188() / f2;
            return;
        }
        this.var_414 = 0.0f;
    }

    public final float sub_a3b() {
        return this.var_414;
    }

    public final boolean sub_a61() {
        return this.var_78a;
    }

    public final void sub_ac4(boolean bl) {
        this.var_76a = bl;
    }

    public final boolean sub_ad8() {
        return this.var_76a;
    }
}

