/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class Class_e3e
extends Class_ae2 {
    private Image var_b9 = null;
    private int var_1a5 = -1;
    private int var_231 = 0;

    private Class_e3e(Class_170 class_8d4, Image image) {
        super((Class_170)class_8d4);
        class_8d4 = this;
        this.var_b9 = image;
    }

    public Class_e3e(Class_170 class_8d4, Image image, int n) {
        this((Class_170)class_8d4, image);
        int n2 = n;
        class_8d4 = this;
        this.var_1a5 = n2;
    }

    public final void sub_109(Graphics graphics, int n, int n2) {
        if (this.var_231 != Class_2b1.sub_a07()) {
            Class_e3e class_e3e = this;
            this.var_b9 = Class_410.sub_282(class_e3e.var_b9, (Class_2b1.sub_a07() - class_e3e.var_231 + 360) % 360);
            class_e3e.var_231 = Class_2b1.sub_a07();
        }
        if (this.sub_7a() && this.var_b9 != null) {
            if (this.var_1a5 >= 0) {
                int n3 = graphics.getClipX();
                int n4 = graphics.getClipY();
                int n5 = graphics.getClipWidth();
                int n6 = graphics.getClipHeight();
                if (Class_2b1.sub_3b()) {
                    n = 0;
                    n2 = 0;
                }
                graphics.clipRect(this.var_f1 + n, this.var_185 + (n2 -= 15), this.var_231 != 0 ? this.var_b9.getWidth() : this.var_b9.getHeight(), this.var_231 != 0 ? this.var_b9.getWidth() : this.var_b9.getHeight());
                if (Class_2b1.sub_9db() == 0) {
                    graphics.drawImage(this.var_b9, this.var_f1 + n - this.var_b9.getHeight() * this.var_1a5, this.var_185 + n2, 20);
                } else if (Class_2b1.sub_9db() == 1) {
                    graphics.drawImage(this.var_b9, this.var_f1 + n + this.var_b9.getWidth(), this.var_185 + n2 - this.var_b9.getWidth() * this.var_1a5, 24);
                } else if (Class_2b1.sub_9db() == 3) {
                    graphics.drawImage(this.var_b9, this.var_f1 + n, this.var_185 + n2 + this.var_b9.getWidth() * this.var_1a5 + this.var_b9.getWidth(), 36);
                }
                graphics.setClip(n3, n4, n5, n6);
                return;
            }
            graphics.drawImage(this.var_b9, this.var_f1 + n, this.var_185 + n2, 20);
        }
    }

    public final void sub_19(byte by, int n) {
        this.sub_d2(by);
    }

    public final void sub_d2(byte by) {
        this.sub_35(by, this.var_1a5 < 0 || this.var_231 != 0 ? this.var_b9.getWidth() : this.var_b9.getHeight(), this.var_231 != 0 ? this.var_b9.getWidth() : this.var_b9.getHeight());
        this.sub_ed(this.var_1a5 < 0 || this.var_231 != 0 ? this.var_b9.getWidth() : this.var_b9.getHeight());
        this.sub_11a(this.var_231 != 0 ? this.var_b9.getWidth() : this.var_b9.getHeight());
    }

    public final int sub_176() {
        return -1;
    }
}

