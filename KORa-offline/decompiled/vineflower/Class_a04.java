import java.io.InputStream;
import java.util.Vector;
import javax.microedition.lcdui.Image;

public final class Class_a04 {
    private int var_31 = 0;
    private int var_d9 = 0;
    private Class_8a1[][] var_114 = null;
    private static float var_180 = Class_46d.var_cc * (float)Math.sqrt(2.0) / 1.5F;
    private int var_1d5 = 0;
    private int var_1ea = 0;
    private int var_2ea = 0;
    private int var_324 = 0;
    private int var_382 = 0;
    private float var_3de = 0.0F;
    private int var_429 = -1;
    private int var_471 = 0;
    private int var_4a7 = 0;
    private byte[] var_510 = null;

    public Class_a04(Class_d5e var1, InputStream var2) {
        this.sub_d0(var2, false);
    }

    public Class_a04(Class_d5e var1, InputStream var2, boolean var3) {
        this.sub_d0(var2, var3);
    }

    public final int sub_5e() {
        return this.var_510.length;
    }

    public final int sub_8a(float var1, float var2, float var3, float var4) {
        int var5 = (int)(var1 / Class_46d.var_cc + 0.5F);
        int var8 = (int)(var2 / Class_46d.var_cc + 0.5F);
        int var10 = (int)(var3 / Class_46d.var_cc + 0.5F);
        int var11 = (int)(var4 / Class_46d.var_cc + 0.5F);
        if (var5 == var10 && var8 == var11) {
            return -1;
        } else {
            int var6 = this.sub_231(var5, var8).sub_42b();
            int var9 = this.sub_231(var10, var11).sub_42b();
            if (var6 > var9) {
                return -1;
            } else {
                for (int var7 = 0; var7 < this.var_510.length / 2; var7++) {
                    if (var10 == this.var_510[var7 * 2] && var11 == this.var_510[var7 * 2 + 1]) {
                        return var7;
                    }
                }

                return -1;
            }
        }
    }

    private void sub_d0(InputStream var1, boolean var2) {
        try {
            this.var_31 = Class_6fa.sub_8a(var1);
            this.var_d9 = Class_6fa.sub_8a(var1);
            this.var_114 = new Class_8a1[this.var_31][this.var_d9];

            try {
                for (int var3 = 0; var3 < this.var_d9; var3++) {
                    for (int var4 = 0; var4 < this.var_31; var4++) {
                        byte var5;
                        if (((var5 = (byte)Class_6fa.sub_8a(var1)) & Class_14d3.sub_3fc(0)) != 0) {
                            this.var_114[var4][var3] = new Class_8a1(Class_670.var_58, Class_6fa.sub_8a(var1), Class_6fa.sub_8a(var1), var4, var3);
                        }

                        if ((var5 & Class_14d3.sub_3fc(1)) != 0 && this.var_114[var4][var3] != null) {
                            this.var_114[var4][var3].sub_41(Class_670.var_99, Class_6fa.sub_8a(var1), Class_6fa.sub_8a(var1));
                        }

                        if ((var5 & Class_14d3.sub_3fc(2)) != 0 && this.var_114[var4][var3] != null) {
                            this.var_114[var4][var3].sub_4d(Class_670.var_99, Class_6fa.sub_8a(var1), Class_6fa.sub_8a(var1));
                        }

                        if ((var5 & Class_14d3.sub_3fc(3)) != 0 && this.var_114[var4][var3] != null) {
                            this.var_114[var4][var3].sub_77(Class_670.var_99, Class_6fa.sub_8a(var1), Class_6fa.sub_8a(var1));
                        }

                        if ((var5 & Class_14d3.sub_3fc(4)) != 0 && this.var_114[var4][var3] != null) {
                            this.var_114[var4][var3].sub_b4(Class_670.var_13e, Class_6fa.sub_8a(var1), Class_6fa.sub_8a(var1));
                        }

                        if ((var5 & Class_14d3.sub_3fc(5)) != 0 && this.var_114[var4][var3] != null) {
                            this.var_114[var4][var3].sub_c3(Class_670.var_13e, Class_6fa.sub_8a(var1), Class_6fa.sub_8a(var1));
                        }

                        if ((var5 & Class_14d3.sub_3fc(6)) != 0 && this.var_114[var4][var3] != null) {
                            this.var_114[var4][var3].sub_ed(Class_670.var_13e, Class_6fa.sub_8a(var1), Class_6fa.sub_8a(var1));
                        }
                    }
                }
            } catch (Exception var6) {
            }

            this.var_324 = Class_6fa.sub_8a(var1);
            this.var_382 = Class_6fa.sub_8a(var1);
            if (var2) {
                Class_8a1 var9;
                (var9 = this.var_114[this.var_324][this.var_382]).var_161 = (var9.var_161 + 2) % 4;
            }

            this.var_471 = Class_6fa.sub_8a(var1);
            this.var_4a7 = Class_6fa.sub_8a(var1);
            int var11 = Class_6fa.sub_8a(var1);
            this.var_510 = new byte[var11 * 2];

            for (int var12 = 0; var12 < var11; var12++) {
                this.var_510[var12 * 2] = (byte)Class_6fa.sub_8a(var1);
                this.var_510[var12 * 2 + 1] = (byte)Class_6fa.sub_8a(var1);
            }

            this.var_1d5 = this.var_324;
            this.var_1ea = this.var_382;
            this.var_114[this.var_1d5][this.var_1ea].sub_361(0);
            var1.close();
            new Vector(20);
            Class_8a1 var8;
            var2 = -(var8 = this.sub_231(this.var_324, this.var_382)).var_161;
            var8.sub_2d2((var2 + 3) % 4, true);
        } catch (Exception var7) {
            System.err.println(var7.getMessage());
        }
    }

