import java.io.IOException;
import java.io.InputStream;

public final class Class_46d {
    public static float var_1e = 7.0F;
    public static float var_6b = 1.0F * var_1e;
    public static float var_cc = 2.0F * var_6b;
    private Class_2e4 var_10d;
    private Class_1773[] var_14e;
    private int[] var_18a;
    private int[] var_1d6;
    private float[] var_20d;
    private boolean[] var_2ad;
    private boolean[] var_2fe;
    private String var_31f;
    private boolean var_362;
    private int var_3b5;
    private Class_c20 var_3ff;
    private static Class_141f var_44d = new Class_141f();
    private static float var_486 = 0.0F;
    private static float var_4e7 = 0.0F;
    private static float var_549 = 0.0F;
    private static float var_56d = 0.0F;
    public static boolean var_5af = false;
    private String var_5cc;
    private String var_626;

    public Class_46d() {
        byte[] var10000 = new byte[]{0, 0, 2, 0, 1, 1, 2, 2, 0, 2, 0, 2, 0, 0, 1, 1};
        this.var_10d = null;
        this.var_14e = null;
        this.var_18a = null;
        this.var_1d6 = null;
        this.var_20d = null;
        this.var_2ad = null;
        this.var_2fe = null;
        this.var_31f = null;
        this.var_362 = false;
        this.var_3b5 = 0;
        this.var_3ff = null;
        this.var_5cc = "";
        this.var_626 = "";
        this.var_2ad = new boolean[4];
        this.var_2fe = new boolean[4];
    }

    public Class_46d(String var1) {
        this();
        this.var_31f = var1;
    }

    public final void sub_40(boolean var1) {
        String var2 = this.var_5cc;
        if (this.var_5cc.compareTo("vl") == 0 && Class_2b1.sub_669() == 0) {
            var2 = "vl1";
        }

        boolean var3 = Class_2b1.var_189;
        Class_2b1.var_189 = true;
        if (!var1) {
            this.var_10d = Class_670.var_1bd
                .sub_9e("/models/" + (Class_2b1.var_189 ? "p/" : "np/") + var2, "/tex/" + (Class_2b1.var_56a ? "h/" : "") + this.var_626, false, true);
        } else {
            this.var_10d = Class_670.var_1bd
                .sub_16e("/models/" + (Class_2b1.var_189 ? "p/" : "np/") + var2, "/tex/" + (Class_2b1.var_56a ? "h/" : "") + this.var_626, false, true);
        }

        this.var_10d.sub_140(var_1e + 0.01F, var_1e + 0.01F, var_1e + 0.01F);
        Class_2b1.var_189 = var3;
        var_5af = Class_2b1.var_56a;
    }

    public final void sub_58(Class_d5e var1) {
        var_1e = 7.0F;
        if (Class_2b1.var_b25 == 2 && !Class_1022.var_13af) {
            var_1e = 9.0F;
        }

        var_6b = 1.0F * var_1e;
        var_cc = 2.0F * var_6b;
        InputStream var5 = Class_869.sub_2a(this.var_31f);
        this.var_5cc = Class_6fa.sub_5e(var5);
        this.var_626 = Class_6fa.sub_5e(var5);
        if (this.var_626.indexOf("texpack.png") >= 0) {
            if (Class_2b1.var_3fa == 2) {
                this.var_626 = "ts.png";
            } else if (Class_2b1.var_3fa == 3) {
                this.var_626 = "td.png";
            } else if (Class_2b1.var_3fa == 4) {
                this.var_626 = "tf.png";
            }
        }

        Class_6fa.sub_8a(var5);
        int var3 = Class_6fa.sub_8a(var5);
        if (var3 > 0) {
            this.var_14e = new Class_1773[var3];
        }

        for (int var10 = 0; var10 < this.var_14e.length; var10++) {
            Class_1773 var2 = new Class_1773(var_cc * (float)Class_6fa.sub_8a(var5) / 100.0F, var_cc * (float)Class_6fa.sub_8a(var5) / 100.0F);
            this.var_14e[var10] = var2;
        }

        var3 = Class_6fa.sub_8a(var5);
        if (var3 > 0) {
            this.var_18a = new int[var3];
        }

        for (int var12 = 0; var12 < this.var_18a.length; var12++) {
            this.var_18a[var12] = Class_6fa.sub_8a(var5);
        }

        var3 = Class_6fa.sub_8a(var5);
        if (var3 > 0) {
            this.var_1d6 = new int[var3];
        }

        this.var_20d = new float[this.var_1d6.length];

        for (int var6 = 0; var6 < this.var_1d6.length; var6++) {
            if ((var3 = Class_6fa.sub_8a(var5)) < 100) {
                this.var_1d6[var6] = var3;
                this.var_20d[var6] = 1000.0F;
            } else {
                this.var_1d6[var6] = Class_6fa.sub_8a(var5);
                this.var_20d[var6] = var_cc * (float)(var3 - 100) / 100.0F;
            }
        }

        for (int var7 = 0; var7 < 4; var7++) {
            this.var_2ad[var7] = Class_6fa.sub_8a(var5) != 0;
            if (this.var_2ad[var7]) {
                this.var_3b5++;
            }
        }

        if (Class_6fa.sub_8a(var5) != 0) {
            for (int var8 = 0; var8 < 4; var8++) {
                this.var_2fe[var8] = Class_6fa.sub_8a(var5) != 0;
            }
        } else {
            for (int var9 = 0; var9 < 4; var9++) {
                this.var_2fe[var9] = this.var_2ad[var9];
            }
        }

        Class_6fa.sub_8a(var5);
        this.var_3ff = new Class_c20(var5);

        try {
            var5.close();
        } catch (IOException var4) {
        }

        this.sub_40(false);
        this.var_362 = true;
    }

