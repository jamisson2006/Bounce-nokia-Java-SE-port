/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public abstract class Class_8d4 {
    protected int var_f1 = 0;
    protected int var_10a = -10000;
    protected int var_185 = 0;
    protected int var_293 = 0;
    protected int var_2d0 = 0;
    protected byte var_2ec = 0;
    private boolean var_30c = false;
    protected boolean var_343 = false;
    protected Class_8d4 var_3f3 = null;
    private boolean var_413 = false;

    public Class_8d4(Class_8d4 class_8d4, int n, int n2, int n3, int n4) {
        Class_8d4 class_8d42 = class_8d4;
        class_8d4 = this;
        this.var_3f3 = class_8d42;
        this.sub_53(n);
        int n5 = n2;
        class_8d4 = this;
        this.var_185 = n5;
        n5 = n3;
        class_8d4 = this;
        this.var_293 = n5;
        n5 = n4;
        class_8d4 = this;
        this.var_2d0 = n5;
    }

    public final void sub_39(Class_8d4 class_8d4) {
        this.var_3f3 = class_8d4;
    }

    public abstract void sub_109(Graphics var1, int var2, int var3);

    public abstract boolean sub_139(int var1);

    private void sub_53(int n) {
        this.var_f1 = n;
        if (this.var_10a == -10000) {
            this.var_10a = n;
        }
    }

    public final void sub_a9(int n) {
        this.var_185 = n;
    }

    public final void sub_ed(int n) {
        this.var_293 = n;
    }

    public final void sub_11a(int n) {
        this.var_2d0 = n;
    }

    public void sub_de(int n) {
    }

    public int sub_130() {
        return this.var_f1 + this.var_10a;
    }

    public int sub_147() {
        return this.var_185;
    }

    public int sub_106() {
        return this.var_293;
    }

    public int sub_8f() {
        return this.var_2d0;
    }

    public final boolean sub_1a8() {
        return this.var_30c;
    }

    public final boolean sub_1c9() {
        Class_8d4 class_8d4 = this;
        return class_8d4.var_30c && this.var_343;
    }

    protected final void sub_20f(boolean bl) {
        this.var_30c = bl;
    }

    public void sub_34c(boolean bl) {
        Class_8d4 class_8d4 = this;
        this.var_343 = class_8d4.var_30c && bl;
    }

    public void sub_137(boolean bl, byte by) {
        this.sub_34c(true);
    }

    public void sub_d2(byte by) {
        this.var_2ec = by;
    }

    public final byte sub_235() {
        return this.var_2ec;
    }

    public void sub_253() {
        if (this.var_3f3 == null) {
            this.sub_d2((byte)0);
        }
        Class_8d4 class_8d4 = this;
        if (class_8d4.var_2ec == 0) {
            this.sub_53(0);
            return;
        }
        class_8d4 = this;
        if (class_8d4.var_2ec == 1) {
            this.sub_53((this.var_3f3.sub_106() - this.sub_106()) / 2);
            return;
        }
        class_8d4 = this;
        if (class_8d4.var_2ec == 2) {
            this.sub_53(this.var_3f3.sub_106() - this.sub_106());
        }
    }

    public abstract int sub_176();

    public void sub_26e(float f) {
    }

    public boolean sub_28c(int n, int n2) {
        return n >= 0 && n2 >= this.sub_147() && n < Class_410.var_a97 && n2 < this.sub_147() + this.sub_8f();
    }

    public void sub_2f0(int n, int n2) {
        this.var_413 = false;
    }

    public boolean sub_31d(int n, int n2) {
        this.var_413 = false;
        if (n >= this.sub_130() && n2 >= this.sub_147() && n < this.sub_130() + this.sub_106() && n2 < this.sub_147() + this.sub_8f()) {
            this.var_413 = true;
        }
        return this.var_413;
    }
}