    public final void sub_116(Class_1964 var1) {
        this.var_1d5 = (int)(var1.sub_89() / Class_46d.var_cc + 0.5F);
        this.var_1ea = (int)(var1.sub_a2() / Class_46d.var_cc + 0.5F);
    }

    private void sub_15d(Class_994 var1, Class_10df var2, Class_1022[] var3, int var4, int var5, int var6) {
        if (var4 >= 0 && var5 >= 0 && var5 < this.var_d9 && var4 < this.var_31) {
            if (var6 >= 0 && this.sub_231(var4, var5) != null && this.var_114[var4][var5].sub_1bf() != this.var_2ea) {
                if (var2.sub_54().sub_cd((float)var4 * Class_46d.var_cc, (float)var5 * Class_46d.var_cc, var_180)) {
                    this.var_114[var4][var5].sub_1b5(this.var_2ea);
                    if (Class_2b1.var_1e9 && Class_2b1.var_522 <= 0) {
                        this.var_114[var4][var5].sub_10a(var1);
                    }

                    if (this.var_114[var4][var5].sub_268(0)) {
                        this.sub_15d(var1, var2, var3, var4 + 1, var5, var6 - 1);
                    }

                    if (this.var_114[var4][var5].sub_268(1)) {
                        this.sub_15d(var1, var2, var3, var4, var5 - 1, var6 - 1);
                    }

                    if (this.var_114[var4][var5].sub_268(2)) {
                        this.sub_15d(var1, var2, var3, var4 - 1, var5, var6 - 1);
                    }

                    if (this.var_114[var4][var5].sub_268(3)) {
                        this.sub_15d(var1, var2, var3, var4, var5 + 1, var6 - 1);
                    }

                    if (var6 == 0 && (!Class_2b1.var_1e9 || Class_2b1.var_522 > 0)) {
                        this.var_114[var4][var5].sub_10a(var1);
                    }
                }
            }
        }
    }

