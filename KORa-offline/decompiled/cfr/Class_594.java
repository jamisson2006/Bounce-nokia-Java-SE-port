/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public class Class_594
extends Class_8d4 {
    private int var_63 = 0;
    protected Class_13d4 var_77 = null;
    private boolean var_92 = true;
    protected int var_bc = 0;

    public Class_594(Class_8d4 class_8d4, int n, int n2, int n3, Class_13d4 class_13d4) {
        this(class_8d4, n, n2, n3, class_13d4, true);
    }

    public Class_594(Class_8d4 class_8d4, int n, int n2, int n3, Class_13d4 class_13d4, boolean bl) {
        super(class_8d4, n, n2, 0, 0);
        this.var_77 = class_13d4;
        this.var_92 = bl;
        if (!this.var_92) {
            this.var_bc = 3;
        }
        n = n3;
        class_8d4 = this;
        this.var_63 = n;
        if (Class_410.sub_129(this.var_63).length == 0) {
            this.sub_11a(0);
        } else {
            this.sub_11a(this.var_77.sub_57b(this.var_92) + this.var_bc);
        }
        this.sub_ed(128);
        this.sub_20f(false);
    }

    public final int sub_3f() {
        return this.var_63;
    }

    public boolean sub_139(int n) {
        return false;
    }

    public void sub_109(Graphics graphics, int n, int n2) {
        this.sub_c3(graphics, n, n2, this.var_3f3.sub_106() - (this.var_10a << 1), this.var_92);
    }

    public void sub_88(Graphics graphics, int n, int n2, boolean bl) {
        this.sub_c3(graphics, n, n2, this.var_3f3.sub_106() - (this.var_10a << 1), bl);
    }

    protected void sub_93(Graphics graphics, int n, int n2) {
        if (!this.var_343) {
            return;
        }
        if (Class_2b1.sub_9db() == 0) {
            Class_410.sub_2cf(graphics, 0, n2 + this.sub_147() - 1, graphics.getClipWidth(), this.sub_8f(), 0xAAAAAA, 0x888888, true);
            return;
        }
        if (Class_2b1.sub_9db() == 1) {
            Class_410.sub_2cf(graphics, Class_410.var_a97 - (n2 + this.sub_147() - 1) - this.sub_8f(), 0, this.sub_8f(), graphics.getClipHeight(), 0x999999, 0x777777, true);
            return;
        }
        if (Class_2b1.sub_9db() == 3) {
            Class_410.sub_2cf(graphics, n2 + this.sub_147(), 0, this.sub_8f(), graphics.getClipHeight(), 0x999999, 0x777777, true);
        }
    }

    public void sub_a0(Graphics graphics, int n, int n2, int n3) {
        this.sub_c3(graphics, n, n2, n3, true);
    }

    public final void sub_c3(Graphics graphics, int n, int n2, int n3, boolean bl) {
        this.sub_93(graphics, n, n2);
        byte[] byArray = Class_410.sub_129(this.var_63);
        int n4 = 0;
        int n5 = 0;
        int n6 = 0;
        int n7 = 0;
        int n8 = 0;
        if (bl) {
            this.var_77.sub_14();
        }
        for (int i = 0; i <= byArray.length; ++i) {
            if (i == byArray.length || byArray[i] == Class_410.var_d0.sub_50(' ')) {
                if (n3 >= 0 && n5 > n3 && (i < byArray.length || n6 > 0)) {
                    ++n7;
                    n6 = 0;
                    n5 = n8;
                }
                if (i < byArray.length) {
                    n5 += this.var_77.sub_2f6(byArray[i]);
                }
                if (Class_2b1.sub_9db() == 0) {
                    this.var_77.sub_4c4(graphics, byArray, n4, i - n4, n6 + n + this.sub_130(), n2 + this.sub_147() + n7 * (this.var_77.sub_57b(bl) + 1 + this.var_bc), 0);
                } else if (Class_2b1.sub_9db() == 1) {
                    this.var_77.sub_4c4(graphics, byArray, n4, i - n4, Class_410.var_a97 - (n2 + this.sub_147() + n7 * (this.var_77.sub_57b(bl) + 1 + this.var_bc)), n6 + n + this.sub_130() - 2, 0);
                } else if (Class_2b1.sub_9db() == 3) {
                    this.var_77.sub_4c4(graphics, byArray, n4, i - n4, n2 + this.sub_147() + n7 * (this.var_77.sub_57b(bl) + 1 + this.var_bc) + 1, graphics.getClipHeight() - (n6 + n + this.sub_130()), 0);
                }
                n4 = i + 1;
                n6 = n5;
                n8 = 0;
                continue;
            }
            n5 += this.var_77.sub_2f6(byArray[i]);
            n8 += this.var_77.sub_2f6(byArray[i]);
        }
        if (bl) {
            this.var_77.sub_35();
        }
    }

    public int sub_106() {
        return this.var_77.sub_277(Class_410.sub_129(this.var_63));
    }

    public int sub_dd(int n) {
        if (n < 0) {
            return this.sub_106();
        }
        byte[] byArray = Class_410.sub_129(this.var_63);
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        for (int i = 0; i <= byArray.length; ++i) {
            if (i == byArray.length || byArray[i] == Class_410.var_d0.sub_50(' ')) {
                if (n2 > n && (i < byArray.length || n3 > 0)) {
                    if (n3 > n5) {
                        n5 = n3;
                    }
                    n2 = n4;
                }
                if (i < byArray.length) {
                    n2 += this.var_77.sub_2f6(byArray[i]);
                }
                n3 = n2;
                n4 = 0;
                continue;
            }
            n2 += this.var_77.sub_2f6(byArray[i]);
            n4 += this.var_77.sub_2f6(byArray[i]);
        }
        if (n2 > n5) {
            n5 = n2;
        }
        return n5;
    }

    public final int sub_130() {
        if (super.sub_130() > 0) {
            return super.sub_130();
        }
        return this.var_10a;
    }

    public final void sub_de(int n) {
        byte[] byArray = Class_410.sub_129(this.var_63);
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        for (int i = 0; i <= byArray.length; ++i) {
            if (i == byArray.length || byArray[i] == Class_410.var_d0.sub_50(' ')) {
                if (n >= 0 && n2 > n && (i < byArray.length || n3 > 0)) {
                    ++n4;
                    n2 = n5;
                }
                if (i < byArray.length) {
                    n2 += this.var_77.sub_2f6(byArray[i]);
                }
                n3 = n2;
                n5 = 0;
                continue;
            }
            n2 += this.var_77.sub_2f6(byArray[i]);
            n5 += this.var_77.sub_2f6(byArray[i]);
        }
        Class_594 class_594 = this;
        if (Class_410.sub_129(class_594.var_63).length == 0) {
            this.sub_11a(0);
            return;
        }
        this.sub_11a((n4 + 1) * (this.var_77.sub_57b(this.var_92) + 1 + this.var_bc));
    }

    public int sub_176() {
        return -1;
    }

    public final void sub_151(int n) {
        this.var_63 = n;
    }

    public boolean sub_28c(int n, int n2) {
        return false;
    }

    public final boolean sub_15c(int n, int n2) {
        return super.sub_28c(n, n2);
    }
}

