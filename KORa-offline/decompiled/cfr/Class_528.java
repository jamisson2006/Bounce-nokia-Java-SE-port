/*
 * Decompiled with CFR 0.152.
 */
public final class Class_528
extends Class_16cd {
    public Class_528() {
        this.var_2b9 = 1.0f;
        this.var_310 = 1.0f;
        this.var_97 = this.var_2b9 + this.var_310;
        this.var_3a0 = 1500.0f;
        this.var_3f0 = 1500.0f;
        this.var_42b = this.var_3a0 * 9.8f * 0.5f;
        this.var_461 = 150.0f;
        this.var_4a0 = 0.5f;
        this.var_5c2 = 1.0471976f;
        this.var_663 = 80.0f;
        this.var_5ec = 20.0f;
        this.var_68f = -30.0f;
        this.var_6b7 = 0.7853982f;
        this.var_6ea = 1.5707964f;
        this.var_73d = 60.0f;
        this.var_784 = 30.0f;
        this.var_8a6 = 2.0f;
        this.var_9ac = -20.0f;
        this.var_9f3 = -20.0f;
        this.var_a03 = 1.3f;
        this.var_9ac = -6.0f;
        this.var_9f3 = -3.0f;
        this.var_a03 = 1.3f;
    }

    public final float sub_f() {
        float f = 0.2f;
        float f2 = this.var_b9a;
        if (this.var_b9a == 0) {
            f = 0.35f;
        }
        if (this.var_b9a == 1) {
            f2 = 0.7f * (float)this.var_b9a;
        }
        return (f + 0.75f) * (f2 * 2.0f + 5.0f) / 7.0f * this.var_663;
    }

    public final float sub_4b() {
        float f = 0.2f;
        if (this.var_b9a == 0) {
            f = 0.35f;
        }
        return (f + 0.75f) * (2.0f * (float)this.var_b9a + 5.0f) / 7.0f * this.var_461;
    }

    public final float sub_8b() {
        float f = 0.2f;
        if (this.var_b9a == 0) {
            f = 0.35f;
        }
        return (f + 0.75f) * (2.0f * (float)this.var_b9a + 5.0f) / 7.0f * this.var_4a0;
    }

    public final float sub_b0() {
        float f = 0.2f;
        if (this.var_b9a == 0) {
            f = 0.35f;
        }
        return (f + 0.75f) * (2.0f * (float)this.var_b9a + 5.0f) / 7.0f * this.var_5ec;
    }

    public final float sub_f4() {
        return this.var_a03 * (1.0f + (float)this.var_b42 / 10.0f);
    }

    public final float sub_11a() {
        return this.var_9ac * 2.0f;
    }

    public final float sub_12d() {
        return this.var_9f3;
    }
}

