/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public class Class_780
extends Class_172d {
    protected Class_1082 var_60 = null;
    protected Class_7a8 var_eb = null;
    protected Class_7a8 var_17f = null;
    private Class_7a8 var_196 = null;
    private Class_7a8 var_1b0 = null;
    private Class_7a8 var_1e4 = null;
    protected Class_1082 var_232 = null;
    private Class_7a8 var_28b = null;
    private Class_7a8 var_2c1 = null;
    private Class_7a8 var_31d = null;
    protected Class_7a8 var_356 = null;
    private Class_1082 var_391 = null;
    private Class_17f8 var_3c0 = null;
    private Class_7a8 var_3e6 = null;
    private Class_1082 var_438 = null;
    private Class_11da var_47f = null;
    private Class_11da var_4e5 = null;
    private Class_17f8 var_52c = null;
    private Class_17f8 var_578 = null;
    private Class_17f8 var_5a7 = null;
    private Class_17f8 var_5d8 = null;
    private Class_17f8 var_605 = null;
    private Class_17f8 var_665 = null;
    private Class_11da var_6c5 = null;
    private Class_11da var_722 = null;
    protected Class_1082 var_734 = null;
    protected Class_393 var_769 = null;
    private Class_17f8 var_7b9 = null;
    private Class_814 var_801 = null;
    private Class_1082 var_81f = null;
    private Class_814 var_86a = null;
    private Class_17f8 var_8ea = null;
    private Class_638 var_949 = null;
    private Class_638 var_964 = null;
    private Class_638 var_995 = null;
    private Class_638 var_9df = null;
    private Class_638 var_a00 = null;
    private Class_1082 var_a18 = null;
    private Class_17f8 var_a45 = null;
    private Class_17f8 var_aa2 = null;
    private Class_17f8 var_aec = null;
    protected Class_1082 var_b0c = null;
    private Class_393 var_b18 = null;
    protected Class_1082 var_b26 = null;
    protected int var_b82 = Integer.MAX_VALUE;
    private int var_bdc = Integer.MAX_VALUE;
    private long var_c3a = 0L;
    public boolean var_c54 = false;
    public int var_c9d = 350;
    public int var_cad = 100;
    private int var_d3b = 0;
    private Class_172d var_d85 = null;
    private boolean var_da2 = false;
    protected Class_1082 var_ddb = null;
    protected boolean var_df5 = false;
    protected boolean var_e2e = false;
    protected int var_e6c = 0;
    protected int var_e93 = 0;

    public Class_780() {
    }

    public Class_780(Class_14e6 class_14e6) {
        this.var_61 = class_14e6;
        this.sub_8d();
    }

    public void sub_8d() {
        Class_780 class_780 = this;
        this.var_60 = new Class_1082(null, 0, 0, class_780.var_c9d, class_780.var_cad, 9, true);
        class_780.var_60.sub_d2((byte)1);
        class_780.var_60.sub_108(new Class_594(null, 0, 0, 0, Class_410.var_f7), (byte)0);
        class_780.var_60.sub_108(new Class_1663(3), (byte)0);
        class_780.var_196 = new Class_7a8(null, 0, 0, 1, Class_410.var_f7);
        class_780.var_60.sub_108(class_780.var_196, (byte)0);
        class_780.var_1b0 = new Class_7a8(null, 0, 0, 48, Class_410.var_f7);
        class_780.var_60.sub_108(class_780.var_1b0, (byte)0);
        class_780.var_17f = new Class_7a8(null, 0, 0, 2, Class_410.var_f7);
        class_780.var_60.sub_108(class_780.var_17f, (byte)0);
        class_780.var_1e4 = new Class_7a8(null, 0, 0, 131, Class_410.var_f7);
        class_780.var_60.sub_108(class_780.var_1e4, (byte)0);
        class_780.var_eb = new Class_7a8(null, 0, 0, 3, Class_410.var_f7);
        class_780.var_60.sub_108(class_780.var_eb, (byte)0);
        this.sub_4c9();
        this.sub_2a4(this.var_60);
    }

    protected void sub_4c9() {
        this.var_232 = new Class_1082(null, 0, 0, this.var_c9d, this.var_cad, 10, true);
        this.var_232.sub_108(new Class_594(null, 0, 0, 2, Class_410.var_f7), (byte)0);
        this.var_232.sub_108(new Class_1663(3), (byte)0);
        this.var_28b = new Class_7a8(null, 0, 0, 4, Class_410.var_f7);
        this.var_232.sub_108(this.var_28b, (byte)0);
        Class_780 class_780 = this;
        this.var_391 = new Class_1082(null, 0, 0, class_780.var_c9d, class_780.var_cad, 14, true);
        class_780.var_391.sub_108(new Class_594(null, 0, 0, 4, Class_410.var_f7), (byte)0);
        class_780.var_391.sub_108(new Class_1663(3), (byte)0);
        class_780.var_3c0 = new Class_17f8(class_780.var_438, 4, 235);
        class_780.var_3c0.sub_85(212);
        class_780.var_3c0.sub_85(15);
        class_780.var_3c0.sub_85(19);
        class_780.var_3c0.sub_85(16);
        class_780.var_391.sub_108(class_780.var_3c0, (byte)0);
        class_780.var_3e6 = new Class_7a8(null, 0, 0, 236, Class_410.var_f7);
        class_780.var_391.sub_108(class_780.var_3e6, (byte)0);
        class_780.sub_10f();
        class_780.var_438 = new Class_1082(null, 0, 0, class_780.var_c9d, class_780.var_cad, 14, true);
        class_780.var_438.sub_108(new Class_594(null, 0, 0, 236, Class_410.var_f7), (byte)0);
        class_780.var_438.sub_108(new Class_1663(3), (byte)0);
        class_780.var_5a7 = new Class_17f8(class_780.var_438, 3, 6);
        class_780.var_5a7.sub_85(15);
        class_780.var_5a7.sub_85(19);
        class_780.var_5a7.sub_85(16);
        class_780.var_438.sub_108(class_780.var_5a7, (byte)0);
        class_780.var_5d8 = new Class_17f8(class_780.var_438, 3, 7);
        class_780.var_5d8.sub_85(15);
        class_780.var_5d8.sub_85(19);
        class_780.var_5d8.sub_85(16);
        class_780.var_438.sub_108(class_780.var_5d8, (byte)0);
        class_780.var_605 = new Class_17f8(class_780.var_438, 3, 8);
        class_780.var_605.sub_85(15);
        class_780.var_605.sub_85(19);
        class_780.var_605.sub_85(16);
        class_780.var_438.sub_108(class_780.var_605, (byte)0);
        class_780.var_665 = new Class_17f8(class_780.var_438, 3, 9);
        class_780.var_665.sub_85(18);
        class_780.var_665.sub_85(19);
        class_780.var_665.sub_85(20);
        class_780.var_438.sub_108(class_780.var_665, (byte)0);
        Class_1082 class_1082 = class_780.var_438;
        class_780.var_61.getWidth();
        class_780.var_801 = new Class_814(class_1082, 0, 0, 14);
        class_780.var_801.sub_51(22);
        class_780.var_801.sub_51(214);
        class_780.var_801.sub_51(21);
        class_780.var_438.sub_108(class_780.var_801, (byte)0);
        class_780.var_7b9 = new Class_17f8(class_780.var_438, 3, 13);
        class_780.var_7b9.sub_85(15);
        class_780.var_7b9.sub_85(16);
        class_780.var_7b9.sub_85(17);
        class_780.var_438.sub_108(class_780.var_7b9, (byte)0);
        class_780.var_578 = new Class_17f8(class_780.var_438, 2, 10);
        class_780.var_578.sub_85(15);
        class_780.var_578.sub_85(16);
        class_780.var_438.sub_108(class_780.var_578, (byte)0);
        class_780.var_52c = new Class_17f8(class_780.var_438, 3, 40);
        class_780.var_52c.sub_85(41);
        class_780.var_52c.sub_85(42);
        class_780.var_4e5 = new Class_11da(class_780.var_438, 0, 0, class_780.var_61.getWidth(), 209);
        class_780.var_438.sub_108(class_780.var_4e5, (byte)0);
        class_780.var_6c5 = new Class_11da(class_780.var_438, 0, 0, class_780.var_61.getWidth(), 23);
        class_780.var_438.sub_108(class_780.var_6c5, (byte)0);
        class_780.var_47f = new Class_11da(class_780.var_438, 0, 0, class_780.var_61.getWidth(), 11);
        class_780.var_438.sub_108(class_780.var_47f, (byte)0);
        class_780.var_722 = new Class_11da(class_780.var_438, 0, 0, class_780.var_61.getWidth(), 234);
        class_780.var_438.sub_108(class_780.var_722, (byte)0);
        class_780.sub_143();
        this.var_31d = new Class_7a8(null, 0, 0, 51, Class_410.var_f7);
        this.var_232.sub_108(this.var_31d, (byte)0);
        class_780 = this;
        this.var_a18 = new Class_1082(null, 0, 0, class_780.var_c9d, class_780.var_cad, 9, true);
        class_780.var_a18.sub_108(new Class_594(null, 0, 0, 51, Class_410.var_f7), (byte)2);
        class_780.var_a18.sub_108(new Class_1663(3), (byte)0);
        class_780.var_a45 = new Class_17f8(class_780.var_a18, 3, 50);
        class_780.var_a45.sub_85(47);
        class_780.var_a45.sub_85(46);
        class_780.var_a45.sub_85(45);
        class_780.var_aa2 = new Class_17f8(class_780.var_a18, 3, 123);
        class_780.var_aa2.sub_85(197);
        class_780.var_aa2.sub_85(47);
        class_780.var_aa2.sub_85(46);
        class_780.var_aec = new Class_17f8(class_780.var_a18, 3, 239);
        class_780.var_aec.sub_85(15);
        class_780.var_aec.sub_85(16);
        class_780.var_aec.sub_85(45);
        class_780.var_a18.sub_108(class_780.var_aec, (byte)0);
        class_780.sub_1b2();
        this.var_2c1 = new Class_7a8(null, 0, 0, 24, Class_410.var_f7);
        class_780 = this;
        this.var_81f = new Class_1082(null, 0, 0, class_780.var_c9d, class_780.var_cad, 9, true);
        class_780.var_81f.sub_108(new Class_594(null, 0, 0, 24, Class_410.var_f7), (byte)2);
        class_780.var_81f.sub_108(new Class_1663(3), (byte)0);
        Class_1082 class_10822 = class_780.var_81f;
        class_780.var_61.getWidth();
        class_780.var_86a = new Class_814(class_10822, 0, 0, 44);
        class_780.var_86a.sub_51(237);
        class_780.var_86a.sub_51(238);
        class_780.var_81f.sub_108(class_780.var_86a, (byte)0);
        class_780.var_8ea = new Class_17f8(class_780.var_81f, 5, 25);
        class_780.var_8ea.sub_85(212);
        class_780.var_8ea.sub_85(26);
        class_780.var_8ea.sub_85(27);
        class_780.var_8ea.sub_85(28);
        class_780.var_8ea.sub_85(29);
        class_780.var_949 = new Class_638(null, 0, 0, 30, Class_410.var_f7, 0);
        class_780.var_964 = new Class_638(null, 0, 0, 31, Class_410.var_f7, 1);
        class_780.var_995 = new Class_638(null, 0, 0, 32, Class_410.var_f7, 2);
        class_780.var_9df = new Class_638(null, 0, 0, 33, Class_410.var_f7, 3);
        class_780.var_a00 = new Class_638(null, 0, 0, 34, Class_410.var_f7, 4);
        class_780.sub_24f();
        class_780.sub_1da();
    }

    protected final void sub_46() {
        this.var_b0c = new Class_1082(null, 0, 0, this.var_c9d, this.var_cad, 9, true);
        this.var_b0c.sub_108(new Class_594(null, 0, 0, 100, Class_410.var_f7), (byte)2);
        this.var_b0c.sub_108(new Class_1663(3), (byte)0);
        this.var_b0c.sub_108(new Class_594(null, 0, 0, 101, Class_410.var_f7), (byte)0);
        this.var_b18 = new Class_393(this.var_b0c, 0, 0, 200, 30, 101);
        this.var_b0c.sub_108(this.var_b18, (byte)0);
        this.sub_d4();
    }

    protected final void sub_d4() {
        this.var_b18.sub_225(Class_2b1.var_8f9);
    }

    private void sub_10f() {
        this.var_3c0.sub_143(3 - Class_2b1.sub_71());
    }

    public final void sub_143() {
        this.var_7b9.sub_143(2 - Class_2b1.sub_8cd());
        this.var_801.sub_d4(Class_2b1.sub_95d());
        this.var_52c.sub_143(Class_2b1.sub_ab1());
        this.var_5a7.sub_143(2 - Class_2b1.sub_5b3());
        this.var_5d8.sub_143(2 - Class_2b1.sub_5d5());
        this.var_605.sub_143(2 - Class_2b1.sub_669());
        this.var_665.sub_143(3 - Class_2b1.sub_6c4());
        this.var_578.sub_143(Class_2b1.sub_71c() == 0 ? 0 : 1);
        this.var_47f.sub_ae(Class_2b1.sub_783());
        this.var_4e5.sub_ae(Class_2b1.var_697);
        this.var_6c5.sub_ae(Class_2b1.sub_883());
        this.var_722.sub_ae(Class_2b1.var_147 == Class_2b1.var_b0);
    }

    private void sub_196() {
        Class_2b1.sub_d5(3 - this.var_3c0.sub_9e());
        if (3 - this.var_3c0.sub_9e() < 3) {
            this.var_7b9.sub_143(2 - Class_2b1.var_d74[3 - this.var_3c0.sub_9e()][0]);
            this.var_801.sub_d4(Class_2b1.var_d74[3 - this.var_3c0.sub_9e()][1]);
            this.var_52c.sub_143(1 - Class_2b1.var_d74[3 - this.var_3c0.sub_9e()][2]);
            this.var_5a7.sub_143(2 - Class_2b1.var_d74[3 - this.var_3c0.sub_9e()][3]);
            this.var_5d8.sub_143(2 - Class_2b1.var_d74[3 - this.var_3c0.sub_9e()][4]);
            this.var_605.sub_143(2 - Class_2b1.var_d74[3 - this.var_3c0.sub_9e()][5]);
            this.var_665.sub_143(3 - Class_2b1.var_d74[3 - this.var_3c0.sub_9e()][6]);
            this.var_578.sub_143(Class_2b1.var_d74[3 - this.var_3c0.sub_9e()][7] == 0 ? 0 : 1);
            this.var_47f.sub_ae(Class_2b1.var_d74[3 - this.var_3c0.sub_9e()][8] != 0);
            this.var_4e5.sub_ae(Class_2b1.var_d74[3 - this.var_3c0.sub_9e()][9] != 0);
            this.var_6c5.sub_ae(Class_2b1.var_d74[3 - this.var_3c0.sub_9e()][10] != 0);
            this.var_722.sub_ae(Class_2b1.var_d74[3 - this.var_3c0.sub_9e()][11] == Class_2b1.var_b0);
        }
        this.sub_1a2();
    }

    private void sub_1a2() {
        int n;
        Class_2b1.sub_8b7(2 - this.var_7b9.sub_9e());
        Class_2b1.sub_900(this.var_801.sub_83());
        Class_2b1.sub_aa1(this.var_52c.sub_9e());
        Class_2b1.sub_58d(2 - this.var_5a7.sub_9e());
        Class_2b1.sub_5cb(2 - this.var_5d8.sub_9e());
        Class_2b1.sub_61c(2 - this.var_605.sub_9e());
        Class_2b1.sub_68e(3 - this.var_665.sub_9e());
        Class_2b1.sub_6d8(this.var_578.sub_9e() == 0 ? 0 : 2);
        Class_2b1.sub_738(this.var_47f.sub_2d());
        Class_2b1.var_697 = this.var_4e5.sub_2d();
        Class_2b1.sub_859(this.var_6c5.sub_2d());
        Class_2b1.var_147 = this.var_722.sub_2d() ? Class_2b1.var_b0 : Class_2b1.var_111;
        Class_780 class_780 = this;
        boolean[] blArray = new boolean[]{true, true, true};
        for (n = 0; n < 3; ++n) {
            blArray[n] = blArray[n] && Class_2b1.sub_8cd() == Class_2b1.var_d74[n][0];
        }
        for (n = 0; n < 3; ++n) {
            blArray[n] = blArray[n] && Class_2b1.sub_95d() == Class_2b1.var_d74[n][1];
        }
        for (n = 0; n < 3; ++n) {
            blArray[n] = blArray[n] && Class_2b1.sub_9db() == Class_2b1.var_d74[n][2];
        }
        for (n = 0; n < 3; ++n) {
            blArray[n] = blArray[n] && Class_2b1.sub_5b3() == Class_2b1.var_d74[n][3];
        }
        for (n = 0; n < 3; ++n) {
            blArray[n] = blArray[n] && Class_2b1.sub_5d5() == Class_2b1.var_d74[n][4];
        }
        for (n = 0; n < 3; ++n) {
            blArray[n] = blArray[n] && Class_2b1.sub_669() == Class_2b1.var_d74[n][5];
        }
        for (n = 0; n < 3; ++n) {
            blArray[n] = blArray[n] && Class_2b1.sub_6c4() == Class_2b1.var_d74[n][6];
        }
        for (n = 0; n < 3; ++n) {
            blArray[n] = blArray[n] && Class_2b1.sub_71c() == Class_2b1.var_d74[n][7];
        }
        for (n = 0; n < 3; ++n) {
            blArray[n] = blArray[n] && Class_2b1.var_1e9 == (Class_2b1.var_d74[n][8] != 0);
        }
        for (n = 0; n < 3; ++n) {
            blArray[n] = blArray[n] && Class_2b1.var_697 == (Class_2b1.var_d74[n][9] != 0);
        }
        for (n = 0; n < 3; ++n) {
            blArray[n] = blArray[n] && Class_2b1.var_2d2 == (Class_2b1.var_d74[n][10] != 0);
        }
        for (n = 0; n < 3; ++n) {
            blArray[n] = blArray[n] && Class_2b1.var_147 == Class_2b1.var_d74[n][11];
        }
        Class_2b1.sub_d5(3);
        for (n = 0; n < 3; ++n) {
            if (!blArray[n]) continue;
            Class_2b1.sub_d5(n);
        }
        class_780.sub_10f();
        Class_2b1.sub_279();
    }

    public final void sub_1b2() {
        this.var_a45.sub_143(2 - Class_2b1.sub_bc9());
        this.var_aa2.sub_143(2 - Class_2b1.sub_220());
        this.var_aec.sub_143(2 - Class_2b1.sub_bf8());
    }

    public final void sub_1da() {
        if (this.var_86a != null) {
            if (Class_2b1.sub_b2e() == 0) {
                this.var_86a.sub_d4(0);
            } else {
                this.var_86a.sub_d4(1);
            }
        }
        this.var_8ea.sub_143(4 - Class_2b1.sub_9b3());
    }

    private void sub_225() {
        if (this.var_86a != null) {
            if (this.var_86a.sub_83() == 0) {
                Class_2b1.sub_b7a(0);
            } else {
                Class_2b1.sub_b7a(2);
            }
        }
        Class_2b1.sub_984(4 - this.var_8ea.sub_9e());
        Class_2b1.sub_279();
    }

    private void sub_24f() {
        int n = Class_410.sub_25d(Class_2b1.sub_aee(0));
        Class_638 class_638 = this.var_949;
        this.var_949.var_72 = n;
        n = Class_410.sub_25d(Class_2b1.sub_aee(1));
        class_638 = this.var_964;
        this.var_964.var_72 = n;
        n = Class_410.sub_25d(Class_2b1.sub_aee(2));
        class_638 = this.var_995;
        this.var_995.var_72 = n;
        n = Class_410.sub_25d(Class_2b1.sub_aee(3));
        class_638 = this.var_9df;
        this.var_9df.var_72 = n;
        n = Class_410.sub_25d(Class_2b1.sub_aee(4));
        class_638 = this.var_a00;
        this.var_a00.var_72 = n;
    }

    public void sub_e8() {
        if (this.var_d3b != this.var_b26.sub_8f()) {
            if (this.var_d3b > this.var_b26.sub_8f()) {
                this.var_da2 = true;
            }
            this.var_d3b = this.var_b26.sub_8f();
        }
        if (this.var_d85 != null && this.var_da2) {
            this.var_d85.sub_e8();
        }
    }

    public void sub_1ab(Graphics graphics) {
        if (this.var_da2) {
            if (this.var_d85 != null) {
                this.var_d85.sub_1ab(graphics);
            }
            this.var_da2 = false;
        }
        this.var_b26.sub_de(0);
        this.var_b26.sub_109(graphics, 0, 0);
        Class_170.sub_1b5(graphics, 0, graphics.getClipHeight() - 28);
    }

    public static int sub_299(int n) {
        if (Class_410.sub_18b(n) == -7 || Class_410.sub_18b(n) == -11) {
            return -11;
        }
        if (Class_410.sub_1e4(n) == 8 || Class_410.sub_18b(n) == -5 || Class_410.sub_18b(n) == -6) {
            return -5;
        }
        if (Class_410.sub_1e4(n) == 1) {
            return -1;
        }
        if (Class_410.sub_1e4(n) == 6) {
            return -2;
        }
        if (Class_410.sub_1e4(n) == 2) {
            return -3;
        }
        if (Class_410.sub_1e4(n) == 5) {
            return -4;
        }
        return 0;
    }

    protected void sub_207() {
        if (Class_780.sub_299(this.var_b82) == -11) {
            boolean bl = false;
            Class_780 class_780 = this;
            this.var_b82 = Integer.MAX_VALUE;
            this.var_61.sub_665();
            this.sub_2a4(this.var_60);
            return;
        }
        if (this.var_60.sub_139(this.var_b82)) {
            if (this.var_eb.sub_6c()) {
                boolean bl = false;
                Class_780 class_780 = this;
                this.var_b82 = Integer.MAX_VALUE;
                this.var_eb.sub_4a();
                this.var_61.sub_339();
                return;
            }
            if (this.var_17f.sub_6c()) {
                boolean bl = false;
                Class_780 class_780 = this;
                this.var_b82 = Integer.MAX_VALUE;
                this.var_17f.sub_4a();
                this.sub_2a4(this.var_232);
                return;
            }
            if (this.var_196.sub_6c()) {
                boolean bl = false;
                Class_780 class_780 = this;
                this.var_b82 = Integer.MAX_VALUE;
                this.var_196.sub_4a();
                this.var_61.sub_665();
                this.sub_2a4(this.var_60);
                return;
            }
            if (this.var_1b0.sub_6c()) {
                boolean bl = false;
                Class_780 class_780 = this;
                this.var_b82 = Integer.MAX_VALUE;
                this.var_1b0.sub_4a();
                this.var_61.sub_687();
                return;
            }
            if (this.var_1e4.sub_6c()) {
                boolean bl = false;
                Class_780 class_780 = this;
                this.var_b82 = Integer.MAX_VALUE;
                this.var_1e4.sub_4a();
                this.var_61.sub_6e1();
            }
        }
    }

    protected void sub_4f9() {
        if (Class_780.sub_299(this.var_b82) == -11) {
            boolean bl = false;
            Class_780 class_780 = this;
            this.var_b82 = Integer.MAX_VALUE;
            this.sub_2a4(this.var_60);
            return;
        }
        if (this.var_232.sub_139(this.var_b82)) {
            if (this.var_28b.sub_6c()) {
                boolean bl = false;
                Class_780 class_780 = this;
                this.var_b82 = Integer.MAX_VALUE;
                this.var_28b.sub_4a();
                this.sub_2a4(this.var_391);
                return;
            }
            if (this.var_31d.sub_6c()) {
                boolean bl = false;
                Class_780 class_780 = this;
                this.var_b82 = Integer.MAX_VALUE;
                this.var_31d.sub_4a();
                this.sub_2a4(this.var_a18);
                return;
            }
            if (this.var_2c1.sub_6c()) {
                boolean bl = false;
                Class_780 class_780 = this;
                this.var_b82 = Integer.MAX_VALUE;
                this.var_2c1.sub_4a();
                this.sub_24f();
                this.sub_2a4(this.var_81f);
            }
        }
    }

    public void sub_2f1(float f) {
        this.var_c54 = false;
        if (this.var_ddb != null && !this.var_b26.sub_163()) {
            this.var_da2 = true;
            this.var_b26.sub_26e(f);
            if (this.var_b26.sub_163()) {
                this.var_b26 = this.var_ddb;
                this.var_ddb = null;
                this.var_b26.sub_21a();
            } else {
                return;
            }
        }
        this.var_b26.sub_26e(f);
        if (this.var_b82 == this.var_bdc && System.currentTimeMillis() - this.var_c3a < 250L) {
            return;
        }
        this.var_bdc = this.var_b82;
        this.var_c3a = System.currentTimeMillis();
        if (this.var_b26.sub_1eb() == null) {
            this.var_c54 = true;
            return;
        }
        if (this.var_b26.sub_1eb().sub_176() == -1 || this.var_b26.sub_1eb().sub_176() > 1) {
            Class_170.sub_20d().sub_57(null, 0);
        } else if (this.var_b26.sub_1eb().sub_176() == 0) {
            Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
        }
        if (Class_410.sub_18b(this.var_b82) == -6 || Class_410.sub_18b(this.var_b82) == -7) {
            this.var_e2e = true;
        }
        if (this.var_b26 == this.var_60) {
            this.sub_207();
            return;
        }
        Class_170.sub_20d().sub_dc(Class_170.var_c1, -7);
        if (this.var_b26 == this.var_232) {
            this.sub_4f9();
            return;
        }
        if (this.var_b26 == this.var_391) {
            Class_780 class_780 = this;
            if (Class_780.sub_299(class_780.var_b82) == -11) {
                boolean bl = false;
                Class_780 class_7802 = class_780;
                class_780.var_b82 = Integer.MAX_VALUE;
                class_780.sub_2a4(class_780.var_232);
                class_780.sub_196();
                return;
            }
            class_780.var_391.sub_139(class_780.var_b82);
            if (class_780.var_3e6.sub_6c()) {
                class_780.sub_196();
                class_780.var_3e6.sub_4a();
                boolean bl = false;
                Class_780 class_7803 = class_780;
                class_780.var_b82 = Integer.MAX_VALUE;
                class_780.sub_2a4(class_780.var_438);
            }
            return;
        }
        if (this.var_b26 == this.var_438) {
            Class_780 class_780 = this;
            if (Class_780.sub_299(class_780.var_b82) == -11) {
                boolean bl = false;
                Class_780 class_7804 = class_780;
                class_780.var_b82 = Integer.MAX_VALUE;
                class_780.sub_2a4(class_780.var_391);
                class_780.sub_1a2();
                return;
            }
            class_780.var_438.sub_139(class_780.var_b82);
            return;
        }
        if (this.var_b26 == this.var_81f) {
            Class_780 class_780 = this;
            if (class_780.var_81f.sub_139(class_780.var_b82)) {
                if (class_780.var_86a != null && 2 - class_780.var_86a.sub_83() > 0 && 4 - class_780.var_8ea.sub_9e() < 3 && class_780.var_86a.sub_1c9()) {
                    Class_2b1.sub_984(3);
                    class_780.var_8ea.sub_143(1);
                    class_780.sub_24f();
                }
                if (!(class_780.var_8ea.sub_1c9() || class_780.var_86a != null && class_780.var_86a.sub_1c9() || Class_2b1.sub_9b3() != 4 || 4 - class_780.var_8ea.sub_9e() >= 4)) {
                    class_780.sub_1da();
                }
                class_780.sub_225();
                if (class_780.var_8ea.sub_1c9() && (Class_410.sub_1e4(class_780.var_b82) == 2 || Class_410.sub_1e4(class_780.var_b82) == 5)) {
                    class_780.sub_24f();
                }
                return;
            }
            if (Class_780.sub_299(class_780.var_b82) == -11) {
                boolean bl = false;
                Class_780 class_7805 = class_780;
                class_780.var_b82 = Integer.MAX_VALUE;
                class_780.sub_2a4(class_780.var_232);
                class_780.sub_225();
            }
            return;
        }
        if (this.var_b26 == this.var_a18) {
            Class_780 class_780 = this;
            if (Class_780.sub_299(class_780.var_b82) == -11) {
                boolean bl = false;
                Class_780 class_7806 = class_780;
                class_780.var_b82 = Integer.MAX_VALUE;
                class_780.sub_2a4(class_780.var_232);
                Class_2b1.sub_be3(2 - class_780.var_a45.sub_9e());
                Class_2b1.sub_242(2 - class_780.var_aa2.sub_9e());
                Class_2b1.sub_c1e(2 - class_780.var_aec.sub_9e());
                Class_2b1.sub_279();
                return;
            }
            class_780.var_a18.sub_139(class_780.var_b82);
            return;
        }
        if (this.var_b26 == this.var_b0c) {
            Class_780 class_780 = this;
            if ((Class_410.sub_18b(class_780.var_b82) == -6 || Class_410.sub_18b(class_780.var_b82) == -5) && class_780.var_b18.sub_23e().length() > 0 || Class_410.sub_18b(class_780.var_b82) == -7 || Class_410.sub_18b(class_780.var_b82) == -11) {
                boolean bl = false;
                Class_780 class_7807 = class_780;
                class_780.var_b82 = Integer.MAX_VALUE;
                class_780.sub_2a4(class_780.var_232);
                if (class_780.var_b18.sub_23e().length() > 0) {
                    Class_2b1.var_8f9 = class_780.var_b18.sub_23e();
                    Class_2b1.sub_279();
                }
                return;
            }
            class_780.var_b0c.sub_139(class_780.var_b82);
            if (class_780.var_b18.sub_23e().length() > 0) {
                Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
            } else {
                Class_170.sub_20d().sub_57(null, -6);
            }
            Class_170.sub_20d().sub_dc(Class_170.var_c1, -7);
            return;
        }
        this.var_c54 = true;
    }

    public final void sub_2c2() {
        if (this.var_df5) {
            boolean bl = false;
            Class_780 class_780 = this;
            this.var_b82 = Integer.MAX_VALUE;
            this.var_df5 = false;
        }
    }

    public void sub_1ef(int n) {
        this.var_b82 = n;
        if (Class_410.sub_1e4(this.var_b82) == 1 || Class_410.sub_1e4(this.var_b82) == 6) {
            this.sub_2f1(0.0f);
        }
    }

    public final void sub_314(int n) {
        this.var_b82 = Integer.MAX_VALUE;
    }

    public final void sub_369(Class_172d class_172d) {
        this.var_d85 = class_172d;
    }

    public final void sub_3b6() {
    }

    public final void sub_3d7() {
    }

    public final void sub_40a() {
    }

    public final void sub_42d() {
    }

    protected void sub_2a4(Class_1082 class_1082) {
        this.var_b26 = class_1082;
    }

    public void sub_419() {
    }

    public boolean sub_6fa(int n, int n2) {
        this.var_e2e = false;
        this.var_e6c = n;
        this.var_e93 = n2;
        this.var_b26.sub_31d(n, n2);
        return true;
    }

    public void sub_72d(int n, int n2) {
        this.var_b26.sub_31d(n, n2);
        if (Math.abs(n2 - this.var_e93) > 20 || Math.abs(n - this.var_e6c) > 20) {
            this.var_e2e = true;
        }
    }

    public void sub_762(int n, int n2) {
        this.var_e6c = 0;
        this.var_e93 = 0;
        if (this.var_e2e) {
            this.var_e2e = false;
            this.var_b26.sub_2f0(n, n2);
            return;
        }
        if (super.sub_6fa(n, n2)) {
            this.var_df5 = true;
            return;
        }
        boolean bl = this.var_b26.sub_28c(n, n2);
        n = bl ? 1 : 0;
        if (bl) {
            this.var_b82 = -195;
            this.sub_2f1(0.0f);
            if (this.var_b26 == this.var_81f) {
                this.sub_24f();
            }
            this.var_df5 = true;
        }
    }

    protected final void sub_485() {
        Class_2b1.var_8f9 = this.var_769.sub_23e();
        this.var_b18.sub_225(Class_2b1.var_8f9);
        Class_2b1.sub_279();
    }
}

