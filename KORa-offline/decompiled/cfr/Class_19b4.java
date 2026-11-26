/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class Class_19b4
extends Class_148b {
    protected int var_11;
    protected int var_fd = 0;

    public Class_19b4() {
        this.var_d91 = 93;
        Class_1022.var_13af = false;
    }

    public Class_19b4(Class_14e6 class_14e6) {
        super(class_14e6);
        this.var_caa = 39;
        Class_1022.var_13af = false;
    }

    public void sub_36() {
        InputStream inputStream = Class_869.sub_2a(var_9bc);
        inputStream.skip(var_69c);
        var_7d6 = Class_6fa.sub_8a(inputStream);
        var_934 = Class_6fa.sub_8a(inputStream) > 0;
        var_814 = Class_6fa.sub_8a(inputStream);
        if (var_814 > 1) {
            this.var_ddc = true;
        }
        if (var_723 == -10) {
            var_723 = Class_6fa.sub_8a(inputStream);
        } else {
            Class_6fa.sub_8a(inputStream);
        }
        float f = 1.0f;
        if (var_723 >= 50) {
            if (Class_2b1.sub_2d5() == 0) {
                f = 0.9f;
            }
            if (Class_2b1.sub_2d5() == 2) {
                f = 0.85f;
            }
            this.var_ddc = false;
            this.var_11 = (int)((float)Class_6fa.sub_ec(inputStream) / f) + 5000;
        } else {
            if (Class_2b1.sub_2d5() == 0) {
                f = 0.85f;
            }
            if (Class_2b1.sub_2d5() == 2) {
                f = 0.6f;
            }
            this.var_11 = (int)((float)Class_6fa.sub_ec(inputStream) / f / 1000.0f) * 1000;
        }
        if (var_775.compareTo("8a.map") == 0) {
            var_7d6 = 3;
            this.var_11 = (int)((float)this.var_11 / 1.4f);
        }
        var_843 = 0;
        this.var_fd = 0;
        inputStream.close();
    }

    protected final void sub_170() {
        this.var_5f3 = new Class_bc(this.var_61.getWidth(), this.var_61.getHeight());
        this.var_5f3.sub_1d4(this.var_2e7.sub_381());
        for (int i = 0; i < this.sub_7b(); ++i) {
            this.var_5f3.sub_1c0(this.var_359.sub_1df(i));
        }
        this.var_5f3.sub_50f(0);
        this.var_5f3.sub_566(this.sub_67());
        this.var_5f3.sub_3e3((byte)0);
        this.var_5f3.sub_25e(this.var_11);
    }

    public final void sub_b6(Graphics graphics, Image image) {
        int n = 14 + image.getHeight() + 5;
        if (n < 115) {
            n = 115;
        }
        int n2 = (graphics.getClipWidth() - 228) / 2;
        int n3 = (graphics.getClipHeight() - n) / 2;
        graphics.setColor(0);
        graphics.fillRect(n2 + 2, n3 + 2, 228, n);
        graphics.setColor(0xDDDDDD);
        graphics.fillRect(n2, n3, 228, n);
        graphics.setColor(0x444444);
        graphics.fillRect(n2, n3, 228, 20);
        byte[] byArray = Class_410.sub_129(this.var_d91);
        Class_410.var_415.sub_47f(graphics, byArray, n2 + 228 - Class_410.var_3b9.sub_277(byArray) - 5, (n3 += 3) - 1);
        int n4 = n3 + 25;
        graphics.drawImage(image, n2 + 228 - image.getWidth() - 3 - 5, n4, 20);
        byte[] byArray2 = Class_410.sub_129(58);
        int n5 = Class_410.var_3b9.sub_277(byArray2);
        int n6 = Class_410.var_3b9.sub_256(var_423) + 1;
        Class_410.var_3b9.sub_47f(graphics, byArray2, n2 += 10, n3 += 21);
        Class_410.var_3b9.sub_42f(graphics, var_423, n2 + n5 + 10, n3);
        Class_410.var_3b9.sub_47f(graphics, Class_410.sub_129(59), n2 + n5 + n6 + 10, n3);
        byArray2 = Class_410.sub_129(57);
        Class_410.var_3b9.sub_47f(graphics, byArray2, n2, n3 += Class_410.var_3b9.sub_54e() + 5);
        Class_410.var_3b9.sub_42f(graphics, var_814, n2 + n5 + 10, n3);
        byArray2 = Class_410.sub_129(165);
        Class_410.var_3b9.sub_47f(graphics, byArray2, n2, n3 += Class_410.var_3b9.sub_54e() + 5);
        Class_410.var_3b9.sub_47f(graphics, Class_410.sub_129(76 + var_7d6), n2 + n5 + 10, n3);
        byArray2 = Class_410.sub_129(94);
        Class_410.var_3b9.sub_47f(graphics, byArray2, n2, n3 += Class_410.var_3b9.sub_54e() + 5);
        n6 = Class_410.var_3b9.sub_256(this.var_11 / 1000) + 3;
        Class_410.var_3b9.sub_42f(graphics, this.var_11 / 1000, n2 + n5 + 10, n3);
        Class_410.var_3b9.sub_47f(graphics, Class_410.sub_129(195), n2 + n5 + n6 + 10, n3);
    }

    public final void sub_1d6(Graphics graphics) {
        Graphics graphics2;
        int n;
        int n2 = 30;
        if (Class_410.var_aa9 <= 240) {
            n2 = 23;
        }
        if ((n = (Class_2b1.sub_9fc() == 0 ? graphics.getClipHeight() - (n2 * 4 << 1) - this.var_599 : graphics.getClipWidth() - (n2 * 4 << 1)) / 7) > 30) {
            n = 30;
        }
        int n3 = n2 * 2 + n;
        if (Class_2b1.sub_9fc() % 2 == 1 && (this.var_baf == null || this.var_baf.getWidth() < Class_410.var_a97 - 20)) {
            this.var_baf = Image.createImage((int)(graphics.getClipWidth() - 20), (int)(n2 * 2));
        }
        if (this.var_b8a == null || this.var_b8a.getWidth() != graphics.getClipWidth() - 20) {
            this.var_b8a = Image.createImage((int)(graphics.getClipWidth() - 20), (int)(n2 * 2));
            graphics2 = this.var_b8a.getGraphics();
            Class_410.sub_2cf(graphics2, 0, 0, graphics.getClipWidth() - 20, n2 << 1, 0x555555, 0x999999, true);
            graphics2.setColor(0x999999);
            graphics2.fillRect(0, n2, graphics.getClipWidth() - 20 - 1, n2);
            graphics2.setColor(0x777777);
            graphics2.drawRect(0, 0, graphics.getClipWidth() - 20 - 1, (n2 << 1) - 1);
        }
        graphics.setColor(0x777777);
        this.sub_1bf(graphics);
        if (Class_2b1.sub_9fc() == 0) {
            this.sub_a(graphics, 1, 94, this.var_11, 10, n, n2, n3);
            this.sub_a(graphics, 2, 95, this.sub_2e6(), 10, n, n2, n3);
            int n4 = this.sub_2e6();
            if (var_8dd != 0 && n4 > var_8dd) {
                n4 = var_8dd;
            }
            this.sub_a(graphics, 3, 96, n4, 10, n, n2, n3);
            return;
        }
        graphics2 = this.var_baf.getGraphics();
        this.sub_a(graphics2, 0, 94, this.var_11, 0, 0, n2, n3);
        graphics.drawRegion(this.var_baf, 0, 0, this.var_baf.getWidth(), this.var_baf.getHeight(), 5, graphics.getClipWidth() - (n + n3) - this.var_baf.getHeight(), (graphics.getClipHeight() - this.var_baf.getWidth()) / 2, 20);
        this.sub_a(graphics2, 0, 95, this.sub_2e6(), 0, 0, n2, n3);
        graphics.drawRegion(this.var_baf, 0, 0, this.var_baf.getWidth(), this.var_baf.getHeight(), 5, graphics.getClipWidth() - (n + (n3 << 1)) - this.var_baf.getHeight(), (graphics.getClipHeight() - this.var_baf.getWidth()) / 2, 20);
        int n5 = this.sub_2e6();
        if (var_8dd != 0 && n5 > var_8dd) {
            n5 = var_8dd;
        }
        this.sub_a(graphics2, 0, 96, n5, 0, 0, n2, n3);
        graphics.drawRegion(this.var_baf, 0, 0, this.var_baf.getWidth(), this.var_baf.getHeight(), 5, graphics.getClipWidth() - (n + n3 * 3) - this.var_baf.getHeight(), (graphics.getClipHeight() - this.var_baf.getWidth()) / 2, 20);
    }

    private void sub_a(Graphics graphics, int n, int n2, int n3, int n4, int n5, int n6, int n7) {
        int n8 = n5 + n7 * n;
        int n9 = (int)(n % 2 == 0 ? -this.var_bbb : this.var_bbb);
        graphics.drawImage(this.var_b8a, n4, n8, 20);
        n8 = n * n7 + n5 + (n6 - 7) / 2;
        byte[] byArray = Class_410.sub_129(n2);
        Class_410.var_f7.sub_47f(graphics, byArray, graphics.getClipWidth() - n4 - 6 - Class_410.var_f7.sub_277(byArray) + n9, n8 - 8 + 1);
        n8 = n * n7 + n5 + n6 + (n6 - 7) / 2;
        Class_410.var_f7.sub_668(graphics, n3, graphics.getClipWidth() - n4 - 6 - Class_410.var_f7.sub_6fe(n3) + n9, n8 - 8 + 1);
    }

    public final boolean sub_255() {
        return this.sub_2e6() <= this.var_11;
    }

    public final int sub_2a8() {
        return 0;
    }

    public final int sub_32c(int n) {
        return 0;
    }

    protected final void sub_22() {
        this.var_5f3.sub_25e(this.var_11);
    }

    public final void sub_83(float f) {
        super.sub_83(f);
        this.sub_a4();
    }

    protected void sub_a4() {
        if (this.var_359.sub_1df(0).sub_93f() > this.var_fd) {
            if (this.sub_255()) {
                this.var_359.sub_1df(0).sub_a0a();
                return;
            }
            this.var_fd = this.var_359.sub_1df(0).sub_93f();
        }
    }

    public int sub_2e6() {
        int n = super.sub_2e6();
        if (n == 0) {
            n = super.sub_2a8();
        }
        return n;
    }
}

