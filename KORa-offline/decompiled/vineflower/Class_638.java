import javax.microedition.lcdui.Graphics;

public final class Class_638 extends Class_594 {
    public int var_72 = 0;
    private boolean var_b5 = false;
    private int var_f0 = -1;

    public Class_638(Class_8d4 var1, int var2, int var3, int var4, Class_13d4 var5, int var6) {
        super(null, 0, 0, var4, var5);
        this.sub_20f(true);
        this.var_f0 = var6;
    }

    public final void sub_109(Graphics var1, int var2, int var3) {
        int var4 = this.var_3f3.sub_106();
        this.var_77.sub_14();
        int var5;
        if (!this.var_b5) {
            var5 = this.var_77.sub_215(Class_410.sub_117(this.var_72));
        } else {
            var5 = this.var_77.sub_277(Class_410.sub_129(211));
        }

        this.var_77.sub_35();
        super.sub_a0(var1, var2, var3, var4 - var5);
        this.var_77.sub_14();
        if (Class_2b1.sub_9db() == 0) {
            if (!this.var_b5) {
                this.var_77.sub_46a(var1, Class_410.sub_117(this.var_72), var2 + this.sub_130() + this.sub_106() - var5, var3 + this.sub_147());
            } else {
                this.var_77.sub_47f(var1, Class_410.sub_129(211), var2 + this.sub_130() + this.sub_106() - var5, var3 + this.sub_147());
            }
        } else if (Class_2b1.sub_9db() == 1) {
            if (!this.var_b5) {
                this.var_77
                    .sub_46a(var1, Class_410.sub_117(this.var_72), Class_410.var_a97 - (var3 + this.sub_147()), var2 + this.sub_130() + this.sub_106() - var5);
            } else {
                this.var_77.sub_47f(var1, Class_410.sub_129(211), Class_410.var_a97 - (var3 + this.sub_147()), var2 + this.sub_130() + this.sub_106() - var5);
            }
        } else if (Class_2b1.sub_9db() == 3) {
            if (!this.var_b5) {
                this.var_77
                    .sub_46a(var1, Class_410.sub_117(this.var_72), var3 + this.sub_147(), Class_410.var_aa9 - (var2 + this.sub_130() + this.sub_106() - var5));
            } else {
                this.var_77.sub_47f(var1, Class_410.sub_129(211), var3 + this.sub_147(), Class_410.var_aa9 - (var2 + this.sub_130() + this.sub_106() - var5));
            }
        }

        this.var_77.sub_35();
    }

    public final int sub_106() {
        int var1;
        if (!this.var_b5) {
            var1 = this.var_77.sub_215(Class_410.sub_117(this.var_72));
        } else {
            var1 = this.var_77.sub_277(Class_410.sub_129(211));
        }

        return super.sub_dd(this.var_3f3.sub_106() - var1) + var1;
    }

    public final int sub_dd(int var1) {
        int var2;
        if (!this.var_b5) {
            var2 = this.var_77.sub_215(Class_410.sub_117(this.var_72));
        } else {
            var2 = this.var_77.sub_277(Class_410.sub_129(211));
        }

        return super.sub_dd(var1 - var2) + var2;
    }

    public final boolean sub_139(int var1) {
        if (this.var_b5 && var1 < Integer.MAX_VALUE) {
            Class_2b1.sub_127(this.var_f0, var1);
            this.var_72 = var1;
            this.var_b5 = false;
            return true;
        } else if (!this.sub_1c9()) {
            return false;
        } else if (Class_410.sub_18b(var1) == -5 || Class_410.sub_18b(var1) == -6 || Class_410.sub_1e4(var1) == 5 || Class_410.sub_1e4(var1) == 8) {
            this.var_b5 = true;
            return true;
        } else if (Class_410.sub_1e4(var1) != 1 && Class_410.sub_1e4(var1) != 6) {
            return false;
        } else {
            this.sub_34c(false);
            return true;
        }
    }

    public final void sub_34c(boolean var1) {
        super.sub_34c(var1);
        this.var_b5 = false;
    }
}
