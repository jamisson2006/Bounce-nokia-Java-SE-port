import javax.microedition.lcdui.Graphics;

public final class Class_bc extends Class_e06 {
    public Class_bc(int var1, int var2) {
        super(var1, var2);
    }

    public final void sub_3c() {
        super.sub_3c();
        this.var_489 = this.var_637 + 2;
        this.var_617 = this.var_553;
        this.var_637 = this.var_5b5;
    }

    protected final void sub_70(Graphics var1) {
        if (Class_2b1.sub_9db() == 0) {
            Class_410.var_154.sub_668(var1, (long)this.var_183, this.var_3f4 + 7, this.var_489 + 5);
            if (Class_2b1.var_1da == 2) {
                Class_410.var_1ad.sub_668(var1, (long)this.var_1d8, this.var_3f4 + 7, this.var_489 + 15);
            }

            int var2;
            if ((var2 = this.var_1d8 - this.var_183) <= 0) {
                String var5 = "LOST";
                Class_410.var_4fa.sub_46a(var1, var5, (var1.getClipWidth() - Class_410.var_4fa.sub_215(var5)) / 2, 3);
                return;
            }

            var2 /= 1000;
            Class_410.var_29a.sub_42f(var1, ++var2, (this.var_73 - Class_410.var_29a.sub_256(var2)) / 2, 3);
        } else if (Class_2b1.sub_9db() == 1) {
            Class_410.var_154.sub_668(var1, (long)this.var_183, this.var_3f4 + 5, this.var_489 + 7);
            if (Class_2b1.var_1da == 2) {
                Class_410.var_1ad.sub_668(var1, (long)this.var_1d8, this.var_3f4 + 15, this.var_489 + 7);
            }

            int var6;
            if ((var6 = this.var_1d8 - this.var_183) <= 0) {
                String var9 = "LOST";
                Class_410.var_4fa.sub_46a(var1, var9, var1.getClipWidth() - 3, (var1.getClipHeight() - Class_410.var_4fa.sub_215(var9)) / 2);
                return;
            }

            var6 /= 1000;
            Class_410.var_29a.sub_42f(var1, ++var6, var1.getClipWidth() - 3, (var1.getClipHeight() - Class_410.var_29a.sub_256(var6)) / 2);
        } else if (Class_2b1.sub_9db() == 3) {
            Class_410.var_154.sub_668(var1, (long)this.var_183, this.var_3f4 - 20, this.var_489 - 10);
            if (Class_2b1.var_1da == 2) {
                Class_410.var_1ad.sub_668(var1, (long)this.var_1d8, this.var_3f4 - 10, this.var_489 - 10);
            }

            int var10;
            if ((var10 = this.var_1d8 - this.var_183) > 0) {
                var10 /= 1000;
                Class_410.var_29a.sub_42f(var1, ++var10, 3, var1.getClipHeight() - (var1.getClipHeight() - Class_410.var_29a.sub_256(var10)) / 2);
                return;
            }

            String var11 = "LOST";
            Class_410.var_4fa.sub_46a(var1, var11, 3, var1.getClipHeight() - (var1.getClipHeight() - Class_410.var_4fa.sub_215(var11)) / 2);
        }
    }

    protected final void sub_a5(Graphics var1) {
    }
}
