/*
 * Decompiled with CFR 0.152.
 */
public abstract class Class_ae2
extends Class_8d4 {
    private boolean var_14 = true;

    public Class_ae2(Class_170 class_8d4) {
        super(class_8d4, 0, 0, 0, 0);
        class_8d4 = this;
        this.var_14 = true;
    }

    public abstract void sub_19(byte var1, int var2);

    protected final void sub_35(byte by, int n, int n2) {
        if (Class_2b1.sub_3b()) {
            this.var_f1 = Class_410.var_a97 - (n2 + 28) / 2;
            this.var_185 = 0;
            if (by == 2) {
                this.var_185 += 4;
                return;
            }
            if (by == 1) {
                this.var_185 += (Class_410.var_aa9 - n) / 2;
                return;
            }
            if (by == 0) {
                this.var_185 += Class_410.var_aa9 - n - 4;
                return;
            }
            if (by == 4) {
                this.var_185 += 34;
                return;
            }
            if (by == 3) {
                this.var_185 += Class_410.var_aa9 - n - 4 - 30;
            }
            return;
        }
        this.var_185 = this.var_3f3.sub_147() + this.var_3f3.sub_8f() - (n2 + 0 + 1) / 2;
        this.var_f1 = this.var_3f3.sub_130();
        if (by == 0) {
            this.var_f1 += 4;
            return;
        }
        if (by == 1) {
            this.var_f1 += (this.var_3f3.sub_106() - n) / 2;
            return;
        }
        if (by == 2) {
            this.var_f1 += this.var_3f3.sub_106() - n - 4;
            return;
        }
        if (by == 3) {
            this.var_f1 += 34;
            return;
        }
        if (by == 4) {
            this.var_f1 += this.var_3f3.sub_106() - n - 4 - 30;
        }
    }

    public final boolean sub_139(int n) {
        return false;
    }

    public final boolean sub_7a() {
        return this.var_14;
    }
}

