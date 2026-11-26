/*
 * Decompiled with CFR 0.152.
 */
public final class Class_1773 {
    private float[] var_6e = new float[]{0.0f, 0.0f};

    public Class_1773() {
        this.sub_86(0.0f, 0.0f);
    }

    public Class_1773(float f, float f2) {
        this.sub_86(f, f2);
    }

    public final void sub_31(float f, float f2) {
        this.var_6e[0] = this.var_6e[0] + f;
        this.var_6e[1] = this.var_6e[1] + f2;
    }

    public final void sub_86(float f, float f2) {
        float f3 = f;
        Class_1773 class_1773 = this;
        class_1773.var_6e[0] = f3;
        f3 = f2;
        class_1773 = this;
        class_1773.var_6e[1] = f3;
    }

    public final void sub_ba(Class_1773 class_1773) {
        Class_1773 class_17732 = class_1773;
        float f = class_17732.var_6e[0];
        class_17732 = this;
        class_17732.var_6e[0] = f;
        class_17732 = class_1773;
        f = class_17732.var_6e[1];
        class_17732 = this;
        class_17732.var_6e[1] = f;
    }

    public final float sub_10b() {
        return this.var_6e[0];
    }

    public final float sub_188() {
        return this.var_6e[1];
    }

    public final void sub_1b3(float f) {
        this.var_6e[0] = f;
    }

    public final void sub_1c8(float f) {
        this.var_6e[1] = f;
    }

    public final float sub_1fe() {
        return (float)Math.sqrt(this.var_6e[0] * this.var_6e[0] + this.var_6e[1] * this.var_6e[1]);
    }

    public final void sub_294() {
        float f = this.sub_1fe();
        if (f == 0.0f) {
            return;
        }
        this.var_6e[0] = this.var_6e[0] / f;
        this.var_6e[1] = this.var_6e[1] / f;
    }

    public final void sub_2d1(float f, float f2) {
        this.var_6e[0] = this.var_6e[0] + f;
        this.var_6e[1] = this.var_6e[1] + f2;
    }

    public final void sub_333(Class_1773 class_1773, Class_1773 class_17732) {
        Class_1773 class_17733 = class_1773;
        Class_1773 class_17734 = class_17733;
        Class_1773 class_17735 = class_17732;
        class_17734 = class_17735;
        Class_1773 class_17736 = class_1773;
        class_17734 = class_17736;
        class_17734 = class_17732;
        this.sub_86(class_17733.var_6e[0] - class_17735.var_6e[0], class_17736.var_6e[1] - class_17734.var_6e[1]);
    }

    public final void sub_397(Class_1773 class_1773, Class_b7e class_b7e) {
        Class_1773 class_17732 = class_1773;
        Class_1773 class_17733 = class_17732;
        class_17733 = class_1773;
        this.sub_86(class_17732.var_6e[0] - class_b7e.sub_12b(), class_17733.var_6e[1] - class_b7e.sub_135());
    }

    public final void sub_3a6(float f) {
        this.var_6e[0] = this.var_6e[0] * f;
        this.var_6e[1] = this.var_6e[1] * f;
    }

    public static float sub_3f3(Class_1773 class_1773, Class_1773 class_17732) {
        Class_1773 class_17733 = class_1773;
        Class_1773 class_17734 = class_17733;
        Class_1773 class_17735 = class_17732;
        class_17734 = class_17735;
        Class_1773 class_17736 = class_1773;
        class_17734 = class_17736;
        class_17734 = class_17732;
        return class_17733.var_6e[0] * class_17735.var_6e[0] + class_17736.var_6e[1] * class_17734.var_6e[1];
    }

    public static float sub_441(Class_b7e class_b7e, Class_b7e class_b7e2) {
        return class_b7e.sub_12b() * class_b7e2.sub_12b() + class_b7e.sub_135() * class_b7e2.sub_135();
    }

    public static float sub_475(Class_b7e class_b7e, Class_1773 class_1773) {
        Class_1773 class_17732 = class_1773;
        Class_1773 class_17733 = class_17732;
        class_17733 = class_1773;
        return class_b7e.sub_12b() * class_17732.var_6e[0] + class_b7e.sub_135() * class_17733.var_6e[1];
    }

    public static float sub_4ba(Class_1773 class_1773, Class_b7e class_b7e) {
        Class_1773 class_17732 = class_1773;
        Class_1773 class_17733 = class_17732;
        class_17733 = class_1773;
        return class_17732.var_6e[0] * class_b7e.sub_12b() + class_17733.var_6e[1] * class_b7e.sub_135();
    }

    public final String toString() {
        Class_1773 class_1773 = this;
        Class_1773 class_17732 = class_1773;
        class_17732 = this;
        return "(" + class_1773.var_6e[0] + ", " + class_17732.var_6e[1] + ")";
    }

    public static float sub_500(Class_1773 class_1773, Class_b7e class_b7e) {
        return Class_1773.sub_4ba(class_1773, class_b7e) / (class_1773.sub_1fe() * class_b7e.sub_232());
    }

    public static float sub_53c(Class_b7e class_b7e, Class_b7e class_b7e2) {
        float f = class_b7e.sub_12b() - class_b7e2.sub_12b();
        float f2 = class_b7e.sub_135() - class_b7e2.sub_135();
        return (float)Math.sqrt(f * f + f2 * f2);
    }
}

