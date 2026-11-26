import javax.microedition.lcdui.Graphics;

public class Class_1082 extends Class_8d4 {
    protected Class_8d4[] var_43 = null;
    protected int var_aa = 0;
    private int var_fb = 0;
    protected int var_1b7 = -1;
    private boolean var_204 = false;
    private int var_2ca = 0;
    protected int var_306 = 0;
    protected static int var_36f = 2;
    private int var_3c8 = 6;
    protected float var_3d5 = 0.0F;
    public boolean var_41a = false;
    protected int var_433 = 2500;
    private float var_43e = 1.0F;
    private int var_49d = -1;
    private boolean var_542 = false;
    public boolean var_590 = false;
    private boolean var_5df = false;

    public Class_1082(Class_8d4 var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
        super(var1, var2, var3, var4, var5);
        this.var_43 = new Class_8d4[var6];
        this.var_aa = 0;
        this.var_fb = Class_410.var_90f;
        this.var_204 = var7;
        this.var_306 = var5;
        this.sub_d2((byte)1);
    }

    public final float sub_85() {
        return this.var_3d5;
    }

    public void sub_21a() {
        this.var_3d5 = (float)this.sub_8f();
    }

    public boolean sub_163() {
        return this.var_3d5 >= (float)this.sub_8f();
    }

    public void sub_20c() {
        this.var_41a = true;
    }

    public void sub_26e(float var1) {
        if (this.var_41a) {
            this.var_3d5 = this.var_3d5 + var1 * (float)this.var_433;
            if (this.var_3d5 >= (float)this.sub_8f()) {
                this.var_41a = false;
                return;
            }
        } else if (this.var_3d5 > 0.0F) {
            this.var_3d5 = this.var_3d5 - var1 * (float)this.var_433;
            if (this.var_3d5 < 0.0F) {
                this.var_3d5 = 0.0F;
            }
        }
    }

    public final int sub_8f() {
        return super.sub_8f() + this.var_3c8;
    }

    public final void sub_93(float var1) {
        this.var_43e = var1;
    }

