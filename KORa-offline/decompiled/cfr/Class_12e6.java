/*
 * Decompiled with CFR 0.152.
 */
public final class Class_12e6
extends Class_10df {
    private float var_11f = 0.0f;
    private float var_1db = 1.5f;
    private float var_22e = 5.0f;

    public Class_12e6() {
        this.var_22d = -0.0f;
        this.var_27b = -0.6f;
    }

    public final void sub_25(Class_1964 class_1964, float f) {
        float f2;
        this.var_6d.setIdentity();
        this.var_208 = class_1964.sub_3f8();
        this.var_22d = (-class_1964.sub_528() * 57.295776f + this.var_22d) / 2.0f;
        this.var_6d.postTranslate(class_1964.sub_89(), class_1964.sub_a2(), class_1964.sub_136() + this.var_27b);
        this.var_15a.sub_82(class_1964.sub_140().sub_1c4(), -this.var_208, 0.0f);
        float f3 = 5.0f * class_1964.sub_40();
        if (f2 < -this.var_1db) {
            f3 = -this.var_1db;
        } else if (f3 > this.var_1db) {
            f3 = this.var_1db;
        }
        if (this.var_11f < f3) {
            this.var_11f += f * this.var_22e;
            if (this.var_11f > f3) {
                this.var_11f = f3;
            }
        } else if (this.var_11f > f3) {
            this.var_11f -= f * this.var_22e;
            if (this.var_11f < f3) {
                this.var_11f = f3;
            }
        }
        class_1964.var_8a2 = this.var_11f;
        this.var_6d.postRotate(180.0f - this.var_208, 0.0f, 0.0f, 1.0f);
        this.var_6d.postRotate(270.0f + this.var_22d, 1.0f, 0.0f, 0.0f);
        this.var_6d.postRotate(this.var_11f, 0.0f, 0.0f, 1.0f);
        this.var_6d.postRotate((float)Class_2b1.sub_a66(), 0.0f, 0.0f, 1.0f);
    }

    public final boolean sub_6f() {
        return false;
    }
}

