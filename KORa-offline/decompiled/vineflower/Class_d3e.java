public final class Class_d3e extends Class_10df {
    private float var_107 = 0.25F;
    private float var_153 = 55.0F;
    private float var_18f = -20.0F;
    private float var_1e0 = 20.0F;
    private float var_244 = 0.0F;
    private Class_b7e var_272 = null;
    private float var_353 = 0.0F;
    private float var_3f8 = 0.0F;
    private boolean var_44c = false;

    public Class_d3e() {
        this.var_30e = 1.9F;
        this.var_272 = new Class_b7e(0.0F, 0.0F, 0.0F);
        this.sub_59();
    }

    public final void sub_59() {
        super.sub_59();
        this.var_397 = -0.9F;
        this.var_27b = -3.0F;
        this.var_22d = -60.0F;
        this.var_44c = false;
        this.var_30e = 10.0F;
        this.var_272.sub_7c(0.0F, 0.0F, 0.0F);
    }

    public final void sub_25(Class_1964 var1, float var2) {
        float var3 = var1.sub_3f8();
        if (this.var_208 < var3) {
            this.var_208 = this.var_208 + (var3 - this.var_208) / this.var_107 * var2;
            if (this.var_208 > var3) {
                this.var_208 = var3;
            }

            if (var3 - this.var_208 > this.var_153) {
                this.var_208 = var3 - this.var_153;
            }
        } else if (this.var_208 > var3) {
            this.var_208 = this.var_208 - (this.var_208 - var3) / this.var_107 * var2;
            if (this.var_208 < var3) {
                this.var_208 = var3;
            }

            if (this.var_208 - var3 > this.var_153) {
                this.var_208 = var3 + this.var_153;
            }
        }

        if (!(var2 > 0.5F)) {
            this.var_6d.setIdentity();
            this.var_272.sub_7c(0.0F, 1.0F, 0.0F);
            if (this.var_27b > this.var_397) {
                this.var_27b = this.var_27b - (this.var_27b - this.var_397 + 1.0F) * var2;
                if (this.var_27b < this.var_397) {
                    this.var_27b = this.var_397;
                }
            } else if (this.var_27b < this.var_397) {
                this.var_27b = this.var_27b + (this.var_397 - this.var_27b + 1.0F) * var2 * 2.0F;
                if (this.var_27b > this.var_397) {
                    this.var_27b = this.var_397;
                }
            }

            var3 = 1.75F;
            if (var1.sub_6a7() > 0.0F) {
                var3 = 1.75F + 0.25F * Math.abs(var1.sub_6a7());
            }

            if (this.var_30e < var3) {
                this.var_30e = this.var_30e + 2.0F * (var3 - this.var_30e) * var2;
            } else if (this.var_30e > var3) {
                this.var_30e = this.var_30e + 2.0F * (var3 - this.var_30e) * var2;
            }

            if (this.var_44c) {
                this.var_22d = -this.var_18f + this.var_1e0 * (this.var_30e - 1.75F);
                if (this.var_22d > 0.0F) {
                    this.var_22d = 0.0F;
                }
            } else {
                this.var_22d += var2 * 60.0F;
                if (this.var_22d > 0.0F) {
                    this.var_22d = 0.0F;
                    this.var_44c = true;
                }
            }

            var3 = -var1.sub_528() * (180.0F / (float)Math.PI);
            if (this.var_353 > var3) {
                this.var_353 -= var2 * 10.0F;
                if (this.var_353 < var3) {
                    this.var_353 = var3;
                }
            } else if (this.var_353 < var3) {
                this.var_353 += var2 * 10.0F;
                if (this.var_353 > var3) {
                    this.var_353 = var3;
                }
            }

            this.var_3f8 = -this.var_353;
            this.var_272.sub_ae(this.var_22d - this.var_3f8);
            this.var_272.sub_10c(this.var_208);
            this.var_2bf[0] = var1.sub_89() + (this.var_30e + this.var_3f8 / 50.0F) * this.var_272.sub_12b();
            this.var_2bf[1] = var1.sub_a2() - (this.var_30e + this.var_3f8 / 50.0F) * this.var_272.sub_135();
            this.var_2bf[2] = var1.sub_136() + (this.var_30e + this.var_3f8 / 50.0F) * this.var_272.sub_19d() + this.var_27b;
            this.var_6d.postTranslate(this.var_2bf[0], this.var_2bf[1], this.var_2bf[2]);
            this.var_15a.sub_82(this.var_2bf, -this.var_208, 0.0F);
            this.var_6d.postRotate(180.0F - this.var_208, 0.0F, 0.0F, 1.0F);
            this.var_6d.postRotate(270.0F + this.var_22d - this.var_3f8, 1.0F, 0.0F, 0.0F);
            this.var_6d.postRotate((float)Class_2b1.sub_a66(), 0.0F, 0.0F, 1.0F);
        }
    }

    public final float sub_b4() {
        return this.var_22d - this.var_3f8;
    }

    public final float sub_c7() {
        return this.var_30e;
    }
}
