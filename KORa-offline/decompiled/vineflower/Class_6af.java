import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.m3g.Background;
import javax.microedition.m3g.Transform;

public final class Class_6af extends Class_780 {
    private float var_e = 0.0F;
    private Class_1253[] var_65 = null;
    private Class_1253 var_c6 = null;
    private int var_f5 = 0;
    public static Background var_146 = null;
    public static Transform var_179 = null;
    private boolean var_1c1 = false;
    private int var_20b = 1;
    private float var_23b = 15.0F;
    private float var_290 = 0.0F;
    private float var_2a8 = 0.0F;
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
    private float var_dec = 60.0F;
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
    private float var_178b = 50.0F;
    private float var_17b2 = 0.0F;
    private boolean var_17bd = false;
    private int var_17e6 = -1;
    private int var_180f = 0;
    private float var_181e = 0.0F;

    public Class_6af(Class_14e6 var1) {
        this.var_61 = var1;
        this.sub_8d();
    }

    public final void sub_8d() {
        this.var_60 = new Class_c10(null, 0, 0, this.var_c9d, this.var_cad, 11, true);
        this.var_60.sub_d2((byte)1);
        this.var_60.sub_108(new Class_594(null, 0, 0, 0, Class_410.var_f7), (byte)0);
        this.var_60.sub_108(new Class_1663(3), (byte)1);
        this.var_340 = new Class_14f3(null, 0, 0, 54, Class_410.var_f7);
        this.var_60.sub_108(this.var_340, (byte)1);
        if (!Class_2b1.sub_f98()) {
            this.var_3f1 = new Class_14f3(null, 0, 0, 155, Class_410.var_f7);
            this.var_60.sub_108(this.var_3f1, (byte)1);
            this.var_fda = new Class_1082(null, 0, 0, this.var_c9d, this.var_cad, 9, true);
            this.var_fda.sub_108(new Class_594(null, 0, 0, 155, Class_410.var_f7), (byte)2);
            this.var_fda.sub_108(new Class_1663(3), (byte)0);
            this.var_fda.sub_108(new Class_594(null, 0, 0, 156, Class_410.var_f7), (byte)0);
            this.var_1026 = new Class_393(this.var_fda, 0, 0, 300, 30, 156);
            this.var_fda.sub_108(this.var_1026, (byte)0);
        }

        this.var_351 = new Class_14f3(null, 0, 0, 233, Class_410.var_f7);
        this.var_39a = new Class_14f3(null, 0, 0, 132, Class_410.var_f7);
        this.var_60.sub_108(this.var_39a, (byte)1);
        this.var_3b1 = new Class_14f3(null, 0, 0, 106, Class_410.var_f7);
        this.var_60.sub_108(this.var_3b1, (byte)1);
        this.var_17f = new Class_14f3(null, 0, 0, 2, Class_410.var_f7);
        this.var_60.sub_108(this.var_17f, (byte)1);
        this.var_3cf = new Class_14f3(null, 0, 0, 52, Class_410.var_f7);
        this.var_60.sub_108(this.var_3cf, (byte)1);
        this.var_eb = new Class_14f3(null, 0, 0, 3, Class_410.var_f7);
        this.var_60.sub_108(this.var_eb, (byte)1);
        this.sub_4c9();
        this.var_5fe = new Class_1082(null, 0, 0, this.var_c9d, this.var_cad, 9, true);
        this.var_5fe.sub_108(new Class_594(null, 0, 0, 52, Class_410.var_f7), (byte)0);
        this.var_5fe.sub_108(new Class_1663(3), (byte)0);
        this.var_650 = new Class_db8(this.var_5fe, 0, 0, Class_410.var_a97, Class_410.var_aa9 - 20);
        this.var_5fe.sub_93(1.0F);
        this.var_5fe.sub_108(this.var_650, (byte)0);
        this.var_5fe.var_590 = true;
        this.var_67b = new Class_1082(null, 0, 0, this.var_c9d, this.var_cad, 9, true);
        this.var_67b.sub_108(new Class_594(null, 0, 0, 106, Class_410.var_f7), (byte)2);
        this.var_67b.sub_108(new Class_1663(3), (byte)0);
        this.var_68b = new Class_7a8(this.var_67b, 0, 0, 107, Class_410.var_f7);
        this.var_67b.sub_108(this.var_68b, (byte)0);
        this.var_6a7 = new Class_7a8(this.var_67b, 0, 0, 108, Class_410.var_f7);
        this.var_67b.sub_108(this.var_6a7, (byte)0);
        this.var_7f8 = new Class_1082(null, 0, 0, this.var_c9d, this.var_cad, 9, true);
        this.var_7f8.sub_93(0.56666666F);
        this.var_7f8.sub_108(new Class_594(null, 0, 0, 113, Class_410.var_f7), (byte)0);
        this.var_7f8.sub_108(new Class_1663(3), (byte)0);
        this.var_826 = new Class_12a(this.var_7f8, 100, 60, 119);
        this.var_826.sub_44(true);
        this.var_7f8.sub_108(this.var_826, (byte)1);
        this.var_f3e = new int[100];
        this.var_f90 = 0;
        this.var_85f = new Class_12a(this.var_7f8, 10, 60, 120);
        this.var_85f.sub_44(true);
        this.var_7f8.sub_108(this.var_85f, (byte)1);
        this.var_8a0 = new Class_17f8(this.var_7f8, 10, 121);
        this.var_8a0.sub_44(true);
        this.var_7f8.sub_108(this.var_8a0, (byte)1);
        this.var_903 = new Class_12a(this.var_7f8, 10, 60, 133);
        this.var_903.sub_22("0");
        this.var_903.sub_22("1");
        this.var_903.sub_22("2");
        this.var_903.sub_22("3");
        this.var_903.sub_44(true);
        this.var_7f8.sub_108(this.var_903, (byte)1);
        this.var_963 = new Class_17f8(this.var_7f8, 10, 138);
        this.var_963.sub_85(134);
        this.var_963.sub_85(135);
        this.var_963.sub_85(136);
        this.var_963.sub_85(137);
        this.var_963.sub_44(true);
        this.var_963.sub_143(0);
        this.var_7f8.sub_108(this.var_963, (byte)1);
        var_ee9 = new Class_654();
        this.var_c9b = new Class_1082(null, 0, 0, this.var_c9d, this.var_cad, 9, true);
        this.var_c9b.sub_108(new Class_594(null, 0, 0, 125, Class_410.var_f7), (byte)0);
        this.var_c9b.sub_108(new Class_1663(3), (byte)0);
        this.var_cfc = new Class_12a(this.var_c9b, 10, 60, -125);
        this.var_cfc.sub_44(true);
        this.var_c9b.sub_108(this.var_cfc, (byte)1);
        this.var_d07 = new Class_bcd(this.var_c9b, 127);
        this.var_c9b.sub_108(this.var_d07, (byte)1);
        this.var_d2e = new Class_bcd(this.var_c9b, 128);
        this.var_c9b.sub_108(this.var_d2e, (byte)1);
        this.var_d39 = new Class_bcd(this.var_c9b, 129);
        this.var_c9b.sub_108(this.var_d39, (byte)1);
        this.var_d52 = new Class_bcd(this.var_c9b, 130);
        this.var_c9b.sub_108(this.var_d52, (byte)1);
        this.var_1210 = new Class_1082(null, 0, 0, this.var_c9d, this.var_cad, 9, true);
        this.var_1210.sub_108(new Class_594(null, 0, 0, 145, Class_410.var_f7), (byte)0);
        this.var_1210.sub_108(new Class_1663(3), (byte)0);
        this.var_a04 = new Class_1082(null, 0, 0, this.var_c9d, this.var_cad, 9, true);
        this.var_a04.sub_108(new Class_594(null, 0, 0, 157, Class_410.var_f7), (byte)2);
        this.var_a04.sub_108(new Class_1663(3), (byte)0);
        this.var_a3d = new Class_7a8(this.var_a04, 0, 0, 158, Class_410.var_f7);
        this.var_a04.sub_108(this.var_a3d, (byte)0);
        this.var_a8d = new Class_7a8(this.var_a04, 0, 0, 216, Class_410.var_f7);
        this.var_a04.sub_108(this.var_a8d, (byte)0);
        this.var_ac8 = new Class_7a8(this.var_a04, 0, 0, 217, Class_410.var_f7);
        this.var_a04.sub_108(this.var_ac8, (byte)0);
        this.var_b02 = new Class_7a8(this.var_a04, 0, 0, 167, Class_410.var_f7);
        this.var_b5c = new Class_7a8(this.var_a04, 0, 0, 166, Class_410.var_f7);
        this.var_a04.sub_108(this.var_b5c, (byte)0);
        this.var_bab = new Class_7a8(this.var_a04, 0, 0, 52, Class_410.var_f7);
        this.var_c0d = new Class_7a8(this.var_a04, 0, 0, 159, Class_410.var_f7);
        this.var_a04.sub_108(this.var_c0d, (byte)0);
        this.var_1612 = new Class_1082(null, 0, 0, this.var_c9d, this.var_cad, 3, true);
        this.var_1612.sub_108(new Class_594(null, 0, 0, 166, Class_410.var_f7), (byte)0);
        this.var_1612.sub_108(new Class_1663(3), (byte)0);
        this.var_1630 = new Class_181a(this.var_1612, 0, 0, Class_410.var_a97, Class_410.var_aa9 - 20);
        this.var_1612.sub_108(this.var_1630, (byte)0);
        this.var_1612.sub_93(1.0F);
        this.var_77a = new Class_1082(null, 0, 0, this.var_c9d, this.var_cad, 9, true);
        this.var_77a.sub_108(new Class_594(null, 0, 0, 54, Class_410.var_f7), (byte)2);
        this.var_77a.sub_108(new Class_1663(3), (byte)0);
        this.var_7ad = new Class_7a8(this.var_77a, 0, 0, 186, Class_410.var_f7);
        this.var_7e3 = new Class_7a8(this.var_77a, 0, 0, 187, Class_410.var_f7);
        this.var_79f = new Class_7a8(this.var_77a, 0, 0, 99, Class_410.var_f7);
        this.var_77a.sub_108(this.var_79f, (byte)0);
        this.var_77a.sub_108(new Class_1663(3), (byte)0);
        Class_1082 var10003 = this.var_77a;
        this.var_61.getWidth();
        this.var_c5c = new Class_814(var10003, 0, 0, 199);
        this.var_c5c.sub_51(134);
        this.var_c5c.sub_51(135);
        this.var_c5c.sub_51(136);
        this.var_77a.sub_108(this.var_c5c, (byte)0);
        this.var_c5c.sub_d4((Class_2b1.sub_2d5() + 1) % 3);
        this.sub_2a4(this.var_60);
        Class_6af var1 = this;

        try {
            var1.var_65 = new Class_1253[2];
            var1.var_65[0] = new Class_1253("/tex/ea.jpg");
            var1.var_65[1] = new Class_1253("/tex/ms.jpg");
            var1.var_6ce = false;
            (var_146 = new Background()).setColor(0);
            var_179 = new Transform();
            var1.var_f5 = 0;
            var1.var_e = 0.4F;
            var1.var_1c1 = false;
        } catch (IOException var4) {
        }

        try {
            this.var_2f3 = Image.createImage(Class_869.sub_2a("/images/lg.png"));
        } catch (IOException var3) {
        }

        this.var_13a7 = new Class_ce5();
    }

