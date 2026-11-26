public final class Class_b7e {
    private float[] var_a5 = new float[]{0.0F, 0.0F, 0.0F};

    public Class_b7e() {
    }

    public Class_b7e(float var1, float var2, float var3) {
        this.sub_7c(var1, var2, var3);
    }

    public final void sub_32(float var1, float var2, float var3) {
        this.var_a5[0] = this.var_a5[0] + var1;
        this.var_a5[1] = this.var_a5[1] + var2;
        this.var_a5[2] = this.var_a5[2] + var3;
    }

    public final void sub_7c(float var1, float var2, float var3) {
        this.var_a5[0] = var1;
        this.var_a5[1] = var2;
        this.var_a5[2] = var3;
    }

    public final void sub_ae(float var1) {
        double var2;
        var1 = (float)Math.sin(var2 = Math.toRadians((double)var1));
        float var6 = (float)Math.cos(var2);
        float var3 = this.var_a5[1];
        float var4 = this.var_a5[2];
        this.var_a5[1] = var3 * var6 - var4 * var1;
        this.var_a5[2] = var3 * var1 + var4 * var6;
    }

    public final void sub_10c(float var1) {
        double var2;
        var1 = (float)Math.sin(var2 = Math.toRadians((double)var1));
        float var6 = (float)Math.cos(var2);
        float var3 = this.var_a5[0];
        float var4 = this.var_a5[1];
        this.var_a5[0] = var3 * var6 - var4 * var1;
        this.var_a5[1] = var3 * var1 + var4 * var6;
    }

    public final float sub_12b() {
        return this.var_a5[0];
    }

    public final float sub_135() {
        return this.var_a5[1];
    }

    public final float sub_19d() {
        return this.var_a5[2];
    }

    public final float[] sub_1c4() {
        return this.var_a5;
    }

    public final float sub_232() {
        return (float)Math.sqrt((double)(this.var_a5[0] * this.var_a5[0] + this.var_a5[1] * this.var_a5[1] + this.var_a5[2] * this.var_a5[2]));
    }

    public final void sub_24b(Class_b7e var1, Class_b7e var2) {
        this.sub_7c(var1.sub_12b() - var2.sub_12b(), var1.sub_135() - var2.sub_135(), var1.sub_19d() - var2.sub_19d());
    }

    public final void sub_259(float var1) {
        this.var_a5[0] = var1;
    }

    public final void sub_2b9(float var1) {
        this.var_a5[1] = var1;
    }

    public final void sub_2dd(float var1) {
        this.var_a5[2] = var1;
    }

    public final void sub_2fc(float var1) {
        for (int var2 = 0; var2 < 3; var2++) {
            this.var_a5[var2] = this.var_a5[var2] * var1;
        }
    }

    public final void sub_324() {
        float var1 = this.sub_373();
        this.var_a5[0] = this.var_a5[0] / var1;
        this.var_a5[1] = this.var_a5[1] / var1;
    }

    public final float sub_373() {
        return (float)Math.sqrt((double)(this.var_a5[0] * this.var_a5[0] + this.var_a5[1] * this.var_a5[1]));
    }

    public final void sub_3ce(Class_b7e var1, Class_b7e var2) {
        this.sub_7c(
            var1.sub_135() * var2.sub_19d() - var1.sub_19d() * var2.sub_135(),
            var1.sub_19d() * var2.sub_12b() - var1.sub_12b() * var2.sub_19d(),
            var1.sub_12b() * var2.sub_135() - var1.sub_135() * var2.sub_12b()
        );
    }

    public static float sub_41f(Class_b7e var0, Class_b7e var1) {
        float var2 = var0.sub_12b() - var1.sub_12b();
        float var3 = var0.sub_135() - var1.sub_135();
        float var4 = var0.sub_19d() - var1.sub_19d();
        return (float)Math.sqrt((double)(var2 * var2 + var3 * var3 + var4 * var4));
    }

    public final void sub_47e(Class_b7e var1, Class_b7e var2, float var3) {
        this.sub_24b(var2, var1);
        this.sub_2fc(var3);
        this.var_a5[0] = this.var_a5[0] + var1.sub_12b();
        this.var_a5[1] = this.var_a5[1] + var1.sub_135();
        this.var_a5[2] = this.var_a5[2] + var1.sub_19d();
    }
}
