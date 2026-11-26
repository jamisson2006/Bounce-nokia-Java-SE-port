public abstract class Class_ae2 extends Class_8d4 {
    private boolean var_14 = true;

    public Class_ae2(Class_170 var1) {
        super(var1, 0, 0, 0, 0);
        this.var_14 = true;
    }

    public abstract void sub_19(byte var1, int var2);

    protected final void sub_35(byte var1, int var2, int var3) {
        if (Class_2b1.sub_3b()) {
            this.var_f1 = Class_410.var_a97 - (var3 + 28) / 2;
            this.var_185 = 0;
            if (var1 == 2) {
                this.var_185 += 4;
            } else if (var1 == 1) {
                this.var_185 = this.var_185 + (Class_410.var_aa9 - var2) / 2;
            } else if (var1 == 0) {
                this.var_185 = this.var_185 + (Class_410.var_aa9 - var2 - 4);
            } else if (var1 == 4) {
                this.var_185 += 34;
            } else {
                if (var1 == 3) {
                    this.var_185 = this.var_185 + (Class_410.var_aa9 - var2 - 4 - 30);
                }
            }
        } else {
            this.var_185 = this.var_3f3.sub_147() + this.var_3f3.sub_8f() - (var3 + 0 + 1) / 2;
            this.var_f1 = this.var_3f3.sub_130();
            if (var1 == 0) {
                this.var_f1 += 4;
            } else if (var1 == 1) {
                this.var_f1 = this.var_f1 + (this.var_3f3.sub_106() - var2) / 2;
            } else if (var1 == 2) {
                this.var_f1 = this.var_f1 + (this.var_3f3.sub_106() - var2 - 4);
            } else if (var1 == 3) {
                this.var_f1 += 34;
            } else {
                if (var1 == 4) {
                    this.var_f1 = this.var_f1 + (this.var_3f3.sub_106() - var2 - 4 - 30);
                }
            }
        }
    }

    public final boolean sub_139(int var1) {
        return false;
    }

    public final boolean sub_7a() {
        return this.var_14;
    }
}
