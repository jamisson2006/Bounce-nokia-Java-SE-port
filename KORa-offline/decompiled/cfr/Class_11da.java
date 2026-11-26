/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class Class_11da
extends Class_8d4 {
    private Class_19f0 var_56 = null;
    private Image[] var_b8 = new Image[]{null, null};
    private boolean var_e5 = false;

    public Class_11da(Class_8d4 class_8d4, int n, int n2, int n3, int n4) {
        super(class_8d4, 0, 0, n3, 0);
        this.sub_20f(true);
        this.sub_34c(false);
        n = 0;
        class_8d4 = this;
        this.var_e5 = n;
        this.var_56 = new Class_19f0((Class_8d4)this, 0, 0, n4, Class_410.var_f7);
        try {
            this.var_b8[0] = Image.createImage((InputStream)Class_869.sub_2a(Class_410.var_9c0[0]));
            this.var_b8[1] = Image.createImage((InputStream)Class_869.sub_2a(Class_410.var_9c0[1]));
            return;
        }
        catch (IOException iOException) {
            this.var_b8[0] = null;
            this.var_b8[1] = null;
            return;
        }
    }

    public final boolean sub_2d() {
        return this.var_e5;
    }

    public final boolean sub_139(int n) {
        if (!this.sub_1c9()) {
            return false;
        }
        if (Class_410.sub_18b(n) == -5 || Class_410.sub_18b(n) == -6 || Class_410.sub_1e4(n) == 5 || Class_410.sub_1e4(n) == 8) {
            boolean bl = !this.var_e5;
            Class_11da class_11da = this;
            this.var_e5 = bl;
            return true;
        }
        if (Class_410.sub_1e4(n) == 1 || Class_410.sub_1e4(n) == 6) {
            this.sub_34c(false);
            return true;
        }
        return false;
    }

    public final void sub_109(Graphics graphics, int n, int n2) {
        if (this.sub_1c9()) {
            this.var_56.var_343 = true;
        }
        int n3 = this.var_e5 ? 1 : 0;
        this.var_56.sub_d2(this.sub_235());
        this.var_56.sub_32(this.var_b8[n3], 5, (byte)0);
        this.var_56.sub_a0(graphics, n, n2 + this.sub_147(), this.var_3f3.sub_106());
        this.var_56.var_343 = false;
    }

    public final void sub_ae(boolean bl) {
        this.var_e5 = bl;
    }

    public final int sub_106() {
        return this.var_3f3.sub_106();
    }

    public final void sub_de(int n) {
        this.var_56.sub_de(n - (this.var_b8[0].getWidth() + 4));
    }

    public final int sub_8f() {
        return this.var_56.sub_8f();
    }

    public final int sub_176() {
        return 1;
    }

    public final boolean sub_28c(int n, int n2) {
        if (n2 >= this.sub_147()) {
            Class_11da class_11da = this;
            if (n2 < this.sub_147() + class_11da.var_56.sub_8f()) {
                n2 = !this.var_e5 ? 1 : 0;
                class_11da = this;
                this.var_e5 = n2;
                return true;
            }
        }
        return false;
    }
}

