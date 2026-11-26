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
        for (int var1 = 0; var1 < this.var_80.length; var1++) {
            this.var_80[var1] = null;
            this.var_d8[var1] = null;
        }

        this.var_80 = null;
        this.var_d8 = null;
        this.var_11a = null;
        this.var_13d = null;
        this.var_15d = null;
        this.var_16f = null;
        Class_670.sub_96();
    }

    private void sub_8d(int var1) {
        try {
            InputStream var2;
            String var3 = Class_6fa.sub_5e(var2 = Class_869.sub_2a("/cars/" + var_b[var1]));
            Class_6fa.sub_5e(var2);
            String var4 = Class_6fa.sub_5e(var2);
            this.var_d8[var1] = Class_6fa.sub_5e(var2);
            this.var_11a[var1] = Class_6fa.sub_a1(var2);
            this.var_13d[var1] = Class_6fa.sub_a1(var2);
            this.var_15d[var1] = Class_6fa.sub_a1(var2);
            this.var_16f[var1] = Class_6fa.sub_a1(var2);
            var2.close();
            Class_4c3.var_8f = true;
            this.var_80[var1] = new Class_4c3(Class_670.var_15b, "/models/" + var3, "/tex/" + var4);
            if (var_19b == null && this.var_80[var1].var_12e != null) {
                var_19b = new Transform();
            }
        } catch (Exception var5) {
            System.out.println("!!!!" + var5);
        }
    }

    public final Class_4c3 sub_b2(int var1, float var2) {
        if (this.var_80[var1] == null) {
            this.sub_8d(var1);
        }

        if (this.var_80[var1].var_12e != null) {
            var_19b.setIdentity();
            var_19b.postTranslate(-var2 / 360.0F * 2.0F, 0.0F, 0.0F);
            this.var_80[var1].var_12e.setTransform(var_19b);
        }

        return this.var_80[var1];
    }

    public final String sub_d3(int var1) {
        if (this.var_d8[var1] == null) {
            this.sub_8d(var1);
        }

        return this.var_d8[var1];
    }

    public final int sub_fd(int var1) {
        return this.var_11a[var1];
    }

    public final int sub_126(int var1) {
        return this.var_13d[var1];
    }

    public final int sub_170(int var1) {
        return this.var_15d[var1];
    }

    public final int sub_1af(int var1) {
        return this.var_16f[var1];
    }

    public final int sub_20a(int var1, int var2) {
        if (var2 == 0) {
            return this.var_11a[var1];
        } else if (var2 == 1) {
            return this.var_13d[var1];
        } else if (var2 == 2) {
            return this.var_15d[var1];
        } else {
            return var2 == 3 ? this.var_16f[var1] : 0;
        }
    }
}
