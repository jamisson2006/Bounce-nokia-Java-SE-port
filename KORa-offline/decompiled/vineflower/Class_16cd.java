import java.io.InputStream;

public abstract class Class_16cd {
    protected float var_97;
    protected float var_2b9;
    protected float var_310;
    protected float var_3a0;
    protected float var_3f0;
    protected float var_42b;
    protected float var_461 = 0.0F;
    protected float var_4a0 = 0.0F;
    protected float var_5c2 = 0.0F;
    protected float var_5ec = 0.0F;
    protected float var_663 = 0.0F;
    protected float var_68f = 0.0F;
    protected float var_6b7 = 0.0F;
    protected float var_6ea = 0.0F;
    protected float var_73d = 0.0F;
    protected float var_784 = 0.0F;
    protected float var_8a6 = 0.0F;
    private float var_90a = 0.0F;
    private float var_959 = 0.0F;
    protected float var_9ac = 0.0F;
    protected float var_9f3 = 0.0F;
    protected float var_a03 = 0.0F;
    private float var_a38 = 0.4F;
    protected float var_ab6 = 0.0F;
    protected float var_ad2 = 0.0F;
    protected int var_b20 = 0;
    protected int var_b42 = 0;
    protected int var_b9a = 0;
    private boolean var_bb3 = false;
    private float var_bee = 0.0F;

    public Class_16cd() {
        this.var_97 = 0.0F;
        this.var_2b9 = 0.0F;
        this.var_310 = 0.0F;
        this.var_3a0 = 0.0F;
        this.var_3f0 = 0.0F;
        this.var_42b = 0.0F;
        this.var_90a = 70.0F;
        this.var_959 = 1000.0F;
    }

    public final float sub_a() {
        return this.var_a38;
    }

    public final float sub_114() {
        return this.var_97;
    }

    public final float sub_18e() {
        return this.var_2b9;
    }

    public final float sub_1c2() {
        return this.var_310;
    }

    public final float sub_21f() {
        return this.var_3a0;
    }

    public final float sub_27c() {
        return this.var_3f0;
    }

    public final float sub_2ba() {
        return this.var_42b;
    }

    public float sub_4b() {
        return (this.var_ad2 + 1.0F) / 5.0F * this.var_461;
    }

    public float sub_8b() {
        return (float)(this.var_b20 + 1) / 5.0F * this.var_4a0;
    }

    public final float sub_313() {
        return this.var_5c2;
    }

    public float sub_b0() {
        float var1 = this.var_ab6 * 10.0F;
        if (Class_2b1.var_b25 == 2 && !Class_1022.var_13af && this.var_ab6 > 3.0F) {
            var1 -= (this.var_ab6 - 3.0F) * 9.0F;
        }

        return (var1 / 10.0F + 1.0F) / 5.0F * this.var_5ec;
    }

    public float sub_f() {
        return (this.var_ab6 + 1.0F) / 5.0F * this.var_663;
    }

    public final float sub_34e() {
        return this.var_68f;
    }

    public final float sub_3bc() {
        return this.var_6b7;
    }

    public final float sub_3de() {
        return this.var_6ea;
    }

    public final float sub_40e() {
        return this.var_73d;
    }

    public final float sub_42e() {
        return this.var_784;
    }

    public final float sub_47e() {
        return this.var_90a;
    }

    public final float sub_4de() {
        return this.var_959;
    }

    public float sub_11a() {
        return Class_2b1.var_b25 == 2 && !Class_1022.var_13af && Class_14d3.var_f30 == 0 ? this.var_9ac + 10.0F : this.var_9ac * 2.0F;
    }

    public float sub_12d() {
        return Class_2b1.var_b25 == 2 && !Class_1022.var_13af && Class_14d3.var_f30 == 0 ? this.var_9f3 + 10.0F : this.var_9f3;
    }

    public float sub_f4() {
        return Class_2b1.var_b25 == 2 && !Class_1022.var_13af
            ? this.var_a03 * (1.0F + (float)this.var_b42 / 10.0F) * 1.2F
            : this.var_a03 * (1.0F + (float)this.var_b42 / 10.0F);
    }

    public final float sub_527() {
        return this.var_8a6;
    }

    public void sub_22(InputStream var1) {
        this.var_ab6 = (float)Class_6fa.sub_a1(var1);
        this.var_ad2 = (float)Class_6fa.sub_a1(var1);
        this.var_b20 = Class_6fa.sub_a1(var1);
        this.var_b42 = Class_6fa.sub_a1(var1);
        this.var_bb3 = Class_6fa.sub_a1(var1) != 0;
        this.var_3a0 = ((float)Class_6fa.sub_ba(var1) - 1000.0F) / 100.0F * 1000.0F;
        this.var_42b = this.var_3a0 * 9.8F * 0.5F;
        this.var_461 = ((float)Class_6fa.sub_ba(var1) - 1000.0F) / 100.0F;
        this.var_4a0 = ((float)Class_6fa.sub_ba(var1) - 1000.0F) / 100.0F;
        this.var_5c2 = (float) Math.PI / (((float)Class_6fa.sub_ba(var1) - 1000.0F) / 100.0F);
        this.var_663 = ((float)Class_6fa.sub_ba(var1) - 1000.0F) / 100.0F;
        this.var_5ec = ((float)Class_6fa.sub_ba(var1) - 1000.0F) / 100.0F;
        this.var_68f = ((float)Class_6fa.sub_ba(var1) - 1000.0F) / 100.0F;
        this.var_6b7 = (float) Math.PI / (((float)Class_6fa.sub_ba(var1) - 1000.0F) / 100.0F);
        this.var_6ea = (float) Math.PI / (((float)Class_6fa.sub_ba(var1) - 1000.0F) / 100.0F);
        this.var_73d = ((float)Class_6fa.sub_ba(var1) - 1000.0F) / 100.0F;
        this.var_784 = ((float)Class_6fa.sub_ba(var1) - 1000.0F) / 100.0F;
        this.var_8a6 = ((float)Class_6fa.sub_ba(var1) - 1000.0F) / 100.0F;
        this.var_9ac = ((float)Class_6fa.sub_ba(var1) - 1000.0F) / 100.0F;
        this.var_9f3 = ((float)Class_6fa.sub_ba(var1) - 1000.0F) / 100.0F;
        this.var_a03 = ((float)Class_6fa.sub_ba(var1) - 1000.0F) / 100.0F;
        Class_6fa.sub_ba(var1);
        Class_6fa.sub_ba(var1);
        Class_6fa.sub_ba(var1);
        this.var_bee = ((float)Class_6fa.sub_ba(var1) - 1000.0F) / 100.0F;
        if (this.var_ab6 == 3.0F && this.var_ad2 == 3.0F) {
            this.var_ab6 = 0.85F * this.var_ab6;
            this.var_ad2 = 0.85F * this.var_ad2;
        }
    }

    public final float sub_56a() {
        return this.var_bee;
    }

    public final boolean sub_5b0() {
        return this.var_bb3;
    }

    public final void sub_5fa(int var1) {
        this.var_b9a = var1 - 1;
    }

    public final int sub_631() {
        return this.var_b9a;
    }
}