    public void sub_109(Graphics var1, int var2, int var3) {
        var3 += (int)this.var_3d5;
        int var4 = var1.getClipX();
        int var5 = var1.getClipY();
        int var6 = var1.getClipWidth();
        int var7 = var1.getClipHeight();
        this.sub_ed(Class_2b1.sub_9db() % 2 == 0 ? var6 : var7);
        int var8 = (int)((float)(Class_2b1.sub_9db() % 2 == 0 ? var7 : var6) * this.var_43e);
        this.var_306 = var8;
        if (this.sub_8f() > var8) {
            this.sub_11a(var8 - this.var_3c8);
        }

        this.sub_a9((Class_2b1.sub_9db() % 2 == 0 ? var7 : var6) - this.sub_8f());
        var8 = Class_410.var_f7.sub_57b(true) + 6;
        if (this.var_204) {
            this.sub_a9(this.var_185 + var8);
        }

        if (Class_2b1.sub_9db() == 0) {
            var1.setClip(this.sub_130() + var2, this.var_185 + var3 - var8, this.sub_106(), this.sub_8f() + var8);
            var1.setColor(5592405);
            Class_410.sub_2cf(var1, this.sub_130() + var2, this.var_185 + var3, this.sub_106(), this.sub_8f(), 5592405, 8947848, true);
            if (this.var_204) {
                var1.setColor(10223616);
                Class_410.sub_2cf(var1, this.sub_130() + var2, this.var_185 + var3 - var8, this.sub_106(), var8, 10223616, 13565952, true);
                this.var_43[0].sub_d2((byte)2);
                this.var_43[0].sub_a9(0);
                this.var_43[0].sub_253();
                this.var_43[0].sub_109(var1, var2 + this.sub_130() - 3, this.var_185 + var3 - var8 + 3);
                var1.setColor(4653056);
                var1.drawLine(this.sub_130() + var2, this.var_185 + var3 - var8, this.sub_130() + var2 + this.sub_106() - 1, this.var_185 + var3 - var8);
                var1.drawLine(this.sub_130() + var2, this.var_185 + var3, this.sub_130() + var2 + this.sub_106() - 1, this.var_185 + var3);
            }

            var1.setClip(
                this.sub_130() + var2, this.var_185 + var3 + 4 + Class_410.var_90f, this.sub_106(), this.sub_8f() - 2 * (4 + Class_410.var_90f) - this.var_3c8
            );
            var8 = Class_410.var_90f;

            for (int var16 = 1; var16 < this.var_aa; var16++) {
                this.var_43[var16].sub_a9(var8);
                var8 += this.var_43[var16].sub_8f() + var_36f;
                this.var_43[var16].sub_253();
                this.var_43[var16].sub_109(var1, var2 + this.sub_130(), this.sub_147() + var3);
            }

            var1.setClip(var4, var5, var6, var7);
        } else if (Class_2b1.sub_9db() == 3) {
            var1.setClip(this.var_185 + var3 - var8, this.sub_130() + var2, this.sub_8f() + var8, this.sub_106());
            var1.setColor(5592405);
            Class_410.sub_2cf(var1, this.var_185 + var3, this.sub_130() + var2, this.sub_8f(), this.sub_106(), 5592405, 8947848, false);
            if (this.var_204) {
                var1.setColor(10223616);
                Class_410.sub_2cf(var1, this.var_185 + var3 - var8, this.sub_130() + var2, var8, this.sub_106(), 10223616, 13565952, false);
                this.var_43[0].sub_d2((byte)2);
                this.var_43[0].sub_a9(0);
                this.var_43[0].sub_253();
                this.var_43[0].sub_109(var1, var2 + this.sub_130() - 3, this.var_185 + var3 - var8 + 3);
                var1.setColor(4653056);
                var1.drawLine(this.var_185 + var3 - var8, this.sub_130() + var2, this.var_185 + var3 - var8, this.sub_130() + var2 + this.sub_106() - 1);
                var1.drawLine(this.var_185 + var3, this.sub_130() + var2, this.var_185 + var3, this.sub_130() + var2 + this.sub_106() - 1);
            }

            var1.setClip(this.var_185 + var3 + 4 + Class_410.var_90f, this.sub_130() + var2, this.sub_8f() - 2 * (4 + Class_410.var_90f), this.sub_106());
            var8 = Class_410.var_90f;

            for (int var15 = 1; var15 < this.var_aa; var15++) {
                this.var_43[var15].sub_a9(var8);
                var8 += this.var_43[var15].sub_8f() + var_36f;
                this.var_43[var15].sub_253();
                this.var_43[var15].sub_109(var1, var2 + this.sub_130(), this.sub_147() + var3);
            }

            var1.setClip(var4, var5, var6, var7);
        } else {
            if (Class_2b1.sub_9db() == 1) {
                var1.setClip(var6 - (this.var_185 + var3 - var8) - this.sub_8f() - var8, this.sub_130() + var2, this.sub_8f() + var8, this.sub_106());
                var1.setColor(5592405);
                Class_410.sub_2cf(
                    var1, var6 - (this.var_185 + var3) - this.sub_8f(), this.sub_130() + var2, this.sub_8f(), this.sub_106(), 8947848, 5592405, false
                );
                if (this.var_204) {
                    var1.setColor(10223616);
                    Class_410.sub_2cf(var1, var6 - (this.var_185 + var3 - var8) - var8, this.sub_130() + var2, var8, this.sub_106(), 13565952, 10223616, false);
                    this.var_43[0].sub_d2((byte)2);
                    this.var_43[0].sub_a9(0);
                    this.var_43[0].sub_253();
                    this.var_43[0].sub_109(var1, var2 + this.sub_130() - 3, this.var_185 + var3 - var8 + 3);
                    var1.setColor(4653056);
                    var1.drawLine(
                        var6 - (this.var_185 + var3 - var8),
                        this.sub_130() + var2,
                        var6 - (this.var_185 + var3 - var8),
                        this.sub_130() + var2 + this.sub_106() - 1
                    );
                    var1.drawLine(var6 - (this.var_185 + var3), this.sub_130() + var2, var6 - (this.var_185 + var3), this.sub_130() + var2 + this.sub_106() - 1);
                }

                var1.setClip(
                    var6 - (this.var_185 + var3 + 4 + Class_410.var_90f) - this.sub_8f() + 2 * (4 + Class_410.var_90f),
                    this.sub_130() + var2,
                    this.sub_8f() - 2 * (4 + Class_410.var_90f),
                    this.sub_106()
                );
                var8 = Class_410.var_90f;

                for (int var9 = 1; var9 < this.var_aa; var9++) {
                    this.var_43[var9].sub_a9(var8);
                    var8 += this.var_43[var9].sub_8f() + var_36f;
                    this.var_43[var9].sub_253();
                    this.var_43[var9].sub_109(var1, var2 + this.sub_130(), this.sub_147() + var3);
                }

                var1.setClip(var4, var5, var6, var7);
            }
        }
    }

