public final class Class_528 extends Class_16cd {
    public Class_528() {
        this.var_2b9 = 1.0F;
        this.var_310 = 1.0F;
        this.var_97 = this.var_2b9 + this.var_310;
        this.var_3a0 = 1500.0F;
        this.var_3f0 = 1500.0F;
        this.var_42b = this.var_3a0 * 9.8F * 0.5F;
        this.var_461 = 150.0F;
        this.var_4a0 = 0.5F;
        this.var_5c2 = (float) (Math.PI / 3);
        this.var_663 = 80.0F;
        this.var_5ec = 20.0F;
        this.var_68f = -30.0F;
        this.var_6b7 = (float) (Math.PI / 4);
        this.var_6ea = (float) (Math.PI / 2);
        this.var_73d = 60.0F;
        this.var_784 = 30.0F;
        this.var_8a6 = 2.0F;
        this.var_9ac = -20.0F;
        this.var_9f3 = -20.0F;
        this.var_a03 = 1.3F;
        this.var_9ac = -6.0F;
        this.var_9f3 = -3.0F;
        this.var_a03 = 1.3F;
    }

    public final float sub_f() {
        float var1 = 0.2F;
        float var2 = (float)this.var_b9a;
        if (this.var_b9a == 0) {
            var1 = 0.35F;
        }

        if (this.var_b9a == 1) {
            var2 = 0.7F * (float)this.var_b9a;
        }

        return (var1 + 0.75F) * (var2 * 2.0F + 5.0F) / 7.0F * this.var_663;
    }

    public final float sub_4b() {
        float var1 = 0.2F;
        if (this.var_b9a == 0) {
            var1 = 0.35F;
        }

        return (var1 + 0.75F) * (2.0F * (float)this.var_b9a + 5.0F) / 7.0F * this.var_461;
    }

    public final float sub_8b() {
        float var1 = 0.2F;
        if (this.var_b9a == 0) {
            var1 = 0.35F;
        }

        return (var1 + 0.75F) * (2.0F * (float)this.var_b9a + 5.0F) / 7.0F * this.var_4a0;
    }

    public final float sub_b0() {
        float var1 = 0.2F;
        if (this.var_b9a == 0) {
            var1 = 0.35F;
        }

        return (var1 + 0.75F) * (2.0F * (float)this.var_b9a + 5.0F) / 7.0F * this.var_5ec;
    }

    public final float sub_f4() {
        return this.var_a03 * (1.0F + (float)this.var_b42 / 10.0F);
    }

    public final float sub_11a() {
        return this.var_9ac * 2.0F;
    }

    public final float sub_12d() {
        return this.var_9f3;
    }
}