    public final void sub_e8() {
        if (!this.var_17bd) {
            if (!this.var_6ce) {
                this.var_65[1].sub_145(this.var_61.sub_11(), new Transform());
                this.var_6ce = true;
            }

            if ((this.var_b26 != this.var_a04 || this.var_1414 < 2)
                && this.var_b26 != this.var_144a
                && this.var_b26 != this.var_1517
                && this.var_b26 != this.var_7f8) {
                if (this.var_b26 == this.var_c9b) {
                    this.var_61.sub_11().sub_d1(var_146);
                    var_179.setIdentity();
                    var_179.postTranslate(0.0F, 0.6F, -2.5F);
                    var_179.postRotate(180.0F, 0.0F, 1.0F, 0.0F);
                    var_179.postRotate(60.0F, 1.0F, 0.0F, 0.0F);
                    var_179.postRotate(this.var_dec, 0.0F, 0.0F, 1.0F);
                    var_179.postScale(1.0F, 1.0F, 1.0F);
                    this.var_61.sub_11().sub_198(var_ee9.sub_b2(this.var_16e5[this.var_cfc.sub_9e()], this.var_dec).sub_16c(), var_179);
                } else {
                    if (this.var_b26 != this.var_1612) {
                        var_146.setColorClearEnable(false);
                        this.var_61.sub_11().sub_d1(var_146);
                        var_146.setColorClearEnable(true);
                        var_179.setIdentity();
                        var_179.postTranslate(0.0F, -0.1F, -3.0F);
                        if (this.var_f5 == 1) {
                            var_179.postTranslate(this.var_290 * this.var_e, this.var_2a8 * this.var_e + 0.1F, 0.0F);
                        }

                        var_179.postRotate(0.0F, 1.0F, 0.0F, 0.0F);
                        var_179.postScale(this.var_e, this.var_e, 0.0F);
                        this.var_65[this.var_f5].sub_145(this.var_61.sub_11(), var_179);
                    }
                }
            } else {
                Class_6af var1 = this;
                this.var_61.sub_11().sub_d1(var_146);
                if (this.var_b26 != this.var_a04 && this.var_b26 != this.var_144a && this.var_b26 != this.var_1517) {
                    var_146.setColor(0);
                } else {
                    var_146.setColor(2302755);
                }

                var_179.setIdentity();
                float var2 = -45.0F;
                if (this.var_b26 != this.var_a04 && this.var_b26 != this.var_144a && this.var_b26 != this.var_1517) {
                    var2 = -30.0F;
                    this.var_e = 0.6F;
                    var_179.postTranslate(0.0F, 1.5F, -2.5F);
                } else {
                    this.var_e = 1.2F;
                    var_179.postTranslate(0.0F, 0.0F, -2.5F);
                }

                if (this.var_f5 == 1) {
                    var_179.postTranslate(this.var_290 * this.var_e, this.var_2a8 * this.var_e + 0.1F, 0.0F);
                }

                var_179.postRotate(var2, 1.0F, 0.0F, 0.0F);
                var_179.postRotate(this.var_dec, 0.0F, 0.0F, 1.0F);
                var_179.postScale(this.var_e, this.var_e, 0.0F);
                if (this.var_c6 != null) {
                    this.var_c6.sub_145(this.var_61.sub_11(), var_179);
                } else if (this.var_b26 == this.var_a04 || this.var_b26 == this.var_144a || this.var_b26 == this.var_1517) {
                    try {
                        var1.var_c6 = new Class_1253(Class_14d3.sub_466(var1.var_13fe.sub_54a(), "/images/ts2.png", true));
                    } catch (Exception var3) {
                    }
                }

                this.var_e = 0.4F;
            }
        }
    }

    public final void sub_132() {
        this.var_db3 = false;
        this.var_b26 = this.var_60;
        this.var_e2a = false;
    }

    public final void sub_17e(Graphics var1) {
        if (!this.var_17bd) {
            if (this.var_b26 != this.var_7f8
                && this.var_b26 != this.var_c9b
                && this.var_b26 != null
                && this.var_b26 != this.var_a04
                && this.var_b26 != this.var_144a
                && this.var_b26 != this.var_1517
                && this.var_b26 != this.var_1612
                && this.var_b26 != this.var_734
                && this.var_b26 != this.var_10b3) {
                this.var_13a7.sub_49(var1);
            }
        }
    }

    public final void sub_1ab(Graphics var1) {
        if (this.var_17bd) {
            if (this.var_b26 != this.var_60) {
                Class_170.sub_1b5(var1, 0, var1.getClipHeight() - 28 - 2);
            }
        } else {
            if (this.var_b26 == this.var_a04 || this.var_b26 == this.var_144a || this.var_b26 == this.var_1517) {
                if (this.var_1414 >= 2) {
                    this.var_13fe.sub_504(var1);
                }

                Class_170.sub_1b5(var1, 0, var1.getClipHeight() - 28 - 2);
                if (this.var_1414 < 3) {
                    return;
                }
            }

            this.var_b26.sub_de(0);
            if (!this.var_1c1 || this.var_60.var_41a) {
                int var2 = -((int)(2.0F * this.var_60.sub_85()));
                if (this.var_11cd
                    && this.var_b26 != this.var_a04
                    && this.var_b26 != this.var_1612
                    && this.var_b26 != this.var_144a
                    && this.var_b26 != this.var_1517) {
                    var1.drawImage(this.var_2f3, var1.getClipWidth() - this.var_2f3.getWidth() - 3, var2 + 1, 20);
                }

                if (!this.var_e2a) {
                    this.var_b26.sub_109(var1, 0, 0);
                    if (this.var_b26 != this.var_60) {
                        Class_170.sub_1b5(var1, 0, var1.getClipHeight() - 28 - 2);
                    }
                }

                if (this.var_e8e) {
                    Class_410.var_f7
                        .sub_47f(
                            var1,
                            Class_410.sub_129(this.var_e45),
                            (var1.getClipWidth() - Class_410.var_f7.sub_277(Class_410.sub_129(this.var_e45))) / 2,
                            var1.getClipHeight() / 2 - 8
                        );
                }
            }
        }
    }

