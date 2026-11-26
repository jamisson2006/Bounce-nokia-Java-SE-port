import javax.microedition.lcdui.Graphics;

public class Class_780 extends Class_172d {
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

    public Class_780(Class_14e6 var1) {
        this.var_61 = var1;
        this.sub_8d();
    }

    public void sub_8d() {
        this.var_60 = new Class_1082(null, 0, 0, this.var_c9d, this.var_cad, 9, true);
        this.var_60.sub_d2((byte)1);
        this.var_60.sub_108(new Class_594(null, 0, 0, 0, Class_410.var_f7), (byte)0);
        this.var_60.sub_108(new Class_1663(3), (byte)0);
        this.var_196 = new Class_7a8(null, 0, 0, 1, Class_410.var_f7);
        this.var_60.sub_108(this.var_196, (byte)0);
        this.var_1b0 = new Class_7a8(null, 0, 0, 48, Class_410.var_f7);
        this.var_60.sub_108(this.var_1b0, (byte)0);
        this.var_17f = new Class_7a8(null, 0, 0, 2, Class_410.var_f7);
        this.var_60.sub_108(this.var_17f, (byte)0);
        this.var_1e4 = new Class_7a8(null, 0, 0, 131, Class_410.var_f7);
        this.var_60.sub_108(this.var_1e4, (byte)0);
        this.var_eb = new Class_7a8(null, 0, 0, 3, Class_410.var_f7);
        this.var_60.sub_108(this.var_eb, (byte)0);
        this.sub_4c9();
        this.sub_2a4(this.var_60);
    }

