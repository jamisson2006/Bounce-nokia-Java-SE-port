/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class Class_164c
extends Class_a94 {
    private byte[] var_3b;

    public Class_164c(Class_14e6 class_14e6) {
        super(class_14e6);
        String cfr_ignored_0 = Class_2b1.var_7c1 + "?a=m";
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
        Class_164c.sub_34b(Class_16a1.var_219.sub_54a());
    }

    protected final void sub_2c9() {
        this.var_2e7 = new Class_a04(Class_670.var_15b, Class_16a1.var_219.sub_54a());
    }

    protected final void sub_170() {
        this.var_5f3 = new Class_1a72(this.var_61.getWidth(), this.var_61.getHeight());
        for (int i = 0; i < this.sub_7b(); ++i) {
            this.var_5f3.sub_1c0(this.var_359.sub_1df(i));
        }
        this.var_5f3.sub_1d4(this.var_2e7.sub_381());
        this.var_5f3.sub_50f(0);
        this.var_5f3.sub_566(this.sub_67());
        this.var_5f3.sub_25e(Class_16a1.var_219.sub_73e());
    }

    public final void sub_1d6(Graphics graphics) {
        int n;
        int n2 = 15 * graphics.getClipHeight() / 196;
        if (n2 > 20) {
            n2 = 20;
        }
        if ((n = (Class_2b1.sub_9db() == 0 ? graphics.getClipHeight() - (n2 * 4 << 1) - this.var_599 : graphics.getClipWidth() - (n2 * 4 << 1)) / 7) > 30) {
            n = 30;
        }
        int n3 = n2 * 2 + n;
        if (this.var_b8a == null) {
            this.var_b8a = Image.createImage((int)(graphics.getClipWidth() - 20), (int)(n2 * 2));
            Graphics graphics2 = this.var_b8a.getGraphics();
            Class_410.sub_2cf(graphics2, 0, 0, graphics.getClipWidth() - 20, n2 << 1, 0x555555, 0x999999, true);
            graphics2.setColor(0x999999);
            graphics2.fillRect(0, n2, graphics.getClipWidth() - 20 - 1, n2);
            graphics2.setColor(0x777777);
            graphics2.drawRect(0, 0, graphics.getClipWidth() - 20 - 1, (n2 << 1) - 1);
        }
        if (Class_2b1.sub_9db() == 0) {
            int n4 = this.sub_2a8();
            int n5 = this.sub_2e6();
            graphics.setColor(0x777777);
            this.sub_1eb(graphics, 0, 171, Class_16a1.var_219.sub_73e(), 10, n, n2, n3);
            this.sub_1eb(graphics, 1, 172, n4, 10, n, n2, n3);
            this.sub_1eb(graphics, 2, 68, n5, 10, n, n2, n3);
        }
    }

    protected final void sub_23f(Graphics graphics) {
    }

    public final void sub_1ef(int n) {
        if (var_3ab == 22) {
            var_3ab = (byte)24;
            return;
        }
        super.sub_1ef(n);
    }

    protected final void sub_22() {
        this.var_5f3.sub_25e(Class_16a1.var_219.sub_73e());
    }
}