    public final void sub_1ef(int var1) {
        if (this.var_e8e) {
            this.var_e8e = false;
        }

        super.sub_1ef(var1);
    }

    protected final void sub_207() {
        if (!this.var_1c1) {
            if (sub_299(this.var_b82) == -11) {
                this.sub_314(0);
            } else {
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
                            Class_6af var1 = this;
                            this.var_c6 = null;
                            var_146.setColor(0);
                            if (this.var_1414 < 0 || this.var_1414 == 0 || this.var_13fe != null && this.var_13fe.sub_794()) {
                                if (this.var_13fe != null && this.var_13fe.sub_794()) {
                                    Class_1164.sub_52d(20);
                                    Class_1164.sub_e6(true);
                                    Class_1164.sub_616(false);
                                    this.var_1414 = 0;
                                } else if (Class_16a1.var_219 != null) {
                                    this.var_13fe = Class_16a1.var_219;
                                } else {
                                    if (this.var_13fe == null) {
                                        this.var_13fe = new Class_1204();
                                    }

                                    if (!this.var_13fe.sub_4c1()) {
                                        Class_1164.sub_e6(true);
                                        Class_1164.sub_52d(19);
                                        Class_1164.sub_616(false);
                                        this.var_1414 = 0;
                                    } else if (this.var_13fe.sub_794()) {
                                        Class_1164.sub_52d(20);
                                        Class_1164.sub_e6(true);
                                        Class_1164.sub_616(false);
                                        this.var_1414 = 0;
                                    } else {
                                        this.var_1414 = 2;

                                        try {
                                            var1.var_c6 = new Class_1253(Class_14d3.sub_466(var1.var_13fe.sub_54a(), "/images/ts2.png", true));
                                        } catch (IOException var5) {
                                            var5.printStackTrace();
                                        }
                                    }
                                }
                            }

                            this.sub_314(0);
                            this.var_43c.sub_4a();
                            if (Class_1204.var_c37 < 0) {
                                this.var_a8d.sub_151(216);
                                this.var_ac8.sub_151(217);
                            } else {
                                this.var_a8d.sub_151(218);
                                this.var_ac8.sub_151(219);
                            }

                            this.sub_2a4(this.var_a04);
                        } else if (this.var_3f1 != null && this.var_3f1.sub_6c()) {
                            this.sub_314(0);
                            this.var_3f1.sub_4a();
                            this.sub_2a4(this.var_fda);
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
                            } catch (Exception var4) {
                                var4.printStackTrace();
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
                        } catch (Exception var3) {
                            this.var_e45 = 122;
                            this.var_e8e = true;
                            return;
                        }

                        this.sub_2a4(this.var_67b);
                    }
                }
            }
        }
    }

    public final void sub_28b() {
        this.sub_473();
    }

    protected final void sub_2a4(Class_1082 var1) {
        if (var1 == this.var_c9b) {
            this.var_cfc.sub_117();
            this.var_1703 = 0;

            for (int var2 = 0; var2 < 8; var2++) {
                if (var2 < 7 && this.var_61.sub_86e().sub_bb(var2) || var2 == 7 && Class_2b1.var_cb6) {
                    this.var_cfc.sub_22(var_ee9.sub_d3(var2));
                    this.var_16e5[this.var_1703] = var2;
                    this.var_1703++;
                }
            }
        }

        if (this.var_b26 == null) {
            this.var_b26 = var1;
            ((Class_c10)this.var_60).sub_247();
        } else {
            this.var_ddb = var1;
            this.var_b26.sub_20c();
        }
    }

    public final void sub_2f1(float var1) {
        try {
            this.var_181e += var1;
            if (this.var_17b2 == 0.0F) {
                this.var_17b2 = var1;
            }

            if (var1 < 0.2F) {
                this.var_17b2 = (this.var_17b2 + var1) / 2.0F;
            }

            this.var_178b = this.var_178b - this.var_17b2 * 30.0F;
            if (this.var_db3 && this.var_b26.sub_163() && this.var_b26 == this.var_c9b) {
                if (this.var_f2a == 0) {
                    if (this.var_826.sub_9e() < this.var_180f) {
                        Class_14d3.var_775 = this.var_826.sub_12f(this.var_826.sub_9e());
                    } else {
                        Class_14d3.var_775 = this.var_61.sub_86e().sub_3b0(this.var_f3e[this.sub_3e4()]);
                    }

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
                    if (this.var_826.sub_9e() < this.var_180f) {
                        Class_14d3.var_775 = this.var_826.sub_12f(this.var_826.sub_9e());
                    } else {
                        Class_14d3.var_775 = this.var_61.sub_86e().sub_3b0(this.var_f3e[this.sub_3e4()]);
                    }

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

            if (this.var_b26 != this.var_7f8
                && this.var_b26 != this.var_c9b
                && (this.var_b26 != this.var_a04 || this.var_1414 <= 0)
                && this.var_b26 != this.var_144a
                && this.var_b26 != this.var_1517) {
                if (this.var_f5 >= 0) {
                    if (this.var_1c1) {
                        float var3 = var1 * 3.0F;
                        if (this.var_f5 == 0) {
                            if (this.var_20b == 1) {
                                this.var_e = this.var_e + this.var_e * var3 * (this.var_e + 0.3F) / 0.5F;
                            } else {
                                this.var_e = this.var_e - this.var_e * var3 * ((this.var_e > 5.0F ? 5.0F : this.var_e) + 0.1F);
                            }
                        } else if (this.var_f5 == 1) {
                            this.var_e = this.var_e + (float)this.var_20b * this.var_e * var3 * ((this.var_23b - this.var_e + 0.8F) / 5.0F);
                        }

                        if (this.var_f5 == 0) {
                            if (this.var_e > 15.2F) {
                                this.var_e = 2.75F;
                                this.var_f5 = 1;
                            } else if (this.var_e < 0.4F) {
                                this.var_e = 0.4F;
                                this.var_20b = 1;
                                this.var_1c1 = false;
                                ((Class_c10)this.var_60).sub_247();
                            }
                        }

                        if (this.var_f5 == 1) {
                            if (this.var_e > this.var_23b) {
                                this.sub_463();
                            } else if (this.var_e < 2.75F) {
                                this.var_f5 = 0;
                                this.var_e = 9.2F;
                            }
                        }
                    }

                    this.var_13a7.sub_6e(var1, this.var_e);
                }
            } else {
                if (this.var_13fe != null) {
                    this.var_13fe.sub_58(var1);
                }

                this.var_dec += 20.0F * var1;
                if (this.var_dec > 360.0F) {
                    this.var_dec -= 360.0F;
                }
            }

            super.sub_2f1(var1);
            if (this.var_b26 == this.var_7f8) {
                Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
            } else if (this.var_b26 == this.var_1612 || this.var_b26 == this.var_5fe) {
                Class_170.sub_20d().sub_57(null, -6);
            }

            if (this.var_c54) {
                if (this.var_b26 == this.var_1210) {
                    if (this.var_126e == 0) {
                        this.sub_69e();
                        if (!this.var_1348) {
                            this.var_1210.sub_21a();
                        }
                    }

                    if (sub_299(this.var_b82) == -11) {
                        this.sub_314(0);
                        if (this.var_126e != 1) {
                            if (this.var_126e == 2) {
                                this.sub_69e();
                            }

                            return;
                        }

                        if (this.var_1348) {
                            this.sub_2a4(this.var_232);
                        } else {
                            Class_14e6.sub_512();
                        }
                    } else {
                        Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
                        this.var_1210.sub_139(this.var_b82);
                        if (Class_410.sub_18b(this.var_b82) == -5 || Class_410.sub_18b(this.var_b82) == -6 || Class_410.sub_1e4(this.var_b82) == 8) {
                            if (this.var_126e == 1) {
                                this.var_173f = this.var_1308.sub_a8(this.var_1221.sub_9e());
                                Class_6af var24 = this;
                                String[] var16;
                                if ((var16 = this.var_1308.sub_7c(this.var_1221.sub_9e())) != null) {
                                    this.var_1221.sub_117();
                                    this.var_1221.sub_2e(147);

                                    for (int var25 = 0; var25 < var16.length; var25++) {
                                        var24.var_1221.sub_22(var16[var25]);
                                    }

                                    var24.var_1221.sub_143(0);
                                    var24.var_126e = 2;
                                    return;
                                }

                                this.sub_66d();
                            } else if (this.var_126e == 2) {
                                this.var_173f = this.var_173f + " " + this.var_1308.sub_a8(this.var_1221.sub_9e());
                                if (this.var_1308.sub_127(this.var_1221.sub_9e())) {
                                    Class_2b1.sub_420(this.var_173f);
                                    this.sub_1da();
                                    this.sub_143();
                                    this.sub_1b2();
                                    if (this.var_1348) {
                                        this.sub_2a4(this.var_232);
                                        return;
                                    }

                                    this.var_61.sub_618();
                                } else {
                                    this.var_173f = "";
                                    this.sub_66d();
                                }

                                this.var_1221.sub_117();
                            }
                        }
                    }

                    return;
                }

                if (this.var_b26 == this.var_734) {
                    this.var_734.sub_139(this.var_b82);
                    if (this.var_769.sub_1c9() && this.var_769.sub_23e().length() == 0) {
                        Class_170.sub_20d().sub_57(null, -6);
                    }

                    if (Class_410.sub_18b(this.var_b82) == -11) {
                        this.sub_314(0);
                        Class_14e6.sub_512();
                        return;
                    }

                    if ((Class_410.sub_18b(this.var_b82) == -6 || Class_410.sub_18b(this.var_b82) == -5) && this.var_769.sub_23e().length() > 0) {
                        this.sub_314(0);
                        this.sub_485();
                        this.var_61.sub_549();
                        return;
                    }

                    if (this.var_769.sub_23e().length() > 0) {
                        Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
                    } else {
                        Class_170.sub_20d().sub_57(null, -6);
                    }

                    if (!this.var_769.sub_1c9() || this.var_769.sub_1ec() <= 0) {
                        Class_170.sub_20d().sub_dc(null, -7);
                    }

                    return;
                }

                if (this.var_b26 == this.var_105c) {
                    if (this.var_1088.sub_1ec() > 0 || Class_410.sub_18b(this.var_b82) != -11 && Class_410.sub_18b(this.var_b82) != -7) {
                        this.var_105c.sub_139(this.var_b82);
                        if (Class_410.sub_18b(this.var_b82) != -6 && Class_410.sub_18b(this.var_b82) != -5) {
                            this.var_1088.sub_23e();
                            Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
                            if (!this.var_1088.sub_1c9() || this.var_1088.sub_1ec() <= 0) {
                                Class_170.sub_20d().sub_dc(Class_170.var_c1, -7);
                            }

                            return;
                        }

                        this.var_1088.sub_23e();
                        this.sub_314(0);
                        this.var_61.sub_2dc(this.var_1088.sub_23e());
                        return;
                    }

                    this.sub_314(0);
                    this.var_61.sub_29a();
                    return;
                }

                if (this.var_b26 == null) {
                    if (this.var_1088.sub_1ec() > 0 || Class_410.sub_18b(this.var_b82) != -11 && Class_410.sub_18b(this.var_b82) != -7) {
                        this.var_105c.sub_139(this.var_b82);
                        if (Class_410.sub_18b(this.var_b82) != -6 && Class_410.sub_18b(this.var_b82) != -5) {
                            this.var_1088.sub_23e();
                            Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
                            if (!this.var_1088.sub_1c9() || this.var_1088.sub_1ec() <= 0) {
                                Class_170.sub_20d().sub_dc(Class_170.var_c1, -7);
                            }

                            return;
                        }

                        this.var_1088.sub_23e();
                        this.sub_314(0);
                        this.var_61.sub_2dc(this.var_1088.sub_23e());
                        return;
                    }

                    this.sub_314(0);
                    this.var_61.sub_29a();
                    return;
                }

                if (this.var_b26 == this.var_10b3) {
                    if (sub_299(this.var_b82) == -11) {
                        this.sub_314(0);
                        Class_14e6.sub_512();
                        return;
                    }

                    if (this.var_10b3.sub_139(this.var_b82)) {
                        if (this.var_12b6 == 0) {
                            if (this.var_110b.sub_6c()) {
                                this.sub_314(0);
                                this.var_110b.sub_4a();
                                Class_2b1.sub_be3(0);
                                Class_2b1.sub_279();
                                this.sub_1b2();
                                return;
                            }

                            if (this.var_1168.sub_6c()) {
                                this.sub_314(0);
                                this.var_1168.sub_4a();
                                Class_2b1.sub_be3(1);
                                Class_2b1.sub_279();
                                this.sub_1b2();
                                return;
                            }

                            if (this.var_11b5.sub_6c()) {
                                this.sub_314(0);
                                this.var_11b5.sub_4a();
                                Class_2b1.sub_be3(2);
                                Class_2b1.sub_279();
                                this.sub_1b2();
                                return;
                            }
                        } else if (this.var_12b6 == 1) {
                            if (this.var_110b.sub_6c()) {
                                this.sub_314(0);
                                this.var_110b.sub_4a();
                                Class_2b1.sub_c1e(2);
                                Class_2b1.sub_279();
                                this.sub_1b2();
                                this.var_61.sub_581();
                                return;
                            }

                            if (this.var_1168.sub_6c()) {
                                this.sub_314(0);
                                this.var_1168.sub_4a();
                                Class_2b1.sub_c1e(0);
                                Class_2b1.sub_279();
                                this.sub_1b2();
                                this.var_61.sub_581();
                                return;
                            }
                        } else if (this.var_12b6 == 3) {
                            if (this.var_110b.sub_6c()) {
                                this.sub_314(0);
                                this.var_110b.sub_4a();
                                Class_2b1.sub_331(2);
                                Class_2b1.sub_279();
                                this.var_c5c.sub_d4((Class_2b1.sub_2d5() + 1) % 3);
                                this.var_61.sub_5a2();
                                return;
                            }

                            if (this.var_1168.sub_6c()) {
                                this.sub_314(0);
                                this.var_1168.sub_4a();
                                Class_2b1.sub_331(0);
                                Class_2b1.sub_279();
                                this.var_c5c.sub_d4((Class_2b1.sub_2d5() + 1) % 3);
                                this.var_61.sub_5a2();
                                return;
                            }

                            if (this.var_11b5.sub_6c()) {
                                this.sub_314(0);
                                this.var_11b5.sub_4a();
                                Class_2b1.sub_331(1);
                                Class_2b1.sub_279();
                                this.var_c5c.sub_d4((Class_2b1.sub_2d5() + 1) % 3);
                                this.var_61.sub_5a2();
                                return;
                            }
                        } else if (this.var_12b6 == 2) {
                            if (this.var_110b.sub_6c()) {
                                this.sub_314(0);
                                this.var_110b.sub_4a();
                                this.var_b26 = this.var_1210;
                                this.var_11cd = false;
                                this.var_126e = 0;
                                return;
                            }

                            if (this.var_1168.sub_6c()) {
                                this.sub_314(0);
                                this.var_1168.sub_4a();
                                this.var_61.sub_618();
                                return;
                            }
                        } else if (this.var_12b6 == 4) {
                            if (this.var_110b.sub_6c()) {
                                this.sub_314(0);
                                this.var_110b.sub_4a();
                                Class_2b1.sub_b7a(0);
                                Class_2b1.sub_279();
                                this.sub_1da();
                                this.var_61.sub_5d2();
                                return;
                            }

                            if (this.var_1168.sub_6c()) {
                                this.sub_314(0);
                                this.var_1168.sub_4a();
                                Class_2b1.sub_b7a(2);
                                Class_2b1.sub_279();
                                this.sub_1da();
                                this.var_61.sub_5d2();
                            }
                        }
                    }

                    return;
                }

                if (this.var_b26 == this.var_4b8) {
                    if (sub_299(this.var_b82) == -11) {
                        this.sub_314(0);
                        this.sub_2a4(this.var_77a);
                        return;
                    }

                    if (this.var_4b8.sub_139(this.var_b82)) {
                        if (this.var_545.sub_6c()) {
                            this.sub_314(0);
                            this.var_545.sub_4a();
                            this.sub_2a4(this.var_232);
                            if (this.var_16c5 == 0) {
                                this.var_61.sub_2fb();
                                return;
                            }

                            if (this.var_16c5 == 1) {
                                this.var_61.sub_86e().sub_65e();
                                return;
                            }
                        } else if (this.var_59b.sub_6c()) {
                            this.sub_314(0);
                            this.var_59b.sub_4a();
                            this.sub_2a4(this.var_77a);
                        }
                    }

                    return;
                }

                if (this.var_b26 == this.var_5fe) {
                    if (sub_299(this.var_b82) == -11) {
                        this.sub_314(0);
                        this.sub_2a4(this.var_60);
                        this.var_650.sub_2db(null);
                        System.gc();
                        return;
                    }

                    this.var_5fe.sub_139(this.var_b82);
                    return;
                }

                if (this.var_b26 == this.var_67b) {
                    Class_6af var18 = this;
                    if (sub_299(this.var_b82) == -11) {
                        this.sub_314(0);
                        this.sub_2a4(this.var_60);
                        return;
                    }

                    if (this.var_67b.sub_139(this.var_b82)) {
                        if (this.var_68b.sub_6c()) {
                            this.sub_314(0);
                            this.var_68b.sub_4a();
                            this.var_f2a = 0;
                            this.sub_346();
                            this.sub_3aa();

                            try {
                                var18.sub_516();
                            } catch (Exception var5) {
                                var5.printStackTrace();
                            }

                            if (this.var_7f8.sub_1b9() == 7) {
                                this.var_7f8.sub_183();
                            }

                            this.sub_2a4(this.var_7f8);
                            return;
                        }

                        if (this.var_6a7.sub_6c()) {
                            this.sub_314(0);
                            this.var_6a7.sub_4a();
                            this.var_f2a = 1;
                            this.sub_2a4(this.var_c9b);
                        }
                    }

                    return;
                }

                if (this.var_b26 == this.var_7f8) {
                    Class_6af var17 = this;
                    if (sub_299(this.var_b82) == -11) {
                        this.sub_314(0);
                        if (this.var_f2a != 0) {
                            if (this.var_f2a == 2) {
                                this.sub_2a4(this.var_60);
                            }

                            return;
                        }

                        this.sub_2a4(this.var_67b);
                    } else {
                        if (Class_410.sub_18b(this.var_b82) == -5 || Class_410.sub_18b(this.var_b82) == -6 || Class_410.sub_1e4(this.var_b82) == 8) {
                            this.sub_314(0);
                            this.sub_2a4(this.var_c9b);
                            return;
                        }

                        int var23 = this.sub_3e4();
                        int var15 = this.var_8a0.sub_9e();
                        int var4 = this.var_8a0.sub_111(var15).sub_3f();
                        if (this.var_7f8.sub_139(this.var_b82)) {
                            if (var23 != this.sub_3e4()) {
                                this.sub_3aa();
                                if (var15 < this.var_8a0.sub_172() && this.var_8a0.sub_111(var15).sub_3f() == var4) {
                                    this.var_8a0.sub_143(var15);
                                }

                                try {
                                    var17.sub_516();
                                    return;
                                } catch (Exception var6) {
                                    var6.printStackTrace();
                                    return;
                                }
                            }

                            if (var15 != this.var_8a0.sub_9e() && (var15 > 1 || this.var_8a0.sub_9e() > 1)) {
                                try {
                                    var17.sub_516();
                                    return;
                                } catch (Exception var10) {
                                    var10.printStackTrace();
                                }
                            }
                        }
                    }

                    return;
                }

                if (this.var_b26 == this.var_c9b) {
                    if (sub_299(this.var_b82) == -11) {
                        this.sub_314(0);
                        if (this.var_f2a != 0 && this.var_f2a != 2) {
                            if (this.var_f2a == 1) {
                                this.sub_2a4(this.var_67b);
                            }

                            return;
                        }

                        this.sub_2a4(this.var_7f8);
                    } else {
                        Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
                        this.var_d07.sub_29(var_ee9.sub_fd(this.var_16e5[this.var_cfc.sub_9e()]));
                        this.var_d2e.sub_29(var_ee9.sub_126(this.var_16e5[this.var_cfc.sub_9e()]));
                        this.var_d39.sub_29(var_ee9.sub_170(this.var_16e5[this.var_cfc.sub_9e()]));
                        this.var_d52.sub_29(var_ee9.sub_1af(this.var_16e5[this.var_cfc.sub_9e()]));
                        if (Class_410.sub_18b(this.var_b82) == -5 || Class_410.sub_18b(this.var_b82) == -6 || Class_410.sub_1e4(this.var_b82) == 8) {
                            this.sub_314(0);
                            this.var_b26.sub_20c();
                            this.var_db3 = true;
                            return;
                        }

                        this.var_c9b.sub_139(this.var_b82);
                    }

                    return;
                }

                if (this.var_b26 == this.var_fda) {
                    int var22 = this.var_1026.sub_23e().length();
                    this.var_fda.sub_139(this.var_b82);
                    if (Class_410.sub_18b(this.var_b82) != -11 && (Class_410.sub_18b(this.var_b82) != -7 || var22 != 0)) {
                        if (Class_410.sub_18b(this.var_b82) == -6 && this.var_1026.sub_23e().length() > 0) {
                            this.sub_314(0);
                            this.var_61.sub_9cb(this.var_1026.sub_23e());
                            this.sub_2a4(this.var_60);
                            return;
                        }

                        if (this.var_1026.sub_23e().length() > 0) {
                            Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
                        } else {
                            Class_170.sub_20d().sub_57(null, -6);
                        }

                        if (!this.var_1026.sub_1c9() || this.var_1026.sub_1ec() <= 0) {
                            if (this.var_1026.sub_23e().length() > 0) {
                                Class_170.sub_20d().sub_dc(null, -7);
                                return;
                            }

                            Class_170.sub_20d().sub_dc(Class_170.var_c1, -7);
                        }

                        return;
                    }

                    this.sub_314(0);
                    this.sub_2a4(this.var_60);
                    return;
                }

                if (this.var_b26 == null) {
                    this.sub_2fd();
                    return;
                }

                if (this.var_b26 == this.var_a04) {
                    Class_6af var2 = this;
                    if (sub_299(this.var_b82) == -11) {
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

                        if (this.var_1414 == 2) {
                            this.var_1414 = 3;
                            this.var_a04.sub_33c(-1);
                        } else if (this.var_1414 == 3) {
                            this.var_1414 = 2;
                        }
                    }

                    if (this.var_1414 == 2) {
                        if (Class_410.sub_18b(this.var_b82) == -5 || Class_410.sub_18b(this.var_b82) == -6 || Class_410.sub_1e4(this.var_b82) == 8) {
                            Class_16a1.var_219 = this.var_13fe;
                            Class_16a1.var_685 = this.var_13fe.sub_648();
                            this.var_61.sub_916();
                            this.var_db3 = false;
                            this.var_e2a = true;
                        } else if (Class_410.sub_1e4(this.var_b82) == 2 || Class_410.sub_1e4(this.var_b82) == 5) {
                            if (Class_410.sub_1e4(this.var_b82) == 2) {
                                this.var_13fe.sub_576();
                            } else if (Class_410.sub_1e4(this.var_b82) == 5) {
                                this.var_13fe.sub_55a();
                            }

                            try {
                                var2.var_c6 = null;
                                System.gc();
                                var2.var_c6 = new Class_1253(Class_14d3.sub_466(var2.var_13fe.sub_54a(), "/images/ts2.png", true));
                            } catch (IOException var9) {
                                var9.printStackTrace();
                            }
                        }
                    }

                    if (this.var_1414 == 0
                        && (Class_410.sub_18b(this.var_b82) == -5 || Class_410.sub_18b(this.var_b82) == -6 || Class_410.sub_1e4(this.var_b82) == 8)) {
                        this.sub_314(0);
                        int var12;
                        if ((var12 = this.var_13fe.sub_19a()) == 0) {
                            this.var_1414 = 2;

                            try {
                                var2.var_c6 = null;
                                System.gc();
                                var2.var_c6 = new Class_1253(Class_14d3.sub_466(var2.var_13fe.sub_54a(), "/images/ts2.png", true));
                            } catch (IOException var8) {
                                var8.printStackTrace();
                            }

                            Class_1164.sub_52d(22);
                            Class_1164.sub_e6(false);
                            if (Class_1204.var_c37 < 0) {
                                this.var_a8d.sub_151(216);
                                this.var_ac8.sub_151(217);
                            } else {
                                this.var_a8d.sub_151(218);
                                this.var_ac8.sub_151(219);
                            }
                        } else if (var12 == 1) {
                            this.sub_2a4(this.var_60);
                            Class_1164.sub_52d(9);
                            Class_1164.sub_e6(false);
                        } else if (var12 == 2) {
                            this.var_1414 = 2;
                            Class_1164.sub_52d(21);
                            Class_1164.sub_e6(false);
                        } else if (var12 == 3) {
                            this.sub_2a4(this.var_60);
                            Class_1164.sub_52d(40);
                            Class_1164.sub_e6(false);
                        }
                    }

                    if (this.var_1414 == 3 && this.var_a04.sub_139(this.var_b82)) {
                        if (this.var_c0d.sub_6c()) {
                            this.sub_314(0);
                            this.var_c0d.sub_4a();
                            this.sub_2a4(this.var_60);
                            this.var_1414 = 2;
                            return;
                        }

                        if (this.var_b5c.sub_6c()) {
                            this.sub_314(0);
                            this.var_b5c.sub_4a();
                            this.var_1612.sub_254(166);
                            if (this.var_1693 == null) {
                                this.var_1693 = new Class_75(Class_410.var_a97 - 15, this.var_13fe);
                            }

                            this.var_1630.sub_5a(this.var_1693, true);
                            this.sub_2a4(this.var_1612);
                            return;
                        }

                        if (this.var_bab.sub_6c()) {
                            this.sub_314(0);
                            this.var_bab.sub_4a();
                            this.var_1612.sub_254(52);
                            this.var_1630.sub_2db(new Class_1545("/ui/online.txt", Class_410.var_a97 - 15));
                            this.sub_2a4(this.var_1612);
                            return;
                        }

                        if (this.var_a3d.sub_6c()) {
                            this.sub_314(0);
                            this.var_a3d.sub_4a();
                            int var13;
                            if ((var13 = this.var_13fe.sub_32e()) != 0) {
                                if (var13 == 3) {
                                    Class_1164.sub_52d(24);
                                } else if (var13 == 2) {
                                    Class_1164.sub_52d(25);
                                } else {
                                    Class_1164.sub_52d(9);
                                }

                                Class_1164.sub_e6(false);
                                return;
                            }

                            this.var_1693 = new Class_75(Class_410.var_a97 - 15, this.var_13fe);
                            this.var_1630.sub_2db(null);
                            System.gc();
                            Class_1164.sub_52d(23);
                            Class_1164.sub_e6(false);
                            if (Class_1204.var_c37 < 0) {
                                this.var_a8d.sub_151(216);
                                this.var_ac8.sub_151(217);
                            } else {
                                this.var_a8d.sub_151(218);
                                this.var_ac8.sub_151(219);
                            }
                        } else if (this.var_b02.sub_6c()) {
                            this.sub_314(0);
                            this.var_b02.sub_4a();
                            int var14 = this.var_13fe.sub_19a();
                            this.var_1414 = 2;
                            if (var14 == 0) {
                                this.var_1414 = 2;

                                try {
                                    var2.var_c6 = null;
                                    System.gc();
                                    var2.var_c6 = new Class_1253(Class_14d3.sub_466(var2.var_13fe.sub_54a(), "/images/ts2.png", true));
                                } catch (IOException var7) {
                                    var7.printStackTrace();
                                }

                                Class_1164.sub_52d(22);
                                Class_1164.sub_e6(false);
                                if (Class_1204.var_c37 < 0) {
                                    this.var_a8d.sub_151(216);
                                    this.var_ac8.sub_151(217);
                                } else {
                                    this.var_a8d.sub_151(218);
                                    this.var_ac8.sub_151(219);
                                }
                            } else if (var14 == 1) {
                                Class_1164.sub_52d(9);
                                Class_1164.sub_e6(false);
                            } else {
                                if (var14 != 2) {
                                    if (var14 == 3) {
                                        Class_1164.sub_52d(40);
                                        Class_1164.sub_e6(false);
                                    }

                                    return;
                                }

                                Class_1164.sub_52d(21);
                                Class_1164.sub_e6(false);
                            }
                        } else {
                            if (this.var_a8d.sub_6c()) {
                                this.var_a8d.sub_4a();
                                if (Class_1204.var_c37 < 0) {
                                    this.var_144a = new Class_1082(null, 0, 0, this.var_c9d, this.var_cad, 9, true);
                                    this.var_144a.sub_108(new Class_594(null, 0, 0, 216, Class_410.var_f7), (byte)2);
                                    this.var_144a.sub_108(new Class_1663(3), (byte)0);
                                    this.var_144a.sub_108(new Class_594(null, 0, 0, 220, Class_410.var_f7), (byte)0);
                                    this.var_1460 = new Class_393(this.var_144a, 0, 0, 300, 30, 220);
                                    this.var_144a.sub_108(this.var_1460, (byte)0);
                                    this.var_144a.sub_108(new Class_594(null, 0, 0, 221, Class_410.var_f7), (byte)0);
                                    this.var_14c5 = new Class_393(this.var_144a, 0, 0, 300, 30, 221);
                                    this.var_144a.sub_108(this.var_14c5, (byte)0);
                                    this.var_144a.sub_108(new Class_594(null, 0, 0, 222, Class_410.var_f7), (byte)0);
                                    this.var_14fb = new Class_393(this.var_144a, 0, 0, 300, 30, 222);
                                    this.var_144a.sub_108(this.var_14fb, (byte)0);
                                    this.var_17e6 = 0;
                                } else {
                                    this.var_144a = new Class_1082(null, 0, 0, this.var_c9d, this.var_cad, 9, true);
                                    this.var_144a.sub_108(new Class_594(null, 0, 0, 218, Class_410.var_f7), (byte)2);
                                    this.var_144a.sub_108(new Class_1663(3), (byte)0);
                                    this.var_144a.sub_108(new Class_594(null, 0, 0, 220, Class_410.var_f7), (byte)0);
                                    this.var_1460 = new Class_393(this.var_144a, 0, 0, 300, 30, 220);
                                    this.var_144a.sub_108(this.var_1460, (byte)0);
                                    this.var_144a.sub_108(new Class_594(null, 0, 0, 221, Class_410.var_f7), (byte)0);
                                    this.var_14c5 = new Class_393(this.var_144a, 0, 0, 300, 30, 221);
                                    this.var_144a.sub_108(this.var_14c5, (byte)0);
                                    this.var_1460.sub_225(Class_1204.var_c52);
                                    this.var_17e6 = 2;
                                }

                                this.sub_2a4(this.var_144a);
                                return;
                            }

                            if (this.var_ac8.sub_6c()) {
                                this.var_ac8.sub_4a();
                                if (Class_1204.var_c37 < 0) {
                                    this.var_144a = new Class_1082(null, 0, 0, this.var_c9d, this.var_cad, 9, true);
                                    this.var_144a.sub_108(new Class_594(null, 0, 0, 217, Class_410.var_f7), (byte)2);
                                    this.var_144a.sub_108(new Class_1663(3), (byte)0);
                                    this.var_144a.sub_108(new Class_594(null, 0, 0, 220, Class_410.var_f7), (byte)0);
                                    this.var_1460 = new Class_393(this.var_144a, 0, 0, 300, 30, 220);
                                    this.var_144a.sub_108(this.var_1460, (byte)0);
                                    this.var_144a.sub_108(new Class_594(null, 0, 0, 221, Class_410.var_f7), (byte)0);
                                    this.var_14c5 = new Class_393(this.var_144a, 0, 0, 300, 30, 221);
                                    this.var_144a.sub_108(this.var_14c5, (byte)0);
                                    this.sub_2a4(this.var_144a);
                                    this.var_17e6 = 1;
                                    return;
                                }

                                if (this.var_1517 == null) {
                                    this.var_1517 = new Class_1082(null, 0, 0, this.var_c9d, this.var_cad, 9, true);
                                    this.var_1517.sub_108(new Class_594(null, 0, 0, 219, Class_410.var_f7), (byte)2);
                                    this.var_1517.sub_108(new Class_1663(3), (byte)0);
                                    this.var_1517.sub_108(new Class_594(null, 0, 0, 105, Class_410.var_f7), (byte)0);
                                    this.var_156e = new Class_7a8(this.var_1517, 0, 0, 103, Class_410.var_f7);
                                    this.var_1517.sub_108(this.var_156e, (byte)0);
                                    this.var_15d2 = new Class_7a8(this.var_1517, 0, 0, 104, Class_410.var_f7);
                                    this.var_1517.sub_108(this.var_15d2, (byte)0);
                                }

                                this.sub_2a4(this.var_1517);
                            }
                        }
                    }

                    return;
                }

                if (this.var_b26 == this.var_77a) {
                    if (sub_299(this.var_b82) == -11) {
                        this.sub_314(0);
                        this.sub_2a4(this.var_232);
                        Class_2b1.sub_331((this.var_c5c.sub_83() + 2) % 3);
                        Class_2b1.sub_279();
                        return;
                    }

                    if (this.var_77a.sub_139(this.var_b82)) {
                        if (this.var_79f.sub_6c()) {
                            this.sub_314(0);
                            this.var_79f.sub_4a();
                            this.var_16c5 = 0;
                            this.sub_2a4(this.var_4b8);
                            return;
                        }

                        if (this.var_7ad.sub_6c()) {
                            this.sub_314(0);
                            this.var_7ad.sub_4a();
                            this.var_61.sub_86e().sub_67a();
                            return;
                        }

                        if (this.var_7e3.sub_6c()) {
                            this.sub_314(0);
                            this.var_7e3.sub_4a();
                            this.var_16c5 = 1;
                            this.sub_2a4(this.var_4b8);
                        }
                    }

                    return;
                }

                if (this.var_b26 == this.var_1612) {
                    if (sub_299(this.var_b82) == -11) {
                        this.sub_314(0);
                        this.var_b26 = this.var_a04;
                        this.var_a04.sub_28c(0);
                        this.var_a04.sub_2d8(7);
                        this.var_1630.sub_2db(null);
                        return;
                    }

                    this.var_1612.sub_139(this.var_b82);
                    return;
                }

                if (this.var_b26 == this.var_144a) {
                    if (Class_410.sub_18b(this.var_b82) != -11 && Class_410.sub_18b(this.var_b82) != -7) {
                        this.var_144a.sub_139(this.var_b82);
                        if (this.var_17e6 != 1 && this.var_17e6 != 2) {
                            if (this.var_17e6 == 0) {
                                if ((Class_410.sub_18b(this.var_b82) == -6 || Class_410.sub_18b(this.var_b82) == -5)
                                    && this.var_1460.sub_23e().length() > 0
                                    && this.var_14c5.sub_23e().length() > 0
                                    && this.var_14c5.sub_23e().compareTo(this.var_14fb.sub_23e()) == 0) {
                                    this.sub_314(0);
                                    int var21;
                                    if ((var21 = this.var_13fe.sub_2e1(this.var_1460.sub_23e(), this.var_14c5.sub_23e())) == 1) {
                                        Class_1164.sub_52d(61);
                                        return;
                                    }

                                    if (var21 == 2) {
                                        Class_1164.sub_52d(55);
                                    } else if (var21 == 0) {
                                        Class_1164.sub_52d(62);
                                    } else {
                                        Class_1164.sub_52d(9);
                                    }

                                    if (Class_1204.var_c37 > 0) {
                                        this.var_a8d.sub_151(218);
                                        this.var_ac8.sub_151(219);
                                    }

                                    this.var_b26 = this.var_a04;
                                }

                                if (this.var_1460.sub_23e().length() > 0
                                    && this.var_14c5.sub_23e().length() > 0
                                    && this.var_14c5.sub_23e().compareTo(this.var_14fb.sub_23e()) == 0) {
                                    Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
                                } else {
                                    Class_170.sub_20d().sub_57(null, -6);
                                }

                                Class_170.sub_20d().sub_dc(Class_170.var_c1, -7);
                            }

                            return;
                        }

                        if ((Class_410.sub_18b(this.var_b82) == -6 || Class_410.sub_18b(this.var_b82) == -5)
                            && this.var_1460.sub_23e().length() > 0
                            && this.var_14c5.sub_23e().length() > 0) {
                            this.sub_314(0);
                            if (this.var_17e6 == 1) {
                                int var19;
                                if ((var19 = this.var_13fe.sub_278(this.var_1460.sub_23e(), this.var_14c5.sub_23e())) == 1) {
                                    Class_1164.sub_52d(57);
                                } else if (var19 == 2) {
                                    Class_1164.sub_52d(58);
                                } else if (var19 == 3) {
                                    Class_1164.sub_52d(55);
                                } else if (var19 == 0) {
                                    this.var_13fe.sub_32e();
                                    this.var_1693 = new Class_75(Class_410.var_a97 - 15, this.var_13fe);
                                    this.var_1630.sub_2db(null);
                                    System.gc();
                                    Class_1164.sub_52d(59);
                                } else {
                                    Class_1164.sub_52d(9);
                                }

                                if (Class_1204.var_c37 > 0) {
                                    this.var_a8d.sub_151(218);
                                    this.var_ac8.sub_151(219);
                                }
                            } else if (this.var_17e6 == 2) {
                                int var20;
                                if ((var20 = this.var_13fe.sub_2c6(this.var_1460.sub_23e(), this.var_14c5.sub_23e())) == 2) {
                                    Class_1164.sub_52d(58);
                                } else if (var20 == 0) {
                                    Class_1164.sub_52d(60);
                                } else {
                                    Class_1164.sub_52d(9);
                                }
                            }

                            this.var_b26 = this.var_a04;
                        }

                        if (this.var_1460.sub_23e().length() > 0 && this.var_14c5.sub_23e().length() > 0) {
                            Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
                        } else {
                            Class_170.sub_20d().sub_57(null, -6);
                        }

                        Class_170.sub_20d().sub_dc(Class_170.var_c1, -7);
                        return;
                    }

                    this.sub_314(0);
                    this.sub_2a4(this.var_a04);
                    return;
                }

                if (this.var_b26 == this.var_1517) {
                    if (sub_299(this.var_b82) == -11) {
                        this.sub_314(0);
                        this.var_b26 = this.var_a04;
                        this.var_1630.sub_2db(null);
                        return;
                    }

                    if (this.var_1517.sub_139(this.var_b82)) {
                        if (this.var_156e.sub_6c()) {
                            this.sub_314(0);
                            this.var_156e.sub_4a();
                            this.sub_2a4(this.var_a04);
                            if (this.var_13fe.sub_244() == 0) {
                                if (Class_1204.var_c37 > 0) {
                                    this.var_13fe.sub_32e();
                                    this.var_1693 = new Class_75(Class_410.var_a97 - 15, this.var_13fe);
                                    this.var_1630.sub_2db(null);
                                    System.gc();
                                    Class_1164.sub_52d(56);
                                    return;
                                }

                                Class_1164.sub_52d(54);
                                this.var_a8d.sub_151(216);
                                this.var_ac8.sub_151(217);
                                return;
                            }

                            Class_1164.sub_52d(9);
                            return;
                        }

                        if (this.var_15d2.sub_6c()) {
                            this.sub_314(0);
                            this.var_15d2.sub_4a();
                            this.sub_2a4(this.var_a04);
                        }
                    }

                    return;
                }
            }
        } catch (Exception var11) {
            var11.printStackTrace();
        }
    }

    private void sub_2fd() {
        if (sub_299(this.var_b82) == -11) {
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
            int var1;
            if ((var1 = this.var_13fe.sub_f3()) != 0) {
                if (var1 == 1) {
                    this.sub_2a4(this.var_60);
                    Class_1164.sub_52d(9);
                    Class_1164.sub_e6(false);
                }
            } else {
                this.var_1414 = 1;
                Class_1164.sub_52d(22);
                Class_1164.sub_e6(false);
                this.var_a04.sub_282();

                for (int var3 = 0; var3 < this.var_13fe.sub_131(); var3++) {
                    Class_410.sub_3ec(var3, this.var_13fe.sub_157(var3));
                    Class_7a8 var2 = new Class_7a8(null, 0, 0, Class_410.var_24a + var3, Class_410.var_f7);
                    null.sub_108(var2, (byte)0);
                }
            }
        } else {
            if (this.var_1414 == 1) {
                null.sub_139(this.var_b82);
            }
        }
    }

    public final void sub_312() {
        this.var_13fe = Class_16a1.var_219;

        try {
            this.var_c6 = null;
            System.gc();
            this.var_c6 = new Class_1253(Class_14d3.sub_466(this.var_13fe.sub_54a(), "/images/ts2.png", true));
        } catch (IOException var2) {
            var2.printStackTrace();
        }

        this.var_b26 = this.var_a04;
        this.var_1414 = 2;
    }

    private void sub_346() {
        this.var_826.sub_117();
        this.var_180f = 0;

        try {
            InputStream var1 = this.getClass().getResourceAsStream("/levels/list.txt");
            InputStreamReader var2 = new InputStreamReader(var1, "UTF-8");
            int var5 = 0;
            String var3 = "";

            while (var5 != -1) {
                if ((var5 = var2.read()) != -1) {
                    if ((char)var5 == '\n') {
                        this.var_826.sub_22(var3);
                        this.var_180f++;
                        var3 = "";
                    } else {
                        var3 = var3 + (char)var5;
                    }
                }
            }
        } catch (Exception var4) {
        }

        Class_2b1.sub_f98();
        this.var_f90 = 0;
        Class_15e0 var6 = this.var_61.sub_86e();

        for (int var7 = 0; var7 < var6.sub_372(); var7++) {
            if (var6.sub_494(var7)) {
                this.var_826.sub_22(var6.sub_3f4(var7));
                this.var_f3e[this.var_f90] = var7;
                this.var_f90++;
            }
        }
    }

    private void sub_3aa() {
        this.var_8a0.sub_117();
        Class_15e0 var1 = this.var_61.sub_86e();

        for (int var2 = 0; var2 < 5; var2++) {
            if (this.var_826.sub_9e() < this.var_180f || var1.sub_45a(this.var_f3e[this.sub_3e4()], var2)) {
                this.var_8a0.sub_85(var2 + 76);
            }
        }

        this.var_8a0.sub_143(0);
        int var4;
        if ((var4 = this.var_826.sub_9e() < this.var_180f ? 8 : var1.sub_444(this.var_f3e[this.sub_3e4()])) != this.var_85f.sub_172()) {
            this.var_85f.sub_117();

            for (int var3 = 1; var3 <= var4; var3++) {
                this.var_85f.sub_22("" + var3);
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
        this.var_23b = 5880.0F / (float)Class_410.var_aa9;
        float var1;
        if ((var1 = (float)(this.var_61.sub_86e().sub_613() - Class_410.var_a97)) == 0.0F) {
            this.var_290 = 0.0F;
        } else {
            this.var_290 = -this.var_61.sub_86e().sub_5b2() / var1 - 0.5F;
        }

        if ((var1 = (float)(this.var_61.sub_86e().sub_61d() - Class_410.var_aa9)) == 0.0F) {
            this.var_2a8 = 0.0F;
        } else {
            this.var_2a8 = -this.var_61.sub_86e().sub_5f2() / var1 - 0.5F;
        }

        this.var_290 = this.var_290 * (-90.0F / (float)Class_410.var_a97);
        this.var_2a8 = this.var_2a8 * (50.0F / (float)Class_410.var_aa9);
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
        this.var_4b8 = new Class_1082(null, 0, 0, this.var_c9d, this.var_cad, 9, true);
        this.var_4b8.sub_108(new Class_594(null, 0, 0, 99, Class_410.var_f7), (byte)2);
        this.var_4b8.sub_108(new Class_1663(3), (byte)0);
        this.var_4b8.sub_108(new Class_594(null, 0, 0, 105, Class_410.var_f7), (byte)0);
        this.var_545 = new Class_7a8(this.var_4b8, 0, 0, 103, Class_410.var_f7);
        this.var_4b8.sub_108(this.var_545, (byte)0);
        this.var_59b = new Class_7a8(this.var_4b8, 0, 0, 104, Class_410.var_f7);
        this.var_4b8.sub_108(this.var_59b, (byte)0);
        if (Class_2b1.sub_342().length() > 0) {
            this.var_232.sub_108(new Class_7a8(null, 0, 0, 10000, Class_410.var_f7), (byte)0);
        }
    }

    protected final void sub_4f9() {
        super.sub_4f9();
        if (this.var_356.sub_6c()) {
            this.sub_314(0);
            this.var_356.sub_4a();
            this.sub_d4();
            this.sub_2a4(this.var_b0c);
        } else if (this.var_728.sub_6c()) {
            this.sub_314(0);
            this.var_728.sub_4a();
            this.sub_2a4(this.var_77a);
        } else {
            if (this.var_735.sub_6c()) {
                this.sub_314(0);
                this.var_735.sub_4a();
                String var10000 = Class_2b1.var_7c1 + "?a=tc";
                boolean var2 = true;
                byte[] var1;
                if ((var1 = Class_1977.sub_107(var10000, var2, null)) != null && new String(var1).compareTo("OK") == 0) {
                    Class_1164.sub_52d(64);
                    return;
                }

                Class_1164.sub_52d(15);
            } else if (this.var_48e.sub_6c()) {
                this.sub_314(0);
                this.var_48e.sub_4a();
                this.var_1348 = true;
                this.sub_69e();
                this.sub_2a4(this.var_1210);
            }
        }
    }

    private void sub_516() {
        this.var_c6 = null;
        System.gc();
        String var1 = "/images/tc.png";
        int var2;
        if ((var2 = this.var_8a0.sub_111(this.var_8a0.sub_9e()).sub_3f() - 76) == 0 || var2 == true) {
            var1 = "/images/tc.png";
        } else if (var2 == 2) {
            var1 = "/images/tsn.png";
        } else if (var2 == 3) {
            var1 = "/images/td.png";
        } else if (var2 == 4) {
            var1 = "/images/tf.png";
        }

        this.var_c6 = new Class_1253(
            Class_14d3.sub_453(
                "/levels/"
                    + (
                        this.var_826.sub_9e() < this.var_180f
                            ? this.var_826.sub_12f(this.var_826.sub_9e())
                            : this.var_61.sub_86e().sub_3b0(this.var_f3e[this.sub_3e4()])
                    ),
                var1,
                true
            )
        );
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
        this.var_734 = new Class_1082(null, 0, 0, this.var_c9d, this.var_cad, 9, true);
        this.var_734.sub_108(new Class_594(null, 0, 0, 100, Class_410.var_f7), (byte)2);
        this.var_734.sub_108(new Class_1663(3), (byte)0);
        this.var_734.sub_108(new Class_594(null, 0, 0, 101, Class_410.var_f7), (byte)0);
        this.var_769 = new Class_393(this.var_734, 0, 0, 300, 30, 101);
        this.var_734.sub_108(this.var_769, (byte)0);
        this.var_734.sub_2d8(3);
        this.var_769.sub_225(Class_2b1.var_8f9);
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
        this.var_110b = new Class_7a8(this.var_10b3, 0, 0, 144, Class_410.var_f7);
        this.var_10b3.sub_108(this.var_110b, (byte)0);
        this.var_1168 = new Class_7a8(this.var_10b3, 0, 0, 143, Class_410.var_f7);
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
        this.var_11b5 = new Class_7a8(this.var_10b3, 0, 0, 142, Class_410.var_f7);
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
        } else {
            Class_1164.sub_77(false);
            Class_1164.sub_52d(9);
            this.sub_5e4();
        }
    }

    private void sub_69e() {
        if (this.var_1308 == null) {
            this.var_1221 = new Class_12a(this.var_1210, 100, 60, 146);
            this.var_1221.sub_44(true);
            this.var_1210.sub_108(this.var_1221, (byte)1);
            this.var_1308 = new Class_1977();
        }

        String[] var1;
        if ((var1 = this.var_1308.sub_47()) == null) {
            this.sub_66d();
        } else {
            this.var_1221.sub_117();
            this.var_1221.sub_2e(146);

            for (int var2 = 0; var2 < var1.length; var2++) {
                this.var_1221.sub_22(var1[var2]);
            }

            this.var_1221.sub_143(0);
            this.var_126e = 1;
        }
    }

    public final boolean sub_6fa(int var1, int var2) {
        return super.sub_6fa(var1, var2);
    }

    public final void sub_72d(int var1, int var2) {
        if (this.var_b26 == this.var_60 || this.var_b26 == this.var_a04 && this.var_1414 != 3) {
            if (Math.abs(var2 - this.var_e93) > 20 || Math.abs(var1 - this.var_e6c) > 20) {
                this.var_e2e = true;
            }
        } else {
            super.sub_72d(var1, var2);
        }
    }

    public final void sub_762(int var1, int var2) {
        if (this.var_e2e) {
            this.var_e2e = false;
            this.var_b26.sub_2f0(var1, var2);
        } else {
            boolean var3 = false;
            if (this.var_b26 == this.var_a04) {
                if (this.var_1414 == 2 && this.var_13fe.sub_52d(var1, var2)) {
                    try {
                        this.var_c6 = null;
                        System.gc();
                        this.var_c6 = new Class_1253(Class_14d3.sub_466(this.var_13fe.sub_54a(), "/images/ts2.png", true));
                    } catch (IOException var9) {
                        var9.printStackTrace();
                    }

                    var3 = true;
                } else {
                    super.sub_762(var1, var2);
                }
            } else if (this.var_b26 == this.var_60) {
                if (var1 < 100 * Class_410.var_a97 / 640 && var2 > Class_410.var_aa9 - 70) {
                    KORa.sub_178();
                    this.sub_1ef(Class_410.sub_3a8());
                    var3 = true;
                } else if (var1 > Class_410.var_a97 - 100 * Class_410.var_a97 / 640 && var2 > Class_410.var_aa9 - 70) {
                    KORa.sub_178();
                    this.sub_1ef(Class_410.sub_436());
                    var3 = true;
                } else if (var1 > Class_410.var_a97 / 2 - 100 && var1 < Class_410.var_a97 / 2 + 100 && var2 > Class_410.var_aa9 - 70
                    || this.var_60.sub_233() == 2
                        && var1 > Class_410.var_a97 / 4
                        && var1 < 3 * Class_410.var_a97 / 4
                        && var2 > Class_410.var_aa9 / 4
                        && var2 < 3 * Class_410.var_aa9 / 4) {
                    if (var1 > Class_410.var_a97 / 2 - 100 && var1 < Class_410.var_a97 / 2 + 100 && var2 > Class_410.var_aa9 - 70) {
                        KORa.sub_178();
                    }

                    this.sub_1ef(-201);
                    var3 = true;
                }
            } else if (this.var_b26 == this.var_7f8) {
                int var4 = this.sub_3e4();
                int var5 = this.var_8a0.sub_9e();
                int var6 = this.var_8a0.sub_111(var5).sub_3f();
                super.sub_762(var1, var2);
                if (var4 != this.sub_3e4()) {
                    this.sub_3aa();
                    if (var5 < this.var_8a0.sub_172() && this.var_8a0.sub_111(var5).sub_3f() == var6) {
                        this.var_8a0.sub_143(var5);
                    }

                    try {
                        this.sub_516();
                    } catch (Exception var8) {
                        var8.printStackTrace();
                    }
                } else if (var5 != this.var_8a0.sub_9e() && (var5 > 1 || this.var_8a0.sub_9e() > 1)) {
                    try {
                        this.sub_516();
                    } catch (Exception var7) {
                        var7.printStackTrace();
                    }
                }
            } else {
                super.sub_762(var1, var2);
            }

            if (var3) {
                this.var_df5 = true;
            }
        }
    }

    public final void sub_7b1() {
        this.var_17bd = true;
    }
}
