import javax.microedition.lcdui.Graphics;

public final class Class_c10 extends Class_1082 {
    private boolean var_5b = false;
    private boolean var_68 = false;

    public Class_c10(Class_8d4 var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
        super(null, 0, 0, var4, var5, 11, true);
        this.sub_11a(0);
        this.var_433 = 2000;
    }

    public final void sub_109(Graphics var1, int var2, int var3) {
        var3 += (int)this.var_3d5;
        var1.getClipWidth();
        var1.getClipHeight();
        int var4 = Class_410.var_f7.sub_54e() + 7 + 15;
        this.sub_11a(var4);
        int var5 = var1.getClipHeight() - var4;
        this.sub_ed(var1.getClipWidth());
        var1.setColor(3355443);
        Class_410.sub_2cf(var1, 0, var5 + var3, var1.getClipWidth(), var4, 3355443, 6710886, true);
        var1.setColor(6710886);
        var1.drawLine(0, var5 - 1 + var3, var1.getClipWidth(), var5 - 1 + var3);
        var4 = Class_410.var_90f;

        for (int var6 = 1; var6 < this.var_aa; var6++) {
            this.var_43[var6].sub_a9(var4);
            this.var_43[var6].sub_253();
            this.var_43[var6].sub_109(var1, var2 + this.sub_130(), var5 + var3);
        }
    }

    public final void sub_26e(float var1) {
        super.sub_26e(var1);

        for (int var2 = 1; var2 < this.var_aa; var2++) {
            this.var_43[var2].sub_26e(var1);
            if (this.var_5b && this.sub_163()) {
                this.var_5b = false;
            }

            if (this.var_68 && ((Class_14f3)this.var_43[this.var_1b7]).sub_25b() >= 1.0F) {
                this.var_68 = false;
            }
        }
    }

    public final boolean sub_139(int var1) {
        if (!this.var_5b && !this.var_68) {
            if (Class_410.sub_1e4(var1) == 5) {
                var1 = Class_410.sub_436();
            } else if (Class_410.sub_1e4(var1) == 2) {
                var1 = Class_410.sub_3a8();
            }

            return super.sub_139(var1);
        } else {
            return false;
        }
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
        return !this.var_5b || ((Class_14f3)this.var_43[this.var_1b7]).sub_25b() >= 1.0F;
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
        this.var_3d5 = 20.0F;
    }
}
