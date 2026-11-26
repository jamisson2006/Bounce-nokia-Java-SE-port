import javax.microedition.lcdui.Graphics;

public final class Class_181a extends Class_db8 {
    private boolean var_81 = false;

    public Class_181a(Class_8d4 var1, int var2, int var3, int var4, int var5) {
        super(var1, 0, 0, var4, var5);
    }

    public final void sub_2db(Class_1545 var1) {
        this.sub_5a(var1, false);
    }

    public final void sub_5a(Class_1545 var1, boolean var2) {
        super.sub_2db(var1);
        this.var_81 = var2;
    }

    protected final void sub_1a3(Graphics var1, int var2, int var3) {
        if (!this.var_81) {
            super.sub_1a3(var1, var2, var3);
        } else if (this.var_2fd != null) {
            int var4 = var1.getClipX();
            int var5 = var1.getClipY();
            int var6 = var1.getClipWidth();
            int var7 = var1.getClipHeight();
            var1.setClip(var2 + super.var_130, var3 + super.var_165, this.sub_222(), this.sub_280());

            int var8;
            for (int var9 = 0; var9 < this.var_47 && (var8 = this.var_31a + var9) < this.sub_15e(); var9++) {
                ((Class_75)this.var_2fd).sub_c2(var1, var8, var2 + this.var_130, var3 + this.var_165 + var9 * this.var_b2 + 2);
            }

            var1.setClip(var4, var5, var6, var7);
        }
    }
}
