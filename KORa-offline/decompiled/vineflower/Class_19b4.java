import java.io.InputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class Class_19b4 extends Class_148b {
    protected int var_11;
    protected int var_fd = 0;

    public Class_19b4() {
        this.var_d91 = 93;
        Class_1022.var_13af = false;
    }

    public Class_19b4(Class_14e6 var1) {
        super(var1);
        this.var_caa = 39;
        Class_1022.var_13af = false;
    }

    public void sub_36() {
        InputStream var1;
        (var1 = Class_869.sub_2a(var_9bc)).skip((long)var_69c);
        var_7d6 = Class_6fa.sub_8a(var1);
        var_934 = Class_6fa.sub_8a(var1) > 0;
        if ((var_814 = Class_6fa.sub_8a(var1)) > 1) {
            this.var_ddc = true;
        }

        if (var_723 == -10) {
            var_723 = Class_6fa.sub_8a(var1);
        } else {
            Class_6fa.sub_8a(var1);
        }

        float var2 = 1.0F;
        if (var_723 >= 50) {
            if (Class_2b1.sub_2d5() == 0) {
                var2 = 0.9F;
            }

            if (Class_2b1.sub_2d5() == 2) {
                var2 = 0.85F;
            }

            this.var_ddc = false;
            this.var_11 = (int)((float)Class_6fa.sub_ec(var1) / var2) + 5000;
        } else {
            if (Class_2b1.sub_2d5() == 0) {
                var2 = 0.85F;
            }

            if (Class_2b1.sub_2d5() == 2) {
                var2 = 0.6F;
            }

            this.var_11 = (int)((float)Class_6fa.sub_ec(var1) / var2 / 1000.0F) * 1000;
        }

        if (var_775.compareTo("8a.map") == 0) {
            var_7d6 = 3;
            this.var_11 = (int)((float)this.var_11 / 1.4F);
        }

        var_843 = 0;
        this.var_fd = 0;
        var1.close();
    }

    protected final void sub_170() {
        this.var_5f3 = new Class_bc(this.var_61.getWidth(), this.var_61.getHeight());
        this.var_5f3.sub_1d4(this.var_2e7.sub_381());

        for (int var1 = 0; var1 < this.sub_7b(); var1++) {
            this.var_5f3.sub_1c0(this.var_359.sub_1df(var1));
        }

        this.var_5f3.sub_50f(0);
        this.var_5f3.sub_566(this.sub_67());
        this.var_5f3.sub_3e3((byte)0);
        this.var_5f3.sub_25e(this.var_11);
    }

    public final void sub_b6(Graphics var1, Image var2) {
        int var3;
        if ((var3 = 14 + var2.getHeight() + 5) < 115) {
            var3 = 115;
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
        byte[] var13 = Class_410.sub_129(94);
        Class_410.var_3b9.sub_47f(var1, var13, var4, var5);
        var6 = Class_410.var_3b9.sub_256(this.var_11 / 1000) + 3;
        Class_410.var_3b9.sub_42f(var1, this.var_11 / 1000, var4 + var7 + 10, var5);
        Class_410.var_3b9.sub_47f(var1, Class_410.sub_129(195), var4 + var7 + var6 + 10, var5);
    }

    public final void sub_1d6(Graphics var1) {
        byte var2 = 30;
        if (Class_410.var_aa9 <= 240) {
            var2 = 23;
        }

        int var3;
        if ((var3 = (Class_2b1.sub_9fc() == 0 ? var1.getClipHeight() - (var2 * 4 << 1) - this.var_599 : var1.getClipWidth() - (var2 * 4 << 1)) / 7) > 30) {
            var3 = 30;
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

        var1.setColor(7829367);
        this.sub_1bf(var1);
        if (Class_2b1.sub_9fc() == 0) {
            this.sub_a(var1, 1, 94, this.var_11, 10, var3, var2, var4);
            this.sub_a(var1, 2, 95, this.sub_2e6(), 10, var3, var2, var4);
            int var8 = this.sub_2e6();
            if (var_8dd != 0 && var8 > var_8dd) {
                var8 = var_8dd;
            }

            this.sub_a(var1, 3, 96, var8, 10, var3, var2, var4);
        } else {
            Graphics var7 = this.var_baf.getGraphics();
            this.sub_a(var7, 0, 94, this.var_11, 0, 0, var2, var4);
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
            this.sub_a(var7, 0, 95, this.sub_2e6(), 0, 0, var2, var4);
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
            int var6 = this.sub_2e6();
            if (var_8dd != 0 && var6 > var_8dd) {
                var6 = var_8dd;
            }

            this.sub_a(var7, 0, 96, var6, 0, 0, var2, var4);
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

    private void sub_a(Graphics var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        int var9 = var6 + var8 * var2;
        int var10 = (int)(var2 % 2 == 0 ? -this.var_bbb : this.var_bbb);
        var1.drawImage(this.var_b8a, var5, var9, 20);
        var9 = var2 * var8 + var6 + (var7 - 7) / 2;
        byte[] var11 = Class_410.sub_129(var3);
        Class_410.var_f7.sub_47f(var1, var11, var1.getClipWidth() - var5 - 6 - Class_410.var_f7.sub_277(var11) + var10, var9 - 8 + 1);
        var9 = var2 * var8 + var6 + var7 + (var7 - 7) / 2;
        Class_410.var_f7.sub_668(var1, (long)var4, var1.getClipWidth() - var5 - 6 - Class_410.var_f7.sub_6fe((long)var4) + var10, var9 - 8 + 1);
    }

    public final boolean sub_255() {
        return this.sub_2e6() <= this.var_11;
    }

    public final int sub_2a8() {
        return 0;
    }

    public final int sub_32c(int var1) {
        return 0;
    }

    protected final void sub_22() {
        this.var_5f3.sub_25e(this.var_11);
    }

    public final void sub_83(float var1) {
        super.sub_83(var1);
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
        int var1;
        if ((var1 = super.sub_2e6()) == 0) {
            var1 = super.sub_2a8();
        }

        return var1;
    }
}
