public final class Class_7b5 {
    private Class_b7e var_12 = null;
    private float var_bd = 0.0F;

    public Class_7b5(float var1, float var2, float var3, float var4) {
        this.var_12 = new Class_b7e(var1, var2, var3);
        this.var_bd = var4;
    }

    public final Class_7b5 sub_1f(float var1, float var2, float var3, float var4) {
        this.var_12.sub_259(var1);
        this.var_12.sub_2b9(var2);
        this.var_12.sub_2dd(var3);
        this.var_bd = var4;
        return this;
    }

    public final float sub_73(float var1, float var2) {
        return this.var_12.sub_19d() == 0.0F ? 0.0F : -(this.var_12.sub_12b() * var1 + this.var_12.sub_135() * var2 + this.var_bd) / this.var_12.sub_19d();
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
        float var1 = this.var_12.sub_232();
        this.var_12.sub_2fc(1.0F / var1);
        this.var_bd /= var1;
    }

    public final void sub_19d(float var1, float var2) {
        this.var_12.sub_7c(var1, var2, this.var_12.sub_19d());
    }
}
