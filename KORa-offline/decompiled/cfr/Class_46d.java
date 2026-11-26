/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;

public final class Class_46d {
    public static float var_1e;
    public static float var_6b;
    public static float var_cc;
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
    private static Class_141f var_44d;
    private static float var_486;
    private static float var_4e7;
    private static float var_549;
    private static float var_56d;
    public static boolean var_5af;
    private String var_5cc;
    private String var_626;

    public Class_46d() {
        byte[] byArray = new byte[]{0, 0, 2, 0, 1, 1, 2, 2, 0, 2, 0, 2, 0, 0, 1, 1};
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

    public Class_46d(String string) {
        this();
        this.var_31f = string;
    }

    public final void sub_40(boolean bl) {
        String string = this.var_5cc;
        if (string.compareTo("vl") == 0 && Class_2b1.sub_669() == 0) {
            string = "vl1";
        }
        boolean bl2 = Class_2b1.var_189;
        Class_2b1.var_189 = true;
        this.var_10d = !bl ? Class_670.var_1bd.sub_9e("/models/" + (Class_2b1.var_189 ? "p/" : "np/") + string, "/tex/" + (Class_2b1.var_56a ? "h/" : "") + this.var_626, false, true) : Class_670.var_1bd.sub_16e("/models/" + (Class_2b1.var_189 ? "p/" : "np/") + string, "/tex/" + (Class_2b1.var_56a ? "h/" : "") + this.var_626, false, true);
        this.var_10d.sub_140(var_1e + 0.01f, var_1e + 0.01f, var_1e + 0.01f);
        Class_2b1.var_189 = bl2;
        var_5af = Class_2b1.var_56a;
    }

    public final void sub_58(Class_d5e object) {
        int n;
        var_1e = 7.0f;
        if (Class_2b1.var_b25 == 2 && !Class_1022.var_13af) {
            var_1e = 9.0f;
        }
        var_6b = 1.0f * var_1e;
        var_cc = 2.0f * var_6b;
        object = Class_869.sub_2a(this.var_31f);
        this.var_5cc = Class_6fa.sub_5e((InputStream)object);
        this.var_626 = Class_6fa.sub_5e((InputStream)object);
        if (this.var_626.indexOf("texpack.png") >= 0) {
            if (Class_2b1.var_3fa == 2) {
                this.var_626 = "ts.png";
            } else if (Class_2b1.var_3fa == 3) {
                this.var_626 = "td.png";
            } else if (Class_2b1.var_3fa == 4) {
                this.var_626 = "tf.png";
            }
        }
        Class_6fa.sub_8a((InputStream)object);
        int n2 = Class_6fa.sub_8a((InputStream)object);
        Object object2 = this;
        if (n2 > 0) {
            ((Class_46d)object2).var_14e = new Class_1773[n2];
        }
        for (n2 = 0; n2 < this.var_14e.length; ++n2) {
            this.var_14e[n2] = object2 = new Class_1773(var_cc * (float)Class_6fa.sub_8a((InputStream)object) / 100.0f, var_cc * (float)Class_6fa.sub_8a((InputStream)object) / 100.0f);
        }
        n2 = Class_6fa.sub_8a((InputStream)object);
        object2 = this;
        if (n2 > 0) {
            ((Class_46d)object2).var_18a = new int[n2];
        }
        for (n2 = 0; n2 < this.var_18a.length; ++n2) {
            this.var_18a[n2] = Class_6fa.sub_8a((InputStream)object);
        }
        n2 = Class_6fa.sub_8a((InputStream)object);
        object2 = this;
        if (n2 > 0) {
            ((Class_46d)object2).var_1d6 = new int[n2];
        }
        this.var_20d = new float[this.var_1d6.length];
        for (n = 0; n < this.var_1d6.length; ++n) {
            n2 = Class_6fa.sub_8a((InputStream)object);
            if (n2 < 100) {
                this.var_1d6[n] = n2;
                this.var_20d[n] = 1000.0f;
                continue;
            }
            this.var_1d6[n] = Class_6fa.sub_8a((InputStream)object);
            this.var_20d[n] = var_cc * (float)(n2 - 100) / 100.0f;
        }
        for (n = 0; n < 4; ++n) {
            boolean bl = this.var_2ad[n] = Class_6fa.sub_8a((InputStream)object) != 0;
            if (!this.var_2ad[n]) continue;
            ++this.var_3b5;
        }
        if (Class_6fa.sub_8a((InputStream)object) != 0) {
            for (n = 0; n < 4; ++n) {
                this.var_2fe[n] = Class_6fa.sub_8a((InputStream)object) != 0;
            }
        } else {
            for (n = 0; n < 4; ++n) {
                this.var_2fe[n] = this.var_2ad[n];
            }
        }
        Class_6fa.sub_8a((InputStream)object);
        this.var_3ff = new Class_c20((InputStream)object);
        try {
            ((InputStream)object).close();
        }
        catch (IOException iOException) {}
        this.sub_40(false);
        this.var_362 = true;
    }

    public final boolean sub_a6() {
        return this.var_362;
    }

    public final void sub_e4(Class_994 class_994, int n, float f, float f2, float f3) {
        this.var_10d.sub_d7(90.0f * (float)n, 0.0f, 0.0f, 1.0f);
        this.var_10d.sub_b5(f, f2, 0.0f);
        class_994.sub_1e3(this.var_10d);
    }

    public final boolean sub_13c(int n, float f, float f2) {
        if (this.var_18a == null) {
            return false;
        }
        for (int i = 0; i < this.var_18a.length / 2; ++i) {
            var_486 = this.var_14e[this.var_18a[i << 1]].sub_10b();
            var_549 = this.var_14e[this.var_18a[i << 1]].sub_188();
            var_4e7 = this.var_14e[this.var_18a[(i << 1) + 1]].sub_10b();
            var_56d = this.var_14e[this.var_18a[(i << 1) + 1]].sub_188();
            if (n == 0) {
                var_44d.sub_e3(var_cc - var_486 + f, var_cc - var_549 + f2, var_cc - var_4e7 + f, var_cc - var_56d + f2);
            } else if (n == 1) {
                var_44d.sub_e3(var_549 + f, var_cc - var_486 + f2, var_56d + f, var_cc - var_4e7 + f2);
            } else if (n == 2) {
                var_44d.sub_e3(var_486 + f, var_549 + f2, var_4e7 + f, var_56d + f2);
            } else {
                var_44d.sub_e3(var_cc - var_549 + f, var_486 + f2, var_cc - var_56d + f, var_4e7 + f2);
            }
            Class_4d8.var_b7.sub_2dd(this.var_20d[i]);
            Class_4d8.var_93 = var_44d;
            if ((!Class_4d8.var_1a4 || !Class_141f.sub_34c()) && (Class_4d8.var_1a4 || !Class_141f.sub_30e())) continue;
            Class_4d8.var_93 = var_44d;
            return true;
        }
        return false;
    }

    public final boolean sub_177(int n) {
        if (n < 0 || n >= 4) {
            return false;
        }
        return this.var_2ad[n];
    }

    public final boolean sub_1d7(int n) {
        if (n < 0 || n >= 4) {
            return false;
        }
        return this.var_2fe[n];
    }

    public final void sub_1f4() {
        this.var_362 = true;
    }

    public final float sub_218(float f, float f2) {
        if (this.var_3ff == null) {
            return 0.0f;
        }
        return this.var_3ff.sub_42(f, f2);
    }

    public final Class_7b5 sub_259(float f, float f2) {
        if (this.var_3ff == null) {
            return Class_410.var_a6.sub_1f(0.0f, 0.0f, -1.0f, 0.0f);
        }
        return this.var_3ff.sub_95(f, f2);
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
        var_1e = 7.0f;
        if (Class_2b1.var_b25 == 2 && !Class_1022.var_13af) {
            var_1e = 9.0f;
        }
        var_6b = 1.0f * var_1e;
        var_cc = 2.0f * var_6b;
        this.var_10d.sub_140(var_1e + 0.01f, var_1e + 0.01f, var_1e + 0.01f);
    }

    static {
        byte[] byArray = new byte[]{-1, 0, -1, 1, 0, -1, 0, 0, 0, 1, 0, 1, -1, 0, 1, -1, 0, 1, -1, 0, -1, 0, 0, 0};
        var_1e = 7.0f;
        var_6b = 1.0f * var_1e;
        var_cc = 2.0f * var_6b;
        var_44d = new Class_141f();
        var_486 = 0.0f;
        var_4e7 = 0.0f;
        var_549 = 0.0f;
        var_56d = 0.0f;
        var_5af = false;
    }
}

