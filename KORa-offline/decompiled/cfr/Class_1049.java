/*
 * Decompiled with CFR 0.152.
 */
public final class Class_1049 {
    private float var_10f = 0.0f;
    private float var_1b6 = 0.0f;
    private float var_1ce = 0.0f;
    private float var_214 = 0.0f;
    private float var_22f;
    private float var_2be;
    private Class_b7e var_2d6 = null;
    private Class_b7e var_326 = null;
    private Class_7b5 var_3a9 = null;
    private static Class_1773 var_3d0 = new Class_1773(0.0f, 0.0f);

    public Class_1049(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        this.var_2d6 = new Class_b7e(f7 - f, f8 - f2, f9 - f3);
        this.var_326 = new Class_b7e(f4 - f, f5 - f2, f6 - f3);
        this.var_10f = Class_1773.sub_441(this.var_2d6, this.var_2d6);
        this.var_1b6 = Class_1773.sub_441(this.var_2d6, this.var_326);
        this.var_1ce = Class_1773.sub_441(this.var_326, this.var_326);
        this.var_214 = 1.0f / (this.var_10f * this.var_1ce - this.var_1b6 * this.var_1b6);
        this.var_22f = f;
        this.var_2be = f2;
        Class_b7e class_b7e = new Class_b7e(0.0f, 0.0f, 0.0f);
        class_b7e.sub_3ce(this.var_2d6, this.var_326);
        this.var_3a9 = new Class_7b5(class_b7e.sub_12b(), class_b7e.sub_135(), class_b7e.sub_19d(), -(class_b7e.sub_12b() * f + class_b7e.sub_135() * f2 + class_b7e.sub_19d() * f3));
        this.var_3a9.sub_139();
    }

    public final boolean sub_3c(float f, float f2) {
        var_3d0.sub_86(f - this.var_22f, f2 - this.var_2be);
        f = Class_1773.sub_475(this.var_2d6, var_3d0);
        f2 = Class_1773.sub_475(this.var_326, var_3d0);
        float f3 = (this.var_1ce * f - this.var_1b6 * f2) * this.var_214;
        f = (this.var_10f * f2 - this.var_1b6 * f) * this.var_214;
        return f3 >= 0.0f && f >= 0.0f && f3 + f <= 1.0f;
    }

    public final Class_7b5 sub_c4() {
        return Class_410.var_a6.sub_1f(this.var_3a9.sub_92(), this.var_3a9.sub_b1(), this.var_3a9.sub_f6(), this.var_3a9.sub_112());
    }
}