    protected void sub_4c9() {
        this.var_232 = new Class_1082(null, 0, 0, this.var_c9d, this.var_cad, 10, true);
        this.var_232.sub_108(new Class_594(null, 0, 0, 2, Class_410.var_f7), (byte)0);
        this.var_232.sub_108(new Class_1663(3), (byte)0);
        this.var_28b = new Class_7a8(null, 0, 0, 4, Class_410.var_f7);
        this.var_232.sub_108(this.var_28b, (byte)0);
        this.var_391 = new Class_1082(null, 0, 0, this.var_c9d, this.var_cad, 14, true);
        this.var_391.sub_108(new Class_594(null, 0, 0, 4, Class_410.var_f7), (byte)0);
        this.var_391.sub_108(new Class_1663(3), (byte)0);
        this.var_3c0 = new Class_17f8(this.var_438, 4, 235);
        this.var_3c0.sub_85(212);
        this.var_3c0.sub_85(15);
        this.var_3c0.sub_85(19);
        this.var_3c0.sub_85(16);
        this.var_391.sub_108(this.var_3c0, (byte)0);
        this.var_3e6 = new Class_7a8(null, 0, 0, 236, Class_410.var_f7);
        this.var_391.sub_108(this.var_3e6, (byte)0);
        this.sub_10f();
        this.var_438 = new Class_1082(null, 0, 0, this.var_c9d, this.var_cad, 14, true);
        this.var_438.sub_108(new Class_594(null, 0, 0, 236, Class_410.var_f7), (byte)0);
        this.var_438.sub_108(new Class_1663(3), (byte)0);
        this.var_5a7 = new Class_17f8(this.var_438, 3, 6);
        this.var_5a7.sub_85(15);
        this.var_5a7.sub_85(19);
        this.var_5a7.sub_85(16);
        this.var_438.sub_108(this.var_5a7, (byte)0);
        this.var_5d8 = new Class_17f8(this.var_438, 3, 7);
        this.var_5d8.sub_85(15);
        this.var_5d8.sub_85(19);
        this.var_5d8.sub_85(16);
        this.var_438.sub_108(this.var_5d8, (byte)0);
        this.var_605 = new Class_17f8(this.var_438, 3, 8);
        this.var_605.sub_85(15);
        this.var_605.sub_85(19);
        this.var_605.sub_85(16);
        this.var_438.sub_108(this.var_605, (byte)0);
        this.var_665 = new Class_17f8(this.var_438, 3, 9);
        this.var_665.sub_85(18);
        this.var_665.sub_85(19);
        this.var_665.sub_85(20);
        this.var_438.sub_108(this.var_665, (byte)0);
        Class_1082 var10003 = this.var_438;
        this.var_61.getWidth();
        this.var_801 = new Class_814(var10003, 0, 0, 14);
        this.var_801.sub_51(22);
        this.var_801.sub_51(214);
        this.var_801.sub_51(21);
        this.var_438.sub_108(this.var_801, (byte)0);
        this.var_7b9 = new Class_17f8(this.var_438, 3, 13);
        this.var_7b9.sub_85(15);
        this.var_7b9.sub_85(16);
        this.var_7b9.sub_85(17);
        this.var_438.sub_108(this.var_7b9, (byte)0);
        this.var_578 = new Class_17f8(this.var_438, 2, 10);
        this.var_578.sub_85(15);
        this.var_578.sub_85(16);
        this.var_438.sub_108(this.var_578, (byte)0);
        this.var_52c = new Class_17f8(this.var_438, 3, 40);
        this.var_52c.sub_85(41);
        this.var_52c.sub_85(42);
        this.var_4e5 = new Class_11da(this.var_438, 0, 0, this.var_61.getWidth(), 209);
        this.var_438.sub_108(this.var_4e5, (byte)0);
        this.var_6c5 = new Class_11da(this.var_438, 0, 0, this.var_61.getWidth(), 23);
        this.var_438.sub_108(this.var_6c5, (byte)0);
        this.var_47f = new Class_11da(this.var_438, 0, 0, this.var_61.getWidth(), 11);
        this.var_438.sub_108(this.var_47f, (byte)0);
        this.var_722 = new Class_11da(this.var_438, 0, 0, this.var_61.getWidth(), 234);
        this.var_438.sub_108(this.var_722, (byte)0);
        this.sub_143();
        this.var_31d = new Class_7a8(null, 0, 0, 51, Class_410.var_f7);
        this.var_232.sub_108(this.var_31d, (byte)0);
        this.var_a18 = new Class_1082(null, 0, 0, this.var_c9d, this.var_cad, 9, true);
        this.var_a18.sub_108(new Class_594(null, 0, 0, 51, Class_410.var_f7), (byte)2);
        this.var_a18.sub_108(new Class_1663(3), (byte)0);
        this.var_a45 = new Class_17f8(this.var_a18, 3, 50);
        this.var_a45.sub_85(47);
        this.var_a45.sub_85(46);
        this.var_a45.sub_85(45);
        this.var_aa2 = new Class_17f8(this.var_a18, 3, 123);
        this.var_aa2.sub_85(197);
        this.var_aa2.sub_85(47);
        this.var_aa2.sub_85(46);
        this.var_aec = new Class_17f8(this.var_a18, 3, 239);
        this.var_aec.sub_85(15);
        this.var_aec.sub_85(16);
        this.var_aec.sub_85(45);
        this.var_a18.sub_108(this.var_aec, (byte)0);
        this.sub_1b2();
        this.var_2c1 = new Class_7a8(null, 0, 0, 24, Class_410.var_f7);
        this.var_81f = new Class_1082(null, 0, 0, this.var_c9d, this.var_cad, 9, true);
        this.var_81f.sub_108(new Class_594(null, 0, 0, 24, Class_410.var_f7), (byte)2);
        this.var_81f.sub_108(new Class_1663(3), (byte)0);
        var10003 = this.var_81f;
        this.var_61.getWidth();
        this.var_86a = new Class_814(var10003, 0, 0, 44);
        this.var_86a.sub_51(237);
        this.var_86a.sub_51(238);
        this.var_81f.sub_108(this.var_86a, (byte)0);
        this.var_8ea = new Class_17f8(this.var_81f, 5, 25);
        this.var_8ea.sub_85(212);
        this.var_8ea.sub_85(26);
        this.var_8ea.sub_85(27);
        this.var_8ea.sub_85(28);
        this.var_8ea.sub_85(29);
        this.var_949 = new Class_638(null, 0, 0, 30, Class_410.var_f7, 0);
        this.var_964 = new Class_638(null, 0, 0, 31, Class_410.var_f7, 1);
        this.var_995 = new Class_638(null, 0, 0, 32, Class_410.var_f7, 2);
        this.var_9df = new Class_638(null, 0, 0, 33, Class_410.var_f7, 3);
        this.var_a00 = new Class_638(null, 0, 0, 34, Class_410.var_f7, 4);
        this.sub_24f();
        this.sub_1da();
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
        if (this.var_722.sub_2d()) {
            Class_2b1.var_147 = Class_2b1.var_b0;
        } else {
            Class_2b1.var_147 = Class_2b1.var_111;
        }

        boolean[] var2 = new boolean[]{true, true, true};

        for (int var3 = 0; var3 < 3; var3++) {
            var2[var3] = var2[var3] && Class_2b1.sub_8cd() == Class_2b1.var_d74[var3][0];
        }

        for (int var4 = 0; var4 < 3; var4++) {
            var2[var4] = var2[var4] && Class_2b1.sub_95d() == Class_2b1.var_d74[var4][1];
        }

        for (int var5 = 0; var5 < 3; var5++) {
            var2[var5] = var2[var5] && Class_2b1.sub_9db() == Class_2b1.var_d74[var5][2];
        }

        for (int var6 = 0; var6 < 3; var6++) {
            var2[var6] = var2[var6] && Class_2b1.sub_5b3() == Class_2b1.var_d74[var6][3];
        }

        for (int var7 = 0; var7 < 3; var7++) {
            var2[var7] = var2[var7] && Class_2b1.sub_5d5() == Class_2b1.var_d74[var7][4];
        }

        for (int var8 = 0; var8 < 3; var8++) {
            var2[var8] = var2[var8] && Class_2b1.sub_669() == Class_2b1.var_d74[var8][5];
        }

        for (int var9 = 0; var9 < 3; var9++) {
            var2[var9] = var2[var9] && Class_2b1.sub_6c4() == Class_2b1.var_d74[var9][6];
        }

        for (int var10 = 0; var10 < 3; var10++) {
            var2[var10] = var2[var10] && Class_2b1.sub_71c() == Class_2b1.var_d74[var10][7];
        }

        for (int var11 = 0; var11 < 3; var11++) {
            var2[var11] = var2[var11] && Class_2b1.var_1e9 == (Class_2b1.var_d74[var11][8] != 0);
        }

        for (int var12 = 0; var12 < 3; var12++) {
            var2[var12] = var2[var12] && Class_2b1.var_697 == (Class_2b1.var_d74[var12][9] != 0);
        }

        for (int var13 = 0; var13 < 3; var13++) {
            var2[var13] = var2[var13] && Class_2b1.var_2d2 == (Class_2b1.var_d74[var13][10] != 0);
        }

        for (int var14 = 0; var14 < 3; var14++) {
            var2[var14] = var2[var14] && Class_2b1.var_147 == Class_2b1.var_d74[var14][11];
        }

        Class_2b1.sub_d5(3);

        for (int var15 = 0; var15 < 3; var15++) {
            if (var2[var15]) {
                Class_2b1.sub_d5(var15);
            }
        }

        this.sub_10f();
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
        Class_638 var10000 = this.var_949;
        int var2 = Class_410.sub_25d(Class_2b1.sub_aee(0));
        var10000.var_72 = var2;
        var10000 = this.var_964;
        var2 = Class_410.sub_25d(Class_2b1.sub_aee(1));
        var10000.var_72 = var2;
        var10000 = this.var_995;
        var2 = Class_410.sub_25d(Class_2b1.sub_aee(2));
        var10000.var_72 = var2;
        var10000 = this.var_9df;
        var2 = Class_410.sub_25d(Class_2b1.sub_aee(3));
        var10000.var_72 = var2;
        var10000 = this.var_a00;
        var2 = Class_410.sub_25d(Class_2b1.sub_aee(4));
        var10000.var_72 = var2;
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

    public void sub_1ab(Graphics var1) {
        if (this.var_da2) {
            if (this.var_d85 != null) {
                this.var_d85.sub_1ab(var1);
            }

            this.var_da2 = false;
        }

        this.var_b26.sub_de(0);
        this.var_b26.sub_109(var1, 0, 0);
        Class_170.sub_1b5(var1, 0, var1.getClipHeight() - 28);
    }

    public static int sub_299(int var0) {
        if (Class_410.sub_18b(var0) == -7 || Class_410.sub_18b(var0) == -11) {
            return -11;
        } else if (Class_410.sub_1e4(var0) == 8 || Class_410.sub_18b(var0) == -5 || Class_410.sub_18b(var0) == -6) {
            return -5;
        } else if (Class_410.sub_1e4(var0) == 1) {
            return -1;
        } else if (Class_410.sub_1e4(var0) == 6) {
            return -2;
        } else if (Class_410.sub_1e4(var0) == 2) {
            return -3;
        } else {
            return Class_410.sub_1e4(var0) == 5 ? -4 : 0;
        }
    }

    protected void sub_207() {
        if (sub_299(this.var_b82) == -11) {
            boolean var6 = false;
            this.var_b82 = Integer.MAX_VALUE;
            this.var_61.sub_665();
            this.sub_2a4(this.var_60);
        } else {
            if (this.var_60.sub_139(this.var_b82)) {
                if (this.var_eb.sub_6c()) {
                    boolean var5 = false;
                    this.var_b82 = Integer.MAX_VALUE;
                    this.var_eb.sub_4a();
                    this.var_61.sub_339();
                    return;
                }

                if (this.var_17f.sub_6c()) {
                    boolean var4 = false;
                    this.var_b82 = Integer.MAX_VALUE;
                    this.var_17f.sub_4a();
                    this.sub_2a4(this.var_232);
                    return;
                }

                if (this.var_196.sub_6c()) {
                    boolean var3 = false;
                    this.var_b82 = Integer.MAX_VALUE;
                    this.var_196.sub_4a();
                    this.var_61.sub_665();
                    this.sub_2a4(this.var_60);
                    return;
                }

                if (this.var_1b0.sub_6c()) {
                    boolean var2 = false;
                    this.var_b82 = Integer.MAX_VALUE;
                    this.var_1b0.sub_4a();
                    this.var_61.sub_687();
                    return;
                }

                if (this.var_1e4.sub_6c()) {
                    boolean var1 = false;
                    this.var_b82 = Integer.MAX_VALUE;
                    this.var_1e4.sub_4a();
                    this.var_61.sub_6e1();
                }
            }
        }
    }

    protected void sub_4f9() {
        if (sub_299(this.var_b82) == -11) {
            boolean var4 = false;
            this.var_b82 = Integer.MAX_VALUE;
            this.sub_2a4(this.var_60);
        } else {
            if (this.var_232.sub_139(this.var_b82)) {
                if (this.var_28b.sub_6c()) {
                    boolean var3 = false;
                    this.var_b82 = Integer.MAX_VALUE;
                    this.var_28b.sub_4a();
                    this.sub_2a4(this.var_391);
                    return;
                }

                if (this.var_31d.sub_6c()) {
                    boolean var2 = false;
                    this.var_b82 = Integer.MAX_VALUE;
                    this.var_31d.sub_4a();
                    this.sub_2a4(this.var_a18);
                    return;
                }

                if (this.var_2c1.sub_6c()) {
                    boolean var1 = false;
                    this.var_b82 = Integer.MAX_VALUE;
                    this.var_2c1.sub_4a();
                    this.sub_24f();
                    this.sub_2a4(this.var_81f);
                }
            }
        }
    }

    public void sub_2f1(float var1) {
        this.var_c54 = false;
        if (this.var_ddb != null && !this.var_b26.sub_163()) {
            this.var_da2 = true;
            this.var_b26.sub_26e(var1);
            if (!this.var_b26.sub_163()) {
                return;
            }

            this.var_b26 = this.var_ddb;
            this.var_ddb = null;
            this.var_b26.sub_21a();
        }

        this.var_b26.sub_26e(var1);
        if (this.var_b82 != this.var_bdc || System.currentTimeMillis() - this.var_c3a >= 250L) {
            this.var_bdc = this.var_b82;
            this.var_c3a = System.currentTimeMillis();
            if (this.var_b26.sub_1eb() == null) {
                this.var_c54 = true;
            } else {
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
                } else {
                    Class_170.sub_20d().sub_dc(Class_170.var_c1, -7);
                    if (this.var_b26 == this.var_232) {
                        this.sub_4f9();
                    } else if (this.var_b26 == this.var_391) {
                        if (sub_299(this.var_b82) == -11) {
                            boolean var7 = false;
                            this.var_b82 = Integer.MAX_VALUE;
                            this.sub_2a4(this.var_232);
                            this.sub_196();
                        } else {
                            this.var_391.sub_139(this.var_b82);
                            if (this.var_3e6.sub_6c()) {
                                this.sub_196();
                                this.var_3e6.sub_4a();
                                boolean var6 = false;
                                this.var_b82 = Integer.MAX_VALUE;
                                this.sub_2a4(this.var_438);
                            }
                        }
                    } else if (this.var_b26 == this.var_438) {
                        if (sub_299(this.var_b82) == -11) {
                            boolean var5 = false;
                            this.var_b82 = Integer.MAX_VALUE;
                            this.sub_2a4(this.var_391);
                            this.sub_1a2();
                        } else {
                            this.var_438.sub_139(this.var_b82);
                        }
                    } else if (this.var_b26 == this.var_81f) {
                        if (this.var_81f.sub_139(this.var_b82)) {
                            if (this.var_86a != null && 2 - this.var_86a.sub_83() > 0 && 4 - this.var_8ea.sub_9e() < 3 && this.var_86a.sub_1c9()) {
                                Class_2b1.sub_984(3);
                                this.var_8ea.sub_143(1);
                                this.sub_24f();
                            }

                            if (!this.var_8ea.sub_1c9()
                                && (this.var_86a == null || !this.var_86a.sub_1c9())
                                && Class_2b1.sub_9b3() == 4
                                && 4 - this.var_8ea.sub_9e() < 4) {
                                this.sub_1da();
                            }

                            this.sub_225();
                            if (this.var_8ea.sub_1c9() && (Class_410.sub_1e4(this.var_b82) == 2 || Class_410.sub_1e4(this.var_b82) == 5)) {
                                this.sub_24f();
                            }
                        } else {
                            if (sub_299(this.var_b82) == -11) {
                                boolean var4 = false;
                                this.var_b82 = Integer.MAX_VALUE;
                                this.sub_2a4(this.var_232);
                                this.sub_225();
                            }
                        }
                    } else if (this.var_b26 == this.var_a18) {
                        if (sub_299(this.var_b82) == -11) {
                            boolean var3 = false;
                            this.var_b82 = Integer.MAX_VALUE;
                            this.sub_2a4(this.var_232);
                            Class_2b1.sub_be3(2 - this.var_a45.sub_9e());
                            Class_2b1.sub_242(2 - this.var_aa2.sub_9e());
                            Class_2b1.sub_c1e(2 - this.var_aec.sub_9e());
                            Class_2b1.sub_279();
                        } else {
                            this.var_a18.sub_139(this.var_b82);
                        }
                    } else if (this.var_b26 != this.var_b0c) {
                        this.var_c54 = true;
                    } else if ((Class_410.sub_18b(this.var_b82) != -6 && Class_410.sub_18b(this.var_b82) != -5 || this.var_b18.sub_23e().length() <= 0)
                        && Class_410.sub_18b(this.var_b82) != -7
                        && Class_410.sub_18b(this.var_b82) != -11) {
                        this.var_b0c.sub_139(this.var_b82);
                        if (this.var_b18.sub_23e().length() > 0) {
                            Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
                        } else {
                            Class_170.sub_20d().sub_57(null, -6);
                        }

                        Class_170.sub_20d().sub_dc(Class_170.var_c1, -7);
                    } else {
                        boolean var2 = false;
                        this.var_b82 = Integer.MAX_VALUE;
                        this.sub_2a4(this.var_232);
                        if (this.var_b18.sub_23e().length() > 0) {
                            Class_2b1.var_8f9 = this.var_b18.sub_23e();
                            Class_2b1.sub_279();
                        }
                    }
                }
            }
        }
    }

