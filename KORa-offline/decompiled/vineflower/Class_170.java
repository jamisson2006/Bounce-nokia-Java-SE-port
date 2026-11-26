import java.io.IOException;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class Class_170 extends Class_8d4 {
    private Class_ae2[] var_4c = new Class_ae2[]{null, null, null, null, null};
    private static Class_170 var_71 = null;
    public static Class_e3e var_b4 = null;
    public static Class_e3e var_c1 = null;
    public static Class_e3e var_10c = null;
    public static Class_e3e var_149 = null;

    private Class_170(int var1, int var2, int var3, int var4) {
        super(null, 0, 0, var3, 28);
    }

    public final void sub_57(Class_ae2 var1, int var2) {
        if (var1 != null) {
            var1.sub_19((byte)0, var2);
        }

        this.var_4c[0] = var1;
    }

    public final Class_ae2 sub_80() {
        return this.var_4c[0];
    }

    public final Class_ae2 sub_c2() {
        return this.var_4c[2];
    }

    public final void sub_dc(Class_ae2 var1, int var2) {
        if (var1 != null) {
            var1.sub_19((byte)2, -7);
        }

        this.var_4c[2] = var1;
    }

    public final void sub_109(Graphics var1, int var2, int var3) {
        if (this.var_4c[0] != null) {
            this.var_4c[0].sub_d2((byte)0);
        }

        if (this.var_4c[1] != null) {
            this.var_4c[1].sub_d2((byte)1);
        }

        if (this.var_4c[2] != null) {
            this.var_4c[2].sub_d2((byte)2);
        }

        if (this.var_4c[3] != null) {
            this.var_4c[3].sub_d2((byte)3);
        }

        if (this.var_4c[4] != null) {
            this.var_4c[4].sub_d2((byte)4);
        }

        for (byte var4 = 0; var4 < 5; var4++) {
            if (this.var_4c[var4] != null) {
                this.var_4c[var4].sub_109(var1, var2, var3 - 12);
            }
        }
    }

    public final boolean sub_139(int var1) {
        return false;
    }

    public final int sub_176() {
        return -1;
    }

    public static void sub_1b5(Graphics var0, int var1, int var2) {
        if (var_71 == null) {
            sub_1c8();
        }

        var_71.sub_ed(Class_410.var_a97);
        var_71.sub_109(var0, 0, var2);
    }

    public static void sub_1c8() {
        var_71 = new Class_170(0, 0, Class_410.var_a97, 28);

        try {
            if (Class_410.var_a97 <= 400) {
                Class_410.var_9cf = "/images/i_s.png";
            }

            Image var0 = Image.createImage(Class_869.sub_2a(Class_410.var_9cf));
            var_b4 = new Class_e3e(var_71, var0, 0);
            var_c1 = new Class_e3e(var_71, var0, 1);
            new Class_e3e(var_71, var0, 2);
            var_10c = new Class_e3e(var_71, var0, 3);
            var_149 = new Class_e3e(var_71, var0, 4);
        } catch (IOException var1) {
        }

        var_71.sub_57(var_b4, -6);
        var_71.sub_dc(var_c1, -7);
    }

    public static Class_170 sub_20d() {
        if (var_71 == null) {
            sub_1c8();
        }

        return var_71;
    }
}
