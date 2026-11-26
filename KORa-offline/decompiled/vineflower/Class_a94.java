import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class Class_a94 extends Class_14d3 {
    private float var_42 = 0.0F;
    private float var_76 = 0.0F;
    private boolean var_98 = true;
    private float var_d2 = 0.0F;
    private float var_112 = 0.0F;
    private float var_11e = 0.0F;
    private int var_175 = 0;
    private float var_1c7 = 1.0F;
    private float var_1f9 = 0.0F;
    private int var_22a = 5000;

    public Class_a94() {
        this.var_d91 = 66;
        Class_1022.var_13af = false;
        var_f30 = 4;
    }

    public Class_a94(Class_14e6 var1) {
        this.var_61 = var1;
        var_9e5 = false;
        Class_1022.var_13af = false;
    }

    public final void sub_42d() {
        this.var_d78 = true;
        if (!var_9e5) {
            try {
                this.sub_36();
            } catch (IOException var2) {
            }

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

        for (int var1 = 0; var1 < this.var_1e7; this.var_508[var1] = var1++) {
            this.var_259[var1] = var1;
        }

        this.var_caa = 45;
    }

    public void sub_36() {
        InputStream var1;
        (var1 = Class_869.sub_2a(var_9bc)).skip((long)var_69c);
        var_7d6 = Class_6fa.sub_8a(var1);
        var_934 = Class_6fa.sub_8a(var1) > 0;
        var_814 = Class_6fa.sub_8a(var1);
        if (var_723 == -10) {
            var_723 = Class_6fa.sub_8a(var1);
        } else {
            Class_6fa.sub_8a(var1);
        }

        float var2 = 1.0F;
        if (var_723 >= 50) {
            if (Class_2b1.sub_2d5() == 0) {
                var2 = 0.5F;
            }

            if (Class_2b1.sub_2d5() == 2) {
                var2 = 0.3F;
            }

            if ((var_7bd = (int)((float)Class_6fa.sub_ec(var1) * var2)) > 100000) {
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
                var2 = 0.7F;
            }

            if (Class_2b1.sub_2d5() == 2) {
                var2 = 0.5F;
            }

            var_7bd = (int)((float)Class_6fa.sub_ec(var1) * var2 / 1000.0F) * 1000;
        }

        var_843 = 0;
        var1.close();
    }

    public final void sub_3e() {
    }

    public final void sub_83(float var1) {
    }

    public final void sub_b6(Graphics var1, Image var2) {
        int var3;
        if ((var3 = 14 + var2.getHeight() + 4) < 120) {
            var3 = 120;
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
        var1.drawImage(var2, var4 + 228 - var2.getWidth() - 3 - 5, var3, 20);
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
        byte[] var12 = Class_410.sub_129(165);
        Class_410.var_3b9.sub_47f(var1, var12, var4, var5);
        Class_410.var_3b9.sub_47f(var1, Class_410.sub_129(76 + var_7d6), var4 + var7 + 10, var5);
        var5 += Class_410.var_3b9.sub_54e() + 5;
        byte[] var13 = Class_410.sub_129(90);
        Class_410.var_3b9.sub_47f(var1, var13, var4, var5);
        Class_410.var_3b9.sub_42f(var1, var_7bd, var4 + var7 + 10, var5);
    }

    protected void sub_170() {
        this.var_5f3 = new Class_1a72(this.var_61.getWidth(), this.var_61.getHeight());
        this.var_5f3.sub_25e(this.var_22a);

        for (int var1 = 0; var1 < this.sub_7b(); var1++) {
            this.var_5f3.sub_1c0(this.var_359.sub_1df(var1));
        }

        this.var_5f3.sub_1d4(this.var_2e7.sub_381());
        this.var_5f3.sub_50f(0);
        this.var_5f3.sub_566(this.sub_67());
        this.var_5f3.sub_3e3((byte)0);
    }

    protected final void sub_180(Graphics var1) {
        Class_1022 var2 = this.var_359.sub_1df(this.sub_162());
        this.var_5f3.sub_50f(var2.sub_93f());
        this.var_5f3.sub_244(var2.sub_870());
        this.var_5f3.sub_30e(this.var_359.sub_f7());
        this.var_5f3.sub_358((int)(var2.sub_63b().sub_6a7() * 100.0F));
        this.var_5f3.sub_377((int)(var2.sub_63b().sub_6a7() / var2.sub_b6().sub_b0() * 100.0F));
        this.var_5f3.sub_207((int)(this.var_d2 * 1000.0F));
        if (this.var_11e > 0.0F) {
            int var3;
            if ((var3 = this.var_175 - 100) > 0) {
                this.var_5f3.sub_58a(-var3);
            }
        } else if (this.var_98) {
            int var4;
            if ((var4 = (int)(this.var_42 * 1000.0F) - 100) > 0) {
                this.var_5f3.sub_58a(var4);
            }
        } else {
            this.var_5f3.sub_58a(0);
        }

        this.var_5f3.sub_4f2(var1);
    }

    public final void sub_2f1(float var1) {
        super.sub_2f1(var1);
        if (var_3ab > 21) {
            Class_1022 var2 = this.var_359.sub_1df(this.sub_162());
            if (this.var_11e > 0.0F) {
                this.var_11e -= var1;
                if (this.var_11e < 0.0F) {
                    this.var_11e = 0.0F;
                    this.var_175 = 0;
                    this.var_1c7 = 1.0F;
                }
            }

            if (this.var_98 && this.var_359.sub_187()) {
                this.var_98 = false;
                if (this.var_175 < (int)(this.var_42 * 1000.0F)) {
                    this.var_175 = (int)(this.var_42 * 1000.0F);
                    this.var_11e = 0.6F;
                }

                this.var_42 = 0.0F;
                this.var_1c7 = 1.0F;
            }

            if (var_3ab < 26 && var2.sub_63b().sub_6a7() > 0.3F && Math.abs(var2.sub_63b().sub_40()) > 0.2F && var2.sub_914() > this.var_112) {
                this.var_98 = true;
                this.var_76 = 0.0F;
                this.var_1c7 += var1 / 10.0F;
                this.var_42 = this.var_42 + var1 * var2.sub_63b().sub_6a7() * Math.abs(var2.sub_63b().sub_40()) * this.var_1c7;
            } else if (this.var_98) {
                this.var_76 += var1;
                if (this.var_76 > 1.5F || var_3ab >= 26) {
                    if (this.var_42 > 0.1F) {
                        if (this.var_42 - 0.1F > this.var_1f9) {
                            this.var_1f9 = this.var_42 - 0.1F;
                        }

                        this.var_d2 = this.var_d2 + (this.var_42 - 0.1F);
                    }

                    this.var_98 = false;
                    this.var_42 = 0.0F;
                    this.var_1c7 = 1.0F;
                }
            }

            if (var2.sub_914() > this.var_112) {
                this.var_112 = var2.sub_914();
            }
        }
    }

    public void sub_1d6(Graphics var1) {
        byte var2 = 30;
        if (Class_410.var_aa9 <= 240) {
            var2 = 23;
        }

        int var3;
        if ((var3 = (Class_2b1.sub_9fc() == 0 ? var1.getClipHeight() - (var2 * 4 << 1) - this.var_599 : var1.getClipWidth() - (var2 * 4 << 1)) / 7) > 20) {
            var3 = 20;
        }

        int var4 = var2 * 2 + var3;
        if (Class_2b1.sub_9fc() % 2 == 1 && (this.var_baf == null || this.var_baf.getWidth() < Class_410.var_a97 - 20)) {
            this.var_baf = Image.createImage(var1.getClipWidth() - 20, var2 * 2);
        }

        if (this.var_b8a == null || this.var_b8a.getWidth() != var1.getClipWidth() - 20) {
            this.var_b8a = Image.createImage(var1.getClipWidth() - 20, var2 * 2);
            Graphics var5;
            Class_410.sub_2cf(var5 = this.var_b8a.getGraphics(), 0, 0, var1.getClipWidth() - 20, var2 << 1, 5592405, 10066329, true);
            var5.setColor(10066329);
            var5.fillRect(0, var2, var1.getClipWidth() - 20 - 1, var2);
            var5.setColor(7829367);
            var5.drawRect(0, 0, var1.getClipWidth() - 20 - 1, (var2 << 1) - 1);
        }

        int var8 = this.sub_2a8();
        int var6 = this.sub_2e6();
        var1.setColor(7829367);
        this.sub_1bf(var1);
        if (Class_2b1.sub_9fc() == 0) {
            this.sub_1eb(var1, 1, 69, this.var_22a, 10, var3, var2, var4);
            this.sub_1eb(var1, 2, 67, var8, 10, var3, var2, var4);
            this.sub_1eb(var1, 3, 68, var6, 10, var3, var2, var4);
        } else {
            Graphics var7 = this.var_baf.getGraphics();
            this.sub_1eb(var7, 0, 69, this.var_22a, 0, 0, var2, var4);
            var1.drawRegion(
                this.var_baf,
                0,
                0,
                this.var_baf.getWidth(),
                this.var_baf.getHeight(),
                5,
                var1.getClipWidth() - (var3 + var4) - this.var_baf.getHeight(),
                (var1.getClipHeight() - this.var_baf.getWidth()) / 2,
                20
            );
            this.sub_1eb(var7, 0, 67, var8, 0, 0, var2, var4);
            var1.drawRegion(
                this.var_baf,
                0,
                0,
                this.var_baf.getWidth(),
                this.var_baf.getHeight(),
                5,
                var1.getClipWidth() - (var3 + (var4 << 1)) - this.var_baf.getHeight(),
                (var1.getClipHeight() - this.var_baf.getWidth()) / 2,
                20
            );
            this.sub_1eb(var7, 0, 68, var6, 0, 0, var2, var4);
            var1.drawRegion(
                this.var_baf,
                0,
                0,
                this.var_baf.getWidth(),
                this.var_baf.getHeight(),
                5,
                var1.getClipWidth() - (var3 + var4 * 3) - this.var_baf.getHeight(),
                (var1.getClipHeight() - this.var_baf.getWidth()) / 2,
                20
            );
        }
    }

    protected final void sub_1eb(Graphics var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        int var9 = var6 + var8 * var2;
        int var10 = (int)(var2 % 2 == 0 ? -this.var_bbb : this.var_bbb);
        var1.drawImage(this.var_b8a, var5, var9, 20);
        var9 = var2 * var8 + var6 + (var7 - 7) / 2;
        byte[] var11 = Class_410.sub_129(var3);
        Class_410.var_f7.sub_47f(var1, var11, var1.getClipWidth() - var5 - 6 - Class_410.var_f7.sub_277(var11) + var10, var9 - 8);
        var9 = var2 * var8 + var6 + var7 + (var7 - 7) / 2;
        Class_410.var_f7.sub_42f(var1, var4, var1.getClipWidth() - var5 - 6 - Class_410.var_f7.sub_256(var4) + var10, var9 - 8);
    }

    public final boolean sub_255() {
        return this.sub_2a8() >= this.var_22a;
    }

    public final int sub_2a8() {
        return (int)(this.var_d2 * 1000.0F);
    }

    public final int sub_2e6() {
        return (int)(this.var_1f9 * 1000.0F);
    }

    public final int sub_32c(int var1) {
        return var1 > 0 && this.sub_2a8() <= var1 ? var1 : this.sub_2a8();
    }

    public final int sub_380(int var1) {
        return var1 > 0 && this.sub_2e6() <= var1 ? var1 : this.sub_2e6();
    }
}
