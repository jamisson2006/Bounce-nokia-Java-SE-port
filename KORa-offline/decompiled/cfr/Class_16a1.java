/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class Class_16a1
extends Class_148b {
    public static Class_1204 var_219 = null;
    private int var_223;
    private byte[] var_30a;

    public Class_16a1(Class_14e6 class_14e6, int n) {
        super(class_14e6);
        String cfr_ignored_0 = Class_2b1.var_7c1 + "?a=m";
        this.var_223 = 0;
        this.var_30a = null;
        Class_1022.var_13af = true;
        this.var_223 = n;
        this.var_d1e = true;
    }

    public final void sub_36() {
        var_814 = var_219.sub_583();
        var_7d6 = var_219.sub_5d1();
        this.var_30a = var_219.sub_614();
        var_7d6 = var_219.sub_5d1();
        var_88f = 1;
        var_843 = 0;
    }

    protected final void sub_32b() {
        this.var_359 = new Class_a40(this.var_61, this, new ByteArrayInputStream(this.var_30a));
    }

    protected final void sub_170() {
        this.var_5f3 = new Class_e06(this.var_61.getWidth(), this.var_61.getHeight());
        this.var_5f3.sub_25e(0);
        this.var_5f3.sub_1d4(this.var_2e7.sub_381());
        for (int i = 0; i < this.sub_7b(); ++i) {
            this.var_5f3.sub_1c0(this.var_359.sub_1df(i));
        }
        this.var_5f3.sub_50f(0);
        this.var_5f3.sub_566(this.sub_67());
        this.var_5f3.sub_3e3((byte)0);
        this.var_5f3.sub_25e(var_219.sub_73e());
    }

    protected final void sub_2df() {
        Class_16a1.sub_34b(var_219.sub_54a());
    }

    protected final void sub_2c9() {
        this.var_2e7 = new Class_a04(Class_670.var_15b, var_219.sub_54a());
    }

    public final int sub_32c(int n) {
        if (this.var_223 == 0) {
            return super.sub_32c(n);
        }
        return super.sub_380(n);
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
            graphics.setColor(0x777777);
            this.sub_59(graphics, 0, 171, var_219.sub_73e(), 10, n, n2, n3);
            this.sub_59(graphics, 1, 172, this.sub_32c(0), 10, n, n2, n3);
        }
    }

    private void sub_59(Graphics graphics, int n, int n2, int n3, int n4, int n5, int n6, int n7) {
        n4 = n5 + n7 * n;
        int n8 = (int)(n % 2 == 0 ? -this.var_bbb : this.var_bbb);
        graphics.drawImage(this.var_b8a, n8 + 10, n4, 20);
        n4 = n * n7 + n5 + (n6 - 7) / 2;
        byte[] byArray = Class_410.sub_129(n2);
        Class_410.var_d0.sub_47f(graphics, byArray, graphics.getClipWidth() - 10 - 6 - Class_410.var_d0.sub_277(byArray) + n8, n4);
        n4 = n * n7 + n5 + n6 + (n6 - 7) / 2;
        Class_410.var_d0.sub_668(graphics, n3, graphics.getClipWidth() - 10 - 6 - Class_410.var_d0.sub_6fe(n3) + n8, n4);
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
        this.var_5f3.sub_25e(var_219.sub_73e());
    }

    protected final int sub_109() {
        Class_1022 class_1022 = this.var_359.sub_1df(this.sub_162());
        if (this.var_223 == 0) {
            return class_1022.sub_8a7();
        }
        return class_1022.sub_870();
    }
}

