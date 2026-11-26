/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;
import javax.microedition.m3g.Transform;

public final class Class_654 {
    public static String[] var_b = new String[]{"rally.car", "fashion.car", "vintage.car", "sport.car", "bonus.car", "suv.car", "cx.car", "cool.car"};
    private Class_4c3[] var_80 = new Class_4c3[]{null, null, null, null, null, null, null, null};
    private String[] var_d8 = new String[]{null, null, null, null, null, null, null, null};
    private int[] var_11a = new int[]{0, 0, 0, 0, 0, 0, 0, 0};
    private int[] var_13d = new int[]{0, 0, 0, 0, 0, 0, 0, 0};
    private int[] var_15d = new int[]{0, 0, 0, 0, 0, 0, 0, 0};
    private int[] var_16f = new int[]{0, 0, 0, 0, 0, 0, 0, 0};
    private static Transform var_19b = null;

    public Class_654() {
        Class_670.sub_1c();
    }

    public final void sub_3d() {
        for (int i = 0; i < this.var_80.length; ++i) {
            this.var_80[i] = null;
            this.var_d8[i] = null;
        }
        this.var_80 = null;
        this.var_d8 = null;
        this.var_11a = null;
        this.var_13d = null;
        this.var_15d = null;
        this.var_16f = null;
        Class_670.sub_96();
    }

    private void sub_8d(int n) {
        try {
            Object object = "/cars/" + var_b[n];
            object = Class_869.sub_2a((String)object);
            String string = Class_6fa.sub_5e((InputStream)object);
            Class_6fa.sub_5e((InputStream)object);
            String string2 = Class_6fa.sub_5e((InputStream)object);
            this.var_d8[n] = Class_6fa.sub_5e((InputStream)object);
            this.var_11a[n] = Class_6fa.sub_a1((InputStream)object);
            this.var_13d[n] = Class_6fa.sub_a1((InputStream)object);
            this.var_15d[n] = Class_6fa.sub_a1((InputStream)object);
            this.var_16f[n] = Class_6fa.sub_a1((InputStream)object);
            ((InputStream)object).close();
            Class_4c3.var_8f = true;
            this.var_80[n] = new Class_4c3(Class_670.var_15b, "/models/" + string, "/tex/" + string2);
            if (var_19b == null && this.var_80[n].var_12e != null) {
                var_19b = new Transform();
            }
            return;
        }
        catch (Exception exception) {
            System.out.println("!!!!" + exception);
            return;
        }
    }

    public final Class_4c3 sub_b2(int n, float f) {
        if (this.var_80[n] == null) {
            this.sub_8d(n);
        }
        if (this.var_80[n].var_12e != null) {
            var_19b.setIdentity();
            var_19b.postTranslate(-f / 360.0f * 2.0f, 0.0f, 0.0f);
            this.var_80[n].var_12e.setTransform(var_19b);
        }
        return this.var_80[n];
    }

    public final String sub_d3(int n) {
        if (this.var_d8[n] == null) {
            this.sub_8d(n);
        }
        return this.var_d8[n];
    }

    public final int sub_fd(int n) {
        return this.var_11a[n];
    }

    public final int sub_126(int n) {
        return this.var_13d[n];
    }

    public final int sub_170(int n) {
        return this.var_15d[n];
    }

    public final int sub_1af(int n) {
        return this.var_16f[n];
    }

    public final int sub_20a(int n, int n2) {
        if (n2 == 0) {
            n2 = n;
            Class_654 class_654 = this;
            return class_654.var_11a[n2];
        }
        if (n2 == 1) {
            n2 = n;
            Class_654 class_654 = this;
            return class_654.var_13d[n2];
        }
        if (n2 == 2) {
            n2 = n;
            Class_654 class_654 = this;
            return class_654.var_15d[n2];
        }
        if (n2 == 3) {
            n2 = n;
            Class_654 class_654 = this;
            return class_654.var_16f[n2];
        }
        return 0;
    }
}

