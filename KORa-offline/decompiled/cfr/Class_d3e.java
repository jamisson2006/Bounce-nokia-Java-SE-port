/*
 * Decompiled with CFR 0.152.
 */
public final class Class_d3e
extends Class_10df {
    private float var_107 = 0.25f;
    private float var_153 = 55.0f;
    private float var_18f = -20.0f;
    private float var_1e0 = 20.0f;
    private float var_244 = 0.0f;
    private Class_b7e var_272 = null;
    private float var_353 = 0.0f;
    private float var_3f8 = 0.0f;
    private boolean var_44c = false;

    public Class_d3e() {
        this.var_30e = 1.9f;
        this.var_272 = new Class_b7e(0.0f, 0.0f, 0.0f);
        this.sub_59();
    }

    public final void sub_59() {
        super.sub_59();
        this.var_397 = -0.9f;
        this.var_27b = -3.0f;
        this.var_22d = -60.0f;
        this.var_44c = false;
        this.var_30e = 10.0f;
        this.var_272.sub_7c(0.0f, 0.0f, 0.0f);
    }

    public final void sub_25(Class_1964 class_1964, float f) {
        float f2 = class_1964.sub_3f8();
        if (this.var_208 < f2) {
            this.var_208 += (f2 - this.var_208) / this.var_107 * f;
            if (this.var_208 > f2) {
                this.var_208 = f2;
            }
            if (f2 - this.var_208 > this.var_153) {
                this.var_208 = f2 - this.var_153;
            }
        } else if (this.var_208 > f2) {
            this.var_208 -= (this.var_208 - f2) / this.var_107 * f;
            if (this.var_208 < f2) {
                this.var_208 = f2;
            }
            if (this.var_208 - f2 > this.var_153) {
                this.var_208 = f2 + this.var_153;
            }
        }
        if (f > 0.5f) {
            return;
        }
        this.var_6d.setIdentity();
        this.var_272.sub_7c(0.0f, 1.0f, 0.0f);
        if (this.var_27b > this.var_397) {
            this.var_27b -= (this.var_27b - this.var_397 + 1.0f) * f;
            if (this.var_27b < this.var_397) {
                this.var_27b = this.var_397;
            }
        } else if (this.var_27b < this.var_397) {
            this.var_27b += (this.var_397 - this.var_27b + 1.0f) * f * 2.0f;
            if (this.var_27b > this.var_397) {
                this.var_27b = this.var_397;
            }
        }
        f2 = 1.75f;
        if (class_1964.sub_6a7() > 0.0f) {
            f2 = 1.75f + 0.25f * Math.abs(class_1964.sub_6a7());
        }
        if (this.var_30e < f2) {
            this.var_30e += 2.0f * (f2 - this.var_30e) * f;
        } else if (this.var_30e > f2) {
            this.var_30e += 2.0f * (f2 - this.var_30e) * f;
        }
        if (this.var_44c) {
            this.var_22d = -this.var_18f + this.var_1e0 * (this.var_30e - 1.75f);
            if (this.var_22d > 0.0f) {
                this.var_22d = 0.0f;
            }
        } else {
            this.var_22d += f * 60.0f;
            if (this.var_22d > 0.0f) {
                this.var_22d = 0.0f;
                this.var_44c = true;
            }
        }
        if (this.var_353 > (f2 = -class_1964.sub_528() * 57.295776f)) {
            this.var_353 -= f * 10.0f;
            if (this.var_353 < f2) {
                this.var_353 = f2;
            }
        } else if (this.var_353 < f2) {
            this.var_353 += f * 10.0f;
            if (this.var_353 > f2) {
                this.var_353 = f2;
            }
        }
        this.var_3f8 = -this.var_353;
        this.var_272.sub_ae(this.var_22d - this.var_3f8);
        this.var_272.sub_10c(this.var_208);
        this.var_2bf[0] = class_1964.sub_89() + (this.var_30e + this.var_3f8 / 50.0f) * this.var_272.sub_12b();
        this.var_2bf[1] = class_1964.sub_a2() - (this.var_30e + this.var_3f8 / 50.0f) * this.var_272.sub_135();
        this.var_2bf[2] = class_1964.sub_136() + (this.var_30e + this.var_3f8 / 50.0f) * this.var_272.sub_19d() + this.var_27b;
        this.var_6d.postTranslate(this.var_2bf[0], this.var_2bf[1], this.var_2bf[2]);
        this.var_15a.sub_82(this.var_2bf, -this.var_208, 0.0f);
        this.var_6d.postRotate(180.0f - this.var_208, 0.0f, 0.0f, 1.0f);
        this.var_6d.postRotate(270.0f + this.var_22d - this.var_3f8, 1.0f, 0.0f, 0.0f);
        this.var_6d.postRotate((float)Class_2b1.sub_a66(), 0.0f, 0.0f, 1.0f);
    }

    public final float sub_b4() {
        return this.var_22d - this.var_3f8;
    }

    public final float sub_c7() {
        return this.var_30e;
    }
}