    protected void sub_38() {
        for (int var2 = 0; var2 < this.var_aa; var2++) {
            int var1 = (this.var_aa + this.var_1b7 - 1 - var2) % this.var_aa;
            if (this.var_43[var1].sub_1a8()) {
                this.var_1b7 = var1;
                this.var_43[var1].sub_137(true, (byte)6);
                this.sub_bd(var1);
                return;
            }
        }
    }

    protected void sub_d2() {
        for (int var2 = 0; var2 < this.var_aa; var2++) {
            int var1 = (this.var_1b7 + 1 + var2) % this.var_aa;
            if (this.var_43[var1].sub_1a8()) {
                this.var_1b7 = var1;
                this.var_43[var1].sub_137(true, (byte)5);
                this.sub_bd(var1);
                return;
            }
        }
    }

    private void sub_bd(int var1) {
        int var2;
        if ((var2 = this.sub_147() + this.var_43[var1].sub_147()) + this.var_43[var1].sub_8f()
            > this.var_185 + this.var_306 - Class_410.var_90f - 6 - this.var_3c8 - 10) {
            this.var_2ca = this.var_2ca + (this.var_185 + this.var_306 - (var2 + this.var_43[var1].sub_8f()) - Class_410.var_90f - 6 - this.var_3c8 - 10);
        } else {
            if (var2 < this.var_185 + this.var_3c8) {
                this.var_2ca = this.var_2ca - (var2 - this.var_185 - 2 * var_36f - Class_410.var_90f);
            }
        }
    }

    public boolean sub_139(int var1) {
        if (var1 == -195) {
            return true;
        } else if (this.var_1b7 >= 0 && this.var_43[this.var_1b7].sub_139(var1)) {
            if (!this.var_43[this.var_1b7].sub_1c9()) {
                if (Class_410.sub_1e4(var1) == 1) {
                    this.sub_38();
                } else if (Class_410.sub_1e4(var1) == 6) {
                    this.sub_d2();
                }
            }

            return true;
        } else {
            return false;
        }
    }

    public final void sub_108(Class_8d4 var1, byte var2) {
        if (this.var_aa < this.var_43.length) {
            this.var_43[this.var_aa] = var1;
            this.var_43[this.var_aa].sub_39(this);
            this.var_43[this.var_aa].sub_a9(this.var_fb);
            this.var_fb = this.var_fb + this.var_43[this.var_aa].sub_8f();
            this.var_43[this.var_aa].sub_d2(var2);
            this.var_43[this.var_aa].sub_d2(this.sub_235());
            if (this.var_1b7 < 0 && this.var_43[this.var_aa].sub_1a8()) {
                this.var_1b7 = this.var_aa;
                this.var_43[this.var_aa].sub_34c(true);
            }

            this.var_aa++;
        }
    }

