/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class Class_148b
extends Class_14d3 {
    public Class_148b() {
        this.var_d91 = 56;
        Class_1022.var_13af = false;
    }

    public Class_148b(Class_14e6 class_14e6) {
        super(class_14e6);
        this.var_caa = 45;
        Class_1022.var_13af = false;
    }

    public void sub_36() {
        InputStream inputStream = Class_869.sub_2a(var_9bc);
        inputStream.skip(var_69c);
        var_814 = Class_6fa.sub_8a(inputStream);
        var_7d6 = Class_6fa.sub_8a(inputStream);
        boolean bl = var_934 = Class_6fa.sub_8a(inputStream) > 0;
        if (var_723 == -10) {
            var_723 = Class_6fa.sub_8a(inputStream);
        } else {
            Class_6fa.sub_8a(inputStream);
        }
        var_88f = Class_6fa.sub_8a(inputStream);
        var_843 = Class_6fa.sub_8a(inputStream);
        var_869 = new int[var_843];
        if (var_843 > 3) {
            for (int i = 0; i < 3; ++i) {
                boolean bl2;
                do {
                    bl2 = true;
                    Class_148b.var_869[i] = KORa.var_38f.nextInt(4);
                    if (var_869[i] == var_723) {
                        bl2 = false;
                        continue;
                    }
                    for (int j = 0; j < i; ++j) {
                        if (var_869[i] != var_869[j]) continue;
                        bl2 = false;
                    }
                } while (!bl2);
            }
            Class_148b.var_869[3] = var_723;
            if (var_843 > 4) {
                do {
                    Class_148b.var_869[4] = KORa.var_38f.nextInt(4);
                } while (var_869[4] == var_723);
            }
        } else {
            for (int i = 0; i < var_843; ++i) {
                boolean bl3;
                do {
                    bl3 = true;
                    int n = var_88f;
                    if (n == 3) {
                        n = 4;
                    }
                    if ((n = KORa.var_38f.nextInt(4) + n - 1) == 3) {
                        n = 2;
                    } else if (n == 4) {
                        n = 3;
                    } else if (n == 5) {
                        n = 4;
                    } else if (n == 2) {
                        n = 5;
                    }
                    Class_148b.var_869[i] = n;
                    if (var_869[i] == var_723) {
                        bl3 = false;
                        continue;
                    }
                    for (n = 0; n < i; ++n) {
                        if (var_869[i] != var_869[n]) continue;
                        bl3 = false;
                    }
                } while (!bl3);
            }
        }
        inputStream.close();
    }

    protected void sub_170() {
        this.var_5f3 = new Class_e06(this.var_61.getWidth(), this.var_61.getHeight());
        this.var_5f3.sub_25e(0);
        this.var_5f3.sub_1d4(this.var_2e7.sub_381());
        for (int i = 0; i < this.sub_7b(); ++i) {
            this.var_5f3.sub_1c0(this.var_359.sub_1df(i));
        }
        this.var_5f3.sub_50f(0);
        this.var_5f3.sub_566(this.sub_67());
        this.var_5f3.sub_3e3((byte)0);
        this.var_5f3.sub_25e(var_8dd);
    }

    public void sub_b6(Graphics graphics, Image image) {
        int n = 14 + image.getHeight() + 5;
        if (n < 130) {
            n = 130;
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
        graphics.drawImage(image, n2 + 228 - image.getWidth() - 5 - 5, n4, 20);
        byte[] byArray2 = Class_410.sub_129(58);
        int n5 = Class_410.var_3b9.sub_277(byArray2);
        int n6 = Class_410.var_3b9.sub_256(var_423) + 1;
        Class_410.var_3b9.sub_47f(graphics, byArray2, n2 += 10, n3 += 21);
        Class_410.var_3b9.sub_42f(graphics, var_423, n2 + n5 + 10, n3);
        Class_410.var_3b9.sub_47f(graphics, Class_410.sub_129(59), n2 + n5 + n6 + 10, n3);
        byArray2 = Class_410.sub_129(57);
        Class_410.var_3b9.sub_47f(graphics, byArray2, n2, n3 += Class_410.var_3b9.sub_54e() + 5);
        Class_410.var_3b9.sub_42f(graphics, var_814, n2 + n5 + 10, n3);
        byArray2 = Class_410.sub_129(60);
        Class_410.var_3b9.sub_47f(graphics, byArray2, n2, n3 += Class_410.var_3b9.sub_54e() + 5);
        Class_410.var_3b9.sub_42f(graphics, var_843, n2 + n5 + 10, n3);
        byArray2 = Class_410.sub_129(165);
        Class_410.var_3b9.sub_47f(graphics, byArray2, n2, n3 += Class_410.var_3b9.sub_54e() + 5);
        Class_410.var_3b9.sub_47f(graphics, Class_410.sub_129(76 + var_7d6), n2 + n5 + 10, n3);
        byArray2 = Class_410.sub_129(138);
        Class_410.var_3b9.sub_47f(graphics, byArray2, n2, n3 += Class_410.var_3b9.sub_54e() + 5);
        Class_410.var_3b9.sub_47f(graphics, Class_410.sub_129(133 + var_88f), n2 + n5 + 10, n3);
    }

    public int sub_2e6() {
        return this.var_359.sub_1df(0).sub_8fe();
    }

    public int sub_380(int n) {
        if (n <= 0 || this.sub_2e6() < n) {
            return this.sub_2e6();
        }
        return n;
    }

    protected void sub_22() {
        int n = this.var_359.sub_1df(this.sub_162()).sub_8fe();
        if (n == 0 || n > var_8dd && var_8dd != 0) {
            n = var_8dd;
        }
        this.var_5f3.sub_25e(n);
    }
}

