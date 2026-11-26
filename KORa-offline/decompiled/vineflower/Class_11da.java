import java.io.IOException;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class Class_11da extends Class_8d4 {
    private Class_19f0 var_56 = null;
    private Image[] var_b8 = new Image[]{null, null};
    private boolean var_e5 = false;

    public Class_11da(Class_8d4 var1, int var2, int var3, int var4, int var5) {
        super(var1, 0, 0, var4, 0);
        this.sub_20f(true);
        this.sub_34c(false);
        boolean var7 = false;
        this.var_e5 = var7;
        this.var_56 = new Class_19f0(this, 0, 0, var5, Class_410.var_f7);

        try {
            this.var_b8[0] = Image.createImage(Class_869.sub_2a(Class_410.var_9c0[0]));
            this.var_b8[1] = Image.createImage(Class_869.sub_2a(Class_410.var_9c0[1]));
        } catch (IOException var6) {
            this.var_b8[0] = null;
            this.var_b8[1] = null;
        }
    }

    public final boolean sub_2d() {
        return this.var_e5;
    }

    public final boolean sub_139(int var1) {
        if (!this.sub_1c9()) {
            return false;
        } else if (Class_410.sub_18b(var1) == -5 || Class_410.sub_18b(var1) == -6 || Class_410.sub_1e4(var1) == 5 || Class_410.sub_1e4(var1) == 8) {
            boolean var2 = !this.var_e5;
            this.var_e5 = var2;
            return true;
        } else if (Class_410.sub_1e4(var1) != 1 && Class_410.sub_1e4(var1) != 6) {
            return false;
        } else {
            this.sub_34c(false);
            return true;
        }
    }

    public final void sub_109(Graphics var1, int var2, int var3) {
        if (this.sub_1c9()) {
            this.var_56.var_343 = true;
        }

        int var4 = this.var_e5 ? 1 : 0;
        this.var_56.sub_d2(this.sub_235());
        this.var_56.sub_32(this.var_b8[var4], 5, (byte)0);
        this.var_56.sub_a0(var1, var2, var3 + this.sub_147(), this.var_3f3.sub_106());
        this.var_56.var_343 = false;
    }

    public final void sub_ae(boolean var1) {
        this.var_e5 = var1;
    }

    public final int sub_106() {
        return this.var_3f3.sub_106();
    }

    public final void sub_de(int var1) {
        this.var_56.sub_de(var1 - (this.var_b8[0].getWidth() + 4));
    }

    public final int sub_8f() {
        return this.var_56.sub_8f();
    }

    public final int sub_176() {
        return 1;
    }

    public final boolean sub_28c(int var1, int var2) {
        if (var2 >= this.sub_147() && var2 < this.sub_147() + this.var_56.sub_8f()) {
            boolean var3 = !this.var_e5;
            this.var_e5 = var3;
            return true;
        } else {
            return false;
        }
    }
}
