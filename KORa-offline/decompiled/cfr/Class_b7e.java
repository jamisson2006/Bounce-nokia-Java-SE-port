/*
 * Decompiled with CFR 0.152.
 */
public final class Class_b7e {
    private float[] var_a5 = new float[]{0.0f, 0.0f, 0.0f};

    public Class_b7e() {
    }

    public Class_b7e(float f, float f2, float f3) {
        this.sub_7c(f, f2, f3);
    }

    public final void sub_32(float f, float f2, float f3) {
        this.var_a5[0] = this.var_a5[0] + f;
        this.var_a5[1] = this.var_a5[1] + f2;
        this.var_a5[2] = this.var_a5[2] + f3;
    }

    public final void sub_7c(float f, float f2, float f3) {
        this.var_a5[0] = f;
        this.var_a5[1] = f2;
        this.var_a5[2] = f3;
    }

    public final void sub_ae(float f) {
        double d = Math.toRadians(f);
        f = (float)Math.sin(d);
        float f2 = (float)Math.cos(d);
        float f3 = this.var_a5[1];
        float f4 = this.var_a5[2];
        this.var_a5[1] = f3 * f2 - f4 * f;
        this.var_a5[2] = f3 * f + f4 * f2;
    }

    public final void sub_10c(float f) {
        double d = Math.toRadians(f);
        f = (float)Math.sin(d);
        float f2 = (float)Math.cos(d);
        float f3 = this.var_a5[0];
        float f4 = this.var_a5[1];
        this.var_a5[0] = f3 * f2 - f4 * f;
        this.var_a5[1] = f3 * f + f4 * f2;
    }

    public final float sub_12b() {
        Class_b7e class_b7e = this;
        return class_b7e.var_a5[0];
    }

    public final float sub_135() {
        Class_b7e class_b7e = this;
        return class_b7e.var_a5[1];
    }

    public final float sub_19d() {
        Class_b7e class_b7e = this;
        return class_b7e.var_a5[2];
    }

    public final float[] sub_1c4() {
        return this.var_a5;
    }

    public final float sub_232() {
        return (float)Math.sqrt(this.var_a5[0] * this.var_a5[0] + this.var_a5[1] * this.var_a5[1] + this.var_a5[2] * this.var_a5[2]);
    }

    public final void sub_24b(Class_b7e class_b7e, Class_b7e class_b7e2) {
        this.sub_7c(class_b7e.sub_12b() - class_b7e2.sub_12b(), class_b7e.sub_135() - class_b7e2.sub_135(), class_b7e.sub_19d() - class_b7e2.sub_19d());
    }

    public final void sub_259(float f) {
        this.var_a5[0] = f;
    }

    public final void sub_2b9(float f) {
        this.var_a5[1] = f;
    }

    public final void sub_2dd(float f) {
        this.var_a5[2] = f;
    }

    public final void sub_2fc(float f) {
        int n = 0;
        while (n < 3) {
            int n2 = n++;
            this.var_a5[n2] = this.var_a5[n2] * f;
        }
    }

    public final void sub_324() {
        float f = this.sub_373();
        this.var_a5[0] = this.var_a5[0] / f;
        this.var_a5[1] = this.var_a5[1] / f;
    }

    public final float sub_373() {
        return (float)Math.sqrt(this.var_a5[0] * this.var_a5[0] + this.var_a5[1] * this.var_a5[1]);
    }

    public final void sub_3ce(Class_b7e class_b7e, Class_b7e class_b7e2) {
        this.sub_7c(class_b7e.sub_135() * class_b7e2.sub_19d() - class_b7e.sub_19d() * class_b7e2.sub_135(), class_b7e.sub_19d() * class_b7e2.sub_12b() - class_b7e.sub_12b() * class_b7e2.sub_19d(), class_b7e.sub_12b() * class_b7e2.sub_135() - class_b7e.sub_135() * class_b7e2.sub_12b());
    }

    public static float sub_41f(Class_b7e class_b7e, Class_b7e class_b7e2) {
        float f = class_b7e.sub_12b() - class_b7e2.sub_12b();
        float f2 = class_b7e.sub_135() - class_b7e2.sub_135();
        float f3 = class_b7e.sub_19d() - class_b7e2.sub_19d();
        return (float)Math.sqrt(f * f + f2 * f2 + f3 * f3);
    }

    public final void sub_47e(Class_b7e class_b7e, Class_b7e class_b7e2, float f) {
        this.sub_24b(class_b7e2, class_b7e);
        this.sub_2fc(f);
        class_b7e2 = class_b7e;
        class_b7e = this;
        class_b7e.var_a5[0] = class_b7e.var_a5[0] + class_b7e2.sub_12b();
        class_b7e.var_a5[1] = class_b7e.var_a5[1] + class_b7e2.sub_135();
        class_b7e.var_a5[2] = class_b7e.var_a5[2] + class_b7e2.sub_19d();
    }
}

