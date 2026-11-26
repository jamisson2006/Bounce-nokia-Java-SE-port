/*
 * Decompiled with CFR 0.152.
 */
public final class Class_33f {
    int var_48;
    private long var_85;

    public Class_33f() {
        Class_33f class_33f = this;
        this.var_48 = 0;
        class_33f.var_85 = System.currentTimeMillis();
    }

    public final void sub_1a() {
        long l = System.currentTimeMillis();
        this.var_48 = (int)((long)this.var_48 + (l - this.var_85)) / 2;
        this.var_85 = l;
    }
}

