import java.io.InputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class Class_148b extends Class_14d3 {
    public Class_148b() {
        this.var_d91 = 56;
        Class_1022.var_13af = false;
    }

    public Class_148b(Class_14e6 var1) {
        super(var1);
        this.var_caa = 45;
        Class_1022.var_13af = false;
    }

    public void sub_36() {
        InputStream var1;
        (var1 = Class_869.sub_2a(var_9bc)).skip((long)var_69c);
        var_814 = Class_6fa.sub_8a(var1);
        var_7d6 = Class_6fa.sub_8a(var1);
        var_934 = Class_6fa.sub_8a(var1) > 0;
        if (var_723 == -10) {
            var_723 = Class_6fa.sub_8a(var1);
        } else {
            Class_6fa.sub_8a(var1);
        }

        var_88f = Class_6fa.sub_8a(var1);
        var_869 = new int[var_843 = Class_6fa.sub_8a(var1)];
        if (var_843 > 3) {
            boolean var2;
            for (int var3 = 0; var3 < 3; var3++) {
                do {
                    var2 = true;
                    var_869[var3] = KORa.var_38f.nextInt(4);
                    if (var_869[var3] == var_723) {
                        var2 = false;
                    } else {
                        for (int var4 = 0; var4 < var3; var4++) {
                            if (var_869[var3] == var_869[var4]) {
                                var2 = false;
                            }
                        }
                    }
                } while (var2);
            }

            var_869[3] = var_723;
            if (var_843 > 4) {
                do {
                    var_869[4] = KORa.var_38f.nextInt(4);
                } while (var_869[4] == var_723);
            }
        } else {
            boolean var5;
            for (int var6 = 0; var6 < var_843; var6++) {
                do {
                    var5 = true;
                    int var7 = var_88f;
                    if (var_88f == 3) {
                        var7 = 4;
                    }

                    if ((var7 = KORa.var_38f.nextInt(4) + var7 - 1) == 3) {
                        var7 = 2;
                    } else if (var7 == 4) {
                        var7 = 3;
                    } else if (var7 == 5) {
                        var7 = 4;
                    } else if (var7 == 2) {
                        var7 = 5;
                    }

                    var_869[var6] = var7;
                    if (var_869[var6] == var_723) {
                        var5 = false;
                    } else {
                        for (int var9 = 0; var9 < var6; var9++) {
                            if (var_869[var6] == var_869[var9]) {
                                var5 = false;
                            }
                        }
                    }
                } while (var5);
            }
        }

        var1.close();
    }

    protected void sub_170() {
        this.var_5f3 = new Class_e06(this.var_61.getWidth(), this.var_61.getHeight());
        this.var_5f3.sub_25e(0);
        this.var_5f3.sub_1d4(this.var_2e7.sub_381());

        for (int var1 = 0; var1 < this.sub_7b(); var1++) {
            this.var_5f3.sub_1c0(this.var_359.sub_1df(var1));
        }

        this.var_5f3.sub_50f(0);
        this.var_5f3.sub_566(this.sub_67());
        this.var_5f3.sub_3e3((byte)0);
        this.var_5f3.sub_25e(var_8dd);
    }

    public void sub_b6(Graphics var1, Image var2) {
        int var3;
        if ((var3 = 14 + var2.getHeight() + 5) < 130) {
            var3 = 130;
        }

        int var4 = (var1.getClipWidth() - 228) / 2;
        int var5 = (var1.getClipHeight() - var3) / 2;
        var1.setColor(0);
        var1.fillRect(var4 + 2, var5 + 2, 228, var3);
        var1.setColor(14540253);
        var1.fillRect(var4, var5, 228, var3);
        var1.setColor(4473924);
        var1.fillRect(var4, var5, 228, 20);
        var5 += 3;
        byte[] var8 = Class_410.sub_129(this.var_d91);
        Class_410.var_415.sub_47f(var1, var8, var4 + 228 - Class_410.var_3b9.sub_277(var8) - 5, var5 - 1);
        var3 = var5 + 25;
        var1.drawImage(var2, var4 + 228 - var2.getWidth() - 5 - 5, var3, 20);
        var5 += 21;
        var4 += 10;
        byte[] var10 = Class_410.sub_129(58);
        int var7 = Class_410.var_3b9.sub_277(var10);
        int var6 = Class_410.var_3b9.sub_256(var_423) + 1;
        Class_410.var_3b9.sub_47f(var1, var10, var4, var5);
        Class_410.var_3b9.sub_42f(var1, var_423, var4 + var7 + 10, var5);
        Class_410.var_3b9.sub_47f(var1, Class_410.sub_129(59), var4 + var7 + var6 + 10, var5);
        var5 += Class_410.var_3b9.sub_54e() + 5;
        byte[] var11 = Class_410.sub_129(57);
        Class_410.var_3b9.sub_47f(var1, var11, var4, var5);
        Class_410.var_3b9.sub_42f(var1, var_814, var4 + var7 + 10, var5);
        var5 += Class_410.var_3b9.sub_54e() + 5;
        byte[] var12 = Class_410.sub_129(60);
        Class_410.var_3b9.sub_47f(var1, var12, var4, var5);
        Class_410.var_3b9.sub_42f(var1, var_843, var4 + var7 + 10, var5);
        var5 += Class_410.var_3b9.sub_54e() + 5;
        byte[] var13 = Class_410.sub_129(165);
        Class_410.var_3b9.sub_47f(var1, var13, var4, var5);
        Class_410.var_3b9.sub_47f(var1, Class_410.sub_129(76 + var_7d6), var4 + var7 + 10, var5);
        var5 += Class_410.var_3b9.sub_54e() + 5;
        byte[] var14 = Class_410.sub_129(138);
        Class_410.var_3b9.sub_47f(var1, var14, var4, var5);
        Class_410.var_3b9.sub_47f(var1, Class_410.sub_129(133 + var_88f), var4 + var7 + 10, var5);
    }

    public int sub_2e6() {
        return this.var_359.sub_1df(0).sub_8fe();
    }

    public int sub_380(int var1) {
        return var1 > 0 && this.sub_2e6() >= var1 ? var1 : this.sub_2e6();
    }

    protected void sub_22() {
        int var1;
        if ((var1 = this.var_359.sub_1df(this.sub_162()).sub_8fe()) == 0 || var1 > var_8dd && var_8dd != 0) {
            var1 = var_8dd;
        }

        this.var_5f3.sub_25e(var1);
    }
}