    public final void sub_2c2() {
        if (this.var_df5) {
            boolean var1 = false;
            this.var_b82 = Integer.MAX_VALUE;
            this.var_df5 = false;
        }
    }

    public void sub_1ef(int var1) {
        this.var_b82 = var1;
        if (Class_410.sub_1e4(this.var_b82) == 1 || Class_410.sub_1e4(this.var_b82) == 6) {
            this.sub_2f1(0.0F);
        }
    }

    public final void sub_314(int var1) {
        this.var_b82 = Integer.MAX_VALUE;
    }

    public final void sub_369(Class_172d var1) {
        this.var_d85 = var1;
    }

    public final void sub_3b6() {
    }

    public final void sub_3d7() {
    }

    public final void sub_40a() {
    }

    public final void sub_42d() {
    }

    protected void sub_2a4(Class_1082 var1) {
        this.var_b26 = var1;
    }

    public void sub_419() {
    }

    public boolean sub_6fa(int var1, int var2) {
        this.var_e2e = false;
        this.var_e6c = var1;
        this.var_e93 = var2;
        this.var_b26.sub_31d(var1, var2);
        return true;
    }

    public void sub_72d(int var1, int var2) {
        this.var_b26.sub_31d(var1, var2);
        if (Math.abs(var2 - this.var_e93) > 20 || Math.abs(var1 - this.var_e6c) > 20) {
            this.var_e2e = true;
        }
    }

    public void sub_762(int var1, int var2) {
        this.var_e6c = 0;
        this.var_e93 = 0;
        if (this.var_e2e) {
            this.var_e2e = false;
            this.var_b26.sub_2f0(var1, var2);
        } else if (super.sub_6fa(var1, var2)) {
            this.var_df5 = true;
        } else {
            if (this.var_b26.sub_28c(var1, var2)) {
                this.var_b82 = -195;
                this.sub_2f1(0.0F);
                if (this.var_b26 == this.var_81f) {
                    this.sub_24f();
                }

                this.var_df5 = true;
            }
        }
    }

    protected final void sub_485() {
        Class_2b1.var_8f9 = this.var_769.sub_23e();
        this.var_b18.sub_225(Class_2b1.var_8f9);
        Class_2b1.sub_279();
    }
}
