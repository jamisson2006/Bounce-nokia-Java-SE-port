/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public class Class_1082
extends Class_8d4 {
    protected Class_8d4[] var_43 = null;
    protected int var_aa = 0;
    private int var_fb = 0;
    protected int var_1b7 = -1;
    private boolean var_204 = false;
    private int var_2ca = 0;
    protected int var_306 = 0;
    protected static int var_36f = 2;
    private int var_3c8 = 6;
    protected float var_3d5 = 0.0f;
    public boolean var_41a = false;
    protected int var_433 = 2500;
    private float var_43e = 1.0f;
    private int var_49d = -1;
    private boolean var_542 = false;
    public boolean var_590 = false;
    private boolean var_5df = false;

    public Class_1082(Class_8d4 class_8d4, int n, int n2, int n3, int n4, int n5, boolean bl) {
        super(class_8d4, n, n2, n3, n4);
        this.var_43 = new Class_8d4[n5];
        this.var_aa = 0;
        this.var_fb = Class_410.var_90f;
        this.var_204 = bl;
        this.var_306 = n4;
        this.sub_d2((byte)1);
    }

    public final float sub_85() {
        return this.var_3d5;
    }

    public void sub_21a() {
        this.var_3d5 = this.sub_8f();
    }

    public boolean sub_163() {
        return this.var_3d5 >= (float)this.sub_8f();
    }

    public void sub_20c() {
        this.var_41a = true;
    }

    public void sub_26e(float f) {
        if (this.var_41a) {
            this.var_3d5 += f * (float)this.var_433;
            if (this.var_3d5 >= (float)this.sub_8f()) {
                this.var_41a = false;
                return;
            }
        } else if (this.var_3d5 > 0.0f) {
            this.var_3d5 -= f * (float)this.var_433;
            if (this.var_3d5 < 0.0f) {
                this.var_3d5 = 0.0f;
            }
        }
    }

    public final int sub_8f() {
        return super.sub_8f() + this.var_3c8;
    }

    public final void sub_93(float f) {
        this.var_43e = f;
    }

    public void sub_109(Graphics graphics, int n, int n2) {
        int n3;
        n2 += (int)this.var_3d5;
        int n4 = graphics.getClipX();
        int n5 = graphics.getClipY();
        int n6 = graphics.getClipWidth();
        int n7 = graphics.getClipHeight();
        this.sub_ed(Class_2b1.sub_9db() % 2 == 0 ? n6 : n7);
        this.var_306 = n3 = (int)((float)(Class_2b1.sub_9db() % 2 == 0 ? n7 : n6) * this.var_43e);
        if (this.sub_8f() > n3) {
            this.sub_11a(n3 - this.var_3c8);
        }
        this.sub_a9((Class_2b1.sub_9db() % 2 == 0 ? n7 : n6) - this.sub_8f());
        n3 = Class_410.var_f7.sub_57b(true) + 6;
        if (this.var_204) {
            this.sub_a9(this.var_185 + n3);
        }
        if (Class_2b1.sub_9db() == 0) {
            graphics.setClip(this.sub_130() + n, this.var_185 + n2 - n3, this.sub_106(), this.sub_8f() + n3);
            graphics.setColor(0x555555);
            Class_410.sub_2cf(graphics, this.sub_130() + n, this.var_185 + n2, this.sub_106(), this.sub_8f(), 0x555555, 0x888888, true);
            if (this.var_204) {
                graphics.setColor(0x9C0000);
                Class_410.sub_2cf(graphics, this.sub_130() + n, this.var_185 + n2 - n3, this.sub_106(), n3, 0x9C0000, 0xCF0000, true);
                this.var_43[0].sub_d2((byte)2);
                this.var_43[0].sub_a9(0);
                this.var_43[0].sub_253();
                this.var_43[0].sub_109(graphics, n + this.sub_130() - 3, this.var_185 + n2 - n3 + 3);
                graphics.setColor(0x470000);
                graphics.drawLine(this.sub_130() + n, this.var_185 + n2 - n3, this.sub_130() + n + this.sub_106() - 1, this.var_185 + n2 - n3);
                graphics.drawLine(this.sub_130() + n, this.var_185 + n2, this.sub_130() + n + this.sub_106() - 1, this.var_185 + n2);
            }
            graphics.setClip(this.sub_130() + n, this.var_185 + n2 + 4 + Class_410.var_90f, this.sub_106(), this.sub_8f() - 2 * (4 + Class_410.var_90f) - this.var_3c8);
            n3 = Class_410.var_90f;
            for (int i = 1; i < this.var_aa; ++i) {
                this.var_43[i].sub_a9(n3);
                n3 += this.var_43[i].sub_8f() + var_36f;
                this.var_43[i].sub_253();
                this.var_43[i].sub_109(graphics, n + this.sub_130(), this.sub_147() + n2);
            }
            graphics.setClip(n4, n5, n6, n7);
            return;
        }
        if (Class_2b1.sub_9db() == 3) {
            graphics.setClip(this.var_185 + n2 - n3, this.sub_130() + n, this.sub_8f() + n3, this.sub_106());
            graphics.setColor(0x555555);
            Class_410.sub_2cf(graphics, this.var_185 + n2, this.sub_130() + n, this.sub_8f(), this.sub_106(), 0x555555, 0x888888, false);
            if (this.var_204) {
                graphics.setColor(0x9C0000);
                Class_410.sub_2cf(graphics, this.var_185 + n2 - n3, this.sub_130() + n, n3, this.sub_106(), 0x9C0000, 0xCF0000, false);
                this.var_43[0].sub_d2((byte)2);
                this.var_43[0].sub_a9(0);
                this.var_43[0].sub_253();
                this.var_43[0].sub_109(graphics, n + this.sub_130() - 3, this.var_185 + n2 - n3 + 3);
                graphics.setColor(0x470000);
                graphics.drawLine(this.var_185 + n2 - n3, this.sub_130() + n, this.var_185 + n2 - n3, this.sub_130() + n + this.sub_106() - 1);
                graphics.drawLine(this.var_185 + n2, this.sub_130() + n, this.var_185 + n2, this.sub_130() + n + this.sub_106() - 1);
            }
            graphics.setClip(this.var_185 + n2 + 4 + Class_410.var_90f, this.sub_130() + n, this.sub_8f() - 2 * (4 + Class_410.var_90f), this.sub_106());
            n3 = Class_410.var_90f;
            for (int i = 1; i < this.var_aa; ++i) {
                this.var_43[i].sub_a9(n3);
                n3 += this.var_43[i].sub_8f() + var_36f;
                this.var_43[i].sub_253();
                this.var_43[i].sub_109(graphics, n + this.sub_130(), this.sub_147() + n2);
            }
            graphics.setClip(n4, n5, n6, n7);
            return;
        }
        if (Class_2b1.sub_9db() == 1) {
            graphics.setClip(n6 - (this.var_185 + n2 - n3) - this.sub_8f() - n3, this.sub_130() + n, this.sub_8f() + n3, this.sub_106());
            graphics.setColor(0x555555);
            Class_410.sub_2cf(graphics, n6 - (this.var_185 + n2) - this.sub_8f(), this.sub_130() + n, this.sub_8f(), this.sub_106(), 0x888888, 0x555555, false);
            if (this.var_204) {
                graphics.setColor(0x9C0000);
                Class_410.sub_2cf(graphics, n6 - (this.var_185 + n2 - n3) - n3, this.sub_130() + n, n3, this.sub_106(), 0xCF0000, 0x9C0000, false);
                this.var_43[0].sub_d2((byte)2);
                this.var_43[0].sub_a9(0);
                this.var_43[0].sub_253();
                this.var_43[0].sub_109(graphics, n + this.sub_130() - 3, this.var_185 + n2 - n3 + 3);
                graphics.setColor(0x470000);
                graphics.drawLine(n6 - (this.var_185 + n2 - n3), this.sub_130() + n, n6 - (this.var_185 + n2 - n3), this.sub_130() + n + this.sub_106() - 1);
                graphics.drawLine(n6 - (this.var_185 + n2), this.sub_130() + n, n6 - (this.var_185 + n2), this.sub_130() + n + this.sub_106() - 1);
            }
            graphics.setClip(n6 - (this.var_185 + n2 + 4 + Class_410.var_90f) - this.sub_8f() + 2 * (4 + Class_410.var_90f), this.sub_130() + n, this.sub_8f() - 2 * (4 + Class_410.var_90f), this.sub_106());
            n3 = Class_410.var_90f;
            for (int i = 1; i < this.var_aa; ++i) {
                this.var_43[i].sub_a9(n3);
                n3 += this.var_43[i].sub_8f() + var_36f;
                this.var_43[i].sub_253();
                this.var_43[i].sub_109(graphics, n + this.sub_130(), this.sub_147() + n2);
            }
            graphics.setClip(n4, n5, n6, n7);
        }
    }

    protected void sub_38() {
        for (int i = 0; i < this.var_aa; ++i) {
            int n = (this.var_aa + this.var_1b7 - 1 - i) % this.var_aa;
            if (!this.var_43[n].sub_1a8()) continue;
            this.var_1b7 = n;
            this.var_43[n].sub_137(true, (byte)6);
            this.sub_bd(n);
            return;
        }
    }

    protected void sub_d2() {
        for (int i = 0; i < this.var_aa; ++i) {
            int n = (this.var_1b7 + 1 + i) % this.var_aa;
            if (!this.var_43[n].sub_1a8()) continue;
            this.var_1b7 = n;
            this.var_43[n].sub_137(true, (byte)5);
            this.sub_bd(n);
            return;
        }
    }

    private void sub_bd(int n) {
        int n2 = this.sub_147() + this.var_43[n].sub_147();
        if (n2 + this.var_43[n].sub_8f() > this.var_185 + this.var_306 - Class_410.var_90f - 6 - this.var_3c8 - 10) {
            this.var_2ca += this.var_185 + this.var_306 - (n2 + this.var_43[n].sub_8f()) - Class_410.var_90f - 6 - this.var_3c8 - 10;
            return;
        }
        if (n2 < this.var_185 + this.var_3c8) {
            this.var_2ca -= n2 - this.var_185 - 2 * var_36f - Class_410.var_90f;
        }
    }

    public boolean sub_139(int n) {
        if (n == -195) {
            return true;
        }
        if (this.var_1b7 >= 0 && this.var_43[this.var_1b7].sub_139(n)) {
            if (!this.var_43[this.var_1b7].sub_1c9()) {
                if (Class_410.sub_1e4(n) == 1) {
                    this.sub_38();
                } else if (Class_410.sub_1e4(n) == 6) {
                    this.sub_d2();
                }
            }
            return true;
        }
        return false;
    }

    public final void sub_108(Class_8d4 class_8d4, byte by) {
        if (this.var_aa >= this.var_43.length) {
            return;
        }
        this.var_43[this.var_aa] = class_8d4;
        this.var_43[this.var_aa].sub_39(this);
        this.var_43[this.var_aa].sub_a9(this.var_fb);
        this.var_fb += this.var_43[this.var_aa].sub_8f();
        this.var_43[this.var_aa].sub_d2(by);
        this.var_43[this.var_aa].sub_d2(this.sub_235());
        if (this.var_1b7 < 0 && this.var_43[this.var_aa].sub_1a8()) {
            this.var_1b7 = this.var_aa;
            this.var_43[this.var_aa].sub_34c(true);
        }
        ++this.var_aa;
    }

    public final void sub_15c() {
        this.var_aa += 2;
    }

    public final void sub_183() {
        this.var_aa -= 2;
        Class_1082 class_1082 = this;
        class_1082.var_43[class_1082.var_1b7].sub_34c(false);
        class_1082.var_1b7 = 2;
        class_1082.var_43[class_1082.var_1b7].sub_137(true, (byte)5);
        class_1082.sub_bd(class_1082.var_1b7);
    }

    public final int sub_1b9() {
        return this.var_aa;
    }

    public final void sub_de(int n) {
        n = 0;
        for (int i = 0; i < this.var_aa; ++i) {
            this.var_43[i].sub_de(this.sub_106());
            n += this.var_43[i].sub_8f() + var_36f;
        }
        this.sub_11a(n += 10);
        Class_1082 class_1082 = this;
        class_1082.sub_a9(0);
    }

    public final int sub_147() {
        return this.var_185 + this.var_2ca;
    }

    public final int sub_176() {
        return -1;
    }

    public final Class_8d4 sub_1eb() {
        if (this.var_1b7 < 0) {
            return null;
        }
        return this.var_43[this.var_1b7];
    }

    public final int sub_233() {
        return this.var_1b7;
    }

    public final void sub_254(int n) {
        ((Class_594)this.var_43[0]).sub_151(n);
    }

    public final boolean sub_28c(int n, int n2) {
        boolean bl = false;
        for (int i = 2; i < this.var_aa; ++i) {
            if (bl || this.var_43[i] == null || !this.var_43[i].sub_28c(n, n2 - this.sub_147())) continue;
            this.var_43[this.var_1b7].sub_34c(false);
            this.var_1b7 = i;
            this.var_43[this.var_1b7].sub_137(true, (byte)5);
            this.sub_bd(this.var_1b7);
            bl = true;
        }
        return bl;
    }

    public final void sub_2f0(int n, int n2) {
        this.var_49d = -1;
        this.var_542 = false;
        for (int i = 2; i < this.var_aa; ++i) {
            if (this.var_43[i] == null) continue;
            this.var_43[i].sub_2f0(n, n2);
        }
    }

    public final boolean sub_31d(int n, int n2) {
        int n3;
        if (!this.var_590) {
            n3 = this.var_2ca;
            if (this.var_49d >= 0) {
                this.var_2ca += n2 - this.var_49d;
                int n4 = this.var_fb - this.sub_8f() + Class_410.var_f7.sub_57b(true) + 7 + 30;
                if (n4 < 70) {
                    n4 = 0;
                }
                if (this.var_2ca > 0) {
                    this.var_2ca = 0;
                }
                if (this.var_2ca < -n4) {
                    this.var_2ca = -n4;
                }
            }
            this.var_49d = n2;
            if (n3 != this.var_2ca) {
                this.var_542 = true;
            }
            if (this.var_542) {
                return false;
            }
        }
        for (n3 = 2; n3 < this.var_aa; ++n3) {
            if (this.var_43[n3] == null || !this.var_43[n3].sub_31d(n - this.sub_130(), n2 - this.sub_147())) continue;
            this.var_43[this.var_1b7].sub_34c(false);
            this.var_1b7 = n3;
            this.var_43[this.var_1b7].sub_137(true, (byte)5);
        }
        return false;
    }

    public final void sub_282() {
        this.var_aa = 2;
    }

    public final void sub_28c(int n) {
        this.var_2ca = 0;
    }

    public final void sub_2d8(int n) {
        this.var_43[this.var_1b7].sub_34c(false);
        this.var_1b7 = n;
        this.var_43[this.var_1b7].sub_137(true, (byte)5);
    }

    public final void sub_33c(int n) {
        this.var_49d = -1;
    }
}

