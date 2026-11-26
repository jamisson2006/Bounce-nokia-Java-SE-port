/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public class Class_17f8
extends Class_8d4 {
    protected Class_594 var_21 = null;
    private Class_594[] var_89 = null;
    protected int var_fa = 0;
    protected int var_159 = 0;
    private boolean var_1fb = false;

    public Class_17f8(Class_8d4 class_8d4, int n, int n2) {
        super(class_8d4, 0, 0, 0, 0);
        this.sub_20f(true);
        this.sub_34c(false);
        this.sub_2e(n2);
        this.var_89 = new Class_594[n];
        if (this.var_21 != null) {
            this.sub_ed(this.var_21.sub_106());
        } else {
            this.sub_ed(this.var_3f3.sub_106());
        }
        n = 1;
        class_8d4 = this;
        this.var_159 = n;
    }

    public final void sub_2e(int n) {
        if (n >= 0) {
            this.var_21 = new Class_594((Class_8d4)this, 0, 0, n, Class_410.var_f7);
        }
    }

    public final void sub_44(boolean bl) {
        this.var_1fb = true;
    }

    public final boolean sub_139(int n) {
        if (!this.sub_1c9()) {
            return false;
        }
        if (Class_410.sub_1e4(n) == (!this.var_1fb ? 2 : 5) && this.var_159 < this.var_fa - 1) {
            this.var_159 = (this.var_159 + 1) % this.var_fa;
            return true;
        }
        if (Class_410.sub_1e4(n) == (!this.var_1fb ? 5 : 2) && this.var_159 > 0) {
            this.var_159 = (this.var_159 - 1 + this.var_fa) % this.var_fa;
            return true;
        }
        if (Class_410.sub_1e4(n) == 1) {
            this.sub_34c(false);
            return true;
        }
        if (Class_410.sub_1e4(n) == 6) {
            this.sub_34c(false);
            return true;
        }
        return false;
    }

    protected void sub_5b(Graphics graphics, int n, int n2) {
        if (this.sub_1c9()) {
            this.var_89[this.var_159].var_343 = true;
        }
        this.var_89[this.var_159].sub_253();
        this.var_89[this.var_159].sub_a0(graphics, n + this.sub_130(), n2 + this.sub_147(), this.var_3f3.sub_106());
    }

    public final void sub_109(Graphics graphics, int n, int n2) {
        if (this.var_21 != null) {
            this.var_21.sub_a0(graphics, n + this.sub_130() + (this.sub_106() - this.var_21.sub_106()) / 2, n2 + this.sub_147(), this.var_3f3.sub_106());
        }
        int n3 = 0;
        if (this.var_21 != null) {
            n3 = this.var_21.sub_8f();
        }
        this.sub_5b(graphics, n, n2 + n3);
        if (this.sub_1c9()) {
            Class_410.var_f7.sub_14();
            if (Class_2b1.sub_9db() == 0) {
                if (!this.var_1fb && this.var_159 < this.var_fa - 1 || this.var_1fb && this.var_159 > 0) {
                    Class_410.var_f7.sub_46a(graphics, "<", n + this.sub_130() - Class_410.var_f7.sub_2b2('<') - 2, n2 + this.sub_147() + n3);
                }
                if (this.var_1fb && this.var_159 < this.var_fa - 1 || !this.var_1fb && this.var_159 > 0) {
                    Class_410.var_f7.sub_46a(graphics, ">", n + this.sub_130() + this.sub_106() + 2, n2 + this.sub_147() + n3);
                }
            } else if (Class_2b1.sub_9db() == 1) {
                if (this.var_159 < this.var_fa - 1) {
                    Class_410.var_f7.sub_46a(graphics, "<", Class_410.var_a97 - (n2 + this.sub_147() + n3), n + this.sub_130() - Class_410.var_f7.sub_2b2('<') - 2);
                }
                if (this.var_159 > 0) {
                    Class_410.var_f7.sub_46a(graphics, ">", Class_410.var_a97 - (n2 + this.sub_147() + n3), n + this.sub_130() + this.sub_106() + 2);
                }
            } else if (Class_2b1.sub_9db() == 3) {
                if (this.var_159 < this.var_fa - 1) {
                    Class_410.var_f7.sub_46a(graphics, "<", n2 + this.sub_147() + n3, graphics.getClipHeight() - (n + this.sub_130() - Class_410.var_f7.sub_2b2('<') - 2));
                }
                if (this.var_159 > 0) {
                    Class_410.var_f7.sub_46a(graphics, ">", n2 + this.sub_147() + n3, graphics.getClipHeight() - (n + this.sub_130() + this.sub_106() + 2));
                }
            }
            Class_410.var_f7.sub_35();
        }
        if (this.var_89[this.var_159] != null) {
            this.var_89[this.var_159].var_343 = false;
        }
    }

    public final void sub_85(int n) {
        this.var_89[this.var_fa] = new Class_594((Class_8d4)this, 0, 0, n, Class_410.var_f7);
        this.var_89[this.var_fa].sub_d2(this.sub_235());
        ++this.var_fa;
    }

    public void sub_d2(byte by) {
        this.var_2ec = by;
        for (by = 0; by < this.var_fa; by = (byte)(by + 1)) {
            this.var_89[by].sub_d2(this.sub_235());
        }
    }

    public final int sub_9e() {
        return this.var_159;
    }

    public final Class_594 sub_111(int n) {
        return this.var_89[n];
    }

    public final void sub_143(int n) {
        this.var_159 = n;
    }

    public int sub_106() {
        int n = this.var_21 != null ? this.var_21.sub_dd(this.var_3f3.sub_106()) : this.var_3f3.sub_106();
        return n;
    }

    public void sub_de(int n) {
        if (this.var_21 != null) {
            this.var_21.sub_de(n);
        }
        for (int i = 0; i < this.var_fa; ++i) {
            this.var_89[i].sub_de(n);
        }
    }

    public int sub_8f() {
        if (this.var_21 == null && this.var_89[this.var_159] != null) {
            return this.var_89[this.var_159].sub_8f() + 3;
        }
        if (this.var_89[this.var_159] == null) {
            return this.var_21.sub_8f() + 3;
        }
        return this.var_21.sub_8f() + this.var_89[this.var_159].sub_8f() + 3;
    }

    public final int sub_176() {
        if (this.var_159 < this.var_fa - 1 && this.var_159 > 0) {
            return 2;
        }
        if (this.var_159 < this.var_fa - 1) {
            return 3;
        }
        if (this.var_159 > 0) {
            return 4;
        }
        return -1;
    }

    public final int sub_172() {
        return this.var_fa;
    }

    public void sub_117() {
        this.var_fa = 0;
    }

    public final boolean sub_28c(int n, int n2) {
        int n3;
        if (!this.sub_1c9()) {
            return super.sub_28c(n, n2);
        }
        if (!this.var_1fb && this.var_159 < this.var_fa - 1 || this.var_1fb && this.var_159 > 0) {
            n3 = this.sub_130() - Class_410.var_f7.sub_2b2('<') - 2 - 20;
            if (n2 >= this.sub_147() && n2 < this.sub_147() + this.sub_8f() && n > n3 && n < n3 + 50) {
                KORa.sub_178();
                this.sub_139(Class_410.sub_352());
                return true;
            }
        }
        if (this.var_1fb && this.var_159 < this.var_fa - 1 || !this.var_1fb && this.var_159 > 0) {
            n3 = this.sub_130() + this.sub_106() + 2 - 20;
            if (n2 >= this.sub_147() && n2 < this.sub_147() + this.sub_8f() && n > n3 && n < n3 + 50) {
                KORa.sub_178();
                this.sub_139(Class_410.sub_39a());
                return true;
            }
        }
        return false;
    }
}

