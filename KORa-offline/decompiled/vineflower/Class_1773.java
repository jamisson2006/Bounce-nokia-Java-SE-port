public final class Class_1773 {
    private float[] var_6e = new float[]{0.0F, 0.0F};

    public Class_1773() {
        this.sub_86(0.0F, 0.0F);
    }

    public Class_1773(float var1, float var2) {
        this.sub_86(var1, var2);
    }

    public final void sub_31(float var1, float var2) {
        this.var_6e[0] = this.var_6e[0] + var1;
        this.var_6e[1] = this.var_6e[1] + var2;
    }

    public final void sub_86(float var1, float var2) {
        this.var_6e[0] = var1;
        this.var_6e[1] = var2;
    }

    public final void sub_ba(Class_1773 var1) {
        float var3 = var1.var_6e[0];
        this.var_6e[0] = var3;
        var3 = var1.var_6e[1];
        this.var_6e[1] = var3;
    }

    public final float sub_10b() {
        return this.var_6e[0];
    }

    public final float sub_188() {
        return this.var_6e[1];
    }

    public final void sub_1b3(float var1) {
        this.var_6e[0] = var1;
    }

    public final void sub_1c8(float var1) {
        this.var_6e[1] = var1;
    }

    public final float sub_1fe() {
        return (float)Math.sqrt((double)(this.var_6e[0] * this.var_6e[0] + this.var_6e[1] * this.var_6e[1]));
    }

    public final void sub_294() {
        float var1;
        if ((var1 = this.sub_1fe()) != 0.0F) {
            this.var_6e[0] = this.var_6e[0] / var1;
            this.var_6e[1] = this.var_6e[1] / var1;
        }
    }

    public final void sub_2d1(float var1, float var2) {
        this.var_6e[0] = this.var_6e[0] + var1;
        this.var_6e[1] = this.var_6e[1] + var2;
    }

    public final void sub_333(Class_1773 var1, Class_1773 var2) {
        this.sub_86(var1.var_6e[0] - var2.var_6e[0], var1.var_6e[1] - var2.var_6e[1]);
    }

    public final void sub_397(Class_1773 var1, Class_b7e var2) {
        this.sub_86(var1.var_6e[0] - var2.sub_12b(), var1.var_6e[1] - var2.sub_135());
    }

    public final void sub_3a6(float var1) {
        this.var_6e[0] = this.var_6e[0] * var1;
        this.var_6e[1] = this.var_6e[1] * var1;
    }

    public static float sub_3f3(Class_1773 var0, Class_1773 var1) {
        return var0.var_6e[0] * var1.var_6e[0] + var0.var_6e[1] * var1.var_6e[1];
    }

    public static float sub_441(Class_b7e var0, Class_b7e var1) {
        return var0.sub_12b() * var1.sub_12b() + var0.sub_135() * var1.sub_135();
    }

    public static float sub_475(Class_b7e var0, Class_1773 var1) {
        return var0.sub_12b() * var1.var_6e[0] + var0.sub_135() * var1.var_6e[1];
    }

    public static float sub_4ba(Class_1773 var0, Class_b7e var1) {
        return var0.var_6e[0] * var1.sub_12b() + var0.var_6e[1] * var1.sub_135();
    }

    public final String toString() {
        return "(" + this.var_6e[0] + ", " + this.var_6e[1] + ")";
    }

    public static float sub_500(Class_1773 var0, Class_b7e var1) {
        return sub_4ba(var0, var1) / (var0.sub_1fe() * var1.sub_232());
    }

    public static float sub_53c(Class_b7e var0, Class_b7e var1) {
        float var2 = var0.sub_12b() - var1.sub_12b();
        float var3 = var0.sub_135() - var1.sub_135();
        return (float)Math.sqrt((double)(var2 * var2 + var3 * var3));
    }
}