    public final boolean sub_a6() {
        return this.var_362;
    }

    public final void sub_e4(Class_994 var1, int var2, float var3, float var4, float var5) {
        this.var_10d.sub_d7(90.0F * (float)var2, 0.0F, 0.0F, 1.0F);
        this.var_10d.sub_b5(var3, var4, 0.0F);
        var1.sub_1e3(this.var_10d);
    }

    public final boolean sub_13c(int var1, float var2, float var3) {
        if (this.var_18a == null) {
            return false;
        } else {
            for (int var4 = 0; var4 < this.var_18a.length / 2; var4++) {
                var_486 = this.var_14e[this.var_18a[var4 << 1]].sub_10b();
                var_549 = this.var_14e[this.var_18a[var4 << 1]].sub_188();
                var_4e7 = this.var_14e[this.var_18a[(var4 << 1) + 1]].sub_10b();
                var_56d = this.var_14e[this.var_18a[(var4 << 1) + 1]].sub_188();
                if (var1 == 0) {
                    var_44d.sub_e3(var_cc - var_486 + var2, var_cc - var_549 + var3, var_cc - var_4e7 + var2, var_cc - var_56d + var3);
                } else if (var1 == 1) {
                    var_44d.sub_e3(var_549 + var2, var_cc - var_486 + var3, var_56d + var2, var_cc - var_4e7 + var3);
                } else if (var1 == 2) {
                    var_44d.sub_e3(var_486 + var2, var_549 + var3, var_4e7 + var2, var_56d + var3);
                } else {
                    var_44d.sub_e3(var_cc - var_549 + var2, var_486 + var3, var_cc - var_56d + var2, var_4e7 + var3);
                }

                Class_4d8.var_b7.sub_2dd(this.var_20d[var4]);
                Class_4d8.var_93 = var_44d;
                if (Class_4d8.var_1a4 && Class_141f.sub_34c() || !Class_4d8.var_1a4 && Class_141f.sub_30e()) {
                    Class_4d8.var_93 = var_44d;
                    return true;
                }
            }

            return false;
        }
    }

    public final boolean sub_177(int var1) {
        return var1 >= 0 && var1 < 4 ? this.var_2ad[var1] : false;
    }

    public final boolean sub_1d7(int var1) {
        return var1 >= 0 && var1 < 4 ? this.var_2fe[var1] : false;
    }

    public final void sub_1f4() {
        this.var_362 = true;
    }

    public final float sub_218(float var1, float var2) {
        return this.var_3ff == null ? 0.0F : this.var_3ff.sub_42(var1, var2);
    }

    public final Class_7b5 sub_259(float var1, float var2) {
        return this.var_3ff == null ? Class_410.var_a6.sub_1f(0.0F, 0.0F, -1.0F, 0.0F) : this.var_3ff.sub_95(var1, var2);
    }

    public final void sub_264() {
        this.var_10d = null;
        this.var_14e = null;
        this.var_18a = null;
        this.var_1d6 = null;
        this.var_20d = null;
        this.var_2ad = null;
        this.var_2fe = null;
    }

    public final void sub_287() {
        var_1e = 7.0F;
        if (Class_2b1.var_b25 == 2 && !Class_1022.var_13af) {
            var_1e = 9.0F;
        }

        var_6b = 1.0F * var_1e;
        var_cc = 2.0F * var_6b;
        this.var_10d.sub_140(var_1e + 0.01F, var_1e + 0.01F, var_1e + 0.01F);
    }

    static {
        byte[] var10000 = new byte[]{-1, 0, -1, 1, 0, -1, 0, 0, 0, 1, 0, 1, -1, 0, 1, -1, 0, 1, -1, 0, -1, 0, 0, 0};
    }
}
