import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class Class_19f0 extends Class_594 {
    private Image var_f4 = null;
    private int var_1d0 = 0;
    private byte var_240 = 0;

    public Class_19f0(Class_8d4 var1, int var2, int var3, int var4, Class_13d4 var5) {
        super(var1, 0, 0, var4, var5);
    }

    public final void sub_32(Image var1, int var2, byte var3) {
        this.var_f4 = var1;
        this.var_1d0 = 5;
        this.var_240 = var3;
    }

    public final int sub_106() {
        return this.var_f4 == null
            ? this.sub_dd(this.var_3f3.sub_106())
            : this.sub_dd(this.var_3f3.sub_106() - (this.var_1d0 + this.var_f4.getWidth())) + this.var_1d0 + this.var_f4.getWidth();
    }

    public final void sub_a0(Graphics var1, int var2, int var3, int var4) {
        this.sub_253();
        if (this.var_240 == 0) {
            super.sub_a0(var1, var2 + this.var_f4.getWidth() + this.var_1d0, var3, var4 - (this.var_f4.getWidth() + this.var_1d0));
            if (Class_2b1.sub_9db() == 0) {
                var1.drawImage(this.var_f4, var2 + this.sub_130(), var3 + this.sub_147() + (this.sub_8f() - this.var_f4.getHeight()) / 2 - 1, 20);
                return;
            }

            if (Class_2b1.sub_9db() == 1) {
                var1.drawImage(
                    this.var_f4, Class_410.var_a97 - (var3 + this.sub_147() + (this.sub_8f() - this.var_f4.getHeight()) / 2 - 1), var2 + this.sub_130(), 24
                );
                return;
            }

            if (Class_2b1.sub_9db() == 3) {
                var1.drawImage(
                    this.var_f4, var3 + this.sub_147() + (this.sub_8f() - this.var_f4.getHeight()) / 2 - 1, var1.getClipHeight() - (var2 + this.sub_130()), 36
                );
                return;
            }
        } else {
            super.sub_a0(var1, var2, var3, var4 - (this.var_f4.getWidth() + this.var_1d0));
            if (Class_2b1.sub_9db() == 0) {
                var1.drawImage(
                    this.var_f4,
                    var2 + this.sub_130() + this.sub_106() - this.var_f4.getWidth(),
                    var3 + this.sub_147() + (this.sub_8f() - this.var_f4.getHeight()) / 2 - 1,
                    20
                );
                return;
            }

            if (Class_2b1.sub_9db() == 1) {
                var1.drawImage(
                    this.var_f4,
                    Class_410.var_a97 - (var3 + this.sub_147() + (this.sub_8f() - this.var_f4.getHeight()) / 2 - 1),
                    var2 + this.sub_130() + this.sub_106() - this.var_f4.getWidth(),
                    24
                );
                return;
            }

            if (Class_2b1.sub_9db() == 3) {
                var1.drawImage(
                    this.var_f4,
                    var3 + this.sub_147() + (this.sub_8f() - this.var_f4.getHeight()) / 2 - 1,
                    var1.getClipHeight() - (var2 + this.sub_130() + this.sub_106() - this.var_f4.getWidth()),
                    36
                );
            }
        }
    }

    public final boolean sub_28c(int var1, int var2) {
        return var2 >= this.sub_147() && var2 < this.sub_147() + this.sub_8f();
    }
}