    private void sub_177(Class_994 var1, Class_10df var2, Class_1022[] var3, int var4, int var5, int var6) {
        if (var4 >= 0 && var5 >= 0 && var5 < this.var_d9 && var4 < this.var_31) {
            if (var6 >= 0 && this.sub_231(var4, var5) != null && this.var_114[var4][var5].sub_1bf() != this.var_2ea) {
                if (var2.sub_54().sub_cd((float)var4 * Class_46d.var_cc, (float)var5 * Class_46d.var_cc, var_180)) {
                    this.var_114[var4][var5].sub_1b5(this.var_2ea);
                    if (Class_2b1.var_1e9 && Class_2b1.var_522 <= 0) {
                        this.var_114[var4][var5].sub_15b(var1, var3, var2);
                    }

                    if (this.var_114[var4][var5].sub_268(0)) {
                        this.sub_177(var1, var2, var3, var4 + 1, var5, var6 - 1);
                    }

                    if (this.var_114[var4][var5].sub_268(1)) {
                        this.sub_177(var1, var2, var3, var4, var5 - 1, var6 - 1);
                    }

                    if (this.var_114[var4][var5].sub_268(2)) {
                        this.sub_177(var1, var2, var3, var4 - 1, var5, var6 - 1);
                    }

                    if (this.var_114[var4][var5].sub_268(3)) {
                        this.sub_177(var1, var2, var3, var4, var5 + 1, var6 - 1);
                    }

                    if (var6 == 0 && (!Class_2b1.var_1e9 || Class_2b1.var_522 > 0)) {
                        this.var_114[var4][var5].sub_15b(var1, var3, var2);
                    }
                }
            }
        }
    }

    public final void sub_18b(Class_994 var1, Class_10df var2, Class_1022[] var3) {
        int var4 = (int)(var2.sub_54().sub_123() / Class_46d.var_cc + 0.5F);
        int var5 = (int)(var2.sub_54().sub_14b() / Class_46d.var_cc + 0.5F);

        for (int var6 = Class_2b1.var_2b3; var6 >= 0; var6--) {
            this.var_2ea = (this.var_2ea + 1) % 10000;
            this.sub_15d(var1, var2, var3, var4, var5, var6);
            this.var_2ea = (this.var_2ea + 1) % 10000;
            this.sub_177(var1, var2, var3, var4, var5, var6);
        }
    }

    public final boolean sub_1b8() {
        float var1 = Class_4d8.var_5f.sub_29d().sub_10b() / Class_46d.var_cc + 0.5F;
        float var2 = Class_4d8.var_5f.sub_29d().sub_188() / Class_46d.var_cc + 0.5F;
        int var3 = (int)var1;
        int var4 = (int)var2;
        if (this.sub_231(var3, var4) == null) {
            return false;
        } else if (this.var_114[var3][var4].sub_1fd()) {
            return true;
        } else if (this.var_114[var3][var4].sub_268(0) && this.var_114[var3 + 1][var4].sub_1fd()) {
            return true;
        } else if (this.var_114[var3][var4].sub_268(1) && this.var_114[var3][var4 - 1].sub_1fd()) {
            return true;
        } else {
            return this.var_114[var3][var4].sub_268(2) && this.var_114[var3 - 1][var4].sub_1fd()
                ? true
                : this.var_114[var3][var4].sub_268(3) && this.var_114[var3][var4 + 1].sub_1fd();
        }
    }

    public final boolean sub_1df(Class_18c0 var1) {
        if (this.var_1d5 >= 0 && this.var_1ea >= 0 && this.var_1d5 < this.var_31 && this.var_1ea < this.var_d9) {
            for (int var2 = 0; var2 < 4; var2++) {
                if (this.sub_231(this.var_1d5, this.var_1ea) != null
                    && this.var_114[this.var_1d5][this.var_1ea].sub_221(var2)
                    && this.var_114[this.var_1d5][this.var_1ea].sub_27d(var2)
                    && var1.sub_e0(
                        (float)(this.var_1d5 + Class_c8c.sub_106(var2)) * Class_46d.var_cc,
                        (float)(this.var_1ea + Class_c8c.sub_15a(var2)) * Class_46d.var_cc,
                        var_180 / 5.0F
                    )) {
                    return true;
                }
            }

            return false;
        } else {
            return false;
        }
    }

    public final Class_8a1 sub_231(int var1, int var2) {
        return var2 >= 0 && var1 >= 0 && var2 < this.var_d9 && var1 < this.var_31 ? this.var_114[var1][var2] : null;
    }

    public final int sub_26b() {
        return this.var_324;
    }

    public final int sub_28c() {
        return this.var_382;
    }

    public final float sub_2ce(float var1, float var2) {
        var1 = var1 / Class_46d.var_cc + 0.5F;
        var2 = var2 / Class_46d.var_cc + 0.5F;
        int var3 = (int)var1;
        int var4 = (int)var2;
        Class_8a1 var5;
        return (var5 = this.sub_231(var3, var4)) != null ? var5.sub_301(var1 - (float)var3, var2 - (float)var4) : 0.0F;
    }

