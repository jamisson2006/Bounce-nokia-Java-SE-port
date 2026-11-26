import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class Class_e3e extends Class_ae2 {
    private Image var_b9 = null;
    private int var_1a5 = -1;
    private int var_231 = 0;

    private Class_e3e(Class_170 var1, Image var2) {
        super(var1);
        this.var_b9 = var2;
    }

    public Class_e3e(Class_170 var1, Image var2, int var3) {
        this(var1, var2);
        this.var_1a5 = var3;
    }

    public final void sub_109(Graphics var1, int var2, int var3) {
        if (this.var_231 != Class_2b1.sub_a07()) {
            this.var_b9 = Class_410.sub_282(this.var_b9, (Class_2b1.sub_a07() - this.var_231 + 360) % 360);
            this.var_231 = Class_2b1.sub_a07();
        }

        if (this.sub_7a() && this.var_b9 != null) {
            if (this.var_1a5 >= 0) {
                int var4 = var1.getClipX();
                int var5 = var1.getClipY();
                int var6 = var1.getClipWidth();
                int var7 = var1.getClipHeight();
                if (Class_2b1.sub_3b()) {
                    var2 = 0;
                    var3 = 0;
                }

                var3 -= 15;
                var1.clipRect(
                    this.var_f1 + var2,
                    this.var_185 + var3,
                    this.var_231 != 0 ? this.var_b9.getWidth() : this.var_b9.getHeight(),
                    this.var_231 != 0 ? this.var_b9.getWidth() : this.var_b9.getHeight()
                );
                if (Class_2b1.sub_9db() == 0) {
                    var1.drawImage(this.var_b9, this.var_f1 + var2 - this.var_b9.getHeight() * this.var_1a5, this.var_185 + var3, 20);
                } else if (Class_2b1.sub_9db() == 1) {
                    var1.drawImage(this.var_b9, this.var_f1 + var2 + this.var_b9.getWidth(), this.var_185 + var3 - this.var_b9.getWidth() * this.var_1a5, 24);
                } else if (Class_2b1.sub_9db() == 3) {
                    var1.drawImage(this.var_b9, this.var_f1 + var2, this.var_185 + var3 + this.var_b9.getWidth() * this.var_1a5 + this.var_b9.getWidth(), 36);
                }

                var1.setClip(var4, var5, var6, var7);
                return;
            }

            var1.drawImage(this.var_b9, this.var_f1 + var2, this.var_185 + var3, 20);
        }
    }

    public final void sub_19(byte var1, int var2) {
        this.sub_d2(var1);
    }

    public final void sub_d2(byte var1) {
        this.sub_35(
            var1,
            this.var_1a5 >= 0 && this.var_231 == 0 ? this.var_b9.getHeight() : this.var_b9.getWidth(),
            this.var_231 != 0 ? this.var_b9.getWidth() : this.var_b9.getHeight()
        );
        this.sub_ed(this.var_1a5 >= 0 && this.var_231 == 0 ? this.var_b9.getHeight() : this.var_b9.getWidth());
        this.sub_11a(this.var_231 != 0 ? this.var_b9.getWidth() : this.var_b9.getHeight());
    }

    public final int sub_176() {
        return -1;
    }
}
