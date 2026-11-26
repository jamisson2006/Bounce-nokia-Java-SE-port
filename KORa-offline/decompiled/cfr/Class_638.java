/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class Class_638
extends Class_594 {
    public int var_72 = 0;
    private boolean var_b5 = false;
    private int var_f0 = -1;

    public Class_638(Class_8d4 class_8d4, int n, int n2, int n3, Class_13d4 class_13d4, int n4) {
        super(null, 0, 0, n3, class_13d4);
        this.sub_20f(true);
        this.var_f0 = n4;
    }

    public final void sub_109(Graphics graphics, int n, int n2) {
        int n3 = this.var_3f3.sub_106();
        this.var_77.sub_14();
        int n4 = !this.var_b5 ? this.var_77.sub_215(Class_410.sub_117(this.var_72)) : this.var_77.sub_277(Class_410.sub_129(211));
        this.var_77.sub_35();
        super.sub_a0(graphics, n, n2, n3 - n4);
        this.var_77.sub_14();
        if (Class_2b1.sub_9db() == 0) {
            if (!this.var_b5) {
                this.var_77.sub_46a(graphics, Class_410.sub_117(this.var_72), n + this.sub_130() + this.sub_106() - n4, n2 + this.sub_147());
            } else {
                this.var_77.sub_47f(graphics, Class_410.sub_129(211), n + this.sub_130() + this.sub_106() - n4, n2 + this.sub_147());
            }
        } else if (Class_2b1.sub_9db() == 1) {
            if (!this.var_b5) {
                this.var_77.sub_46a(graphics, Class_410.sub_117(this.var_72), Class_410.var_a97 - (n2 + this.sub_147()), n + this.sub_130() + this.sub_106() - n4);
            } else {
                this.var_77.sub_47f(graphics, Class_410.sub_129(211), Class_410.var_a97 - (n2 + this.sub_147()), n + this.sub_130() + this.sub_106() - n4);
            }
        } else if (Class_2b1.sub_9db() == 3) {
            if (!this.var_b5) {
                this.var_77.sub_46a(graphics, Class_410.sub_117(this.var_72), n2 + this.sub_147(), Class_410.var_aa9 - (n + this.sub_130() + this.sub_106() - n4));
            } else {
                this.var_77.sub_47f(graphics, Class_410.sub_129(211), n2 + this.sub_147(), Class_410.var_aa9 - (n + this.sub_130() + this.sub_106() - n4));
            }
        }
        this.var_77.sub_35();
    }

    public final int sub_106() {
        int n = !this.var_b5 ? this.var_77.sub_215(Class_410.sub_117(this.var_72)) : this.var_77.sub_277(Class_410.sub_129(211));
        return super.sub_dd(this.var_3f3.sub_106() - n) + n;
    }

    public final int sub_dd(int n) {
        int n2 = !this.var_b5 ? this.var_77.sub_215(Class_410.sub_117(this.var_72)) : this.var_77.sub_277(Class_410.sub_129(211));
        return super.sub_dd(n - n2) + n2;
    }

    public final boolean sub_139(int n) {
        if (this.var_b5 && n < Integer.MAX_VALUE) {
            Class_2b1.sub_127(this.var_f0, n);
            int n2 = n;
            Class_638 class_638 = this;
            this.var_72 = n2;
            this.var_b5 = false;
            return true;
        }
        if (!this.sub_1c9()) {
            return false;
        }
        if (Class_410.sub_18b(n) == -5 || Class_410.sub_18b(n) == -6 || Class_410.sub_1e4(n) == 5 || Class_410.sub_1e4(n) == 8) {
            this.var_b5 = true;
            return true;
        }
        if (Class_410.sub_1e4(n) == 1 || Class_410.sub_1e4(n) == 6) {
            this.sub_34c(false);
            return true;
        }
        return false;
    }

    public final void sub_34c(boolean bl) {
        super.sub_34c(bl);
        this.var_b5 = false;
    }
}

