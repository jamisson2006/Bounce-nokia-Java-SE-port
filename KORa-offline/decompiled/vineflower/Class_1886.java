public final class Class_1886 {
    private Class_4c3[] var_15 = null;
    private String[] var_125 = null;
    private Class_d5e var_229 = null;
    private int var_23e = 0;

    public Class_1886(Class_d5e var1) {
        this.var_15 = new Class_4c3[100];
        this.var_125 = new String[100];
        this.var_229 = var1;
        this.var_23e = 0;
    }

    private int sub_1e(String var1) {
        for (int var2 = 0; var2 < this.var_23e; var2++) {
            if (var1.compareTo(this.var_125[var2]) == 0) {
                return var2;
            }
        }

        return -1;
    }

    public final Class_4c3 sub_30(String var1, String var2, boolean var3) {
        return this.sub_9e(var1, var2, var3, false);
    }

    public final Class_4c3 sub_66(String var1, String var2) {
        int var3;
        if ((var3 = this.sub_1e(var1)) < 0) {
            return this.sub_1f7(var1, var2);
        } else {
            this.var_15[var3].sub_16c().getAppearance(0).setTexture(0, Class_670.var_15b.sub_18d(var2, true));
            return this.var_15[var3];
        }
    }

    public final Class_4c3 sub_9e(String var1, String var2, boolean var3, boolean var4) {
        int var5;
        if ((var5 = this.sub_1e(var1)) < 0) {
            return this.sub_1db(var1, var2, var3, var4);
        } else {
            this.var_15[var5].sub_16c().getAppearance(0).setTexture(0, Class_670.var_15b.sub_18d(var2, var3));
            return this.var_15[var5];
        }
    }

    public final Class_4c3 sub_ee(String var1, String var2) {
        int var3;
        if ((var3 = this.sub_1e(var1)) < 0) {
            return this.sub_1f7(var1, var2);
        } else {
            this.var_15[var3] = new Class_b49(this.var_229, var1, var2, Class_2b1.var_147, true);
            return this.var_15[var3];
        }
    }

    public final Class_4c3 sub_111(String var1, String var2, boolean var3) {
        return this.sub_16e(var1, var2, var3, false);
    }

    public final Class_4c3 sub_16e(String var1, String var2, boolean var3, boolean var4) {
        int var5;
        if ((var5 = this.sub_1e(var1)) < 0) {
            return this.sub_1db(var1, var2, var3, var4);
        } else {
            this.var_15[var5] = new Class_4c3(this.var_229, var1, var2, Class_2b1.var_147, var3, var4);
            return this.var_15[var5];
        }
    }

    public final Class_4c3 sub_1a1(String var1, String var2, boolean var3, String var4) {
        if ((var3 = this.sub_1e(var1)) < 0) {
            boolean var6 = false;
            boolean var10 = false;
            this.var_15[this.var_23e] = new Class_4c3(this.var_229, var1, var2, Class_2b1.var_147, var10, false, var4);
            this.var_125[this.var_23e] = var1;
            this.var_23e++;
            return this.var_15[this.var_23e - 1];
        } else {
            this.var_15[var3] = new Class_4c3(this.var_229, var1, var2, Class_2b1.var_147, false, false, var4);
            return this.var_15[var3];
        }
    }

    private Class_4c3 sub_1db(String var1, String var2, boolean var3, boolean var4) {
        this.var_15[this.var_23e] = new Class_4c3(this.var_229, var1, var2, Class_2b1.var_147, var3, var4);
        this.var_125[this.var_23e] = var1;
        this.var_23e++;
        return this.var_15[this.var_23e - 1];
    }

    private Class_4c3 sub_1f7(String var1, String var2) {
        this.var_15[this.var_23e] = new Class_b49(this.var_229, var1, var2, Class_2b1.var_147, true);
        this.var_125[this.var_23e] = var1;
        this.var_23e++;
        return this.var_15[this.var_23e - 1];
    }

    public final void sub_256() {
        for (int var1 = 0; var1 < this.var_23e; var1++) {
            this.var_15[var1].sub_1f2();
            this.var_15[var1] = null;
        }

        this.var_15 = null;
        this.var_229 = null;
        this.var_125 = null;
    }
}
