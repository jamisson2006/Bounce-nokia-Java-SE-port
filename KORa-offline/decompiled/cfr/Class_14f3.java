/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class Class_14f3
extends Class_7a8 {
    private float var_f9 = 0.0f;
    private float var_182 = 0.0f;
    private static int var_1e5 = 600;
    private float var_2a2 = 0.0f;
    private float var_363 = 0.0f;

    public Class_14f3(Class_8d4 class_8d4, int n, int n2, int n3, Class_13d4 class_13d4) {
        super(null, 0, 0, n3, class_13d4);
    }

    public final void sub_109(Graphics graphics, int n, int n2) {
        if (this.sub_1c9() || this.var_f9 != this.var_182) {
            super.sub_88(graphics, n + (int)this.var_f9, n2 + 7, false);
            if (this.sub_25b() >= 1.0f) {
                Class_410.var_d0.sub_46a(graphics, "<", 10, n2 + this.sub_147() + 7 + (Class_410.var_a97 > 400 ? 5 : 0));
                Class_410.var_d0.sub_46a(graphics, ">", graphics.getClipWidth() - 15, n2 + this.sub_147() + 7 + (Class_410.var_a97 > 400 ? 5 : 0));
            }
        }
    }

    public final void sub_26e(float f) {
        f *= 3.0f;
        if (this.var_f9 > this.var_182) {
            this.var_f9 -= (float)var_1e5 * f;
            if (this.var_f9 < this.var_182) {
                this.var_f9 = 0.0f;
                this.var_182 = 0.0f;
                this.var_363 = 0.0f;
                this.var_2a2 = 0.0f;
                return;
            }
        } else if (this.var_f9 < this.var_182) {
            this.var_f9 += (float)var_1e5 * f;
            if (this.var_f9 > this.var_182) {
                this.var_f9 = 0.0f;
                this.var_182 = 0.0f;
                this.var_363 = 0.0f;
                this.var_2a2 = 0.0f;
            }
        }
    }

    protected final void sub_93(Graphics graphics, int n, int n2) {
        if (!this.var_343) {
            return;
        }
    }

    public final void sub_b2() {
        var_1e5 = 200;
        this.var_f9 = 0.0f;
        this.var_182 = this.var_3f3.sub_106() / 2 + this.sub_106();
    }

    public final void sub_f5() {
        var_1e5 = 200;
        this.var_f9 = 0.0f;
        this.var_182 = -this.var_3f3.sub_106() / 2 - this.sub_106();
    }

    public final void sub_111() {
        var_1e5 = 200;
        this.var_f9 = this.var_3f3.sub_106() / 2 + this.sub_106();
        this.var_182 = 0.0f;
    }

    public final void sub_148() {
        var_1e5 = 200;
        this.var_f9 = -this.var_3f3.sub_106() / 2 - this.sub_106();
        this.var_182 = 0.0f;
    }

    public final void sub_17f() {
        var_1e5 = 200;
        this.var_f9 = 0.0f;
        this.var_182 = (this.var_3f3.sub_106() - this.sub_106()) / 2;
        this.sub_20f();
    }

    public final void sub_1b1() {
        var_1e5 = 200;
        this.var_f9 = (this.var_3f3.sub_106() - this.sub_106()) / 2;
        this.var_182 = 0.0f;
        this.sub_20f();
    }

    private void sub_20f() {
        this.var_363 = this.var_f9;
        this.var_2a2 = this.var_182 - this.var_f9;
    }

    public final float sub_25b() {
        if (this.var_2a2 == 0.0f) {
            return 1.0f;
        }
        return (this.var_f9 - this.var_363) / this.var_2a2;
    }
}

