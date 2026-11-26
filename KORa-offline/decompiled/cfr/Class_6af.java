/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.m3g.Background;
import javax.microedition.m3g.Node;
import javax.microedition.m3g.Transform;

public final class Class_6af
extends Class_780 {
    private float var_e = 0.0f;
    private Class_1253[] var_65 = null;
    private Class_1253 var_c6 = null;
    private int var_f5 = 0;
    public static Background var_146 = null;
    public static Transform var_179 = null;
    private boolean var_1c1 = false;
    private int var_20b = 1;
    private float var_23b = 15.0f;
    private float var_290 = 0.0f;
    private float var_2a8 = 0.0f;
    private Image var_2f3 = null;
    private Class_7a8 var_340 = null;
    private Class_7a8 var_351 = null;
    private Class_7a8 var_36e = null;
    private Class_7a8 var_39a = null;
    private Class_7a8 var_3b1 = null;
    private Class_7a8 var_3cf = null;
    private Class_7a8 var_3f1 = null;
    private Class_7a8 var_43c = null;
    private Class_7a8 var_48e = null;
    private Class_1082 var_4b8 = null;
    private Class_7a8 var_545 = null;
    private Class_7a8 var_59b = null;
    private Class_1082 var_5fe = null;
    private Class_db8 var_650 = null;
    private Class_1082 var_67b = null;
    private Class_7a8 var_68b = null;
    private Class_7a8 var_6a7 = null;
    private boolean var_6ce = false;
    private Class_7a8 var_728 = null;
    private Class_7a8 var_735 = null;
    private Class_1082 var_77a = null;
    private Class_7a8 var_79f = null;
    private Class_7a8 var_7ad = null;
    private Class_7a8 var_7e3 = null;
    private Class_1082 var_7f8 = null;
    private Class_12a var_826 = null;
    private Class_12a var_85f = null;
    private Class_17f8 var_8a0 = null;
    private Class_12a var_903 = null;
    private Class_17f8 var_963 = null;
    private Class_1082 var_9af = null;
    private Class_1082 var_a04 = null;
    private Class_7a8 var_a3d = null;
    private Class_7a8 var_a8d = null;
    private Class_7a8 var_ac8 = null;
    private Class_7a8 var_b02 = null;
    private Class_7a8 var_b5c = null;
    private Class_7a8 var_bab = null;
    private Class_7a8 var_c0d = null;
    private Class_814 var_c5c = null;
    private Class_1082 var_c9b = null;
    private Class_12a var_cfc = null;
    private Class_bcd var_d07 = null;
    private Class_bcd var_d2e = null;
    private Class_bcd var_d39 = null;
    private Class_bcd var_d52 = null;
    private boolean var_db3 = false;
    private float var_dec = 60.0f;
    private boolean var_e2a = false;
    private int var_e45 = 0;
    private boolean var_e8e = false;
    public static Class_654 var_ee9 = null;
    private int var_f2a = 0;
    private int[] var_f3e = null;
    private int var_f90 = 0;
    private Class_1082 var_fda = null;
    private Class_393 var_1026 = null;
    private Class_1082 var_105c = null;
    private Class_393 var_1088 = null;
    private Class_1082 var_109d = null;
    private Class_1082 var_10b3 = null;
    private Class_7a8 var_110b = null;
    private Class_7a8 var_1168 = null;
    private Class_7a8 var_11b5 = null;
    private boolean var_11cd = true;
    private Class_1082 var_1210 = null;
    private Class_12a var_1221 = null;
    private int var_126e = 0;
    private int var_12b6 = 0;
    private Class_1977 var_1308 = null;
    private boolean var_1348 = false;
    private Class_ce5 var_13a7 = null;
    private Class_1204 var_13fe = null;
    private int var_1414 = -1;
    private Class_1082 var_144a = null;
    private Class_393 var_1460 = null;
    private Class_393 var_14c5 = null;
    private Class_393 var_14fb = null;
    private Class_1082 var_1517 = null;
    private Class_7a8 var_156e = null;
    private Class_7a8 var_15d2 = null;
    private Class_1082 var_1612 = null;
    private Class_181a var_1630 = null;
    private Class_75 var_1693 = null;
    private int var_16c5 = 0;
    private int[] var_16e5 = new int[]{0, 0, 0, 0, 0, 0, 0, 0};
    private int var_1703;
    private String var_173f = "";
    private float var_178b = 50.0f;
    private float var_17b2 = 0.0f;
    private boolean var_17bd = false;
    private int var_17e6 = -1;
    private int var_180f = 0;
    private float var_181e = 0.0f;

    public Class_6af(Class_14e6 class_14e6) {
        this.var_61 = class_14e6;
        this.sub_8d();
    }

    public final void sub_8d() {
        Class_6af class_6af;
        Class_6af class_6af2 = this;
        this.var_60 = new Class_c10(null, 0, 0, class_6af2.var_c9d, class_6af2.var_cad, 11, true);
        class_6af2.var_60.sub_d2((byte)1);
        class_6af2.var_60.sub_108(new Class_594(null, 0, 0, 0, Class_410.var_f7), (byte)0);
        class_6af2.var_60.sub_108(new Class_1663(3), (byte)1);
        class_6af2.var_340 = new Class_14f3(null, 0, 0, 54, Class_410.var_f7);
        class_6af2.var_60.sub_108(class_6af2.var_340, (byte)1);
        if (!Class_2b1.sub_f98()) {
            class_6af2.var_3f1 = new Class_14f3(null, 0, 0, 155, Class_410.var_f7);
            class_6af2.var_60.sub_108(class_6af2.var_3f1, (byte)1);
            class_6af = class_6af2;
            class_6af2.var_fda = new Class_1082(null, 0, 0, class_6af.var_c9d, class_6af.var_cad, 9, true);
            class_6af.var_fda.sub_108(new Class_594(null, 0, 0, 155, Class_410.var_f7), (byte)2);
            class_6af.var_fda.sub_108(new Class_1663(3), (byte)0);
            class_6af.var_fda.sub_108(new Class_594(null, 0, 0, 156, Class_410.var_f7), (byte)0);
            class_6af.var_1026 = new Class_393(class_6af.var_fda, 0, 0, 300, 30, 156);
            class_6af.var_fda.sub_108(class_6af.var_1026, (byte)0);
        }
        class_6af2.var_351 = new Class_14f3(null, 0, 0, 233, Class_410.var_f7);
        class_6af2.var_39a = new Class_14f3(null, 0, 0, 132, Class_410.var_f7);
        class_6af2.var_60.sub_108(class_6af2.var_39a, (byte)1);
        class_6af2.var_3b1 = new Class_14f3(null, 0, 0, 106, Class_410.var_f7);
        class_6af2.var_60.sub_108(class_6af2.var_3b1, (byte)1);
        class_6af2.var_17f = new Class_14f3(null, 0, 0, 2, Class_410.var_f7);
        class_6af2.var_60.sub_108(class_6af2.var_17f, (byte)1);
        class_6af2.var_3cf = new Class_14f3(null, 0, 0, 52, Class_410.var_f7);
        class_6af2.var_60.sub_108(class_6af2.var_3cf, (byte)1);
        class_6af2.var_eb = new Class_14f3(null, 0, 0, 3, Class_410.var_f7);
        class_6af2.var_60.sub_108(class_6af2.var_eb, (byte)1);
        class_6af2.sub_4c9();
        class_6af = class_6af2;
        class_6af2.var_5fe = new Class_1082(null, 0, 0, class_6af.var_c9d, class_6af.var_cad, 9, true);
        class_6af.var_5fe.sub_108(new Class_594(null, 0, 0, 52, Class_410.var_f7), (byte)0);
        class_6af.var_5fe.sub_108(new Class_1663(3), (byte)0);
        class_6af.var_650 = new Class_db8(class_6af.var_5fe, 0, 0, Class_410.var_a97, Class_410.var_aa9 - 20);
        class_6af.var_5fe.sub_93(1.0f);
        class_6af.var_5fe.sub_108(class_6af.var_650, (byte)0);
        class_6af.var_5fe.var_590 = true;
        class_6af = class_6af2;
        class_6af2.var_67b = new Class_1082(null, 0, 0, class_6af.var_c9d, class_6af.var_cad, 9, true);
        class_6af.var_67b.sub_108(new Class_594(null, 0, 0, 106, Class_410.var_f7), (byte)2);
        class_6af.var_67b.sub_108(new Class_1663(3), (byte)0);
        class_6af.var_68b = new Class_7a8((Class_8d4)class_6af.var_67b, 0, 0, 107, Class_410.var_f7);
        class_6af.var_67b.sub_108(class_6af.var_68b, (byte)0);
        class_6af.var_6a7 = new Class_7a8((Class_8d4)class_6af.var_67b, 0, 0, 108, Class_410.var_f7);
        class_6af.var_67b.sub_108(class_6af.var_6a7, (byte)0);
        class_6af = class_6af2;
        class_6af2.var_7f8 = new Class_1082(null, 0, 0, class_6af.var_c9d, class_6af.var_cad, 9, true);
        class_6af.var_7f8.sub_93(0.56666666f);
        class_6af.var_7f8.sub_108(new Class_594(null, 0, 0, 113, Class_410.var_f7), (byte)0);
        class_6af.var_7f8.sub_108(new Class_1663(3), (byte)0);
        class_6af.var_826 = new Class_12a(class_6af.var_7f8, 100, 60, 119);
        class_6af.var_826.sub_44(true);
        class_6af.var_7f8.sub_108(class_6af.var_826, (byte)1);
        class_6af.var_f3e = new int[100];
        class_6af.var_f90 = 0;
        class_6af.var_85f = new Class_12a(class_6af.var_7f8, 10, 60, 120);
        class_6af.var_85f.sub_44(true);
        class_6af.var_7f8.sub_108(class_6af.var_85f, (byte)1);
        class_6af.var_8a0 = new Class_17f8(class_6af.var_7f8, 10, 121);
        class_6af.var_8a0.sub_44(true);
        class_6af.var_7f8.sub_108(class_6af.var_8a0, (byte)1);
        class_6af.var_903 = new Class_12a(class_6af.var_7f8, 10, 60, 133);
        class_6af.var_903.sub_22("0");
        class_6af.var_903.sub_22("1");
        class_6af.var_903.sub_22("2");
        class_6af.var_903.sub_22("3");
        class_6af.var_903.sub_44(true);
        class_6af.var_7f8.sub_108(class_6af.var_903, (byte)1);
        class_6af.var_963 = new Class_17f8(class_6af.var_7f8, 10, 138);
        class_6af.var_963.sub_85(134);
        class_6af.var_963.sub_85(135);
        class_6af.var_963.sub_85(136);
        class_6af.var_963.sub_85(137);
        class_6af.var_963.sub_44(true);
        class_6af.var_963.sub_143(0);
        class_6af.var_7f8.sub_108(class_6af.var_963, (byte)1);
        class_6af = class_6af2;
        var_ee9 = new Class_654();
        class_6af.var_c9b = new Class_1082(null, 0, 0, class_6af.var_c9d, class_6af.var_cad, 9, true);
        class_6af.var_c9b.sub_108(new Class_594(null, 0, 0, 125, Class_410.var_f7), (byte)0);
        class_6af.var_c9b.sub_108(new Class_1663(3), (byte)0);
        class_6af.var_cfc = new Class_12a(class_6af.var_c9b, 10, 60, -125);
        class_6af.var_cfc.sub_44(true);
        class_6af.var_c9b.sub_108(class_6af.var_cfc, (byte)1);
        class_6af.var_d07 = new Class_bcd(class_6af.var_c9b, 127);
        class_6af.var_c9b.sub_108(class_6af.var_d07, (byte)1);
        class_6af.var_d2e = new Class_bcd(class_6af.var_c9b, 128);
        class_6af.var_c9b.sub_108(class_6af.var_d2e, (byte)1);
        class_6af.var_d39 = new Class_bcd(class_6af.var_c9b, 129);
        class_6af.var_c9b.sub_108(class_6af.var_d39, (byte)1);
        class_6af.var_d52 = new Class_bcd(class_6af.var_c9b, 130);
        class_6af.var_c9b.sub_108(class_6af.var_d52, (byte)1);
        class_6af = class_6af2;
        class_6af2.var_1210 = new Class_1082(null, 0, 0, class_6af.var_c9d, class_6af.var_cad, 9, true);
        class_6af.var_1210.sub_108(new Class_594(null, 0, 0, 145, Class_410.var_f7), (byte)0);
        class_6af.var_1210.sub_108(new Class_1663(3), (byte)0);
        class_6af = class_6af2;
        class_6af2.var_a04 = new Class_1082(null, 0, 0, class_6af.var_c9d, class_6af.var_cad, 9, true);
        class_6af.var_a04.sub_108(new Class_594(null, 0, 0, 157, Class_410.var_f7), (byte)2);
        class_6af.var_a04.sub_108(new Class_1663(3), (byte)0);
        class_6af.var_a3d = new Class_7a8((Class_8d4)class_6af.var_a04, 0, 0, 158, Class_410.var_f7);
        class_6af.var_a04.sub_108(class_6af.var_a3d, (byte)0);
        class_6af.var_a8d = new Class_7a8((Class_8d4)class_6af.var_a04, 0, 0, 216, Class_410.var_f7);
        class_6af.var_a04.sub_108(class_6af.var_a8d, (byte)0);
        class_6af.var_ac8 = new Class_7a8((Class_8d4)class_6af.var_a04, 0, 0, 217, Class_410.var_f7);
        class_6af.var_a04.sub_108(class_6af.var_ac8, (byte)0);
        class_6af.var_b02 = new Class_7a8((Class_8d4)class_6af.var_a04, 0, 0, 167, Class_410.var_f7);
        class_6af.var_b5c = new Class_7a8((Class_8d4)class_6af.var_a04, 0, 0, 166, Class_410.var_f7);
        class_6af.var_a04.sub_108(class_6af.var_b5c, (byte)0);
        class_6af.var_bab = new Class_7a8((Class_8d4)class_6af.var_a04, 0, 0, 52, Class_410.var_f7);
        class_6af.var_c0d = new Class_7a8((Class_8d4)class_6af.var_a04, 0, 0, 159, Class_410.var_f7);
        class_6af.var_a04.sub_108(class_6af.var_c0d, (byte)0);
        class_6af.var_1612 = new Class_1082(null, 0, 0, class_6af.var_c9d, class_6af.var_cad, 3, true);
        class_6af.var_1612.sub_108(new Class_594(null, 0, 0, 166, Class_410.var_f7), (byte)0);
        class_6af.var_1612.sub_108(new Class_1663(3), (byte)0);
        class_6af.var_1630 = new Class_181a(class_6af.var_1612, 0, 0, Class_410.var_a97, Class_410.var_aa9 - 20);
        class_6af.var_1612.sub_108(class_6af.var_1630, (byte)0);
        class_6af.var_1612.sub_93(1.0f);
        class_6af = class_6af2;
        class_6af2.var_77a = new Class_1082(null, 0, 0, class_6af.var_c9d, class_6af.var_cad, 9, true);
        class_6af.var_77a.sub_108(new Class_594(null, 0, 0, 54, Class_410.var_f7), (byte)2);
        class_6af.var_77a.sub_108(new Class_1663(3), (byte)0);
        class_6af.var_7ad = new Class_7a8((Class_8d4)class_6af.var_77a, 0, 0, 186, Class_410.var_f7);
        class_6af.var_7e3 = new Class_7a8((Class_8d4)class_6af.var_77a, 0, 0, 187, Class_410.var_f7);
        class_6af.var_79f = new Class_7a8((Class_8d4)class_6af.var_77a, 0, 0, 99, Class_410.var_f7);
        class_6af.var_77a.sub_108(class_6af.var_79f, (byte)0);
        class_6af.var_77a.sub_108(new Class_1663(3), (byte)0);
        Class_1082 class_1082 = class_6af.var_77a;
        class_6af.var_61.getWidth();
        class_6af.var_c5c = new Class_814(class_1082, 0, 0, 199);
        class_6af.var_c5c.sub_51(134);
        class_6af.var_c5c.sub_51(135);
        class_6af.var_c5c.sub_51(136);
        class_6af.var_77a.sub_108(class_6af.var_c5c, (byte)0);
        class_6af.var_c5c.sub_d4((Class_2b1.sub_2d5() + 1) % 3);
        this.sub_2a4(this.var_60);
        class_6af2 = this;
        try {
            class_6af2.var_65 = new Class_1253[2];
            class_6af2.var_65[0] = new Class_1253("/tex/ea.jpg");
            class_6af2.var_65[1] = new Class_1253("/tex/ms.jpg");
            class_6af2.var_6ce = false;
            var_146 = new Background();
            var_146.setColor(0);
            var_179 = new Transform();
            class_6af2.var_f5 = 0;
            class_6af2.var_e = 0.4f;
            class_6af2.var_1c1 = false;
        }
        catch (IOException iOException) {}
        try {
            this.var_2f3 = Image.createImage((InputStream)Class_869.sub_2a("/images/lg.png"));
        }
        catch (IOException iOException) {}
        this.var_13a7 = new Class_ce5();
    }

    public final void sub_e8() {
        if (this.var_17bd) {
            return;
        }
        if (!this.var_6ce) {
            this.var_65[1].sub_145(this.var_61.sub_11(), new Transform());
            this.var_6ce = true;
        }
        if (this.var_b26 == this.var_a04 && this.var_1414 >= 2 || this.var_b26 == this.var_144a || this.var_b26 == this.var_1517 || this.var_b26 == this.var_7f8) {
            Class_6af class_6af = this;
            class_6af.var_61.sub_11().sub_d1(var_146);
            if (class_6af.var_b26 == class_6af.var_a04 || class_6af.var_b26 == class_6af.var_144a || class_6af.var_b26 == class_6af.var_1517) {
                var_146.setColor(0x232323);
            } else {
                var_146.setColor(0);
            }
            var_179.setIdentity();
            float f = -45.0f;
            if (class_6af.var_b26 == class_6af.var_a04 || class_6af.var_b26 == class_6af.var_144a || class_6af.var_b26 == class_6af.var_1517) {
                class_6af.var_e = 1.2f;
                var_179.postTranslate(0.0f, 0.0f, -2.5f);
            } else {
                f = -30.0f;
                class_6af.var_e = 0.6f;
                var_179.postTranslate(0.0f, 1.5f, -2.5f);
            }
            if (class_6af.var_f5 == 1) {
                var_179.postTranslate(class_6af.var_290 * class_6af.var_e, class_6af.var_2a8 * class_6af.var_e + 0.1f, 0.0f);
            }
            var_179.postRotate(f, 1.0f, 0.0f, 0.0f);
            var_179.postRotate(class_6af.var_dec, 0.0f, 0.0f, 1.0f);
            var_179.postScale(class_6af.var_e, class_6af.var_e, 0.0f);
            if (class_6af.var_c6 != null) {
                class_6af.var_c6.sub_145(class_6af.var_61.sub_11(), var_179);
            } else if (class_6af.var_b26 == class_6af.var_a04 || class_6af.var_b26 == class_6af.var_144a || class_6af.var_b26 == class_6af.var_1517) {
                try {
                    class_6af.var_c6 = new Class_1253(Class_14d3.sub_466(class_6af.var_13fe.sub_54a(), "/images/ts2.png", true));
                }
                catch (Exception exception) {}
            }
            class_6af.var_e = 0.4f;
            return;
        }
        if (this.var_b26 == this.var_c9b) {
            Class_6af class_6af = this;
            class_6af.var_61.sub_11().sub_d1(var_146);
            var_179.setIdentity();
            var_179.postTranslate(0.0f, 0.6f, -2.5f);
            var_179.postRotate(180.0f, 0.0f, 1.0f, 0.0f);
            var_179.postRotate(60.0f, 1.0f, 0.0f, 0.0f);
            var_179.postRotate(class_6af.var_dec, 0.0f, 0.0f, 1.0f);
            var_179.postScale(1.0f, 1.0f, 1.0f);
            class_6af.var_61.sub_11().sub_198((Node)var_ee9.sub_b2(class_6af.var_16e5[class_6af.var_cfc.sub_9e()], class_6af.var_dec).sub_16c(), var_179);
            return;
        }
        if (this.var_b26 != this.var_1612) {
            Class_6af class_6af = this;
            var_146.setColorClearEnable(false);
            class_6af.var_61.sub_11().sub_d1(var_146);
            var_146.setColorClearEnable(true);
            var_179.setIdentity();
            var_179.postTranslate(0.0f, -0.1f, -3.0f);
            if (class_6af.var_f5 == 1) {
                var_179.postTranslate(class_6af.var_290 * class_6af.var_e, class_6af.var_2a8 * class_6af.var_e + 0.1f, 0.0f);
            }
            var_179.postRotate(0.0f, 1.0f, 0.0f, 0.0f);
            var_179.postScale(class_6af.var_e, class_6af.var_e, 0.0f);
            class_6af.var_65[class_6af.var_f5].sub_145(class_6af.var_61.sub_11(), var_179);
        }
    }

    public final void sub_132() {
        this.var_db3 = false;
        this.var_b26 = this.var_60;
        this.var_e2a = false;
    }

    public final void sub_17e(Graphics graphics) {
        if (this.var_17bd) {
            return;
        }
        if (this.var_b26 == this.var_7f8 || this.var_b26 == this.var_c9b || this.var_b26 == null || this.var_b26 == this.var_a04 || this.var_b26 == this.var_144a || this.var_b26 == this.var_1517 || this.var_b26 == this.var_1612 || this.var_b26 == this.var_734 || this.var_b26 == this.var_10b3) {
            return;
        }
        this.var_13a7.sub_49(graphics);
    }

    public final void sub_1ab(Graphics graphics) {
        if (this.var_17bd) {
            if (this.var_b26 != this.var_60) {
                Class_170.sub_1b5(graphics, 0, graphics.getClipHeight() - 28 - 2);
            }
            return;
        }
        if (this.var_b26 == this.var_a04 || this.var_b26 == this.var_144a || this.var_b26 == this.var_1517) {
            Graphics graphics2 = graphics;
            Class_6af class_6af = this;
            if (class_6af.var_1414 >= 2) {
                class_6af.var_13fe.sub_504(graphics2);
            }
            Class_170.sub_1b5(graphics2, 0, graphics2.getClipHeight() - 28 - 2);
            if (this.var_1414 < 3) {
                return;
            }
        }
        this.var_b26.sub_de(0);
        if (!this.var_1c1 || this.var_60.var_41a) {
            int n = -((int)(2.0f * this.var_60.sub_85()));
            if (this.var_11cd && this.var_b26 != this.var_a04 && this.var_b26 != this.var_1612 && this.var_b26 != this.var_144a && this.var_b26 != this.var_1517) {
                graphics.drawImage(this.var_2f3, graphics.getClipWidth() - this.var_2f3.getWidth() - 3, n + 1, 20);
            }
            if (!this.var_e2a) {
                this.var_b26.sub_109(graphics, 0, 0);
                if (this.var_b26 != this.var_60) {
                    Class_170.sub_1b5(graphics, 0, graphics.getClipHeight() - 28 - 2);
                }
            }
            if (this.var_e8e) {
                Class_410.var_f7.sub_47f(graphics, Class_410.sub_129(this.var_e45), (graphics.getClipWidth() - Class_410.var_f7.sub_277(Class_410.sub_129(this.var_e45))) / 2, graphics.getClipHeight() / 2 - 8);
            }
        }
    }

    public final void sub_1ef(int n) {
        if (this.var_e8e) {
            this.var_e8e = false;
        }
        super.sub_1ef(n);
    }

    protected final void sub_207() {
        if (this.var_1c1) {
            return;
        }
        if (Class_6af.sub_299(this.var_b82) == -11) {
            this.sub_314(0);
            return;
        }
        if (this.var_60.sub_139(this.var_b82)) {
            if (this.var_eb.sub_6c()) {
                this.sub_314(0);
                this.var_eb.sub_4a();
                this.var_61.sub_339();
            } else if (this.var_17f.sub_6c()) {
                this.sub_314(0);
                this.var_17f.sub_4a();
                this.sub_2a4(this.var_232);
            } else if (this.var_340.sub_6c()) {
                this.sub_314(0);
                this.var_340.sub_4a();
                this.sub_473();
            } else {
                if (this.var_351.sub_6c()) {
                    this.sub_314(0);
                    this.var_351.sub_4a();
                    if (!Class_2b1.sub_f98()) {
                        if (!Class_2b1.sub_e6d()) {
                            Class_1164.sub_48e(12);
                            this.var_61.sub_285();
                            return;
                        }
                        this.var_61.sub_2ae();
                        return;
                    }
                    this.var_61.sub_3c6();
                    return;
                }
                if (this.var_43c != null && this.var_43c.sub_6c()) {
                    this.sub_314(0);
                    this.var_43c.sub_4a();
                    Class_6af class_6af = this;
                    this.var_c6 = null;
                    var_146.setColor(0);
                    if (class_6af.var_1414 < 0 || class_6af.var_1414 == 0 || class_6af.var_13fe != null && class_6af.var_13fe.sub_794()) {
                        if (class_6af.var_13fe != null && class_6af.var_13fe.sub_794()) {
                            Class_1164.sub_52d(20);
                            Class_1164.sub_e6(true);
                            Class_1164.sub_616(false);
                            class_6af.var_1414 = 0;
                        } else if (Class_16a1.var_219 != null) {
                            class_6af.var_13fe = Class_16a1.var_219;
                        } else {
                            if (class_6af.var_13fe == null) {
                                class_6af.var_13fe = new Class_1204();
                            }
                            if (!class_6af.var_13fe.sub_4c1()) {
                                Class_1164.sub_e6(true);
                                Class_1164.sub_52d(19);
                                Class_1164.sub_616(false);
                                class_6af.var_1414 = 0;
                            } else if (class_6af.var_13fe.sub_794()) {
                                Class_1164.sub_52d(20);
                                Class_1164.sub_e6(true);
                                Class_1164.sub_616(false);
                                class_6af.var_1414 = 0;
                            } else {
                                class_6af.var_1414 = 2;
                                try {
                                    class_6af.var_c6 = new Class_1253(Class_14d3.sub_466(class_6af.var_13fe.sub_54a(), "/images/ts2.png", true));
                                }
                                catch (IOException iOException) {
                                    IOException iOException2 = iOException;
                                    iOException.printStackTrace();
                                }
                            }
                        }
                    }
                    class_6af.sub_314(0);
                    class_6af.var_43c.sub_4a();
                    if (Class_1204.var_c37 < 0) {
                        class_6af.var_a8d.sub_151(216);
                        class_6af.var_ac8.sub_151(217);
                    } else {
                        class_6af.var_a8d.sub_151(218);
                        class_6af.var_ac8.sub_151(219);
                    }
                    class_6af.sub_2a4(class_6af.var_a04);
                } else if (this.var_3f1 != null && this.var_3f1.sub_6c()) {
                    this.sub_314(0);
                    this.var_3f1.sub_4a();
                    Class_6af class_6af = this;
                    class_6af.sub_2a4(class_6af.var_fda);
                } else if (this.var_3cf.sub_6c()) {
                    this.sub_314(0);
                    this.var_3cf.sub_4a();
                    this.var_650.sub_2db(new Class_1545("/ui/help.txt", Class_410.var_a97 - 15));
                    this.sub_2a4(this.var_5fe);
                } else if (this.var_39a != null && this.var_39a.sub_6c()) {
                    this.sub_314(0);
                    this.var_39a.sub_4a();
                    this.var_f2a = 2;
                    this.sub_346();
                    this.sub_3aa();
                    try {
                        this.sub_516();
                    }
                    catch (Exception exception) {
                        Exception exception2 = exception;
                        exception.printStackTrace();
                    }
                    if (this.var_7f8.sub_1b9() < 7) {
                        this.var_7f8.sub_15c();
                    }
                    this.sub_2a4(this.var_7f8);
                }
            }
            if (this.var_3b1 != null && this.var_3b1.sub_6c()) {
                this.sub_314(0);
                this.var_3b1.sub_4a();
                if (!Class_2b1.sub_f98()) {
                    if (!Class_2b1.sub_e6d()) {
                        Class_1164.sub_48e(12);
                        this.var_61.sub_285();
                        return;
                    }
                    this.var_61.sub_2ae();
                    return;
                }
                this.var_c6 = null;
                var_146.setColor(0);
                try {
                    Class.forName("javax.bluetooth.LocalDevice");
                }
                catch (Exception exception) {
                    this.var_e45 = 122;
                    this.var_e8e = true;
                    return;
                }
                this.sub_2a4(this.var_67b);
            }
        }
    }

    public final void sub_28b() {
        this.sub_473();
    }

    protected final void sub_2a4(Class_1082 class_1082) {
        if (class_1082 == this.var_c9b) {
            this.var_cfc.sub_117();
            this.var_1703 = 0;
            for (int i = 0; i < 8; ++i) {
                if ((i >= 7 || !this.var_61.sub_86e().sub_bb(i)) && (i != 7 || !Class_2b1.var_cb6)) continue;
                this.var_cfc.sub_22(var_ee9.sub_d3(i));
                this.var_16e5[this.var_1703] = i;
                ++this.var_1703;
            }
        }
        if (this.var_b26 == null) {
            this.var_b26 = class_1082;
            ((Class_c10)this.var_60).sub_247();
            return;
        }
        this.var_ddb = class_1082;
        this.var_b26.sub_20c();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void sub_2f1(float f) {
        try {
            Class_6af class_6af;
            this.var_181e += f;
            if (this.var_17b2 == 0.0f) {
                this.var_17b2 = f;
            }
            if (f < 0.2f) {
                this.var_17b2 = (this.var_17b2 + f) / 2.0f;
            }
            this.var_178b -= this.var_17b2 * 30.0f;
            if (this.var_db3 && this.var_b26.sub_163() && this.var_b26 == this.var_c9b) {
                if (this.var_f2a == 0) {
                    Class_14d3.var_775 = this.var_826.sub_9e() < this.var_180f ? this.var_826.sub_12f(this.var_826.sub_9e()) : this.var_61.sub_86e().sub_3b0(this.var_f3e[this.sub_3e4()]);
                    Class_14d3.var_814 = this.var_85f.sub_9e() + 1;
                    Class_14d3.var_7d6 = this.var_8a0.sub_111(this.var_8a0.sub_9e()).sub_3f() - 76;
                    Class_14d3.var_723 = this.var_16e5[this.var_cfc.sub_9e()];
                    this.var_61.sub_8d6(true);
                    this.var_db3 = false;
                    this.var_e2a = true;
                    return;
                }
                if (this.var_f2a == 1) {
                    Class_14d3.var_723 = this.var_16e5[this.var_cfc.sub_9e()];
                    this.var_61.sub_8d6(false);
                    this.var_db3 = false;
                    this.var_e2a = true;
                    return;
                }
                if (this.var_f2a == 2) {
                    Class_14d3.var_775 = this.var_826.sub_9e() < this.var_180f ? this.var_826.sub_12f(this.var_826.sub_9e()) : this.var_61.sub_86e().sub_3b0(this.var_f3e[this.sub_3e4()]);
                    Class_14d3.var_814 = this.var_85f.sub_9e() + 1;
                    Class_14d3.var_7d6 = this.var_8a0.sub_111(this.var_8a0.sub_9e()).sub_3f() - 76;
                    Class_14d3.var_723 = this.var_16e5[this.var_cfc.sub_9e()];
                    Class_14d3.var_843 = this.var_903.sub_9e();
                    Class_14d3.var_88f = this.var_963.sub_9e();
                    this.var_61.sub_897();
                    this.var_db3 = false;
                    this.var_e2a = true;
                    return;
                }
            }
            if (this.var_b26 == this.var_7f8 || this.var_b26 == this.var_c9b || this.var_b26 == this.var_a04 && this.var_1414 > 0 || this.var_b26 == this.var_144a || this.var_b26 == this.var_1517) {
                if (this.var_13fe != null) {
                    this.var_13fe.sub_58(f);
                }
                this.var_dec += 20.0f * f;
                if (this.var_dec > 360.0f) {
                    this.var_dec -= 360.0f;
                }
            } else if (this.var_f5 >= 0) {
                float f2 = f;
                class_6af = this;
                if (class_6af.var_1c1) {
                    f2 *= 3.0f;
                    if (class_6af.var_f5 == 0) {
                        class_6af.var_e = class_6af.var_20b == 1 ? (class_6af.var_e += class_6af.var_e * f2 * (class_6af.var_e + 0.3f) / 0.5f) : class_6af.var_e - class_6af.var_e * f2 * ((class_6af.var_e > 5.0f ? 5.0f : class_6af.var_e) + 0.1f);
                    } else if (class_6af.var_f5 == 1) {
                        class_6af.var_e += (float)class_6af.var_20b * class_6af.var_e * f2 * ((class_6af.var_23b - class_6af.var_e + 0.8f) / 5.0f);
                    }
                    if (class_6af.var_f5 == 0) {
                        if (class_6af.var_e > 15.2f) {
                            class_6af.var_e = 2.75f;
                            class_6af.var_f5 = 1;
                        } else if (class_6af.var_e < 0.4f) {
                            class_6af.var_e = 0.4f;
                            class_6af.var_20b = 1;
                            class_6af.var_1c1 = false;
                            ((Class_c10)class_6af.var_60).sub_247();
                        }
                    }
                    if (class_6af.var_f5 == 1) {
                        if (class_6af.var_e > class_6af.var_23b) {
                            class_6af.sub_463();
                        } else if (class_6af.var_e < 2.75f) {
                            class_6af.var_f5 = 0;
                            class_6af.var_e = 9.2f;
                        }
                    }
                }
                this.var_13a7.sub_6e(f, this.var_e);
            }
            super.sub_2f1(f);
            if (this.var_b26 == this.var_7f8) {
                Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
            } else if (this.var_b26 == this.var_1612 || this.var_b26 == this.var_5fe) {
                Class_170.sub_20d().sub_57(null, -6);
            }
            if (!this.var_c54) return;
            if (this.var_b26 == this.var_1210) {
                class_6af = this;
                if (class_6af.var_126e == 0) {
                    class_6af.sub_69e();
                    if (!class_6af.var_1348) {
                        class_6af.var_1210.sub_21a();
                    }
                }
                if (Class_6af.sub_299(class_6af.var_b82) == -11) {
                    class_6af.sub_314(0);
                    if (class_6af.var_126e != 1) {
                        if (class_6af.var_126e != 2) return;
                        class_6af.sub_69e();
                        return;
                    }
                    if (class_6af.var_1348) {
                        class_6af.sub_2a4(class_6af.var_232);
                        return;
                    }
                    Class_14e6.sub_512();
                    return;
                }
                Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
                class_6af.var_1210.sub_139(class_6af.var_b82);
                if (Class_410.sub_18b(class_6af.var_b82) != -5 && Class_410.sub_18b(class_6af.var_b82) != -6) {
                    if (Class_410.sub_1e4(class_6af.var_b82) != 8) return;
                }
                if (class_6af.var_126e == 1) {
                    class_6af.var_173f = class_6af.var_1308.sub_a8(class_6af.var_1221.sub_9e());
                    Class_6af class_6af2 = class_6af;
                    String[] stringArray = class_6af2.var_1308.sub_7c(class_6af2.var_1221.sub_9e());
                    if (stringArray == null) {
                        class_6af2.sub_66d();
                        return;
                    }
                    class_6af2.var_1221.sub_117();
                    class_6af2.var_1221.sub_2e(147);
                    int n = 0;
                    while (true) {
                        if (n >= stringArray.length) {
                            class_6af2.var_1221.sub_143(0);
                            class_6af2.var_126e = 2;
                            return;
                        }
                        class_6af2.var_1221.sub_22(stringArray[n]);
                        ++n;
                    }
                }
                if (class_6af.var_126e != 2) return;
                class_6af.var_173f = class_6af.var_173f + " " + class_6af.var_1308.sub_a8(class_6af.var_1221.sub_9e());
                if (class_6af.var_1308.sub_127(class_6af.var_1221.sub_9e())) {
                    Class_2b1.sub_420(class_6af.var_173f);
                    Class_6af class_6af3 = class_6af;
                    class_6af3.sub_1da();
                    class_6af3.sub_143();
                    class_6af3.sub_1b2();
                    if (class_6af.var_1348) {
                        class_6af.sub_2a4(class_6af.var_232);
                        return;
                    }
                    class_6af.var_61.sub_618();
                } else {
                    class_6af.var_173f = "";
                    class_6af.sub_66d();
                }
                class_6af.var_1221.sub_117();
                return;
            }
            if (this.var_b26 == this.var_734) {
                class_6af = this;
                class_6af.var_734.sub_139(class_6af.var_b82);
                if (class_6af.var_769.sub_1c9() && class_6af.var_769.sub_23e().length() == 0) {
                    Class_170.sub_20d().sub_57(null, -6);
                }
                if (Class_410.sub_18b(class_6af.var_b82) == -11) {
                    class_6af.sub_314(0);
                    Class_14e6.sub_512();
                    return;
                }
                if ((Class_410.sub_18b(class_6af.var_b82) == -6 || Class_410.sub_18b(class_6af.var_b82) == -5) && class_6af.var_769.sub_23e().length() > 0) {
                    class_6af.sub_314(0);
                    class_6af.sub_485();
                    class_6af.var_61.sub_549();
                    return;
                }
                if (class_6af.var_769.sub_23e().length() > 0) {
                    Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
                } else {
                    Class_170.sub_20d().sub_57(null, -6);
                }
                if (class_6af.var_769.sub_1c9()) {
                    if (class_6af.var_769.sub_1ec() > 0) return;
                }
                Class_170.sub_20d().sub_dc(null, -7);
                return;
            }
            if (this.var_b26 == this.var_105c) {
                class_6af = this;
                if (class_6af.var_1088.sub_1ec() <= 0 && (Class_410.sub_18b(class_6af.var_b82) == -11 || Class_410.sub_18b(class_6af.var_b82) == -7)) {
                    class_6af.sub_314(0);
                    class_6af.var_61.sub_29a();
                    return;
                }
                class_6af.var_105c.sub_139(class_6af.var_b82);
                if (Class_410.sub_18b(class_6af.var_b82) == -6 || Class_410.sub_18b(class_6af.var_b82) == -5) {
                    class_6af.var_1088.sub_23e();
                    class_6af.sub_314(0);
                    class_6af.var_61.sub_2dc(class_6af.var_1088.sub_23e());
                    return;
                }
                class_6af.var_1088.sub_23e();
                Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
                if (class_6af.var_1088.sub_1c9()) {
                    if (class_6af.var_1088.sub_1ec() > 0) return;
                }
                Class_170.sub_20d().sub_dc(Class_170.var_c1, -7);
                return;
            }
            if (this.var_b26 == null) {
                class_6af = this;
                if (class_6af.var_1088.sub_1ec() <= 0 && (Class_410.sub_18b(class_6af.var_b82) == -11 || Class_410.sub_18b(class_6af.var_b82) == -7)) {
                    class_6af.sub_314(0);
                    class_6af.var_61.sub_29a();
                    return;
                }
                class_6af.var_105c.sub_139(class_6af.var_b82);
                if (Class_410.sub_18b(class_6af.var_b82) == -6 || Class_410.sub_18b(class_6af.var_b82) == -5) {
                    class_6af.var_1088.sub_23e();
                    class_6af.sub_314(0);
                    class_6af.var_61.sub_2dc(class_6af.var_1088.sub_23e());
                    return;
                }
                class_6af.var_1088.sub_23e();
                Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
                if (class_6af.var_1088.sub_1c9()) {
                    if (class_6af.var_1088.sub_1ec() > 0) return;
                }
                Class_170.sub_20d().sub_dc(Class_170.var_c1, -7);
                return;
            }
            if (this.var_b26 == this.var_10b3) {
                class_6af = this;
                if (Class_6af.sub_299(class_6af.var_b82) == -11) {
                    class_6af.sub_314(0);
                    Class_14e6.sub_512();
                    return;
                }
                if (!class_6af.var_10b3.sub_139(class_6af.var_b82)) return;
                if (class_6af.var_12b6 == 0) {
                    if (class_6af.var_110b.sub_6c()) {
                        class_6af.sub_314(0);
                        class_6af.var_110b.sub_4a();
                        Class_2b1.sub_be3(0);
                        Class_2b1.sub_279();
                        class_6af.sub_1b2();
                        return;
                    }
                    if (class_6af.var_1168.sub_6c()) {
                        class_6af.sub_314(0);
                        class_6af.var_1168.sub_4a();
                        Class_2b1.sub_be3(1);
                        Class_2b1.sub_279();
                        class_6af.sub_1b2();
                        return;
                    }
                    if (!class_6af.var_11b5.sub_6c()) return;
                    class_6af.sub_314(0);
                    class_6af.var_11b5.sub_4a();
                    Class_2b1.sub_be3(2);
                    Class_2b1.sub_279();
                    class_6af.sub_1b2();
                    return;
                }
                if (class_6af.var_12b6 == 1) {
                    if (class_6af.var_110b.sub_6c()) {
                        class_6af.sub_314(0);
                        class_6af.var_110b.sub_4a();
                        Class_2b1.sub_c1e(2);
                        Class_2b1.sub_279();
                        class_6af.sub_1b2();
                        class_6af.var_61.sub_581();
                        return;
                    }
                    if (!class_6af.var_1168.sub_6c()) return;
                    class_6af.sub_314(0);
                    class_6af.var_1168.sub_4a();
                    Class_2b1.sub_c1e(0);
                    Class_2b1.sub_279();
                    class_6af.sub_1b2();
                    class_6af.var_61.sub_581();
                    return;
                }
                if (class_6af.var_12b6 == 3) {
                    if (class_6af.var_110b.sub_6c()) {
                        class_6af.sub_314(0);
                        class_6af.var_110b.sub_4a();
                        Class_2b1.sub_331(2);
                        Class_2b1.sub_279();
                        class_6af.var_c5c.sub_d4((Class_2b1.sub_2d5() + 1) % 3);
                        class_6af.var_61.sub_5a2();
                        return;
                    }
                    if (class_6af.var_1168.sub_6c()) {
                        class_6af.sub_314(0);
                        class_6af.var_1168.sub_4a();
                        Class_2b1.sub_331(0);
                        Class_2b1.sub_279();
                        class_6af.var_c5c.sub_d4((Class_2b1.sub_2d5() + 1) % 3);
                        class_6af.var_61.sub_5a2();
                        return;
                    }
                    if (!class_6af.var_11b5.sub_6c()) return;
                    class_6af.sub_314(0);
                    class_6af.var_11b5.sub_4a();
                    Class_2b1.sub_331(1);
                    Class_2b1.sub_279();
                    class_6af.var_c5c.sub_d4((Class_2b1.sub_2d5() + 1) % 3);
                    class_6af.var_61.sub_5a2();
                    return;
                }
                if (class_6af.var_12b6 == 2) {
                    if (class_6af.var_110b.sub_6c()) {
                        class_6af.sub_314(0);
                        class_6af.var_110b.sub_4a();
                        Class_6af class_6af4 = class_6af;
                        class_6af.var_b26 = class_6af4.var_1210;
                        class_6af4.var_11cd = false;
                        class_6af4.var_126e = 0;
                        return;
                    }
                    if (!class_6af.var_1168.sub_6c()) return;
                    class_6af.sub_314(0);
                    class_6af.var_1168.sub_4a();
                    class_6af.var_61.sub_618();
                    return;
                }
                if (class_6af.var_12b6 != 4) return;
                if (class_6af.var_110b.sub_6c()) {
                    class_6af.sub_314(0);
                    class_6af.var_110b.sub_4a();
                    Class_2b1.sub_b7a(0);
                    Class_2b1.sub_279();
                    class_6af.sub_1da();
                    class_6af.var_61.sub_5d2();
                    return;
                }
                if (!class_6af.var_1168.sub_6c()) return;
                class_6af.sub_314(0);
                class_6af.var_1168.sub_4a();
                Class_2b1.sub_b7a(2);
                Class_2b1.sub_279();
                class_6af.sub_1da();
                class_6af.var_61.sub_5d2();
                return;
            }
            if (this.var_b26 == this.var_4b8) {
                class_6af = this;
                if (Class_6af.sub_299(class_6af.var_b82) == -11) {
                    class_6af.sub_314(0);
                    class_6af.sub_2a4(class_6af.var_77a);
                    return;
                }
                if (!class_6af.var_4b8.sub_139(class_6af.var_b82)) return;
                if (!class_6af.var_545.sub_6c()) {
                    if (!class_6af.var_59b.sub_6c()) return;
                    class_6af.sub_314(0);
                    class_6af.var_59b.sub_4a();
                    class_6af.sub_2a4(class_6af.var_77a);
                    return;
                }
                class_6af.sub_314(0);
                class_6af.var_545.sub_4a();
                class_6af.sub_2a4(class_6af.var_232);
                if (class_6af.var_16c5 == 0) {
                    class_6af.var_61.sub_2fb();
                    return;
                }
                if (class_6af.var_16c5 != 1) return;
                class_6af.var_61.sub_86e().sub_65e();
                return;
            }
            if (this.var_b26 == this.var_5fe) {
                class_6af = this;
                if (Class_6af.sub_299(class_6af.var_b82) == -11) {
                    class_6af.sub_314(0);
                    class_6af.sub_2a4(class_6af.var_60);
                    class_6af.var_650.sub_2db(null);
                    System.gc();
                    return;
                }
                class_6af.var_5fe.sub_139(class_6af.var_b82);
                return;
            }
            if (this.var_b26 == this.var_67b) {
                class_6af = this;
                if (Class_6af.sub_299(class_6af.var_b82) == -11) {
                    class_6af.sub_314(0);
                    class_6af.sub_2a4(class_6af.var_60);
                    return;
                }
                if (!class_6af.var_67b.sub_139(class_6af.var_b82)) return;
                if (!class_6af.var_68b.sub_6c()) {
                    if (!class_6af.var_6a7.sub_6c()) return;
                    class_6af.sub_314(0);
                    class_6af.var_6a7.sub_4a();
                    class_6af.var_f2a = 1;
                    class_6af.sub_2a4(class_6af.var_c9b);
                    return;
                }
                class_6af.sub_314(0);
                class_6af.var_68b.sub_4a();
                class_6af.var_f2a = 0;
                class_6af.sub_346();
                class_6af.sub_3aa();
                try {
                    class_6af.sub_516();
                }
                catch (Exception exception) {
                    Exception exception2 = exception;
                    exception.printStackTrace();
                }
                if (class_6af.var_7f8.sub_1b9() == 7) {
                    class_6af.var_7f8.sub_183();
                }
                class_6af.sub_2a4(class_6af.var_7f8);
                return;
            }
            if (this.var_b26 == this.var_7f8) {
                class_6af = this;
                if (Class_6af.sub_299(class_6af.var_b82) == -11) {
                    class_6af.sub_314(0);
                    if (class_6af.var_f2a == 0) {
                        class_6af.sub_2a4(class_6af.var_67b);
                        return;
                    }
                    if (class_6af.var_f2a != 2) return;
                    class_6af.sub_2a4(class_6af.var_60);
                    return;
                }
                if (Class_410.sub_18b(class_6af.var_b82) == -5 || Class_410.sub_18b(class_6af.var_b82) == -6 || Class_410.sub_1e4(class_6af.var_b82) == 8) {
                    class_6af.sub_314(0);
                    class_6af.sub_2a4(class_6af.var_c9b);
                    return;
                }
                int n = class_6af.sub_3e4();
                int n2 = class_6af.var_8a0.sub_9e();
                int n3 = class_6af.var_8a0.sub_111(n2).sub_3f();
                if (!class_6af.var_7f8.sub_139(class_6af.var_b82)) return;
                if (n != class_6af.sub_3e4()) {
                    class_6af.sub_3aa();
                    if (n2 < class_6af.var_8a0.sub_172() && class_6af.var_8a0.sub_111(n2).sub_3f() == n3) {
                        class_6af.var_8a0.sub_143(n2);
                    }
                    try {
                        class_6af.sub_516();
                        return;
                    }
                    catch (Exception exception) {
                        Exception exception3 = exception;
                        exception.printStackTrace();
                        return;
                    }
                }
                if (n2 == class_6af.var_8a0.sub_9e()) return;
                if (n2 <= 1) {
                    if (class_6af.var_8a0.sub_9e() <= 1) return;
                }
                try {
                    class_6af.sub_516();
                    return;
                }
                catch (Exception exception) {
                    Exception exception4 = exception;
                    exception.printStackTrace();
                }
                return;
            }
            if (this.var_b26 == this.var_c9b) {
                class_6af = this;
                if (Class_6af.sub_299(class_6af.var_b82) == -11) {
                    class_6af.sub_314(0);
                    if (class_6af.var_f2a != 0 && class_6af.var_f2a != 2) {
                        if (class_6af.var_f2a != 1) return;
                        class_6af.sub_2a4(class_6af.var_67b);
                        return;
                    }
                    class_6af.sub_2a4(class_6af.var_7f8);
                    return;
                }
                Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
                Class_6af class_6af5 = class_6af;
                class_6af5.var_d07.sub_29(var_ee9.sub_fd(class_6af5.var_16e5[class_6af5.var_cfc.sub_9e()]));
                class_6af5.var_d2e.sub_29(var_ee9.sub_126(class_6af5.var_16e5[class_6af5.var_cfc.sub_9e()]));
                class_6af5.var_d39.sub_29(var_ee9.sub_170(class_6af5.var_16e5[class_6af5.var_cfc.sub_9e()]));
                class_6af5.var_d52.sub_29(var_ee9.sub_1af(class_6af5.var_16e5[class_6af5.var_cfc.sub_9e()]));
                if (Class_410.sub_18b(class_6af.var_b82) != -5 && Class_410.sub_18b(class_6af.var_b82) != -6 && Class_410.sub_1e4(class_6af.var_b82) != 8) {
                    class_6af.var_c9b.sub_139(class_6af.var_b82);
                    return;
                }
                class_6af.sub_314(0);
                class_6af.var_b26.sub_20c();
                class_6af.var_db3 = true;
                return;
            }
            if (this.var_b26 == this.var_fda) {
                class_6af = this;
                int n = class_6af.var_1026.sub_23e().length();
                class_6af.var_fda.sub_139(class_6af.var_b82);
                if (Class_410.sub_18b(class_6af.var_b82) == -11 || Class_410.sub_18b(class_6af.var_b82) == -7 && n == 0) {
                    class_6af.sub_314(0);
                    class_6af.sub_2a4(class_6af.var_60);
                    return;
                }
                if (Class_410.sub_18b(class_6af.var_b82) == -6 && class_6af.var_1026.sub_23e().length() > 0) {
                    class_6af.sub_314(0);
                    class_6af.var_61.sub_9cb(class_6af.var_1026.sub_23e());
                    class_6af.sub_2a4(class_6af.var_60);
                    return;
                }
                if (class_6af.var_1026.sub_23e().length() > 0) {
                    Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
                } else {
                    Class_170.sub_20d().sub_57(null, -6);
                }
                if (class_6af.var_1026.sub_1c9()) {
                    if (class_6af.var_1026.sub_1ec() > 0) return;
                }
                if (class_6af.var_1026.sub_23e().length() > 0) {
                    Class_170.sub_20d().sub_dc(null, -7);
                    return;
                }
                Class_170.sub_20d().sub_dc(Class_170.var_c1, -7);
                return;
            }
            if (this.var_b26 == null) {
                this.sub_2fd();
                return;
            }
            if (this.var_b26 == this.var_a04) {
                IOException iOException;
                class_6af = this;
                if (Class_6af.sub_299(class_6af.var_b82) == -11) {
                    if (class_6af.var_1414 == 0) {
                        class_6af.sub_314(0);
                        if (class_6af.var_13fe.sub_794()) {
                            class_6af.var_1414 = 2;
                        } else {
                            class_6af.sub_2a4(class_6af.var_60);
                        }
                        Class_1164.sub_e6(false);
                        return;
                    }
                    if (class_6af.var_1414 == 2) {
                        class_6af.var_1414 = 3;
                        class_6af.var_a04.sub_33c(-1);
                    } else if (class_6af.var_1414 == 3) {
                        class_6af.var_1414 = 2;
                    }
                }
                if (class_6af.var_1414 == 2) {
                    if (Class_410.sub_18b(class_6af.var_b82) == -5 || Class_410.sub_18b(class_6af.var_b82) == -6 || Class_410.sub_1e4(class_6af.var_b82) == 8) {
                        Class_16a1.var_219 = class_6af.var_13fe;
                        Class_16a1.var_685 = class_6af.var_13fe.sub_648();
                        class_6af.var_61.sub_916();
                        class_6af.var_db3 = false;
                        class_6af.var_e2a = true;
                    } else if (Class_410.sub_1e4(class_6af.var_b82) == 2 || Class_410.sub_1e4(class_6af.var_b82) == 5) {
                        if (Class_410.sub_1e4(class_6af.var_b82) == 2) {
                            class_6af.var_13fe.sub_576();
                        } else if (Class_410.sub_1e4(class_6af.var_b82) == 5) {
                            class_6af.var_13fe.sub_55a();
                        }
                        try {
                            class_6af.var_c6 = null;
                            System.gc();
                            class_6af.var_c6 = new Class_1253(Class_14d3.sub_466(class_6af.var_13fe.sub_54a(), "/images/ts2.png", true));
                        }
                        catch (IOException iOException2) {
                            IOException iOException3 = iOException2;
                            iOException2.printStackTrace();
                        }
                    }
                }
                if (class_6af.var_1414 == 0 && (Class_410.sub_18b(class_6af.var_b82) == -5 || Class_410.sub_18b(class_6af.var_b82) == -6 || Class_410.sub_1e4(class_6af.var_b82) == 8)) {
                    class_6af.sub_314(0);
                    int n = class_6af.var_13fe.sub_19a();
                    if (n == 0) {
                        class_6af.var_1414 = 2;
                        try {
                            class_6af.var_c6 = null;
                            System.gc();
                            class_6af.var_c6 = new Class_1253(Class_14d3.sub_466(class_6af.var_13fe.sub_54a(), "/images/ts2.png", true));
                        }
                        catch (IOException iOException4) {
                            iOException = iOException4;
                            iOException4.printStackTrace();
                        }
                        Class_1164.sub_52d(22);
                        Class_1164.sub_e6(false);
                        if (Class_1204.var_c37 < 0) {
                            class_6af.var_a8d.sub_151(216);
                            class_6af.var_ac8.sub_151(217);
                        } else {
                            class_6af.var_a8d.sub_151(218);
                            class_6af.var_ac8.sub_151(219);
                        }
                    } else if (n == 1) {
                        class_6af.sub_2a4(class_6af.var_60);
                        Class_1164.sub_52d(9);
                        Class_1164.sub_e6(false);
                    } else if (n == 2) {
                        class_6af.var_1414 = 2;
                        Class_1164.sub_52d(21);
                        Class_1164.sub_e6(false);
                    } else if (n == 3) {
                        class_6af.sub_2a4(class_6af.var_60);
                        Class_1164.sub_52d(40);
                        Class_1164.sub_e6(false);
                    }
                }
                if (class_6af.var_1414 != 3) return;
                if (!class_6af.var_a04.sub_139(class_6af.var_b82)) return;
                if (class_6af.var_c0d.sub_6c()) {
                    class_6af.sub_314(0);
                    class_6af.var_c0d.sub_4a();
                    class_6af.sub_2a4(class_6af.var_60);
                    class_6af.var_1414 = 2;
                    return;
                }
                if (class_6af.var_b5c.sub_6c()) {
                    class_6af.sub_314(0);
                    class_6af.var_b5c.sub_4a();
                    class_6af.var_1612.sub_254(166);
                    if (class_6af.var_1693 == null) {
                        class_6af.var_1693 = new Class_75(Class_410.var_a97 - 15, class_6af.var_13fe);
                    }
                    class_6af.var_1630.sub_5a(class_6af.var_1693, true);
                    class_6af.sub_2a4(class_6af.var_1612);
                    return;
                }
                if (class_6af.var_bab.sub_6c()) {
                    class_6af.sub_314(0);
                    class_6af.var_bab.sub_4a();
                    class_6af.var_1612.sub_254(52);
                    class_6af.var_1630.sub_2db(new Class_1545("/ui/online.txt", Class_410.var_a97 - 15));
                    class_6af.sub_2a4(class_6af.var_1612);
                    return;
                }
                if (class_6af.var_a3d.sub_6c()) {
                    class_6af.sub_314(0);
                    class_6af.var_a3d.sub_4a();
                    int n = class_6af.var_13fe.sub_32e();
                    if (n == 0) {
                        class_6af.var_1693 = new Class_75(Class_410.var_a97 - 15, class_6af.var_13fe);
                        class_6af.var_1630.sub_2db(null);
                        System.gc();
                        Class_1164.sub_52d(23);
                        Class_1164.sub_e6(false);
                        if (Class_1204.var_c37 < 0) {
                            class_6af.var_a8d.sub_151(216);
                            class_6af.var_ac8.sub_151(217);
                            return;
                        }
                        class_6af.var_a8d.sub_151(218);
                        class_6af.var_ac8.sub_151(219);
                        return;
                    }
                    if (n == 3) {
                        Class_1164.sub_52d(24);
                    } else if (n == 2) {
                        Class_1164.sub_52d(25);
                    } else {
                        Class_1164.sub_52d(9);
                    }
                    Class_1164.sub_e6(false);
                    return;
                }
                if (class_6af.var_b02.sub_6c()) {
                    class_6af.sub_314(0);
                    class_6af.var_b02.sub_4a();
                    int n = class_6af.var_13fe.sub_19a();
                    class_6af.var_1414 = 2;
                    if (n == 0) {
                        class_6af.var_1414 = 2;
                        try {
                            class_6af.var_c6 = null;
                            System.gc();
                            class_6af.var_c6 = new Class_1253(Class_14d3.sub_466(class_6af.var_13fe.sub_54a(), "/images/ts2.png", true));
                        }
                        catch (IOException iOException5) {
                            iOException = iOException5;
                            iOException5.printStackTrace();
                        }
                        Class_1164.sub_52d(22);
                        Class_1164.sub_e6(false);
                        if (Class_1204.var_c37 < 0) {
                            class_6af.var_a8d.sub_151(216);
                            class_6af.var_ac8.sub_151(217);
                            return;
                        }
                        class_6af.var_a8d.sub_151(218);
                        class_6af.var_ac8.sub_151(219);
                        return;
                    }
                    if (n == 1) {
                        Class_1164.sub_52d(9);
                        Class_1164.sub_e6(false);
                        return;
                    }
                    if (n == 2) {
                        Class_1164.sub_52d(21);
                        Class_1164.sub_e6(false);
                        return;
                    }
                    if (n != 3) return;
                    Class_1164.sub_52d(40);
                    Class_1164.sub_e6(false);
                    return;
                }
                if (class_6af.var_a8d.sub_6c()) {
                    class_6af.var_a8d.sub_4a();
                    if (Class_1204.var_c37 < 0) {
                        class_6af.var_144a = new Class_1082(null, 0, 0, class_6af.var_c9d, class_6af.var_cad, 9, true);
                        class_6af.var_144a.sub_108(new Class_594(null, 0, 0, 216, Class_410.var_f7), (byte)2);
                        class_6af.var_144a.sub_108(new Class_1663(3), (byte)0);
                        class_6af.var_144a.sub_108(new Class_594(null, 0, 0, 220, Class_410.var_f7), (byte)0);
                        class_6af.var_1460 = new Class_393(class_6af.var_144a, 0, 0, 300, 30, 220);
                        class_6af.var_144a.sub_108(class_6af.var_1460, (byte)0);
                        class_6af.var_144a.sub_108(new Class_594(null, 0, 0, 221, Class_410.var_f7), (byte)0);
                        class_6af.var_14c5 = new Class_393(class_6af.var_144a, 0, 0, 300, 30, 221);
                        class_6af.var_144a.sub_108(class_6af.var_14c5, (byte)0);
                        class_6af.var_144a.sub_108(new Class_594(null, 0, 0, 222, Class_410.var_f7), (byte)0);
                        class_6af.var_14fb = new Class_393(class_6af.var_144a, 0, 0, 300, 30, 222);
                        class_6af.var_144a.sub_108(class_6af.var_14fb, (byte)0);
                        class_6af.var_17e6 = 0;
                    } else {
                        class_6af.var_144a = new Class_1082(null, 0, 0, class_6af.var_c9d, class_6af.var_cad, 9, true);
                        class_6af.var_144a.sub_108(new Class_594(null, 0, 0, 218, Class_410.var_f7), (byte)2);
                        class_6af.var_144a.sub_108(new Class_1663(3), (byte)0);
                        class_6af.var_144a.sub_108(new Class_594(null, 0, 0, 220, Class_410.var_f7), (byte)0);
                        class_6af.var_1460 = new Class_393(class_6af.var_144a, 0, 0, 300, 30, 220);
                        class_6af.var_144a.sub_108(class_6af.var_1460, (byte)0);
                        class_6af.var_144a.sub_108(new Class_594(null, 0, 0, 221, Class_410.var_f7), (byte)0);
                        class_6af.var_14c5 = new Class_393(class_6af.var_144a, 0, 0, 300, 30, 221);
                        class_6af.var_144a.sub_108(class_6af.var_14c5, (byte)0);
                        class_6af.var_1460.sub_225(Class_1204.var_c52);
                        class_6af.var_17e6 = 2;
                    }
                    class_6af.sub_2a4(class_6af.var_144a);
                    return;
                }
                if (!class_6af.var_ac8.sub_6c()) return;
                class_6af.var_ac8.sub_4a();
                if (Class_1204.var_c37 < 0) {
                    class_6af.var_144a = new Class_1082(null, 0, 0, class_6af.var_c9d, class_6af.var_cad, 9, true);
                    class_6af.var_144a.sub_108(new Class_594(null, 0, 0, 217, Class_410.var_f7), (byte)2);
                    class_6af.var_144a.sub_108(new Class_1663(3), (byte)0);
                    class_6af.var_144a.sub_108(new Class_594(null, 0, 0, 220, Class_410.var_f7), (byte)0);
                    class_6af.var_1460 = new Class_393(class_6af.var_144a, 0, 0, 300, 30, 220);
                    class_6af.var_144a.sub_108(class_6af.var_1460, (byte)0);
                    class_6af.var_144a.sub_108(new Class_594(null, 0, 0, 221, Class_410.var_f7), (byte)0);
                    class_6af.var_14c5 = new Class_393(class_6af.var_144a, 0, 0, 300, 30, 221);
                    class_6af.var_144a.sub_108(class_6af.var_14c5, (byte)0);
                    class_6af.sub_2a4(class_6af.var_144a);
                    class_6af.var_17e6 = 1;
                    return;
                }
                if (class_6af.var_1517 == null) {
                    class_6af.var_1517 = new Class_1082(null, 0, 0, class_6af.var_c9d, class_6af.var_cad, 9, true);
                    class_6af.var_1517.sub_108(new Class_594(null, 0, 0, 219, Class_410.var_f7), (byte)2);
                    class_6af.var_1517.sub_108(new Class_1663(3), (byte)0);
                    class_6af.var_1517.sub_108(new Class_594(null, 0, 0, 105, Class_410.var_f7), (byte)0);
                    class_6af.var_156e = new Class_7a8((Class_8d4)class_6af.var_1517, 0, 0, 103, Class_410.var_f7);
                    class_6af.var_1517.sub_108(class_6af.var_156e, (byte)0);
                    class_6af.var_15d2 = new Class_7a8((Class_8d4)class_6af.var_1517, 0, 0, 104, Class_410.var_f7);
                    class_6af.var_1517.sub_108(class_6af.var_15d2, (byte)0);
                }
                class_6af.sub_2a4(class_6af.var_1517);
                return;
            }
            if (this.var_b26 == this.var_77a) {
                class_6af = this;
                if (Class_6af.sub_299(class_6af.var_b82) == -11) {
                    class_6af.sub_314(0);
                    class_6af.sub_2a4(class_6af.var_232);
                    Class_2b1.sub_331((class_6af.var_c5c.sub_83() + 2) % 3);
                    Class_2b1.sub_279();
                    return;
                }
                if (!class_6af.var_77a.sub_139(class_6af.var_b82)) return;
                if (class_6af.var_79f.sub_6c()) {
                    class_6af.sub_314(0);
                    class_6af.var_79f.sub_4a();
                    class_6af.var_16c5 = 0;
                    class_6af.sub_2a4(class_6af.var_4b8);
                    return;
                }
                if (class_6af.var_7ad.sub_6c()) {
                    class_6af.sub_314(0);
                    class_6af.var_7ad.sub_4a();
                    class_6af.var_61.sub_86e().sub_67a();
                    return;
                }
                if (!class_6af.var_7e3.sub_6c()) return;
                class_6af.sub_314(0);
                class_6af.var_7e3.sub_4a();
                class_6af.var_16c5 = 1;
                class_6af.sub_2a4(class_6af.var_4b8);
                return;
            }
            if (this.var_b26 == this.var_1612) {
                class_6af = this;
                if (Class_6af.sub_299(class_6af.var_b82) == -11) {
                    class_6af.sub_314(0);
                    class_6af.var_b26 = class_6af.var_a04;
                    class_6af.var_a04.sub_28c(0);
                    class_6af.var_a04.sub_2d8(7);
                    class_6af.var_1630.sub_2db(null);
                    return;
                }
                class_6af.var_1612.sub_139(class_6af.var_b82);
                return;
            }
            if (this.var_b26 == this.var_144a) {
                class_6af = this;
                if (Class_410.sub_18b(class_6af.var_b82) == -11 || Class_410.sub_18b(class_6af.var_b82) == -7) {
                    class_6af.sub_314(0);
                    class_6af.sub_2a4(class_6af.var_a04);
                    return;
                }
                class_6af.var_144a.sub_139(class_6af.var_b82);
                if (class_6af.var_17e6 == 1 || class_6af.var_17e6 == 2) {
                    if ((Class_410.sub_18b(class_6af.var_b82) == -6 || Class_410.sub_18b(class_6af.var_b82) == -5) && class_6af.var_1460.sub_23e().length() > 0 && class_6af.var_14c5.sub_23e().length() > 0) {
                        class_6af.sub_314(0);
                        if (class_6af.var_17e6 == 1) {
                            int n = class_6af.var_13fe.sub_278(class_6af.var_1460.sub_23e(), class_6af.var_14c5.sub_23e());
                            if (n == 1) {
                                Class_1164.sub_52d(57);
                            } else if (n == 2) {
                                Class_1164.sub_52d(58);
                            } else if (n == 3) {
                                Class_1164.sub_52d(55);
                            } else if (n == 0) {
                                class_6af.var_13fe.sub_32e();
                                class_6af.var_1693 = new Class_75(Class_410.var_a97 - 15, class_6af.var_13fe);
                                class_6af.var_1630.sub_2db(null);
                                System.gc();
                                Class_1164.sub_52d(59);
                            } else {
                                Class_1164.sub_52d(9);
                            }
                            if (Class_1204.var_c37 > 0) {
                                class_6af.var_a8d.sub_151(218);
                                class_6af.var_ac8.sub_151(219);
                            }
                        } else if (class_6af.var_17e6 == 2) {
                            int n = class_6af.var_13fe.sub_2c6(class_6af.var_1460.sub_23e(), class_6af.var_14c5.sub_23e());
                            if (n == 2) {
                                Class_1164.sub_52d(58);
                            } else if (n == 0) {
                                Class_1164.sub_52d(60);
                            } else {
                                Class_1164.sub_52d(9);
                            }
                        }
                        class_6af.var_b26 = class_6af.var_a04;
                    }
                    if (class_6af.var_1460.sub_23e().length() > 0 && class_6af.var_14c5.sub_23e().length() > 0) {
                        Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
                    } else {
                        Class_170.sub_20d().sub_57(null, -6);
                    }
                    Class_170.sub_20d().sub_dc(Class_170.var_c1, -7);
                    return;
                }
                if (class_6af.var_17e6 != 0) return;
                if ((Class_410.sub_18b(class_6af.var_b82) == -6 || Class_410.sub_18b(class_6af.var_b82) == -5) && class_6af.var_1460.sub_23e().length() > 0 && class_6af.var_14c5.sub_23e().length() > 0 && class_6af.var_14c5.sub_23e().compareTo(class_6af.var_14fb.sub_23e()) == 0) {
                    class_6af.sub_314(0);
                    int n = class_6af.var_13fe.sub_2e1(class_6af.var_1460.sub_23e(), class_6af.var_14c5.sub_23e());
                    if (n == 1) {
                        Class_1164.sub_52d(61);
                        return;
                    }
                    if (n == 2) {
                        Class_1164.sub_52d(55);
                    } else if (n == 0) {
                        Class_1164.sub_52d(62);
                    } else {
                        Class_1164.sub_52d(9);
                    }
                    if (Class_1204.var_c37 > 0) {
                        class_6af.var_a8d.sub_151(218);
                        class_6af.var_ac8.sub_151(219);
                    }
                    class_6af.var_b26 = class_6af.var_a04;
                }
                if (class_6af.var_1460.sub_23e().length() > 0 && class_6af.var_14c5.sub_23e().length() > 0 && class_6af.var_14c5.sub_23e().compareTo(class_6af.var_14fb.sub_23e()) == 0) {
                    Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
                } else {
                    Class_170.sub_20d().sub_57(null, -6);
                }
                Class_170.sub_20d().sub_dc(Class_170.var_c1, -7);
                return;
            }
            if (this.var_b26 != this.var_1517) return;
            class_6af = this;
            if (Class_6af.sub_299(class_6af.var_b82) == -11) {
                class_6af.sub_314(0);
                class_6af.var_b26 = class_6af.var_a04;
                class_6af.var_1630.sub_2db(null);
                return;
            }
            if (!class_6af.var_1517.sub_139(class_6af.var_b82)) return;
            if (!class_6af.var_156e.sub_6c()) {
                if (!class_6af.var_15d2.sub_6c()) return;
                class_6af.sub_314(0);
                class_6af.var_15d2.sub_4a();
                class_6af.sub_2a4(class_6af.var_a04);
                return;
            }
            class_6af.sub_314(0);
            class_6af.var_156e.sub_4a();
            class_6af.sub_2a4(class_6af.var_a04);
            if (class_6af.var_13fe.sub_244() != 0) {
                Class_1164.sub_52d(9);
                return;
            }
            if (Class_1204.var_c37 > 0) {
                class_6af.var_13fe.sub_32e();
                class_6af.var_1693 = new Class_75(Class_410.var_a97 - 15, class_6af.var_13fe);
                class_6af.var_1630.sub_2db(null);
                System.gc();
                Class_1164.sub_52d(56);
                return;
            }
            Class_1164.sub_52d(54);
            class_6af.var_a8d.sub_151(216);
            class_6af.var_ac8.sub_151(217);
            return;
        }
        catch (Exception exception) {
            Exception exception5 = exception;
            exception.printStackTrace();
            return;
        }
    }

    private void sub_2fd() {
        if (Class_6af.sub_299(this.var_b82) == -11) {
            if (this.var_1414 == 0) {
                this.sub_314(0);
                if (this.var_13fe.sub_794()) {
                    this.var_1414 = 2;
                } else {
                    this.sub_2a4(this.var_60);
                }
                Class_1164.sub_e6(false);
                return;
            }
            if (this.var_1414 == 1) {
                this.sub_314(0);
                this.sub_2a4(this.var_60);
                Class_1164.sub_e6(false);
                return;
            }
        }
        if (this.var_1414 == 0 && (Class_410.sub_18b(this.var_b82) == -5 || Class_410.sub_18b(this.var_b82) == -6 || Class_410.sub_1e4(this.var_b82) == 8)) {
            this.sub_314(0);
            int n = this.var_13fe.sub_f3();
            if (n == 0) {
                this.var_1414 = 1;
                Class_1164.sub_52d(22);
                Class_1164.sub_e6(false);
                this.var_a04.sub_282();
                for (n = 0; n < this.var_13fe.sub_131(); ++n) {
                    Class_410.sub_3ec(n, this.var_13fe.sub_157(n));
                    Class_7a8 class_7a8 = new Class_7a8(null, 0, 0, Class_410.var_24a + n, Class_410.var_f7);
                    ((Class_1082)null).sub_108(class_7a8, (byte)0);
                }
                return;
            }
            if (n == 1) {
                this.sub_2a4(this.var_60);
                Class_1164.sub_52d(9);
                Class_1164.sub_e6(false);
            }
            return;
        }
        if (this.var_1414 == 1) {
            ((Class_1082)null).sub_139(this.var_b82);
        }
    }

    public final void sub_312() {
        this.var_13fe = Class_16a1.var_219;
        try {
            this.var_c6 = null;
            System.gc();
            this.var_c6 = new Class_1253(Class_14d3.sub_466(this.var_13fe.sub_54a(), "/images/ts2.png", true));
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
        }
        this.var_b26 = this.var_a04;
        this.var_1414 = 2;
    }

    private void sub_346() {
        this.var_826.sub_117();
        this.var_180f = 0;
        try {
            InputStream inputStream = this.getClass().getResourceAsStream("/levels/list.txt");
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream, "UTF-8");
            int n = 0;
            String string = "";
            while (n != -1) {
                n = inputStreamReader.read();
                if (n == -1) continue;
                if ((char)n == '\n') {
                    this.var_826.sub_22(string);
                    ++this.var_180f;
                    string = "";
                    continue;
                }
                string = string + (char)n;
            }
        }
        catch (Exception exception) {}
        Class_2b1.sub_f98();
        this.var_f90 = 0;
        Class_15e0 class_15e0 = this.var_61.sub_86e();
        for (int i = 0; i < class_15e0.sub_372(); ++i) {
            if (!class_15e0.sub_494(i)) continue;
            this.var_826.sub_22(class_15e0.sub_3f4(i));
            this.var_f3e[this.var_f90] = i;
            ++this.var_f90;
        }
    }

    private void sub_3aa() {
        int n;
        this.var_8a0.sub_117();
        Class_15e0 class_15e0 = this.var_61.sub_86e();
        for (n = 0; n < 5; ++n) {
            if (this.var_826.sub_9e() >= this.var_180f && !class_15e0.sub_45a(this.var_f3e[this.sub_3e4()], n)) continue;
            this.var_8a0.sub_85(n + 76);
        }
        this.var_8a0.sub_143(0);
        n = this.var_826.sub_9e() < this.var_180f ? 8 : class_15e0.sub_444(this.var_f3e[this.sub_3e4()]);
        if (n != this.var_85f.sub_172()) {
            this.var_85f.sub_117();
            for (int i = 1; i <= n; ++i) {
                this.var_85f.sub_22("" + i);
            }
            this.var_85f.sub_143(0);
        }
    }

    private int sub_3e4() {
        return this.var_826.sub_9e() - this.var_180f;
    }

    public final void sub_419() {
        var_ee9.sub_3d();
        System.gc();
    }

    public final void sub_463() {
        this.var_e = this.var_23b;
        this.var_20b = -1;
        this.var_1c1 = false;
        this.var_61.sub_385();
    }

    private void sub_473() {
        if (this.var_20b == 1) {
            ((Class_c10)this.var_60).sub_23a();
        }
        this.var_1c1 = true;
        this.var_23b = 5880.0f / (float)Class_410.var_aa9;
        float f = this.var_61.sub_86e().sub_613() - Class_410.var_a97;
        this.var_290 = f == 0.0f ? 0.0f : -this.var_61.sub_86e().sub_5b2() / f - 0.5f;
        f = this.var_61.sub_86e().sub_61d() - Class_410.var_aa9;
        this.var_2a8 = f == 0.0f ? 0.0f : -this.var_61.sub_86e().sub_5f2() / f - 0.5f;
        this.var_290 *= -90.0f / (float)Class_410.var_a97;
        this.var_2a8 *= 50.0f / (float)Class_410.var_aa9;
    }

    protected final void sub_4c9() {
        super.sub_4c9();
        this.var_356 = new Class_7a8(null, 0, 0, 100, Class_410.var_f7);
        this.var_232.sub_108(this.var_356, (byte)0);
        this.sub_46();
        this.var_728 = new Class_7a8(null, 0, 0, 54, Class_410.var_f7);
        this.var_232.sub_108(this.var_728, (byte)0);
        this.var_735 = new Class_7a8(null, 0, 0, 227, Class_410.var_f7);
        this.var_48e = new Class_7a8(null, 0, 0, 154, Class_410.var_f7);
        Class_6af class_6af = this;
        this.var_4b8 = new Class_1082(null, 0, 0, class_6af.var_c9d, class_6af.var_cad, 9, true);
        class_6af.var_4b8.sub_108(new Class_594(null, 0, 0, 99, Class_410.var_f7), (byte)2);
        class_6af.var_4b8.sub_108(new Class_1663(3), (byte)0);
        class_6af.var_4b8.sub_108(new Class_594(null, 0, 0, 105, Class_410.var_f7), (byte)0);
        class_6af.var_545 = new Class_7a8((Class_8d4)class_6af.var_4b8, 0, 0, 103, Class_410.var_f7);
        class_6af.var_4b8.sub_108(class_6af.var_545, (byte)0);
        class_6af.var_59b = new Class_7a8((Class_8d4)class_6af.var_4b8, 0, 0, 104, Class_410.var_f7);
        class_6af.var_4b8.sub_108(class_6af.var_59b, (byte)0);
        if (Class_2b1.sub_342().length() > 0) {
            this.var_232.sub_108(new Class_7a8(null, 0, 0, 10000, Class_410.var_f7), (byte)0);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    protected final void sub_4f9() {
        super.sub_4f9();
        if (this.var_356.sub_6c()) {
            this.sub_314(0);
            this.var_356.sub_4a();
            this.sub_d4();
            this.sub_2a4(this.var_b0c);
            return;
        }
        if (this.var_728.sub_6c()) {
            this.sub_314(0);
            this.var_728.sub_4a();
            this.sub_2a4(this.var_77a);
            return;
        }
        if (!this.var_735.sub_6c()) {
            if (!this.var_48e.sub_6c()) return;
            this.sub_314(0);
            this.var_48e.sub_4a();
            this.var_1348 = true;
            this.sub_69e();
            this.sub_2a4(this.var_1210);
            return;
        }
        this.sub_314(0);
        this.var_735.sub_4a();
        boolean bl = true;
        Object object = Class_2b1.var_7c1 + "?a=tc";
        byte[] byArray = Class_1977.sub_107((String)object, bl, null);
        object = byArray;
        if (byArray != null && new String((byte[])object).compareTo("OK") == 0) {
            Class_1164.sub_52d(64);
            return;
        }
        Class_1164.sub_52d(15);
    }

    private void sub_516() {
        this.var_c6 = null;
        System.gc();
        String string = "/images/tc.png";
        int n = this.var_8a0.sub_111(this.var_8a0.sub_9e()).sub_3f() - 76;
        if (n == 0 || n == 1) {
            string = "/images/tc.png";
        } else if (n == 2) {
            string = "/images/tsn.png";
        } else if (n == 3) {
            string = "/images/td.png";
        } else if (n == 4) {
            string = "/images/tf.png";
        }
        this.var_c6 = new Class_1253(Class_14d3.sub_453("/levels/" + (this.var_826.sub_9e() < this.var_180f ? this.var_826.sub_12f(this.var_826.sub_9e()) : this.var_61.sub_86e().sub_3b0(this.var_f3e[this.sub_3e4()])), string, true));
    }

    public final void sub_574() {
        this.var_105c = new Class_1082(null, 0, 0, this.var_c9d, this.var_cad, 9, true);
        this.var_105c.sub_108(new Class_594(null, 0, 0, 228, Class_410.var_f7), (byte)2);
        this.var_105c.sub_108(new Class_1663(3), (byte)0);
        this.var_105c.sub_108(new Class_594(null, 5, 0, 229, Class_410.var_f7, false), (byte)0);
        this.var_1088 = new Class_393(this.var_105c, 0, 0, 300, 30, 229);
        this.var_105c.sub_108(this.var_1088, (byte)0);
        this.var_b26 = this.var_105c;
        this.var_105c.sub_21a();
        this.var_11cd = false;
    }

    public final void sub_5af() {
        Class_6af class_6af = this;
        this.var_734 = new Class_1082(null, 0, 0, class_6af.var_c9d, class_6af.var_cad, 9, true);
        class_6af.var_734.sub_108(new Class_594(null, 0, 0, 100, Class_410.var_f7), (byte)2);
        class_6af.var_734.sub_108(new Class_1663(3), (byte)0);
        class_6af.var_734.sub_108(new Class_594(null, 0, 0, 101, Class_410.var_f7), (byte)0);
        class_6af.var_769 = new Class_393(class_6af.var_734, 0, 0, 300, 30, 101);
        class_6af.var_734.sub_108(class_6af.var_769, (byte)0);
        class_6af.var_734.sub_2d8(3);
        class_6af.var_769.sub_225(Class_2b1.var_8f9);
        this.var_b26 = this.var_734;
        this.var_734.sub_21a();
        this.var_11cd = false;
    }

    public final void sub_5e4() {
        this.sub_132();
        this.var_11cd = true;
    }

    private void sub_600() {
        this.var_10b3 = new Class_1082(null, 0, 0, this.var_c9d, this.var_cad, 9, true);
        this.var_10b3.sub_108(new Class_594(null, 0, 0, 141, Class_410.var_f7), (byte)2);
        this.var_10b3.sub_108(new Class_1663(3), (byte)0);
        this.var_110b = new Class_7a8((Class_8d4)this.var_10b3, 0, 0, 144, Class_410.var_f7);
        this.var_10b3.sub_108(this.var_110b, (byte)0);
        this.var_1168 = new Class_7a8((Class_8d4)this.var_10b3, 0, 0, 143, Class_410.var_f7);
        this.var_10b3.sub_108(this.var_1168, (byte)0);
        this.var_12b6 = 0;
    }

    public final void sub_622() {
        if (this.var_10b3 == null) {
            this.sub_600();
        }
        this.var_10b3.sub_254(148);
        this.var_110b.sub_151(149);
        this.var_1168.sub_151(150);
        this.var_12b6 = 1;
        this.var_10b3.sub_21a();
    }

    public final void sub_633() {
        this.var_10b3.sub_254(199);
        this.var_11b5 = new Class_7a8((Class_8d4)this.var_10b3, 0, 0, 142, Class_410.var_f7);
        this.var_10b3.sub_108(this.var_11b5, (byte)0);
        this.var_110b.sub_151(200);
        this.var_1168.sub_151(224);
        this.var_11b5.sub_151(201);
        this.var_12b6 = 3;
        this.var_10b3.sub_21a();
    }

    public final void sub_656() {
        this.sub_600();
        this.var_b26 = this.var_10b3;
        this.var_10b3.sub_21a();
        this.var_11cd = false;
    }

    private void sub_66d() {
        if (!this.var_1348) {
            this.var_61.sub_65a();
            return;
        }
        Class_1164.sub_77(false);
        Class_1164.sub_52d(9);
        this.sub_5e4();
    }

    private void sub_69e() {
        String[] stringArray;
        if (this.var_1308 == null) {
            stringArray = this;
            this.var_1221 = new Class_12a(stringArray.var_1210, 100, 60, 146);
            stringArray.var_1221.sub_44(true);
            stringArray.var_1210.sub_108(stringArray.var_1221, (byte)1);
            stringArray.var_1308 = new Class_1977();
        }
        if ((stringArray = this.var_1308.sub_47()) == null) {
            super.sub_66d();
            return;
        }
        this.var_1221.sub_117();
        this.var_1221.sub_2e(146);
        for (int i = 0; i < stringArray.length; ++i) {
            this.var_1221.sub_22(stringArray[i]);
        }
        this.var_1221.sub_143(0);
        this.var_126e = 1;
    }

    public final boolean sub_6fa(int n, int n2) {
        return super.sub_6fa(n, n2);
    }

    public final void sub_72d(int n, int n2) {
        if (this.var_b26 != this.var_60 && (this.var_b26 != this.var_a04 || this.var_1414 == 3)) {
            super.sub_72d(n, n2);
            return;
        }
        if (Math.abs(n2 - this.var_e93) > 20 || Math.abs(n - this.var_e6c) > 20) {
            this.var_e2e = true;
        }
    }

    public final void sub_762(int n, int n2) {
        if (this.var_e2e) {
            this.var_e2e = false;
            this.var_b26.sub_2f0(n, n2);
            return;
        }
        boolean bl = false;
        if (this.var_b26 == this.var_a04) {
            if (this.var_1414 == 2 && this.var_13fe.sub_52d(n, n2)) {
                try {
                    this.var_c6 = null;
                    System.gc();
                    this.var_c6 = new Class_1253(Class_14d3.sub_466(this.var_13fe.sub_54a(), "/images/ts2.png", true));
                }
                catch (IOException iOException) {
                    IOException iOException2 = iOException;
                    iOException.printStackTrace();
                }
                bl = true;
            } else {
                super.sub_762(n, n2);
            }
        } else if (this.var_b26 == this.var_60) {
            if (n < 100 * Class_410.var_a97 / 640 && n2 > Class_410.var_aa9 - 70) {
                KORa.sub_178();
                this.sub_1ef(Class_410.sub_3a8());
                bl = true;
            } else if (n > Class_410.var_a97 - 100 * Class_410.var_a97 / 640 && n2 > Class_410.var_aa9 - 70) {
                KORa.sub_178();
                this.sub_1ef(Class_410.sub_436());
                bl = true;
            } else if (n > Class_410.var_a97 / 2 - 100 && n < Class_410.var_a97 / 2 + 100 && n2 > Class_410.var_aa9 - 70 || this.var_60.sub_233() == 2 && n > Class_410.var_a97 / 4 && n < 3 * Class_410.var_a97 / 4 && n2 > Class_410.var_aa9 / 4 && n2 < 3 * Class_410.var_aa9 / 4) {
                if (n > Class_410.var_a97 / 2 - 100 && n < Class_410.var_a97 / 2 + 100 && n2 > Class_410.var_aa9 - 70) {
                    KORa.sub_178();
                }
                this.sub_1ef(-201);
                bl = true;
            }
        } else if (this.var_b26 == this.var_7f8) {
            int n3 = this.sub_3e4();
            int n4 = this.var_8a0.sub_9e();
            int n5 = this.var_8a0.sub_111(n4).sub_3f();
            super.sub_762(n, n2);
            if (n3 != this.sub_3e4()) {
                this.sub_3aa();
                if (n4 < this.var_8a0.sub_172() && this.var_8a0.sub_111(n4).sub_3f() == n5) {
                    this.var_8a0.sub_143(n4);
                }
                try {
                    this.sub_516();
                }
                catch (Exception exception) {
                    Exception exception2 = exception;
                    exception.printStackTrace();
                }
            } else if (n4 != this.var_8a0.sub_9e() && (n4 > 1 || this.var_8a0.sub_9e() > 1)) {
                try {
                    this.sub_516();
                }
                catch (Exception exception) {
                    Exception exception3 = exception;
                    exception.printStackTrace();
                }
            }
        } else {
            super.sub_762(n, n2);
        }
        if (bl) {
            this.var_df5 = true;
        }
    }

    public final void sub_7b1() {
        this.var_17bd = true;
    }
}

