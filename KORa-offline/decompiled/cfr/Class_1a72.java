/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class Class_1a72
extends Class_e06 {
    public Class_1a72(int n, int n2) {
        super(n, n2);
    }

    public final void sub_3c() {
        super.sub_3c();
        if (Class_2b1.sub_9db() == 0) {
            this.var_3f4 = 5;
            this.var_489 = 30;
            return;
        }
        if (Class_2b1.sub_9db() == 1) {
            this.var_3f4 = this.var_73 - 30;
            this.var_489 = 5;
            return;
        }
        if (Class_2b1.sub_9db() == 3) {
            this.var_3f4 = 30;
            this.var_489 = this.var_104 - 5;
        }
    }

    protected final void sub_70(Graphics graphics) {
        if (Class_2b1.sub_9db() == 0) {
            Class_410.var_154.sub_42f(graphics, this.var_183, this.var_3f4 + 7, this.var_489 + 5);
            if (Class_2b1.var_1da == 2) {
                Class_410.var_1ad.sub_42f(graphics, this.var_1d8, this.var_3f4 + 7, this.var_489 + 15);
                return;
            }
        } else if (Class_2b1.sub_9db() == 1) {
            Class_410.var_154.sub_42f(graphics, this.var_183, this.var_3f4 - 5, this.var_489 + 7);
            if (Class_2b1.var_1da == 2) {
                Class_410.var_1ad.sub_42f(graphics, this.var_1d8, this.var_3f4 - 15, this.var_489 + 7);
                return;
            }
        } else if (Class_2b1.sub_9db() == 3) {
            Class_410.var_154.sub_42f(graphics, this.var_183, this.var_3f4 + 5, this.var_489 - 7);
            if (Class_2b1.var_1da == 2) {
                Class_410.var_1ad.sub_42f(graphics, this.var_1d8, this.var_3f4 + 15, this.var_489 - 7);
            }
        }
    }

    protected final void sub_a5(Graphics graphics) {
    }

    protected final void sub_43b(Graphics graphics) {
    }

    protected final void sub_5b1(Graphics graphics) {
        if (Class_2b1.sub_9db() == 0) {
            if (this.var_8fc > 0) {
                Class_410.var_29a.sub_42f(graphics, this.var_8fc, graphics.getClipWidth() - Class_410.var_29a.sub_256(this.var_8fc) - 45, 10);
                return;
            }
            if (this.var_8fc < 0) {
                Class_410.var_2f9.sub_42f(graphics, -this.var_8fc, graphics.getClipWidth() - Class_410.var_2f9.sub_256(-this.var_8fc) - 45, 10);
                return;
            }
        } else if (Class_2b1.sub_9db() == 1) {
            if (this.var_8fc > 0) {
                Class_410.var_29a.sub_42f(graphics, this.var_8fc, graphics.getClipWidth() - 10, graphics.getClipHeight() - Class_410.var_29a.sub_256(this.var_8fc) - 10);
                return;
            }
            if (this.var_8fc < 0) {
                Class_410.var_2f9.sub_42f(graphics, -this.var_8fc, graphics.getClipWidth() - 10, graphics.getClipHeight() - Class_410.var_2f9.sub_256(-this.var_8fc) - 10);
                return;
            }
        } else if (Class_2b1.sub_9db() == 3) {
            if (this.var_8fc > 0) {
                Class_410.var_29a.sub_42f(graphics, this.var_8fc, 10, Class_410.var_29a.sub_256(this.var_8fc) + 10);
                return;
            }
            if (this.var_8fc < 0) {
                Class_410.var_2f9.sub_42f(graphics, -this.var_8fc, 10, Class_410.var_2f9.sub_256(-this.var_8fc) + 10);
            }
        }
    }
}

