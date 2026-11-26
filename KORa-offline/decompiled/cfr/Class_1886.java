/*
 * Decompiled with CFR 0.152.
 */
public final class Class_1886 {
    private Class_4c3[] var_15 = new Class_4c3[100];
    private String[] var_125 = new String[100];
    private Class_d5e var_229 = null;
    private int var_23e = 0;

    public Class_1886(Class_d5e class_d5e) {
        this.var_229 = class_d5e;
        this.var_23e = 0;
    }

    private int sub_1e(String string) {
        for (int i = 0; i < this.var_23e; ++i) {
            if (string.compareTo(this.var_125[i]) != 0) continue;
            return i;
        }
        return -1;
    }

    public final Class_4c3 sub_30(String string, String string2, boolean bl) {
        return this.sub_9e(string, string2, bl, false);
    }

    public final Class_4c3 sub_66(String string, String string2) {
        int n = this.sub_1e(string);
        if (n < 0) {
            return this.sub_1f7(string, string2);
        }
        this.var_15[n].sub_16c().getAppearance(0).setTexture(0, Class_670.var_15b.sub_18d(string2, true));
        return this.var_15[n];
    }

    public final Class_4c3 sub_9e(String string, String string2, boolean bl, boolean bl2) {
        int n = this.sub_1e(string);
        if (n < 0) {
            return this.sub_1db(string, string2, bl, bl2);
        }
        this.var_15[n].sub_16c().getAppearance(0).setTexture(0, Class_670.var_15b.sub_18d(string2, bl));
        return this.var_15[n];
    }

    public final Class_4c3 sub_ee(String string, String string2) {
        int n = this.sub_1e(string);
        if (n < 0) {
            return this.sub_1f7(string, string2);
        }
        this.var_15[n] = new Class_b49(this.var_229, string, string2, Class_2b1.var_147, true);
        return this.var_15[n];
    }

    public final Class_4c3 sub_111(String string, String string2, boolean bl) {
        return this.sub_16e(string, string2, bl, false);
    }

    public final Class_4c3 sub_16e(String string, String string2, boolean bl, boolean bl2) {
        int n = this.sub_1e(string);
        if (n < 0) {
            return this.sub_1db(string, string2, bl, bl2);
        }
        this.var_15[n] = new Class_4c3(this.var_229, string, string2, Class_2b1.var_147, bl, bl2);
        return this.var_15[n];
    }

    public final Class_4c3 sub_1a1(String string, String string2, boolean n, String string3) {
        n = this.sub_1e(string);
        if (n < 0) {
            String string4 = string3;
            boolean bl = false;
            boolean bl2 = false;
            String string5 = string2;
            string2 = string;
            Class_1886 class_1886 = this;
            class_1886.var_15[class_1886.var_23e] = new Class_4c3(class_1886.var_229, string2, string5, Class_2b1.var_147, bl2, false, string4);
            class_1886.var_125[class_1886.var_23e] = string2;
            ++class_1886.var_23e;
            return class_1886.var_15[class_1886.var_23e - 1];
        }
        this.var_15[n] = new Class_4c3(this.var_229, string, string2, Class_2b1.var_147, false, false, string3);
        return this.var_15[n];
    }

    private Class_4c3 sub_1db(String string, String string2, boolean bl, boolean bl2) {
        this.var_15[this.var_23e] = new Class_4c3(this.var_229, string, string2, Class_2b1.var_147, bl, bl2);
        this.var_125[this.var_23e] = string;
        ++this.var_23e;
        return this.var_15[this.var_23e - 1];
    }

    private Class_4c3 sub_1f7(String string, String string2) {
        this.var_15[this.var_23e] = new Class_b49(this.var_229, string, string2, Class_2b1.var_147, true);
        this.var_125[this.var_23e] = string;
        ++this.var_23e;
        return this.var_15[this.var_23e - 1];
    }

    public final void sub_256() {
        for (int i = 0; i < this.var_23e; ++i) {
            this.var_15[i].sub_1f2();
            this.var_15[i] = null;
        }
        this.var_15 = null;
        this.var_229 = null;
        this.var_125 = null;
    }
}

