public final class Class_51 extends Class_10df {
    private float var_4e = 20.0F;
    private float var_a7 = 20.0F;
    private float var_f6 = -0.05F;
    private float var_158 = -4.0F;
    private float var_17b = 20.0F;
    private float var_195 = 0.0F;

    public Class_51() {
        this.var_397 = -1.0F;
        this.var_27b = this.var_397;
        this.var_22d = -this.var_4e;
        this.var_30e = 1.7F;
    }

    public final void sub_a(Class_10df var1) {
        this.var_208 = var1.sub_9f();
        this.var_22d = var1.sub_b4();
        this.var_30e = var1.sub_c7();
        this.var_27b = var1.var_27b;
    }

    public final void sub_25(Class_1964 var1, float var2) {
        this.var_6d.setIdentity();
        Class_b7e var3 = new Class_b7e(0.0F, 1.0F, 0.0F);
        this.var_195 = this.var_195 + var2 * this.var_17b;
        if (this.var_195 > this.var_a7) {
            this.var_195 = this.var_a7;
        }

        this.var_208 = this.var_208 + this.var_195 * var2;
        this.var_27b = this.var_27b + var2 * this.var_f6;
        this.var_22d = this.var_22d + var2 * this.var_158;
        if (this.var_27b < -1.0F) {
            this.var_27b = -1.0F;
        }

        if (this.var_22d < -5.0F) {
            this.var_22d = -5.0F;
        }

        float var4 = 1.7F;
        if (var1.sub_6a7() > 0.0F) {
            var4 = 1.7F + 0.01F * Math.abs(var1.sub_6a7());
        }

        if (this.var_30e < var4) {
            this.var_30e = this.var_30e + 0.5F * (var4 - this.var_30e) * var2;
        } else if (this.var_30e > var4) {
            this.var_30e = this.var_30e + 0.5F * (var4 - this.var_30e) * var2;
        }

        var3.sub_ae(this.var_22d);
        var3.sub_10c(this.var_208);
        float[] var5 = new float[]{
            var1.sub_89() + this.var_30e * var3.sub_12b(),
            var1.sub_a2() - this.var_30e * var3.sub_135(),
            var1.sub_136() + this.var_30e * var3.sub_19d() + this.var_27b
        };
        this.var_6d.postTranslate(var5[0], var5[1], var5[2]);
        this.var_15a.sub_82(var5, -this.var_208, 0.0F);
        this.var_6d.postRotate(180.0F - this.var_208, 0.0F, 0.0F, 1.0F);
        this.var_6d.postRotate(270.0F + this.var_22d, 1.0F, 0.0F, 0.0F);
        this.var_6d.postRotate((float)Class_2b1.sub_a66(), 0.0F, 0.0F, 1.0F);
    }
}
