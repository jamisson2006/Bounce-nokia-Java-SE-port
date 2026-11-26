public final class Class_12e6 extends Class_10df {
    private float var_11f = 0.0F;
    private float var_1db = 1.5F;
    private float var_22e = 5.0F;

    public Class_12e6() {
        this.var_22d = -0.0F;
        this.var_27b = -0.6F;
    }

    public final void sub_25(Class_1964 var1, float var2) {
        this.var_6d.setIdentity();
        this.var_208 = var1.sub_3f8();
        this.var_22d = (-var1.sub_528() * (180.0F / (float)Math.PI) + this.var_22d) / 2.0F;
        this.var_6d.postTranslate(var1.sub_89(), var1.sub_a2(), var1.sub_136() + this.var_27b);
        this.var_15a.sub_82(var1.sub_140().sub_1c4(), -this.var_208, 0.0F);
        float var3;
        if ((var3 = 5.0F * var1.sub_40()) < -this.var_1db) {
            var3 = -this.var_1db;
        } else if (var3 > this.var_1db) {
            var3 = this.var_1db;
        }

        if (this.var_11f < var3) {
            this.var_11f = this.var_11f + var2 * this.var_22e;
            if (this.var_11f > var3) {
                this.var_11f = var3;
            }
        } else if (this.var_11f > var3) {
            this.var_11f = this.var_11f - var2 * this.var_22e;
            if (this.var_11f < var3) {
                this.var_11f = var3;
            }
        }

        var1.var_8a2 = this.var_11f;
        this.var_6d.postRotate(180.0F - this.var_208, 0.0F, 0.0F, 1.0F);
        this.var_6d.postRotate(270.0F + this.var_22d, 1.0F, 0.0F, 0.0F);
        this.var_6d.postRotate(this.var_11f, 0.0F, 0.0F, 1.0F);
        this.var_6d.postRotate((float)Class_2b1.sub_a66(), 0.0F, 0.0F, 1.0F);
    }

    public final boolean sub_6f() {
        return false;
    }
}
