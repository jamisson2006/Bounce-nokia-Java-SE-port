public final class Class_1049 {
    private float var_10f = 0.0F;
    private float var_1b6 = 0.0F;
    private float var_1ce = 0.0F;
    private float var_214 = 0.0F;
    private float var_22f;
    private float var_2be;
    private Class_b7e var_2d6 = null;
    private Class_b7e var_326 = null;
    private Class_7b5 var_3a9 = null;
    private static Class_1773 var_3d0 = new Class_1773(0.0F, 0.0F);

    public Class_1049(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
        this.var_2d6 = new Class_b7e(var7 - var1, var8 - var2, var9 - var3);
        this.var_326 = new Class_b7e(var4 - var1, var5 - var2, var6 - var3);
        this.var_10f = Class_1773.sub_441(this.var_2d6, this.var_2d6);
        this.var_1b6 = Class_1773.sub_441(this.var_2d6, this.var_326);
        this.var_1ce = Class_1773.sub_441(this.var_326, this.var_326);
        this.var_214 = 1.0F / (this.var_10f * this.var_1ce - this.var_1b6 * this.var_1b6);
        this.var_22f = var1;
        this.var_2be = var2;
        Class_b7e var10;
        (var10 = new Class_b7e(0.0F, 0.0F, 0.0F)).sub_3ce(this.var_2d6, this.var_326);
        this.var_3a9 = new Class_7b5(
            var10.sub_12b(), var10.sub_135(), var10.sub_19d(), -(var10.sub_12b() * var1 + var10.sub_135() * var2 + var10.sub_19d() * var3)
        );
        this.var_3a9.sub_139();
    }

    public final boolean sub_3c(float var1, float var2) {
        var_3d0.sub_86(var1 - this.var_22f, var2 - this.var_2be);
        var1 = Class_1773.sub_475(this.var_2d6, var_3d0);
        var2 = Class_1773.sub_475(this.var_326, var_3d0);
        float var3 = (this.var_1ce * var1 - this.var_1b6 * var2) * this.var_214;
        var1 = (this.var_10f * var2 - this.var_1b6 * var1) * this.var_214;
        return var3 >= 0.0F && var1 >= 0.0F && var3 + var1 <= 1.0F;
    }

    public final Class_7b5 sub_c4() {
        return Class_410.var_a6.sub_1f(this.var_3a9.sub_92(), this.var_3a9.sub_b1(), this.var_3a9.sub_f6(), this.var_3a9.sub_112());
    }
}
