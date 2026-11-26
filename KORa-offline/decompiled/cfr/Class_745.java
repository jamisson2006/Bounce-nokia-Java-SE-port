/*
 * Decompiled with CFR 0.152.
 */
public final class Class_745
extends Class_10df {
    private float var_4d = 0.25f;
    private float var_8a = 55.0f;
    private float var_d1 = -10.0f;
    private float var_12d = 20.0f;
    private float var_16d = 0.0f;
    private Class_b7e var_1a3 = null;
    private float var_1eb = 0.0f;
    private float var_21e = 0.0f;
    private boolean var_234 = false;

    public Class_745() {
        this.var_30e = 1.9f;
        this.var_1a3 = new Class_b7e(0.0f, 0.0f, 0.0f);
        this.sub_59();
    }

    public final void sub_59() {
        super.sub_59();
        this.var_397 = -1.0f;
        this.var_27b = -3.0f;
        this.var_22d = -60.0f;
        this.var_234 = false;
        this.var_30e = 10.0f;
        this.var_1a3.sub_7c(0.0f, 0.0f, 0.0f);
    }

    public final void sub_25(Class_1964 class_1964, float f) {
        float f2 = class_1964.sub_3f8();
        if (this.var_208 < f2) {
            this.var_208 += (f2 - this.var_208) / this.var_4d * f;
            if (this.var_208 > f2) {
                this.var_208 = f2;
            }
            if (f2 - this.var_208 > this.var_8a) {
                this.var_208 = f2 - this.var_8a;
            }
        } else if (this.var_208 > f2) {
            this.var_208 -= (this.var_208 - f2) / this.var_4d * f;
            if (this.var_208 < f2) {
                this.var_208 = f2;
            }
            if (this.var_208 - f2 > this.var_8a) {
                this.var_208 = f2 + this.var_8a;
            }
        }
        if (f > 0.5f) {
            return;
        }
        this.var_6d.setIdentity();
        this.var_1a3.sub_7c(0.0f, 1.0f, 0.0f);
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
        f2 = 2.0f;
        if (class_1964.sub_6a7() > 0.0f) {
            f2 = 2.0f + 0.6f * Math.abs(class_1964.sub_6a7());
        }
        if (this.var_30e < f2) {
            this.var_30e += 2.0f * (f2 - this.var_30e) * f;
        } else if (this.var_30e > f2) {
            this.var_30e += 2.0f * (f2 - this.var_30e) * f;
        }
        if (this.var_234) {
            this.var_22d = -this.var_d1 + this.var_12d * (this.var_30e - 2.0f);
            if (this.var_22d > 0.0f) {
                this.var_22d = 0.0f;
            }
        } else {
            this.var_22d += f * 60.0f;
            if (this.var_22d > 0.0f) {
                this.var_22d = 0.0f;
                this.var_234 = true;
            }
        }
        if (this.var_1eb > (f2 = -class_1964.sub_528() * 57.295776f)) {
            this.var_1eb -= f * 10.0f;
            if (this.var_1eb < f2) {
                this.var_1eb = f2;
            }
        } else if (this.var_1eb < f2) {
            this.var_1eb += f * 10.0f;
            if (this.var_1eb > f2) {
                this.var_1eb = f2;
            }
        }
        this.var_21e = -this.var_1eb;
        this.var_1a3.sub_ae(this.var_22d - this.var_21e);
        this.var_1a3.sub_10c(this.var_208);
        this.var_2bf[0] = class_1964.sub_89() + (this.var_30e + this.var_21e / 50.0f) * this.var_1a3.sub_12b();
        this.var_2bf[1] = class_1964.sub_a2() - (this.var_30e + this.var_21e / 50.0f) * this.var_1a3.sub_135();
        this.var_2bf[2] = class_1964.sub_136() + (this.var_30e + this.var_21e / 50.0f) * this.var_1a3.sub_19d() + this.var_27b;
        this.var_6d.postTranslate(this.var_2bf[0], this.var_2bf[1], this.var_2bf[2]);
        this.var_15a.sub_82(this.var_2bf, -this.var_208, 0.0f);
        this.var_6d.postRotate(180.0f - this.var_208, 0.0f, 0.0f, 1.0f);
        this.var_6d.postRotate(270.0f + this.var_22d - this.var_21e, 1.0f, 0.0f, 0.0f);
        this.var_6d.postRotate((float)Class_2b1.sub_a66(), 0.0f, 0.0f, 1.0f);
    }

    public final float sub_b4() {
        return this.var_22d - this.var_21e;
    }

    public final float sub_c7() {
        return this.var_30e;
    }
}

