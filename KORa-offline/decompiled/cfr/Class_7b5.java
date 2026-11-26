/*
 * Decompiled with CFR 0.152.
 */
public final class Class_7b5 {
    private Class_b7e var_12 = null;
    private float var_bd = 0.0f;

    public Class_7b5(float f, float f2, float f3, float f4) {
        this.var_12 = new Class_b7e(f, f2, f3);
        this.var_bd = f4;
    }

    public final Class_7b5 sub_1f(float f, float f2, float f3, float f4) {
        this.var_12.sub_259(f);
        this.var_12.sub_2b9(f2);
        this.var_12.sub_2dd(f3);
        this.var_bd = f4;
        return this;
    }

    public final float sub_73(float f, float f2) {
        if (this.var_12.sub_19d() == 0.0f) {
            return 0.0f;
        }
        return -(this.var_12.sub_12b() * f + this.var_12.sub_135() * f2 + this.var_bd) / this.var_12.sub_19d();
    }

    public final float sub_92() {
        return this.var_12.sub_12b();
    }

    public final float sub_b1() {
        return this.var_12.sub_135();
    }

    public final float sub_f6() {
        return this.var_12.sub_19d();
    }

    public final float sub_112() {
        return this.var_bd;
    }

    public final void sub_139() {
        Class_7b5 class_7b5 = this;
        float f = class_7b5.var_12.sub_232();
        class_7b5 = this;
        class_7b5.var_12.sub_2fc(1.0f / f);
        this.var_bd /= f;
    }

    public final void sub_19d(float f, float f2) {
        Class_7b5 class_7b5 = this;
        this.var_12.sub_7c(f, f2, class_7b5.var_12.sub_19d());
    }
}

