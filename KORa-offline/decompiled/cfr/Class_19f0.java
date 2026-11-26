/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class Class_19f0
extends Class_594 {
    private Image var_f4 = null;
    private int var_1d0 = 0;
    private byte var_240 = 0;

    public Class_19f0(Class_8d4 class_8d4, int n, int n2, int n3, Class_13d4 class_13d4) {
        super(class_8d4, 0, 0, n3, class_13d4);
    }

    public final void sub_32(Image image, int n, byte by) {
        this.var_f4 = image;
        this.var_1d0 = 5;
        this.var_240 = by;
    }

    public final int sub_106() {
        if (this.var_f4 == null) {
            return this.sub_dd(this.var_3f3.sub_106());
        }
        return this.sub_dd(this.var_3f3.sub_106() - (this.var_1d0 + this.var_f4.getWidth())) + this.var_1d0 + this.var_f4.getWidth();
    }

    public final void sub_a0(Graphics graphics, int n, int n2, int n3) {
        this.sub_253();
        if (this.var_240 == 0) {
            super.sub_a0(graphics, n + this.var_f4.getWidth() + this.var_1d0, n2, n3 - (this.var_f4.getWidth() + this.var_1d0));
            if (Class_2b1.sub_9db() == 0) {
                graphics.drawImage(this.var_f4, n + this.sub_130(), n2 + this.sub_147() + (this.sub_8f() - this.var_f4.getHeight()) / 2 - 1, 20);
                return;
            }
            if (Class_2b1.sub_9db() == 1) {
                graphics.drawImage(this.var_f4, Class_410.var_a97 - (n2 + this.sub_147() + (this.sub_8f() - this.var_f4.getHeight()) / 2 - 1), n + this.sub_130(), 24);
                return;
            }
            if (Class_2b1.sub_9db() == 3) {
                graphics.drawImage(this.var_f4, n2 + this.sub_147() + (this.sub_8f() - this.var_f4.getHeight()) / 2 - 1, graphics.getClipHeight() - (n + this.sub_130()), 36);
                return;
            }
        } else {
            super.sub_a0(graphics, n, n2, n3 - (this.var_f4.getWidth() + this.var_1d0));
            if (Class_2b1.sub_9db() == 0) {
                graphics.drawImage(this.var_f4, n + this.sub_130() + this.sub_106() - this.var_f4.getWidth(), n2 + this.sub_147() + (this.sub_8f() - this.var_f4.getHeight()) / 2 - 1, 20);
                return;
            }
            if (Class_2b1.sub_9db() == 1) {
                graphics.drawImage(this.var_f4, Class_410.var_a97 - (n2 + this.sub_147() + (this.sub_8f() - this.var_f4.getHeight()) / 2 - 1), n + this.sub_130() + this.sub_106() - this.var_f4.getWidth(), 24);
                return;
            }
            if (Class_2b1.sub_9db() == 3) {
                graphics.drawImage(this.var_f4, n2 + this.sub_147() + (this.sub_8f() - this.var_f4.getHeight()) / 2 - 1, graphics.getClipHeight() - (n + this.sub_130() + this.sub_106() - this.var_f4.getWidth()), 36);
            }
        }
    }

    public final boolean sub_28c(int n, int n2) {
        return n2 >= this.sub_147() && n2 < this.sub_147() + this.sub_8f();
    }
}