    public final Class_7b5 sub_2de(float var1, float var2) {
        var1 = var1 / Class_46d.var_cc + 0.5F;
        var2 = var2 / Class_46d.var_cc + 0.5F;
        int var3 = (int)var1;
        int var4 = (int)var2;
        Class_8a1 var5;
        return (var5 = this.sub_231(var3, var4)) != null
            ? var5.sub_321(var1 - (float)var3, var2 - (float)var4)
            : Class_410.var_a6.sub_1f(0.0F, 0.0F, -1.0F, 0.0F);
    }

    public final void sub_32a(int var1, int var2, Class_1773 var3) {
        Class_8a1 var4;
        if ((var4 = this.sub_231(var1, var2)) != null) {
            for (int var5 = 0; var5 < 4; var5++) {
                if (var4.sub_221(var5) && !var4.sub_27d(var5)) {
                    var1 += Class_c8c.sub_106(var5);
                    var2 += Class_c8c.sub_15a(var5);
                    if (this.sub_231(var1, var2) != null && !this.sub_231(var1, var2).sub_221((var5 + 2) % 4)) {
                        var1 += Class_c8c.sub_106(var5);
                        var2 += Class_c8c.sub_15a(var5);
                    }

                    var3.sub_1b3(((float)var1 - (float)Class_c8c.sub_106(var5) / 2.01F / 1.1F) * Class_46d.var_cc);
                    var3.sub_1c8(((float)var2 - (float)Class_c8c.sub_15a(var5) / 2.01F / 1.1F) * Class_46d.var_cc);
                    return;
                }
            }
        }
    }

    public final Image sub_381() {
        try {
            int[] var1 = new int[this.var_31 * 3 * this.var_d9 * 3];

            for (int var2 = 0; var2 < this.var_31 * 3 * this.var_d9 * 3; var2++) {
                var1[var2] = -11645362;
            }

            for (int var6 = 0; var6 < this.var_31; var6++) {
                for (int var3 = 0; var3 < this.var_d9; var3++) {
                    if (this.sub_231(var6, var3) != null) {
                        for (int var4 = 0; var4 < 4; var4++) {
                            if (this.var_114[var6][var3].sub_268(var4)) {
                                if (this.var_114[var6][var3].sub_1d1() == 3) {
                                    var1[var6 * 3 + Class_c8c.sub_106(var4) + 1 + (var3 * 3 + Class_c8c.sub_15a(var4) + 1) * this.var_31 * 3] = -5592406;
                                } else {
                                    var1[var6 * 3 + Class_c8c.sub_106(var4) + 1 + (var3 * 3 + Class_c8c.sub_15a(var4) + 1) * this.var_31 * 3] = -1;
                                }

                                var1[var6 * 3
                                    + Class_c8c.sub_106(var4)
                                    + 1
                                    - Math.abs(Class_c8c.sub_15a(var4))
                                    + (var3 * 3 + Class_c8c.sub_15a(var4) + 1 - Math.abs(Class_c8c.sub_106(var4))) * this.var_31 * 3] = -16777216;
                                var1[var6 * 3
                                    + Class_c8c.sub_106(var4)
                                    + 1
                                    + Math.abs(Class_c8c.sub_15a(var4))
                                    + (var3 * 3 + Class_c8c.sub_15a(var4) + 1 + Math.abs(Class_c8c.sub_106(var4))) * this.var_31 * 3] = -16777216;
                            } else {
                                var1[var6 * 3 + Class_c8c.sub_106(var4) + 1 + (var3 * 3 + Class_c8c.sub_15a(var4) + 1) * this.var_31 * 3] = -16777216;
                            }
                        }

                        if ((
                                this.var_114[var6][var3].sub_268(0) && this.var_114[var6][var3].sub_268(2)
                                    || this.var_114[var6][var3].sub_268(1) && this.var_114[var6][var3].sub_268(3)
                            )
                            && this.var_114[var6][var3].sub_1d1() != 3) {
                            var1[var6 * 3 + 1 + (var3 * 3 + 1) * this.var_31 * 3] = -1;
                        } else {
                            var1[var6 * 3 + 1 + (var3 * 3 + 1) * this.var_31 * 3] = -16777216;
                        }
                    }
                }
            }

            return Image.createRGBImage(var1, this.var_31 * 3, this.var_d9 * 3, false);
        } catch (Exception var5) {
            var5.printStackTrace();
            return null;
        }
    }

