/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class Class_814
extends Class_8d4 {
    private Class_594 var_7a = null;
    private Image[] var_c9 = new Image[]{null, null};
    private Class_19f0[] var_155 = null;
    private int var_1df = 0;
    private int var_1fc = 0;
    private int var_258 = 0;
    private boolean var_265 = false;

    public Class_814(Class_8d4 class_8d4, int n, int n2, int n3) {
        super(class_8d4, 0, 0, 0, 0);
        this.sub_20f(true);
        this.sub_34c(false);
        this.var_7a = new Class_594((Class_8d4)this, 0, 0, n3, Class_410.var_f7);
        this.var_155 = new Class_19f0[3];
        this.sub_ed(this.var_7a.sub_106());
        n = 1;
        class_8d4 = this;
        this.var_1fc = n;
        try {
            this.var_c9[0] = Image.createImage((InputStream)Class_869.sub_2a(Class_410.var_9c0[0]));
            this.var_c9[1] = Image.createImage((InputStream)Class_869.sub_2a(Class_410.var_9c0[1]));
            this.var_c9[0].getWidth();
            return;
        }
        catch (IOException iOException) {
            this.var_c9[0] = null;
            this.var_c9[1] = null;
            return;
        }
    }

    public final boolean sub_139(int n) {
        if (!this.sub_1c9()) {
            return false;
        }
        if (Class_410.sub_18b(n) == -5 || Class_410.sub_18b(n) == -6 || Class_410.sub_1e4(n) == 5 || Class_410.sub_1e4(n) == 8) {
            int n2 = this.var_258;
            Class_814 class_814 = this;
            this.var_1fc = n2;
            return true;
        }
        if (Class_410.sub_1e4(n) == 1) {
            if (this.var_258 - 1 < 0) {
                this.sub_34c(false);
            } else {
                --this.var_258;
            }
            return true;
        }
        if (Class_410.sub_1e4(n) == 6) {
            if (this.var_258 + 1 >= this.var_1df) {
                this.sub_34c(false);
            } else {
                ++this.var_258;
            }
            return true;
        }
        return false;
    }

    public final void sub_109(Graphics graphics, int n, int n2) {
        this.var_7a.sub_a0(graphics, n + this.sub_130(), n2 + this.sub_147(), this.var_3f3.sub_106());
        int n3 = this.var_7a.sub_8f();
        for (int i = 0; i < this.var_1df; ++i) {
            if (this.sub_1c9() && i == this.var_258) {
                this.var_155[i].var_343 = true;
            }
            int n4 = i == this.var_1fc ? 1 : 0;
            this.var_155[i].sub_32(this.var_c9[n4], 5, (byte)2);
            this.var_155[i].sub_a0(graphics, n + this.sub_130(), n2 + this.sub_147() + n3, this.var_3f3.sub_106());
            n3 += this.var_155[i].sub_8f();
            this.var_155[i].var_343 = false;
        }
    }

    public final void sub_51(int n) {
        this.var_155[this.var_1df] = new Class_19f0((Class_8d4)this, 0, 0, n, Class_410.var_f7);
        this.var_155[this.var_1df].sub_d2(this.sub_235());
        ++this.var_1df;
    }

    public final void sub_d2(byte by) {
        this.var_2ec = by;
        for (by = 0; by < this.var_1df; by = (byte)(by + 1)) {
            this.var_155[by].sub_d2(this.sub_235());
        }
    }

    public final int sub_83() {
        return this.var_1fc;
    }

    public final void sub_d4(int n) {
        this.var_1fc = n;
    }

    public final int sub_106() {
        int n = this.var_7a.sub_dd(this.var_3f3.sub_106());
        return n;
    }

    public final void sub_137(boolean bl, byte by) {
        this.sub_34c(true);
        if (this.var_265) {
            this.var_265 = false;
            return;
        }
        if (by == 5) {
            this.var_258 = 0;
            return;
        }
        if (by == 6) {
            this.var_258 = this.var_1df - 1;
        }
    }

    public final void sub_de(int n) {
        this.var_7a.sub_de(n);
        for (int i = 0; i < this.var_1df; ++i) {
            this.var_155[i].sub_de(n);
        }
    }

    public final int sub_8f() {
        int n = this.var_7a.sub_8f();
        for (int i = 0; i < this.var_1df; ++i) {
            n += this.var_155[i].sub_8f();
        }
        return n;
    }

    public final int sub_176() {
        return 1;
    }

    public final boolean sub_28c(int n, int n2) {
        int n3 = this.var_7a.sub_8f();
        for (int i = 0; i < this.var_1df; ++i) {
            if (this.var_155[i].sub_28c(n, n2 - n3 - this.sub_147())) {
                n2 = this.var_258 = i;
                Class_814 class_814 = this;
                this.var_1fc = n2;
                this.var_265 = true;
                return true;
            }
            n3 += this.var_155[i].sub_8f();
        }
        return false;
    }
}

