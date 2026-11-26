/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class Class_170
extends Class_8d4 {
    private Class_ae2[] var_4c = new Class_ae2[]{null, null, null, null, null};
    private static Class_170 var_71 = null;
    public static Class_e3e var_b4 = null;
    public static Class_e3e var_c1 = null;
    public static Class_e3e var_10c = null;
    public static Class_e3e var_149 = null;

    private Class_170(int n, int n2, int n3, int n4) {
        super(null, 0, 0, n3, 28);
    }

    public final void sub_57(Class_ae2 class_ae2, int n) {
        if (class_ae2 != null) {
            class_ae2.sub_19((byte)0, n);
        }
        this.var_4c[0] = class_ae2;
    }

    public final Class_ae2 sub_80() {
        return this.var_4c[0];
    }

    public final Class_ae2 sub_c2() {
        return this.var_4c[2];
    }

    public final void sub_dc(Class_ae2 class_ae2, int n) {
        if (class_ae2 != null) {
            class_ae2.sub_19((byte)2, -7);
        }
        this.var_4c[2] = class_ae2;
    }

    public final void sub_109(Graphics graphics, int n, int n2) {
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
        for (int n3 = 0; n3 < 5; n3 = (int)((byte)(n3 + 1))) {
            if (this.var_4c[n3] == null) continue;
            this.var_4c[n3].sub_109(graphics, n, n2 - 12);
        }
    }

    public final boolean sub_139(int n) {
        return false;
    }

    public final int sub_176() {
        return -1;
    }

    public static void sub_1b5(Graphics graphics, int n, int n2) {
        if (var_71 == null) {
            Class_170.sub_1c8();
        }
        var_71.sub_ed(Class_410.var_a97);
        var_71.sub_109(graphics, 0, n2);
    }

    public static void sub_1c8() {
        var_71 = new Class_170(0, 0, Class_410.var_a97, 28);
        try {
            if (Class_410.var_a97 <= 400) {
                Class_410.var_9cf = "/images/i_s.png";
            }
            Image image = Image.createImage((InputStream)Class_869.sub_2a(Class_410.var_9cf));
            var_b4 = new Class_e3e(var_71, image, 0);
            var_c1 = new Class_e3e(var_71, image, 1);
            new Class_e3e(var_71, image, 2);
            var_10c = new Class_e3e(var_71, image, 3);
            var_149 = new Class_e3e(var_71, image, 4);
        }
        catch (IOException iOException) {}
        var_71.sub_57(var_b4, -6);
        var_71.sub_dc(var_c1, -7);
    }

    public static Class_170 sub_20d() {
        if (var_71 == null) {
            Class_170.sub_1c8();
        }
        return var_71;
    }
}

