/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class Class_c10
extends Class_1082 {
    private boolean var_5b = false;
    private boolean var_68 = false;

    public Class_c10(Class_8d4 class_8d4, int n, int n2, int n3, int n4, int n5, boolean bl) {
        super(null, 0, 0, n3, n4, 11, true);
        this.sub_11a(0);
        this.var_433 = 2000;
    }

    public final void sub_109(Graphics graphics, int n, int n2) {
        n2 += (int)this.var_3d5;
        graphics.getClipWidth();
        graphics.getClipHeight();
        int n3 = Class_410.var_f7.sub_54e() + 7 + 15;
        this.sub_11a(n3);
        int n4 = graphics.getClipHeight() - n3;
        this.sub_ed(graphics.getClipWidth());
        graphics.setColor(0x333333);
        Class_410.sub_2cf(graphics, 0, n4 + n2, graphics.getClipWidth(), n3, 0x333333, 0x666666, true);
        graphics.setColor(0x666666);
        graphics.drawLine(0, n4 - 1 + n2, graphics.getClipWidth(), n4 - 1 + n2);
        n3 = Class_410.var_90f;
        for (int i = 1; i < this.var_aa; ++i) {
            this.var_43[i].sub_a9(n3);
            this.var_43[i].sub_253();
            this.var_43[i].sub_109(graphics, n + this.sub_130(), n4 + n2);
        }
    }

    public final void sub_26e(float f) {
        super.sub_26e(f);
        for (int i = 1; i < this.var_aa; ++i) {
            this.var_43[i].sub_26e(f);
            if (this.var_5b && this.sub_163()) {
                this.var_5b = false;
            }
            if (!this.var_68 || !(((Class_14f3)this.var_43[this.var_1b7]).sub_25b() >= 1.0f)) continue;
            this.var_68 = false;
        }
    }

    public final boolean sub_139(int n) {
        if (this.var_5b || this.var_68) {
            return false;
        }
        if (Class_410.sub_1e4(n) == 5) {
            n = Class_410.sub_436();
        } else if (Class_410.sub_1e4(n) == 2) {
            n = Class_410.sub_3a8();
        }
        return super.sub_139(n);
    }

    protected final void sub_38() {
        ((Class_14f3)this.var_43[this.var_1b7]).sub_b2();
        super.sub_38();
        ((Class_14f3)this.var_43[this.var_1b7]).sub_148();
    }

    protected final void sub_d2() {
        ((Class_14f3)this.var_43[this.var_1b7]).sub_f5();
        super.sub_d2();
        ((Class_14f3)this.var_43[this.var_1b7]).sub_111();
    }

    public final boolean sub_163() {
        return !this.var_5b || ((Class_14f3)this.var_43[this.var_1b7]).sub_25b() >= 1.0f;
    }

    public final void sub_20c() {
        this.var_5b = true;
        ((Class_14f3)this.var_43[this.var_1b7]).sub_17f();
    }

    public final void sub_21a() {
        this.var_68 = true;
        ((Class_14f3)this.var_43[this.var_1b7]).sub_1b1();
    }

    public final void sub_23a() {
        super.sub_20c();
    }

    public final void sub_247() {
        this.var_3d5 = 20.0f;
    }
}

