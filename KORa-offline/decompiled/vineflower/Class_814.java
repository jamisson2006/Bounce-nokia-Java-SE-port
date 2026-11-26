import java.io.IOException;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class Class_814 extends Class_8d4 {
    private Class_594 var_7a = null;
    private Image[] var_c9 = new Image[]{null, null};
    private Class_19f0[] var_155 = null;
    private int var_1df = 0;
    private int var_1fc = 0;
    private int var_258 = 0;
    private boolean var_265 = false;

    public Class_814(Class_8d4 var1, int var2, int var3, int var4) {
        super(var1, 0, 0, 0, 0);
        this.sub_20f(true);
        this.sub_34c(false);
        this.var_7a = new Class_594(this, 0, 0, var4, Class_410.var_f7);
        this.var_155 = new Class_19f0[3];
        this.sub_ed(this.var_7a.sub_106());
        byte var6 = 1;
        this.var_1fc = var6;

        try {
            this.var_c9[0] = Image.createImage(Class_869.sub_2a(Class_410.var_9c0[0]));
            this.var_c9[1] = Image.createImage(Class_869.sub_2a(Class_410.var_9c0[1]));
            this.var_c9[0].getWidth();
        } catch (IOException var5) {
            this.var_c9[0] = null;
            this.var_c9[1] = null;
        }
    }

    public final boolean sub_139(int var1) {
        if (!this.sub_1c9()) {
            return false;
        } else if (Class_410.sub_18b(var1) == -5 || Class_410.sub_18b(var1) == -6 || Class_410.sub_1e4(var1) == 5 || Class_410.sub_1e4(var1) == 8) {
            int var2 = this.var_258;
            this.var_1fc = var2;
            return true;
        } else if (Class_410.sub_1e4(var1) == 1) {
            if (this.var_258 - 1 < 0) {
                this.sub_34c(false);
            } else {
                this.var_258--;
            }

            return true;
        } else if (Class_410.sub_1e4(var1) == 6) {
            if (this.var_258 + 1 >= this.var_1df) {
                this.sub_34c(false);
            } else {
                this.var_258++;
            }

            return true;
        } else {
            return false;
        }
    }

    public final void sub_109(Graphics var1, int var2, int var3) {
        this.var_7a.sub_a0(var1, var2 + this.sub_130(), var3 + this.sub_147(), this.var_3f3.sub_106());
        int var5 = this.var_7a.sub_8f();

        for (int var6 = 0; var6 < this.var_1df; var6++) {
            if (this.sub_1c9() && var6 == this.var_258) {
                this.var_155[var6].var_343 = true;
            }

            int var4 = var6 == this.var_1fc ? 1 : 0;
            this.var_155[var6].sub_32(this.var_c9[var4], 5, (byte)2);
            this.var_155[var6].sub_a0(var1, var2 + this.sub_130(), var3 + this.sub_147() + var5, this.var_3f3.sub_106());
            var5 += this.var_155[var6].sub_8f();
            this.var_155[var6].var_343 = false;
        }
    }

    public final void sub_51(int var1) {
        this.var_155[this.var_1df] = new Class_19f0(this, 0, 0, var1, Class_410.var_f7);
        this.var_155[this.var_1df].sub_d2(this.sub_235());
        this.var_1df++;
    }

    public final void sub_d2(byte var1) {
        this.var_2ec = var1;

        for (int var2 = 0; var2 < this.var_1df; var2++) {
            this.var_155[var2].sub_d2(this.sub_235());
        }
    }

    public final int sub_83() {
        return this.var_1fc;
    }

    public final void sub_d4(int var1) {
        this.var_1fc = var1;
    }

    public final int sub_106() {
        return this.var_7a.sub_dd(this.var_3f3.sub_106());
    }

    public final void sub_137(boolean var1, byte var2) {
        this.sub_34c(true);
        if (this.var_265) {
            this.var_265 = false;
        } else if (var2 == 5) {
            this.var_258 = 0;
        } else {
            if (var2 == 6) {
                this.var_258 = this.var_1df - 1;
            }
        }
    }

    public final void sub_de(int var1) {
        this.var_7a.sub_de(var1);

        for (int var2 = 0; var2 < this.var_1df; var2++) {
            this.var_155[var2].sub_de(var1);
        }
    }

    public final int sub_8f() {
        int var1 = this.var_7a.sub_8f();

        for (int var2 = 0; var2 < this.var_1df; var2++) {
            var1 += this.var_155[var2].sub_8f();
        }

        return var1;
    }

    public final int sub_176() {
        return 1;
    }

    public final boolean sub_28c(int var1, int var2) {
        int var3 = this.var_7a.sub_8f();

        for (int var4 = 0; var4 < this.var_1df; var4++) {
            if (this.var_155[var4].sub_28c(var1, var2 - var3 - this.sub_147())) {
                this.var_258 = var4;
                var2 = this.var_258;
                this.var_1fc = var2;
                this.var_265 = true;
                return true;
            }

            var3 += this.var_155[var4].sub_8f();
        }

        return false;
    }
}
