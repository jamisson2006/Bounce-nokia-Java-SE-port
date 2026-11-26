import javax.microedition.lcdui.Graphics;

public final class Class_14f3 extends Class_7a8 {
    private float var_f9 = 0.0F;
    private float var_182 = 0.0F;
    private static int var_1e5 = 600;
    private float var_2a2 = 0.0F;
    private float var_363 = 0.0F;

    public Class_14f3(Class_8d4 var1, int var2, int var3, int var4, Class_13d4 var5) {
        super(null, 0, 0, var4, var5);
    }

    public final void sub_109(Graphics var1, int var2, int var3) {
        if (this.sub_1c9() || this.var_f9 != this.var_182) {
            super.sub_88(var1, var2 + (int)this.var_f9, var3 + 7, false);
            if (this.sub_25b() >= 1.0F) {
                Class_410.var_d0.sub_46a(var1, "<", 10, var3 + this.sub_147() + 7 + (Class_410.var_a97 > 400 ? 5 : 0));
                Class_410.var_d0.sub_46a(var1, ">", var1.getClipWidth() - 15, var3 + this.sub_147() + 7 + (Class_410.var_a97 > 400 ? 5 : 0));
            }
        }
    }

    public final void sub_26e(float var1) {
        var1 *= 3.0F;
        if (this.var_f9 > this.var_182) {
            this.var_f9 = this.var_f9 - (float)var_1e5 * var1;
            if (this.var_f9 < this.var_182) {
                this.var_f9 = 0.0F;
                this.var_182 = 0.0F;
                this.var_363 = 0.0F;
                this.var_2a2 = 0.0F;
                return;
            }
        } else if (this.var_f9 < this.var_182) {
            this.var_f9 = this.var_f9 + (float)var_1e5 * var1;
            if (this.var_f9 > this.var_182) {
                this.var_f9 = 0.0F;
                this.var_182 = 0.0F;
                this.var_363 = 0.0F;
                this.var_2a2 = 0.0F;
            }
        }
    }

    protected final void sub_93(Graphics var1, int var2, int var3) {
        if (this.var_343) {
            ;
        }
    }

    public final void sub_b2() {
        var_1e5 = 200;
        this.var_f9 = 0.0F;
        this.var_182 = (float)(this.var_3f3.sub_106() / 2 + this.sub_106());
    }

    public final void sub_f5() {
        var_1e5 = 200;
        this.var_f9 = 0.0F;
        this.var_182 = (float)(-this.var_3f3.sub_106() / 2 - this.sub_106());
    }

    public final void sub_111() {
        var_1e5 = 200;
        this.var_f9 = (float)(this.var_3f3.sub_106() / 2 + this.sub_106());
        this.var_182 = 0.0F;
    }

    public final void sub_148() {
        var_1e5 = 200;
        this.var_f9 = (float)(-this.var_3f3.sub_106() / 2 - this.sub_106());
        this.var_182 = 0.0F;
    }

    public final void sub_17f() {
        var_1e5 = 200;
        this.var_f9 = 0.0F;
        this.var_182 = (float)((this.var_3f3.sub_106() - this.sub_106()) / 2);
        this.sub_20f();
    }

    public final void sub_1b1() {
        var_1e5 = 200;
        this.var_f9 = (float)((this.var_3f3.sub_106() - this.sub_106()) / 2);
        this.var_182 = 0.0F;
        this.sub_20f();
    }

    private void sub_20f() {
        this.var_363 = this.var_f9;
        this.var_2a2 = this.var_182 - this.var_f9;
    }

    public final float sub_25b() {
        return this.var_2a2 == 0.0F ? 1.0F : (this.var_f9 - this.var_363) / this.var_2a2;
    }
}
