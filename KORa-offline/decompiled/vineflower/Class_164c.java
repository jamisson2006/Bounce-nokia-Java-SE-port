import java.io.ByteArrayInputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class Class_164c extends Class_a94 {
    private byte[] var_3b;

    public Class_164c(Class_14e6 var1) {
        super(var1);
        new StringBuffer().append(Class_2b1.var_7c1).append("?a=m").toString();
        this.var_3b = null;
        Class_1022.var_13af = true;
    }

    public final void sub_36() {
        var_814 = Class_16a1.var_219.sub_583();
        var_7d6 = Class_16a1.var_219.sub_5d1();
        this.var_3b = Class_16a1.var_219.sub_614();
        var_7d6 = Class_16a1.var_219.sub_5d1();
        var_88f = 1;
        var_843 = 0;
    }

    protected final void sub_32b() {
        this.var_359 = new Class_a40(this.var_61, this, new ByteArrayInputStream(this.var_3b));
    }

    protected final void sub_2df() {
        sub_34b(Class_16a1.var_219.sub_54a());
    }

    protected final void sub_2c9() {
        this.var_2e7 = new Class_a04(Class_670.var_15b, Class_16a1.var_219.sub_54a());
    }

    protected final void sub_170() {
        this.var_5f3 = new Class_1a72(this.var_61.getWidth(), this.var_61.getHeight());

        for (int var1 = 0; var1 < this.sub_7b(); var1++) {
            this.var_5f3.sub_1c0(this.var_359.sub_1df(var1));
        }

        this.var_5f3.sub_1d4(this.var_2e7.sub_381());
        this.var_5f3.sub_50f(0);
        this.var_5f3.sub_566(this.sub_67());
        this.var_5f3.sub_25e(Class_16a1.var_219.sub_73e());
    }

    public final void sub_1d6(Graphics var1) {
        int var2;
        if ((var2 = 15 * var1.getClipHeight() / 196) > 20) {
            var2 = 20;
        }

        int var3;
        if ((var3 = (Class_2b1.sub_9db() == 0 ? var1.getClipHeight() - (var2 * 4 << 1) - this.var_599 : var1.getClipWidth() - (var2 * 4 << 1)) / 7) > 30) {
            var3 = 30;
        }

        int var4 = var2 * 2 + var3;
        if (this.var_b8a == null) {
            this.var_b8a = Image.createImage(var1.getClipWidth() - 20, var2 * 2);
            Graphics var5;
            Class_410.sub_2cf(var5 = this.var_b8a.getGraphics(), 0, 0, var1.getClipWidth() - 20, var2 << 1, 5592405, 10066329, true);
            var5.setColor(10066329);
            var5.fillRect(0, var2, var1.getClipWidth() - 20 - 1, var2);
            var5.setColor(7829367);
            var5.drawRect(0, 0, var1.getClipWidth() - 20 - 1, (var2 << 1) - 1);
        }

        if (Class_2b1.sub_9db() == 0) {
            int var7 = this.sub_2a8();
            int var6 = this.sub_2e6();
            var1.setColor(7829367);
            this.sub_1eb(var1, 0, 171, Class_16a1.var_219.sub_73e(), 10, var3, var2, var4);
            this.sub_1eb(var1, 1, 172, var7, 10, var3, var2, var4);
            this.sub_1eb(var1, 2, 68, var6, 10, var3, var2, var4);
        }
    }

    protected final void sub_23f(Graphics var1) {
    }

    public final void sub_1ef(int var1) {
        if (var_3ab == 22) {
            var_3ab = 24;
        } else {
            super.sub_1ef(var1);
        }
    }

    protected final void sub_22() {
        this.var_5f3.sub_25e(Class_16a1.var_219.sub_73e());
    }
}
