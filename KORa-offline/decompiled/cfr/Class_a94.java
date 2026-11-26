/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class Class_a94
extends Class_14d3 {
    private float var_42 = 0.0f;
    private float var_76 = 0.0f;
    private boolean var_98 = true;
    private float var_d2 = 0.0f;
    private float var_112 = 0.0f;
    private float var_11e = 0.0f;
    private int var_175 = 0;
    private float var_1c7 = 1.0f;
    private float var_1f9 = 0.0f;
    private int var_22a = 5000;

    public Class_a94() {
        this.var_d91 = 66;
        Class_1022.var_13af = false;
        var_f30 = 4;
    }

    public Class_a94(Class_14e6 class_14e6) {
        this.var_61 = class_14e6;
        var_9e5 = false;
        Class_1022.var_13af = false;
    }

    public final void sub_42d() {
        this.var_d78 = true;
        if (!var_9e5) {
            try {
                this.sub_36();
            }
            catch (IOException iOException) {}
            var_9e5 = true;
        }
        this.var_2d1 = var_775;
        this.var_22a = var_7bd;
        this.var_100 = var_814;
        this.var_1e7 = 1;
        this.var_222 = new String[this.var_1e7];
        if (var_723 < 50) {
            this.var_222[0] = Class_654.var_b[var_723];
        }
        this.var_259 = new int[this.var_1e7];
        this.var_508 = new int[this.var_1e7];
        for (int i = 0; i < this.var_1e7; ++i) {
            this.var_259[i] = i;
            this.var_508[i] = i;
        }
        this.var_caa = 45;
    }

    public void sub_36() {
        InputStream inputStream = Class_869.sub_2a(var_9bc);
        inputStream.skip(var_69c);
        var_7d6 = Class_6fa.sub_8a(inputStream);
        var_934 = Class_6fa.sub_8a(inputStream) > 0;
        var_814 = Class_6fa.sub_8a(inputStream);
        if (var_723 == -10) {
            var_723 = Class_6fa.sub_8a(inputStream);
        } else {
            Class_6fa.sub_8a(inputStream);
        }
        float f = 1.0f;
        if (var_723 >= 50) {
            if (Class_2b1.sub_2d5() == 0) {
                f = 0.5f;
            }
            if (Class_2b1.sub_2d5() == 2) {
                f = 0.3f;
            }
            if ((var_7bd = (int)((float)Class_6fa.sub_ec(inputStream) * f)) > 100000) {
                var_7bd = 120000;
                if (Class_2b1.sub_2d5() == 0) {
                    var_7bd = 80000;
                }
                if (Class_2b1.sub_2d5() == 0) {
                    var_7bd = 50000;
                }
            }
        } else {
            if (Class_2b1.sub_2d5() == 0) {
                f = 0.7f;
            }
            if (Class_2b1.sub_2d5() == 2) {
                f = 0.5f;
            }
            var_7bd = (int)((float)Class_6fa.sub_ec(inputStream) * f / 1000.0f) * 1000;
        }
        var_843 = 0;
        inputStream.close();
    }

    public final void sub_3e() {
    }

    public final void sub_83(float f) {
    }

    public final void sub_b6(Graphics graphics, Image image) {
        int n = 14 + image.getHeight() + 4;
        if (n < 120) {
            n = 120;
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
        byArray2 = Class_410.sub_129(90);
        Class_410.var_3b9.sub_47f(graphics, byArray2, n2, n3 += Class_410.var_3b9.sub_54e() + 5);
        Class_410.var_3b9.sub_42f(graphics, var_7bd, n2 + n5 + 10, n3);
    }

    protected void sub_170() {
        this.var_5f3 = new Class_1a72(this.var_61.getWidth(), this.var_61.getHeight());
        this.var_5f3.sub_25e(this.var_22a);
        for (int i = 0; i < this.sub_7b(); ++i) {
            this.var_5f3.sub_1c0(this.var_359.sub_1df(i));
        }
        this.var_5f3.sub_1d4(this.var_2e7.sub_381());
        this.var_5f3.sub_50f(0);
        this.var_5f3.sub_566(this.sub_67());
        this.var_5f3.sub_3e3((byte)0);
    }

    protected final void sub_180(Graphics graphics) {
        Class_1022 class_1022 = this.var_359.sub_1df(this.sub_162());
        this.var_5f3.sub_50f(class_1022.sub_93f());
        this.var_5f3.sub_244(class_1022.sub_870());
        this.var_5f3.sub_30e(this.var_359.sub_f7());
        this.var_5f3.sub_358((int)(class_1022.sub_63b().sub_6a7() * 100.0f));
        this.var_5f3.sub_377((int)(class_1022.sub_63b().sub_6a7() / class_1022.sub_b6().sub_b0() * 100.0f));
        this.var_5f3.sub_207((int)(this.var_d2 * 1000.0f));
        if (this.var_11e > 0.0f) {
            int n = this.var_175 - 100;
            if (n > 0) {
                this.var_5f3.sub_58a(-n);
            }
        } else if (this.var_98) {
            int n = (int)(this.var_42 * 1000.0f) - 100;
            if (n > 0) {
                this.var_5f3.sub_58a(n);
            }
        } else {
            this.var_5f3.sub_58a(0);
        }
        this.var_5f3.sub_4f2(graphics);
    }

    public final void sub_2f1(float f) {
        super.sub_2f1(f);
        if (var_3ab <= 21) {
            return;
        }
        Class_1022 class_1022 = this.var_359.sub_1df(this.sub_162());
        if (this.var_11e > 0.0f) {
            this.var_11e -= f;
            if (this.var_11e < 0.0f) {
                this.var_11e = 0.0f;
                this.var_175 = 0;
                this.var_1c7 = 1.0f;
            }
        }
        if (this.var_98 && this.var_359.sub_187()) {
            this.var_98 = false;
            if (this.var_175 < (int)(this.var_42 * 1000.0f)) {
                this.var_175 = (int)(this.var_42 * 1000.0f);
                this.var_11e = 0.6f;
            }
            this.var_42 = 0.0f;
            this.var_1c7 = 1.0f;
        }
        if (var_3ab < 26 && class_1022.sub_63b().sub_6a7() > 0.3f && Math.abs(class_1022.sub_63b().sub_40()) > 0.2f && class_1022.sub_914() > this.var_112) {
            this.var_98 = true;
            this.var_76 = 0.0f;
            this.var_1c7 += f / 10.0f;
            this.var_42 += f * class_1022.sub_63b().sub_6a7() * Math.abs(class_1022.sub_63b().sub_40()) * this.var_1c7;
        } else if (this.var_98) {
            this.var_76 += f;
            if (this.var_76 > 1.5f || var_3ab >= 26) {
                if (this.var_42 > 0.1f) {
                    if (this.var_42 - 0.1f > this.var_1f9) {
                        this.var_1f9 = this.var_42 - 0.1f;
                    }
                    this.var_d2 += this.var_42 - 0.1f;
                }
                this.var_98 = false;
                this.var_42 = 0.0f;
                this.var_1c7 = 1.0f;
            }
        }
        if (class_1022.sub_914() > this.var_112) {
            this.var_112 = class_1022.sub_914();
        }
    }

    public void sub_1d6(Graphics graphics) {
        int n;
        int n2 = 30;
        if (Class_410.var_aa9 <= 240) {
            n2 = 23;
        }
        if ((n = (Class_2b1.sub_9fc() == 0 ? graphics.getClipHeight() - (n2 * 4 << 1) - this.var_599 : graphics.getClipWidth() - (n2 * 4 << 1)) / 7) > 20) {
            n = 20;
        }
        int n3 = n2 * 2 + n;
        if (Class_2b1.sub_9fc() % 2 == 1 && (this.var_baf == null || this.var_baf.getWidth() < Class_410.var_a97 - 20)) {
            this.var_baf = Image.createImage((int)(graphics.getClipWidth() - 20), (int)(n2 * 2));
        }
        if (this.var_b8a == null || this.var_b8a.getWidth() != graphics.getClipWidth() - 20) {
            this.var_b8a = Image.createImage((int)(graphics.getClipWidth() - 20), (int)(n2 * 2));
            Graphics graphics2 = this.var_b8a.getGraphics();
            Class_410.sub_2cf(graphics2, 0, 0, graphics.getClipWidth() - 20, n2 << 1, 0x555555, 0x999999, true);
            graphics2.setColor(0x999999);
            graphics2.fillRect(0, n2, graphics.getClipWidth() - 20 - 1, n2);
            graphics2.setColor(0x777777);
            graphics2.drawRect(0, 0, graphics.getClipWidth() - 20 - 1, (n2 << 1) - 1);
        }
        int n4 = this.sub_2a8();
        int n5 = this.sub_2e6();
        graphics.setColor(0x777777);
        this.sub_1bf(graphics);
        if (Class_2b1.sub_9fc() == 0) {
            this.sub_1eb(graphics, 1, 69, this.var_22a, 10, n, n2, n3);
            this.sub_1eb(graphics, 2, 67, n4, 10, n, n2, n3);
            this.sub_1eb(graphics, 3, 68, n5, 10, n, n2, n3);
            return;
        }
        Graphics graphics3 = this.var_baf.getGraphics();
        this.sub_1eb(graphics3, 0, 69, this.var_22a, 0, 0, n2, n3);
        graphics.drawRegion(this.var_baf, 0, 0, this.var_baf.getWidth(), this.var_baf.getHeight(), 5, graphics.getClipWidth() - (n + n3) - this.var_baf.getHeight(), (graphics.getClipHeight() - this.var_baf.getWidth()) / 2, 20);
        this.sub_1eb(graphics3, 0, 67, n4, 0, 0, n2, n3);
        graphics.drawRegion(this.var_baf, 0, 0, this.var_baf.getWidth(), this.var_baf.getHeight(), 5, graphics.getClipWidth() - (n + (n3 << 1)) - this.var_baf.getHeight(), (graphics.getClipHeight() - this.var_baf.getWidth()) / 2, 20);
        this.sub_1eb(graphics3, 0, 68, n5, 0, 0, n2, n3);
        graphics.drawRegion(this.var_baf, 0, 0, this.var_baf.getWidth(), this.var_baf.getHeight(), 5, graphics.getClipWidth() - (n + n3 * 3) - this.var_baf.getHeight(), (graphics.getClipHeight() - this.var_baf.getWidth()) / 2, 20);
    }

    protected final void sub_1eb(Graphics graphics, int n, int n2, int n3, int n4, int n5, int n6, int n7) {
        int n8 = n5 + n7 * n;
        int n9 = (int)(n % 2 == 0 ? -this.var_bbb : this.var_bbb);
        graphics.drawImage(this.var_b8a, n4, n8, 20);
        n8 = n * n7 + n5 + (n6 - 7) / 2;
        byte[] byArray = Class_410.sub_129(n2);
        Class_410.var_f7.sub_47f(graphics, byArray, graphics.getClipWidth() - n4 - 6 - Class_410.var_f7.sub_277(byArray) + n9, n8 - 8);
        n8 = n * n7 + n5 + n6 + (n6 - 7) / 2;
        Class_410.var_f7.sub_42f(graphics, n3, graphics.getClipWidth() - n4 - 6 - Class_410.var_f7.sub_256(n3) + n9, n8 - 8);
    }

    public final boolean sub_255() {
        return this.sub_2a8() >= this.var_22a;
    }

    public final int sub_2a8() {
        return (int)(this.var_d2 * 1000.0f);
    }

    public final int sub_2e6() {
        return (int)(this.var_1f9 * 1000.0f);
    }

    public final int sub_32c(int n) {
        if (n <= 0 || this.sub_2a8() > n) {
            return this.sub_2a8();
        }
        return n;
    }

    public final int sub_380(int n) {
        if (n <= 0 || this.sub_2e6() > n) {
            return this.sub_2e6();
        }
        return n;
    }
}