    public final void sub_15c() {
        this.var_aa += 2;
    }

    public final void sub_183() {
        this.var_aa -= 2;
        this.var_43[this.var_1b7].sub_34c(false);
        this.var_1b7 = 2;
        this.var_43[this.var_1b7].sub_137(true, (byte)5);
        this.sub_bd(this.var_1b7);
    }

    public final int sub_1b9() {
        return this.var_aa;
    }

    public final void sub_de(int var1) {
        var1 = 0;

        for (int var2 = 0; var2 < this.var_aa; var2++) {
            this.var_43[var2].sub_de(this.sub_106());
            var1 += this.var_43[var2].sub_8f() + var_36f;
        }

        var1 += 10;
        this.sub_11a(var1);
        this.sub_a9(0);
    }

    public final int sub_147() {
        return this.var_185 + this.var_2ca;
    }

    public final int sub_176() {
        return -1;
    }

    public final Class_8d4 sub_1eb() {
        return this.var_1b7 < 0 ? null : this.var_43[this.var_1b7];
    }

    public final int sub_233() {
        return this.var_1b7;
    }

    public final void sub_254(int var1) {
        ((Class_594)this.var_43[0]).sub_151(var1);
    }

    public final boolean sub_28c(int var1, int var2) {
        boolean var3 = false;

        for (int var4 = 2; var4 < this.var_aa; var4++) {
            if (!var3 && this.var_43[var4] != null && this.var_43[var4].sub_28c(var1, var2 - this.sub_147())) {
                this.var_43[this.var_1b7].sub_34c(false);
                this.var_1b7 = var4;
                this.var_43[this.var_1b7].sub_137(true, (byte)5);
                this.sub_bd(this.var_1b7);
                var3 = true;
            }
        }

        return var3;
    }

    public final void sub_2f0(int var1, int var2) {
        this.var_49d = -1;
        this.var_542 = false;

        for (int var3 = 2; var3 < this.var_aa; var3++) {
            if (this.var_43[var3] != null) {
                this.var_43[var3].sub_2f0(var1, var2);
            }
        }
    }

    public final boolean sub_31d(int var1, int var2) {
        if (!this.var_590) {
            int var3 = this.var_2ca;
            if (this.var_49d >= 0) {
                this.var_2ca = this.var_2ca + (var2 - this.var_49d);
                int var4;
                if ((var4 = this.var_fb - this.sub_8f() + Class_410.var_f7.sub_57b(true) + 7 + 30) < 70) {
                    var4 = 0;
                }

                if (this.var_2ca > 0) {
                    this.var_2ca = 0;
                }

                if (this.var_2ca < -var4) {
                    this.var_2ca = -var4;
                }
            }

            this.var_49d = var2;
            if (var3 != this.var_2ca) {
                this.var_542 = true;
            }

            if (this.var_542) {
                return false;
            }
        }

        for (int var5 = 2; var5 < this.var_aa; var5++) {
            if (this.var_43[var5] != null && this.var_43[var5].sub_31d(var1 - this.sub_130(), var2 - this.sub_147())) {
                this.var_43[this.var_1b7].sub_34c(false);
                this.var_1b7 = var5;
                this.var_43[this.var_1b7].sub_137(true, (byte)5);
            }
        }

        return false;
    }

    public final void sub_282() {
        this.var_aa = 2;
    }

    public final void sub_28c(int var1) {
        this.var_2ca = 0;
    }

    public final void sub_2d8(int var1) {
        this.var_43[this.var_1b7].sub_34c(false);
        this.var_1b7 = var1;
        this.var_43[this.var_1b7].sub_137(true, (byte)5);
    }

    public final void sub_33c(int var1) {
        this.var_49d = -1;
    }
}