    public final int sub_3b9(int var1, int var2, int var3) {
        Class_8a1 var6 = this.sub_231(var1, var2);
        int var4 = 0;

        do {
            for (int var5 = 0; var5 < 4; var5++) {
                if (var6.sub_221(var5) && var6.sub_27d(var5)) {
                    var1 += Class_c8c.sub_106(var5);
                    var2 += Class_c8c.sub_15a(var5);
                    var6 = this.sub_231(var1, var2);
                }
            }

            var4++;
        } while (var4 <= 1 || var6.sub_1d1() == 2 || var6.sub_1d1() == 13);

        return var1;
    }

    public final int sub_416(int var1, int var2, int var3) {
        Class_8a1 var6 = this.sub_231(var1, var2);
        int var4 = 0;

        do {
            for (int var5 = 0; var5 < 4; var5++) {
                if (var6.sub_221(var5) && var6.sub_27d(var5)) {
                    var1 += Class_c8c.sub_106(var5);
                    var2 += Class_c8c.sub_15a(var5);
                    var6 = this.sub_231(var1, var2);
                }
            }

            var4++;
        } while (var4 <= 1 || var6.sub_1d1() == 2 || var6.sub_1d1() == 13);

        return var2;
    }

    public final Class_b7e sub_434(int var1, int var2) {
        Class_8a1 var3 = this.sub_231(var1, var2);
        Class_b7e var4 = null;
        int var6 = 0;

        for (int var7 = 0; var7 < 4; var7++) {
            if (var3.sub_221(var7) && var3.sub_27d(var7)) {
                var6 = var7;
                break;
            }
        }

        for (int var10 = 0; var10 < 4; var10++) {
            int var8 = (var10 + 4 + var6) % 4;
            if (var3.sub_221(var8)) {
                if (var4 == null) {
                    var4 = new Class_b7e(
                        ((float)var1 + (float)Class_c8c.sub_106(var8) / 2.0F) * Class_46d.var_cc,
                        ((float)var2 + (float)Class_c8c.sub_15a(var8) / 2.0F) * Class_46d.var_cc,
                        0.0F
                    );
                } else {
                    Class_b7e var5;
                    (var5 = new Class_b7e(
                            ((float)var1 + (float)Class_c8c.sub_106(var8) / 2.0F) * Class_46d.var_cc,
                            ((float)var2 + (float)Class_c8c.sub_15a(var8) / 2.0F) * Class_46d.var_cc,
                            0.0F
                        ))
                        .sub_32(-var4.sub_12b(), -var4.sub_135(), 0.0F);
                    float var9 = (float)((var6 + 3) % 4) * (float) Math.PI / 2.0F;
                    if (Math.abs(var5.sub_12b()) >= 0.001F && Math.abs(var5.sub_135()) >= 0.001F) {
                        if (var10 == 1) {
                            var9 -= (float) (Math.PI / 4);
                        } else {
                            var9 += (float) (Math.PI / 4);
                        }
                    }

                    var4.sub_7c(
                        (((float)var1 + (float)Class_c8c.sub_106(var8) / 2.0F) * Class_46d.var_cc + var4.sub_12b()) / 2.0F,
                        (((float)var2 + (float)Class_c8c.sub_15a(var8) / 2.0F) * Class_46d.var_cc + var4.sub_135()) / 2.0F,
                        var9
                    );
                }
            }
        }

        return var4;
    }

