import javax.microedition.lcdui.Graphics;

public abstract class Class_8d4 {
    protected int var_f1 = 0;
    protected int var_10a = -10000;
    protected int var_185 = 0;
    protected int var_293 = 0;
    protected int var_2d0 = 0;
    protected byte var_2ec = 0;
    private boolean var_30c = false;
    protected boolean var_343 = false;
    protected Class_8d4 var_3f3 = null;
    private boolean var_413 = false;

    public Class_8d4(Class_8d4 var1, int var2, int var3, int var4, int var5) {
        this.var_3f3 = var1;
        this.sub_53(var2);
        this.var_185 = var3;
        this.var_293 = var4;
        this.var_2d0 = var5;
    }

    public final void sub_39(Class_8d4 var1) {
        this.var_3f3 = var1;
    }

    public abstract void sub_109(Graphics var1, int var2, int var3);

    public abstract boolean sub_139(int var1);

    private void sub_53(int var1) {
        this.var_f1 = var1;
        if (this.var_10a == -10000) {
            this.var_10a = var1;
        }
    }

    public final void sub_a9(int var1) {
        this.var_185 = var1;
    }

    public final void sub_ed(int var1) {
        this.var_293 = var1;
    }

    public final void sub_11a(int var1) {
        this.var_2d0 = var1;
    }

    public void sub_de(int var1) {
    }

    public int sub_130() {
        return this.var_f1 + this.var_10a;
    }

    public int sub_147() {
        return this.var_185;
    }

    public int sub_106() {
        return this.var_293;
    }

    public int sub_8f() {
        return this.var_2d0;
    }

    public final boolean sub_1a8() {
        return this.var_30c;
    }

    public final boolean sub_1c9() {
        return this.var_30c && this.var_343;
    }

    protected final void sub_20f(boolean var1) {
        this.var_30c = var1;
    }

    public void sub_34c(boolean var1) {
        this.var_343 = this.var_30c && var1;
    }

    public void sub_137(boolean var1, byte var2) {
        this.sub_34c(true);
    }

    public void sub_d2(byte var1) {
        this.var_2ec = var1;
    }

    public final byte sub_235() {
        return this.var_2ec;
    }

    public void sub_253() {
        if (this.var_3f3 == null) {
            this.sub_d2((byte)0);
        }

        if (this.var_2ec == 0) {
            this.sub_53(0);
        } else if (this.var_2ec == 1) {
            this.sub_53((this.var_3f3.sub_106() - this.sub_106()) / 2);
        } else {
            if (this.var_2ec == 2) {
                this.sub_53(this.var_3f3.sub_106() - this.sub_106());
            }
        }
    }

    public abstract int sub_176();

    public void sub_26e(float var1) {
    }

    public boolean sub_28c(int var1, int var2) {
        return var1 >= 0 && var2 >= this.sub_147() && var1 < Class_410.var_a97 && var2 < this.sub_147() + this.sub_8f();
    }

    public void sub_2f0(int var1, int var2) {
        this.var_413 = false;
    }

    public boolean sub_31d(int var1, int var2) {
        this.var_413 = false;
        if (var1 >= this.sub_130() && var2 >= this.sub_147() && var1 < this.sub_130() + this.sub_106() && var2 < this.sub_147() + this.sub_8f()) {
            this.var_413 = true;
        }

        return this.var_413;
    }
}
