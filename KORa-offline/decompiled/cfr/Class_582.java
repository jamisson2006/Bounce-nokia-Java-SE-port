/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;

public final class Class_582
extends Class_16cd {
    public Class_582() {
        this.var_2b9 = 1.0f;
        this.var_310 = 1.0f;
        this.var_97 = this.var_2b9 + this.var_310;
        this.var_3a0 = 1500.0f;
        this.var_3f0 = 1500.0f;
        this.var_42b = this.var_3a0 * 9.8f * 0.5f;
        this.var_461 = 150.0f;
        this.var_4a0 = 0.5f;
        this.var_5c2 = 0.62831855f;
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

    public final void sub_22(InputStream inputStream) {
        this.var_ab6 = Class_6fa.sub_a1(inputStream);
        this.var_ad2 = Class_6fa.sub_a1(inputStream);
        this.var_b20 = Class_6fa.sub_a1(inputStream);
        this.var_b42 = Class_6fa.sub_a1(inputStream);
        this.var_461 = 150.0f;
        this.var_4a0 = 0.5f;
        this.var_5c2 = 0.62831855f;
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
        if (Class_2b1.sub_2d5() == 1 && this.var_b9a == 0) {
            f = 0.35f;
        }
        if (Class_2b1.sub_2d5() == 0 && this.var_b9a > 0) {
            f2 = 0.65f * (float)this.var_b9a;
        }
        if (Class_2b1.var_b25 == 2) {
            return (14.0f - Math.min(f2, 4.0f)) * (f2 * 2.0f + 5.0f) / 7.0f * this.var_663 / 20.0f;
        }
        return (0.75f + (float)Class_2b1.sub_2d5() * f) * (f2 + 6.0f) / 7.0f * this.var_663;
    }

    public final float sub_4b() {
        float f = 0.2f;
        if (Class_2b1.sub_2d5() == 1 && this.var_b9a == 0) {
            f = 0.35f;
        }
        if (Class_2b1.var_b25 == 2) {
            return (2.0f * (float)this.var_b9a + 5.0f) / 7.0f * this.var_461 / 2.0f;
        }
        if (Class_2b1.var_b25 == 1) {
            return (0.75f + (float)Class_2b1.sub_2d5() * f) * (float)(this.var_b9a + 6) / 7.0f * this.var_461;
        }
        return (0.75f + (float)Class_2b1.sub_2d5() * f) * (float)(2 * this.var_b9a + 5) / 7.0f * this.var_461;
    }

    public final float sub_8b() {
        float f = 0.2f;
        if (Class_2b1.sub_2d5() == 1 && this.var_b9a == 0) {
            f = 0.35f;
        }
        return (0.75f + (float)Class_2b1.sub_2d5() * f) * (2.0f * (float)this.var_b9a + 5.0f) / 7.0f * this.var_4a0;
    }

    public final float sub_b0() {
        float f = 0.2f;
        if (Class_2b1.sub_2d5() == 1 && this.var_b9a == 0) {
            f = 0.35f;
        }
        return (0.75f + (float)Class_2b1.sub_2d5() * f) * (2.0f * (float)this.var_b9a + 5.0f) / 7.0f * this.var_5ec;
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

