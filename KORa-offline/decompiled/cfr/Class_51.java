/*
 * Decompiled with CFR 0.152.
 */
public final class Class_51
extends Class_10df {
    private float var_4e = 20.0f;
    private float var_a7 = 20.0f;
    private float var_f6 = -0.05f;
    private float var_158 = -4.0f;
    private float var_17b = 20.0f;
    private float var_195 = 0.0f;

    public Class_51() {
        this.var_27b = this.var_397 = -1.0f;
        this.var_22d = -this.var_4e;
        this.var_30e = 1.7f;
    }

    public final void sub_a(Class_10df class_10df) {
        this.var_208 = class_10df.sub_9f();
        this.var_22d = class_10df.sub_b4();
        this.var_30e = class_10df.sub_c7();
        this.var_27b = class_10df.var_27b;
    }

    public final void sub_25(Class_1964 object, float f) {
        this.var_6d.setIdentity();
        Class_b7e class_b7e = new Class_b7e(0.0f, 1.0f, 0.0f);
        this.var_195 += f * this.var_17b;
        if (this.var_195 > this.var_a7) {
            this.var_195 = this.var_a7;
        }
        this.var_208 += this.var_195 * f;
        this.var_27b += f * this.var_f6;
        this.var_22d += f * this.var_158;
        if (this.var_27b < -1.0f) {
            this.var_27b = -1.0f;
        }
        if (this.var_22d < -5.0f) {
            this.var_22d = -5.0f;
        }
        float f2 = 1.7f;
        if (((Class_1964)object).sub_6a7() > 0.0f) {
            f2 = 1.7f + 0.01f * Math.abs(((Class_1964)object).sub_6a7());
        }
        if (this.var_30e < f2) {
            this.var_30e += 0.5f * (f2 - this.var_30e) * f;
        } else if (this.var_30e > f2) {
            this.var_30e += 0.5f * (f2 - this.var_30e) * f;
        }
        class_b7e.sub_ae(this.var_22d);
        class_b7e.sub_10c(this.var_208);
        object = new float[]{((Class_1964)object).sub_89() + this.var_30e * class_b7e.sub_12b(), ((Class_1964)object).sub_a2() - this.var_30e * class_b7e.sub_135(), ((Class_1964)object).sub_136() + this.var_30e * class_b7e.sub_19d() + this.var_27b};
        this.var_6d.postTranslate((float)object[0], (float)object[1], (float)object[2]);
        this.var_15a.sub_82((float[])object, -this.var_208, 0.0f);
        this.var_6d.postRotate(180.0f - this.var_208, 0.0f, 0.0f, 1.0f);
        this.var_6d.postRotate(270.0f + this.var_22d, 1.0f, 0.0f, 0.0f);
        this.var_6d.postRotate((float)Class_2b1.sub_a66(), 0.0f, 0.0f, 1.0f);
    }
}

