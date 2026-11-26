/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class Class_bc
extends Class_e06 {
    public Class_bc(int n, int n2) {
        super(n, n2);
    }

    public final void sub_3c() {
        super.sub_3c();
        this.var_489 = this.var_637 + 2;
        this.var_617 = this.var_553;
        this.var_637 = this.var_5b5;
    }

    /*
     * Enabled aggressive block sorting
     */
    protected final void sub_70(Graphics graphics) {
        int n;
        if (Class_2b1.sub_9db() == 0) {
            int n2;
            Class_410.var_154.sub_668(graphics, this.var_183, this.var_3f4 + 7, this.var_489 + 5);
            if (Class_2b1.var_1da == 2) {
                Class_410.var_1ad.sub_668(graphics, this.var_1d8, this.var_3f4 + 7, this.var_489 + 15);
            }
            if ((n2 = this.var_1d8 - this.var_183) > 0) {
                n2 /= 1000;
                Class_410.var_29a.sub_42f(graphics, ++n2, (this.var_73 - Class_410.var_29a.sub_256(n2)) / 2, 3);
                return;
            }
            String string = "LOST";
            Class_410.var_4fa.sub_46a(graphics, string, (graphics.getClipWidth() - Class_410.var_4fa.sub_215(string)) / 2, 3);
            return;
        }
        if (Class_2b1.sub_9db() == 1) {
            int n3;
            Class_410.var_154.sub_668(graphics, this.var_183, this.var_3f4 + 5, this.var_489 + 7);
            if (Class_2b1.var_1da == 2) {
                Class_410.var_1ad.sub_668(graphics, this.var_1d8, this.var_3f4 + 15, this.var_489 + 7);
            }
            if ((n3 = this.var_1d8 - this.var_183) > 0) {
                n3 /= 1000;
                Class_410.var_29a.sub_42f(graphics, ++n3, graphics.getClipWidth() - 3, (graphics.getClipHeight() - Class_410.var_29a.sub_256(n3)) / 2);
                return;
            }
            String string = "LOST";
            Class_410.var_4fa.sub_46a(graphics, string, graphics.getClipWidth() - 3, (graphics.getClipHeight() - Class_410.var_4fa.sub_215(string)) / 2);
            return;
        }
        if (Class_2b1.sub_9db() != 3) return;
        Class_410.var_154.sub_668(graphics, this.var_183, this.var_3f4 - 20, this.var_489 - 10);
        if (Class_2b1.var_1da == 2) {
            Class_410.var_1ad.sub_668(graphics, this.var_1d8, this.var_3f4 - 10, this.var_489 - 10);
        }
        if ((n = this.var_1d8 - this.var_183) > 0) {
            n /= 1000;
            Class_410.var_29a.sub_42f(graphics, ++n, 3, graphics.getClipHeight() - (graphics.getClipHeight() - Class_410.var_29a.sub_256(n)) / 2);
            return;
        }
        String string = "LOST";
        Class_410.var_4fa.sub_46a(graphics, string, 3, graphics.getClipHeight() - (graphics.getClipHeight() - Class_410.var_4fa.sub_215(string)) / 2);
    }

    protected final void sub_a5(Graphics graphics) {
    }
}

