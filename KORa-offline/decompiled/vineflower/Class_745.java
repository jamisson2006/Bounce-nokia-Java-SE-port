public final class Class_745 extends Class_10df {
    private float var_4d = 0.25F;
    private float var_8a = 55.0F;
    private float var_d1 = -10.0F;
    private float var_12d = 20.0F;
    private float var_16d = 0.0F;
    private Class_b7e var_1a3 = null;
    private float var_1eb = 0.0F;
    private float var_21e = 0.0F;
    private boolean var_234 = false;

    public Class_745() {
        this.var_30e = 1.9F;
        this.var_1a3 = new Class_b7e(0.0F, 0.0F, 0.0F);
        this.sub_59();
    }

    public final void sub_59() {
        super.sub_59();
        this.var_397 = -1.0F;
        this.var_27b = -3.0F;
        this.var_22d = -60.0F;
        this.var_234 = false;
        this.var_30e = 10.0F;
        this.var_1a3.sub_7c(0.0F, 0.0F, 0.0F);
    }

    public final void sub_25(Class_1964 var1, float var2) {
        float var3 = var1.sub_3f8();
        if (this.var_208 < var3) {
            this.var_208 = this.var_208 + (var3 - this.var_208) / this.var_4d * var2;
            if (this.var_208 > var3) {
                this.var_208 = var3;
            }

            if (var3 - this.var_208 > this.var_8a) {
                this.var_208 = var3 - this.var_8a;
            }
        } else if (this.var_208 > var3) {
            this.var_208 = this.var_208 - (this.var_208 - var3) / this.var_4d * var2;
            if (this.var_208 < var3) {
                this.var_208 = var3;
            }

            if (this.var_208 - var3 > this.var_8a) {
                this.var_208 = var3 + this.var_8a;
            }
        }

        if (!(var2 > 0.5F)) {
            this.var_6d.setIdentity();
            this.var_1a3.sub_7c(0.0F, 1.0F, 0.0F);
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

            var3 = 2.0F;
            if (var1.sub_6a7() > 0.0F) {
                var3 = 2.0F + 0.6F * Math.abs(var1.sub_6a7());
            }

            if (this.var_30e < var3) {
                this.var_30e = this.var_30e + 2.0F * (var3 - this.var_30e) * var2;
            } else if (this.var_30e > var3) {
                this.var_30e = this.var_30e + 2.0F * (var3 - this.var_30e) * var2;
            }

            if (this.var_234) {
                this.var_22d = -this.var_d1 + this.var_12d * (this.var_30e - 2.0F);
                if (this.var_22d > 0.0F) {
                    this.var_22d = 0.0F;
                }
            } else {
                this.var_22d += var2 * 60.0F;
                if (this.var_22d > 0.0F) {
                    this.var_22d = 0.0F;
                    this.var_234 = true;
                }
            }

            var3 = -var1.sub_528() * (180.0F / (float)Math.PI);
            if (this.var_1eb > var3) {
                this.var_1eb -= var2 * 10.0F;
                if (this.var_1eb < var3) {
                    this.var_1eb = var3;
                }
            } else if (this.var_1eb < var3) {
                this.var_1eb += var2 * 10.0F;
                if (this.var_1eb > var3) {
                    this.var_1eb = var3;
                }
            }

            this.var_21e = -this.var_1eb;
            this.var_1a3.sub_ae(this.var_22d - this.var_21e);
            this.var_1a3.sub_10c(this.var_208);
            this.var_2bf[0] = var1.sub_89() + (this.var_30e + this.var_21e / 50.0F) * this.var_1a3.sub_12b();
            this.var_2bf[1] = var1.sub_a2() - (this.var_30e + this.var_21e / 50.0F) * this.var_1a3.sub_135();
            this.var_2bf[2] = var1.sub_136() + (this.var_30e + this.var_21e / 50.0F) * this.var_1a3.sub_19d() + this.var_27b;
            this.var_6d.postTranslate(this.var_2bf[0], this.var_2bf[1], this.var_2bf[2]);
            this.var_15a.sub_82(this.var_2bf, -this.var_208, 0.0F);
            this.var_6d.postRotate(180.0F - this.var_208, 0.0F, 0.0F, 1.0F);
            this.var_6d.postRotate(270.0F + this.var_22d - this.var_21e, 1.0F, 0.0F, 0.0F);
            this.var_6d.postRotate((float)Class_2b1.sub_a66(), 0.0F, 0.0F, 1.0F);
        }
    }

    public final float sub_b4() {
        return this.var_22d - this.var_21e;
    }

    public final float sub_c7() {
        return this.var_30e;
    }
}
