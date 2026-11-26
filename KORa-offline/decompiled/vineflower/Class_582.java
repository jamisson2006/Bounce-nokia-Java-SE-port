import java.io.InputStream;

public final class Class_582 extends Class_16cd {
    public Class_582() {
        this.var_2b9 = 1.0F;
        this.var_310 = 1.0F;
        this.var_97 = this.var_2b9 + this.var_310;
        this.var_3a0 = 1500.0F;
        this.var_3f0 = 1500.0F;
        this.var_42b = this.var_3a0 * 9.8F * 0.5F;
        this.var_461 = 150.0F;
        this.var_4a0 = 0.5F;
        this.var_5c2 = (float) (Math.PI / 5);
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

    public final void sub_22(InputStream var1) {
        this.var_ab6 = (float)Class_6fa.sub_a1(var1);
        this.var_ad2 = (float)Class_6fa.sub_a1(var1);
        this.var_b20 = Class_6fa.sub_a1(var1);
        this.var_b42 = Class_6fa.sub_a1(var1);
        this.var_461 = 150.0F;
        this.var_4a0 = 0.5F;
        this.var_5c2 = (float) (Math.PI / 5);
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
        if (Class_2b1.sub_2d5() == 1 && this.var_b9a == 0) {
            var1 = 0.35F;
        }

        if (Class_2b1.sub_2d5() == 0 && this.var_b9a > 0) {
            var2 = 0.65F * (float)this.var_b9a;
        }

        return Class_2b1.var_b25 == 2
            ? (14.0F - Math.min(var2, 4.0F)) * (var2 * 2.0F + 5.0F) / 7.0F * this.var_663 / 20.0F
            : (0.75F + (float)Class_2b1.sub_2d5() * var1) * (var2 + 6.0F) / 7.0F * this.var_663;
    }

    public final float sub_4b() {
        float var1 = 0.2F;
        if (Class_2b1.sub_2d5() == 1 && this.var_b9a == 0) {
            var1 = 0.35F;
        }

        if (Class_2b1.var_b25 == 2) {
            return (2.0F * (float)this.var_b9a + 5.0F) / 7.0F * this.var_461 / 2.0F;
        } else {
            return Class_2b1.var_b25 == 1
                ? (0.75F + (float)Class_2b1.sub_2d5() * var1) * (float)(this.var_b9a + 6) / 7.0F * this.var_461
                : (0.75F + (float)Class_2b1.sub_2d5() * var1) * (float)(2 * this.var_b9a + 5) / 7.0F * this.var_461;
        }
    }

    public final float sub_8b() {
        float var1 = 0.2F;
        if (Class_2b1.sub_2d5() == 1 && this.var_b9a == 0) {
            var1 = 0.35F;
        }

        return (0.75F + (float)Class_2b1.sub_2d5() * var1) * (2.0F * (float)this.var_b9a + 5.0F) / 7.0F * this.var_4a0;
    }

    public final float sub_b0() {
        float var1 = 0.2F;
        if (Class_2b1.sub_2d5() == 1 && this.var_b9a == 0) {
            var1 = 0.35F;
        }

        return (0.75F + (float)Class_2b1.sub_2d5() * var1) * (2.0F * (float)this.var_b9a + 5.0F) / 7.0F * this.var_5ec;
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