    public final void sub_450() {
        try {
            int var1 = this.var_324;
            int var2 = this.var_382;
            int var3 = 0;
            int var4 = 0;
            Class_8a1 var5 = this.sub_231(var1, var2);
            boolean var6 = false;

            do {
                var5.sub_3a6(var3);
                var3++;
                if (!var6) {
                    var4++;
                }

                for (int var7 = 0; var7 < 4; var7++) {
                    if (var5.sub_221(var7) && !var5.sub_27d(var7)) {
                        var1 += Class_c8c.sub_106(var7);
                        var2 += Class_c8c.sub_15a(var7);
                        if (this.sub_231(var1, var2) != null) {
                            if (!this.sub_231(var1, var2).sub_221((var7 + 2) % 4)) {
                                this.sub_231(var1, var2).sub_45d(var3);
                                var3++;
                                if (!var6) {
                                    var4++;
                                }

                                var1 += Class_c8c.sub_106(var7);
                                var2 += Class_c8c.sub_15a(var7);
                            }

                            this.sub_231(var1, var2).sub_2d2((var7 + 2) % 4, true);
                        }
                        break;
                    }
                }

                if (var1 == this.var_471 && var2 == this.var_4a7) {
                    var6 = true;
                }

                this.var_429 = var3;
                var5 = this.sub_231(var1, var2);
            } while ((var1 != this.var_324 || var2 != this.var_382) && var5 != null);

            this.var_3de = (float)var4;
        } catch (Exception var8) {
            var8.printStackTrace();
        }
    }

    public final float sub_45b(Class_1964 var1, int var2) {
        float var3 = var1.sub_89() / Class_46d.var_cc + 0.5F;
        float var4 = var1.sub_a2() / Class_46d.var_cc + 0.5F;
        float var14 = var1.sub_136();
        Class_a04 var9 = this;
        int var6 = (int)var3;
        int var7 = (int)var4;
        float var11 = var3 - (float)var6;
        var3 = var4 - (float)var7;
        Class_8a1 var8;
        if ((var8 = this.sub_231(var6, var7)) == null) {
            return 1000.0F;
        } else {
            if (var2 > 0) {
                var8.sub_4bf(var2);
            } else {
                var8.sub_4df();
            }

            int var15;
            float var16;
            if (var8.sub_48b() >= 0 && var14 <= -0.5F) {
                var16 = (float)var8.sub_48b();
                var15 = 0;

                while (var15 < 4 && var9.sub_231(var6 + Class_c8c.sub_106(var15), var7 + Class_c8c.sub_15a(var15)).sub_42b() <= var8.sub_48b()) {
                    var15++;
                }
            } else {
                var16 = (float)var8.sub_42b();
                var15 = 0;

                while (var15 < 4 && (!var8.sub_221(var15) || var8.sub_27d(var15))) {
                    var15++;
                }
            }

            if (var15 == 0) {
                var16 += var11;
            } else if (var15 == 1) {
                var16 += 1.0F - var3;
            } else if (var15 == 2) {
                var16 += 1.0F - var11;
            } else if (var15 == 3) {
                var16 += var3;
            }

            return var16 / var9.var_3de;
        }
    }

    public final float sub_49a(float var1, float var2, boolean var3) {
        var1 = var1 / Class_46d.var_cc + 0.5F;
        var2 = var2 / Class_46d.var_cc + 0.5F;
        var3 = (int)var1;
        int var4 = (int)var2;
        var1 -= (float)var3;
        var2 -= (float)var4;
        Class_8a1 var11;
        if ((var11 = this.sub_231(var3, var4)) == null) {
            return 1000.0F;
        } else {
            float var5 = (float)var11.sub_42b();
            var4 = 0;

            while (var4 < 4 && (!var11.sub_221(var4) || var11.sub_27d(var4))) {
                var4++;
            }

            if (var4 == 0) {
                var5 += var1;
            } else if (var4 == 1) {
                var5 += 1.0F - var2;
            } else if (var4 == 2) {
                var5 += 1.0F - var1;
            } else if (var4 == 3) {
                var5 += var2;
            }

            return var5 / this.var_3de;
        }
    }

    public final void sub_4d1(Class_d5e var1) {
        for (int var2 = 0; var2 < this.var_31; var2++) {
            for (int var3 = 0; var3 < this.var_d9; var3++) {
                if (this.sub_231(var2, var3) != null) {
                    this.sub_231(var2, var3).sub_508(var1);
                }
            }
        }
    }

    public final void sub_505(Class_d5e var1) {
        for (int var2 = 0; var2 < this.var_31; var2++) {
            for (int var3 = 0; var3 < this.var_d9; var3++) {
                if (this.sub_231(var2, var3) != null) {
                    this.sub_231(var2, var3).sub_565(var1);
                }
            }
        }
    }

    public final int sub_51b() {
        return this.var_429;
    }

    public final int sub_56f() {
        return this.var_31;
    }

    public final int sub_57a() {
        return this.var_d9;
    }
}
