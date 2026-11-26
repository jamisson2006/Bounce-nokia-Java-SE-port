import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.rms.InvalidRecordIDException;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreNotOpenException;

public class Class_15e0 extends Class_172d {
    protected Image var_7c = null;
    protected Image var_af = null;
    protected Image var_c0 = null;
    private float var_1b8 = 0.0F;
    private float var_1d7 = 0.0F;
    private int var_252 = 0;
    private int var_2cc = 0;
    private int var_39f = 0;
    private int var_3aa = 0;
    private float var_3ce = 0.5F;
    private int var_435 = 0;
    private int[][] var_47c = null;
    private String[] var_4ed = null;
    private String[] var_52e = null;
    private int[] var_54d = null;
    private int[] var_5ad = null;
    private boolean[] var_5ce = null;
    private float var_614 = 0.5F;
    private int var_639 = 0;
    private int var_671 = 1;
    protected int var_6a0 = 0;
    private int[][] var_6d5 = null;
    private boolean[] var_6f9 = null;
    private boolean[] var_759 = null;
    private int var_7ba = 0;
    protected int var_7f1 = 0;
    private byte var_809 = 3;
    protected Class_13d4 var_81c = null;
    protected Class_13d4 var_838 = null;
    private int[][] var_89a = null;
    private int var_8d0 = 7;
    private int var_8e6 = 0;
    protected String var_92e = null;
    public String var_969 = "KORa_score";
    protected boolean var_9c1 = false;
    private boolean var_a22 = false;
    protected int var_a75 = 0;
    private Image var_ae8 = null;
    private int var_b09 = 0;
    private int[] var_b28 = null;
    private static int var_b72 = Integer.MAX_VALUE;
    protected int[] var_bb8 = null;
    protected int var_bc4 = 0;
    protected int[] var_bea = null;
    protected int var_c50 = 0;
    private Class_1253 var_c98 = null;
    private int var_d59 = 200;
    private int var_d89 = 200;
    private float var_dc3 = 60.0F;
    private boolean var_e22 = false;
    private int var_e49 = 0;
    private boolean var_e55 = false;
    private boolean var_e64 = false;
    protected Image var_ebe = null;
    private int var_f02 = 0;
    private Class_1288 var_f63 = null;
    private boolean var_f96 = false;
    private int var_fb8 = Integer.MAX_VALUE;
    private static String var_1017 = "http://koragame.com/c.php?a=u";
    private static String var_1074 = "http://koragame.com/c.php?a=d";
    private int var_10b8 = 0;
    private int[] var_10c7 = null;
    private String[] var_1124 = null;
    private int var_1139 = 2;
    private int var_1160 = 0;
    private Class_14d3 var_11b6 = null;
    private boolean[] var_1215 = null;
    private boolean var_126d = false;
    private boolean var_12c0 = false;
    private boolean var_1318 = false;
    private int var_1333 = -1;
    private int var_135a = -1;
    private boolean var_13be = false;
    private int var_13e8 = 0;
    private int var_142a = 0;

    public Class_15e0(Class_14e6 var1) {
        super(var1);
    }

    public Class_15e0(Class_14e6 var1, String var2) {
        super(var1);
        this.var_bb8 = new int[10];
        this.var_bc4 = 0;
        this.var_bea = new int[7];
        this.var_c50 = 0;
        this.var_92e = var2;
        this.sub_41();
    }

    public void sub_151() {
        try {
            if (!Class_2b1.sub_193() || this.var_7c == null) {
                this.var_7c = Image.createImage(Class_869.sub_2a("/images/map.jpg"));
                this.var_af = Image.createImage(Class_869.sub_2a("/images/st.png"));
                this.var_c0 = Image.createImage(Class_869.sub_2a("/images/qm.png"));
                this.var_81c = Class_410.var_3b9;
                this.var_838 = Class_410.var_472;
                this.var_ebe = Image.createImage(Class_869.sub_2a("/images/a.png"));
            }

            this.var_9c1 = true;
        } catch (IOException var1) {
        }
    }

    public final void sub_16() {
        this.sub_2c2();
        this.var_9c1 = false;
        this.var_f96 = false;
        this.var_f63 = null;
        this.var_c98 = null;
        if (!Class_2b1.sub_193()) {
            this.var_7c = null;
            this.var_af = null;
            this.var_c0 = null;
            this.var_ebe = null;
            this.var_81c = null;
            this.var_838 = null;
        }

        this.var_bc4 = 0;
        this.var_c50 = 0;
        this.sub_4bb();
        if (!Class_2b1.var_610) {
            System.gc();
        }
    }

    protected final void sub_41() {
        try {
            this.sub_151();
            InputStream var1 = Class_869.sub_2a(this.var_92e + ".000");
            this.var_435 = Class_6fa.sub_8a(var1);
            this.var_47c = new int[this.var_435][];
            this.var_4ed = new String[this.var_435];
            this.var_52e = new String[this.var_435];
            this.var_54d = new int[this.var_435];
            this.var_5ad = new int[this.var_435];
            this.var_5ce = new boolean[this.var_435];

            for (int var2 = 0; var2 < this.var_435; var2++) {
                this.var_47c[var2] = new int[5];
                this.var_47c[var2][0] = Class_6fa.sub_ba(var1);
                this.var_47c[var2][1] = Class_6fa.sub_ba(var1);
                this.var_47c[var2][2] = -1;
                this.var_47c[var2][3] = 0;
                this.var_47c[var2][4] = Integer.MAX_VALUE;
                this.var_4ed[var2] = Class_6fa.sub_5e(var1);
                this.var_52e[var2] = Class_6fa.sub_5e(var1);
                this.var_54d[var2] = Class_6fa.sub_a1(var1);
                this.var_5ad[var2] = Class_6fa.sub_a1(var1);
                this.var_5ce[var2] = Class_6fa.sub_a1(var1) != 0;
                if (var2 == 15) {
                    this.var_52e[var2] = "8.map";
                }
            }

            this.var_b09 = Class_6fa.sub_8a(var1) + 1;
            this.var_b28 = new int[this.var_b09];
            this.var_1215 = new boolean[this.var_b09];

            for (int var4 = 0; var4 < this.var_b09 - 1; var4++) {
                this.var_b28[var4] = Class_6fa.sub_ec(var1);
                this.var_1215[var4] = false;
            }

            this.var_1215[1] = true;
            this.var_10b8 = Class_6fa.sub_8a(var1);
            this.var_10c7 = new int[this.var_10b8];
            this.var_1124 = new String[this.var_10b8];

            for (int var5 = 0; var5 < this.var_10b8; var5++) {
                this.var_10c7[var5] = Class_6fa.sub_ec(var1);
                this.var_1124[var5] = Class_6fa.sub_5e(var1);
            }

            this.var_6a0 = Class_6fa.sub_8a(var1);
            this.var_6d5 = new int[this.var_6a0][];
            this.var_6f9 = new boolean[this.var_6a0];
            this.var_759 = new boolean[this.var_6a0];

            for (int var6 = 0; var6 < this.var_6a0; var6++) {
                this.var_6d5[var6] = new int[8];
                this.var_6d5[var6][0] = Class_6fa.sub_8a(var1);
                this.var_6d5[var6][1] = Class_6fa.sub_8a(var1);
                this.var_6d5[var6][2] = Class_6fa.sub_ec(var1);
                this.var_6d5[var6][3] = Class_6fa.sub_ec(var1);
                this.var_6d5[var6][4] = Class_6fa.sub_ec(var1);
                this.var_6d5[var6][5] = 0;
                this.var_6d5[var6][6] = 0;
                this.var_6d5[var6][7] = -1;
                this.var_6f9[var6] = false;
                this.var_759[var6] = false;
            }

            var1.close();
            this.sub_505();
            this.sub_1a1(false);
            this.var_1160 = 0;
            this.sub_dd();
        } catch (Exception var3) {
        }
    }

    public boolean sub_bb(int var1) {
        if (var1 == 7 && Class_2b1.var_cb6) {
            return true;
        } else {
            return var1 >= this.var_1215.length ? false : this.var_1215[var1];
        }
    }

    private void sub_dd() {
        for (int var1 = 0; var1 < this.var_47c.length; var1++) {
            if (this.var_47c[var1][2] > 0 && this.var_47c[var1][3] > 0) {
                this.sub_1ea(this.var_47c[var1][0], this.var_47c[var1][1]);
                this.var_639 = var1;
                return;
            }
        }

        this.sub_1ea(this.var_47c[0][0], this.var_47c[0][1]);
        this.var_639 = 0;
    }

    protected final void sub_12c(int var1) {
        this.var_bea[this.var_c50] = var1;
        this.var_c50++;
    }

    public final void sub_18b() {
        this.sub_1a1(true);
        this.var_1160 = 0;
        this.sub_dd();
    }

    private void sub_1a1(boolean var1) {
        for (int var2 = 0; var2 < this.var_435; var2++) {
            this.var_47c[var2][2] = -1;
            this.var_47c[var2][3] = 0;
        }

        this.var_a75 = 0;

        for (int var7 = 0; var7 < this.var_6a0; var7++) {
            if (this.var_6d5[var7][2] <= this.var_7f1
                && (
                    Class_2b1.sub_f98()
                        || this.var_6d5[var7][2] < this.var_1139
                        || this.var_5ce[this.var_6d5[var7][1]] && this.var_6d5[var7][2] == this.var_1139
                )) {
                if (this.var_47c[this.var_6d5[var7][1]][2] < 0) {
                    if (this.var_6d5[var7][2] < this.var_47c[this.var_6d5[var7][1]][4]) {
                        this.var_47c[this.var_6d5[var7][1]][4] = this.var_6d5[var7][2];
                    }

                    this.var_47c[this.var_6d5[var7][1]][2] = 0;
                }

                if (!this.var_6f9[var7]) {
                    this.var_47c[this.var_6d5[var7][1]][3]++;
                } else if (!this.var_5ce[this.var_6d5[var7][1]]) {
                    this.var_a75++;
                }

                this.var_47c[this.var_6d5[var7][1]][2]++;
            }
        }

        this.sub_70();
        this.var_89a = new int[this.var_435][];

        for (int var8 = 0; var8 < this.var_435; var8++) {
            if (this.var_47c[var8][2] >= 0) {
                this.var_89a[var8] = new int[this.var_47c[var8][2]];
                int var4 = var8;
                Class_15e0 var3 = this;
                int var5 = 0;

                for (int var6 = 0; var6 < var3.var_6a0; var6++) {
                    if (var3.var_6d5[var6][2] <= var3.var_7f1
                        && (
                            Class_2b1.sub_f98()
                                || var3.var_6d5[var6][2] < var3.var_1139
                                || var3.var_5ce[var3.var_6d5[var6][1]] && var3.var_6d5[var6][2] == var3.var_1139
                        )
                        && var3.var_6d5[var6][1] == var4
                        && !var3.var_6f9[var6]) {
                        var3.var_89a[var4][var5] = var6;
                        var5++;
                    }
                }

                for (int var12 = 0; var12 < var3.var_6a0; var12++) {
                    if (var3.var_6d5[var12][2] <= var3.var_7f1
                        && (
                            Class_2b1.sub_f98()
                                || var3.var_6d5[var12][2] < var3.var_1139
                                || var3.var_5ce[var3.var_6d5[var12][1]] && var3.var_6d5[var12][2] == var3.var_1139
                        )
                        && var3.var_6d5[var12][1] == var4
                        && var3.var_6f9[var12]) {
                        var3.var_89a[var4][var5] = var12;
                        var5++;
                    }
                }

                if (var1 && this.var_47c[var8][4] > var_b72) {
                    this.var_bb8[this.var_bc4] = var8;
                    this.var_bc4++;
                }
            }
        }

        this.var_f02 = 0;

        for (int var9 = 0; var9 < this.var_b09; var9++) {
            if (this.sub_bb(var9)) {
                this.var_f02++;
            }
        }

        for (int var10 = 0; var10 < this.var_10b8; var10++) {
            if (this.var_10c7[var10] <= this.var_7f1 && var1 && this.var_10c7[var10] > var_b72) {
                String var11 = "/ui/" + this.var_1124[var10];
                this.var_f96 = true;
                if (this.var_f63 == null) {
                    if (this.var_d59 > Class_410.var_a97) {
                        this.var_d59 = Class_410.var_a97;
                    }

                    this.var_f63 = new Class_1288(this.var_d59, this.var_d89);
                }

                this.var_f63.sub_2db(new Class_1545(var11, this.var_d59 - 10, Class_410.var_d0));
                this.var_f63.sub_24(true);
            }
        }

        if (this.var_1139 <= this.var_7f1 && !Class_2b1.sub_f98() && var1 && this.var_1139 > var_b72) {
            Class_1164.sub_48e(49);
            Class_1164.sub_48e(50);
            Class_1164.sub_511(51);
            Class_1164.sub_511(65);
            Class_1164.sub_511(52);
            this.var_126d = true;
            this.var_12c0 = true;
        }

        var_b72 = this.var_7f1;
    }

    protected void sub_70() {
        this.var_a75 = (int)((float)(100 * this.var_a75) / (float)(this.var_6a0 - 7));
    }

    public final void sub_42d() {
    }

    private void sub_1ea(int var1, int var2) {
        this.var_1160++;
        int var3 = Class_410.var_a97 / 2;
        int var4 = Class_410.var_aa9 / 2;
        if (var3 < 110) {
            var3 = 110;
        }

        int var5 = 9 * (1 + (this.var_47c[this.var_639][2] < this.var_8d0 ? this.var_47c[this.var_639][2] : this.var_8d0)) + 5;
        if (var4 < var5 + 30) {
            var4 = var5 + 30;
        }

        var1 = var3 - var1;
        var2 = var4 - var2;
        this.var_252 = var1;
        this.var_2cc = var2;
        this.sub_229();
        this.var_39f = this.var_252 - (int)this.var_1b8;
        this.var_3aa = this.var_2cc - (int)this.var_1d7;
    }

    private void sub_229() {
        if (this.var_7c == null) {
            this.sub_151();
        }

        int var1 = this.var_252;
        int var2 = this.var_2cc;
        if (var1 > 0) {
            var1 = 0;
        } else if (var1 < -(this.var_7c.getWidth() - Class_410.var_a97)) {
            var1 = -(this.var_7c.getWidth() - Class_410.var_a97);
        }

        if (var2 > 0) {
            var2 = 0;
        } else if (var2 < -(this.var_7c.getHeight() - Class_410.var_aa9)) {
            var2 = -(this.var_7c.getHeight() - Class_410.var_aa9);
        }

        this.var_252 = var1;
        this.var_2cc = var2;
        if (this.var_1160 == 1) {
            this.var_1b8 = (float)this.var_252;
            this.var_1d7 = (float)this.var_2cc;
        }
    }

    public final void sub_40a() {
    }

    public final void sub_3d7() {
    }

    public final void sub_3b6() {
    }

    public final void sub_2c2() {
        if (this.var_1318) {
            boolean var1 = false;
            this.var_fb8 = Integer.MAX_VALUE;
            this.var_1318 = false;
        }
    }

    public final void sub_2f1(float var1) {
        if (this.var_9c1) {
            if (this.var_126d && this.var_12c0) {
                this.var_12c0 = false;
                this.var_126d = false;
                this.var_61.sub_285();
                this.sub_1a5();
            }

            if (this.var_e55) {
                this.var_e55 = false;
                this.sub_31a();
                this.var_61.sub_4bf();
            } else if (this.var_f96) {
                this.var_f63.sub_139(this.var_fb8);
                if (Class_780.sub_299(this.var_fb8) == -11 || Class_780.sub_299(this.var_fb8) == -5) {
                    this.var_f96 = false;
                }
            } else {
                if (this.var_c50 > 0 || this.var_bc4 > 0 || this.var_e22) {
                    this.var_dc3 += 10.0F * var1;
                    if (this.var_dc3 > 360.0F) {
                        this.var_dc3 -= 360.0F;
                    }
                }

                Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
                Class_170.sub_20d().sub_dc(Class_170.var_c1, -7);
                this.var_614 = this.var_614 + (float)this.var_671 * var1 * 9.0F;
                if (this.var_614 > 3.8F) {
                    this.var_614 = 3.8F;
                    this.var_671 = -this.var_671;
                }

                if (this.var_614 < 0.2F) {
                    this.var_614 = 0.2F;
                    this.var_671 = -this.var_671;
                }

                if (this.var_1b8 < (float)this.var_252) {
                    this.var_1b8 = this.var_1b8 + var1 * (float)this.var_39f / this.var_3ce;
                    if (this.var_1b8 >= (float)this.var_252) {
                        this.var_1b8 = (float)this.var_252;
                    }
                } else if (this.var_1b8 > (float)this.var_252) {
                    this.var_1b8 = this.var_1b8 + var1 * (float)this.var_39f / this.var_3ce;
                    if (this.var_1b8 <= (float)this.var_252) {
                        this.var_1b8 = (float)this.var_252;
                    }
                }

                if (this.var_1d7 < (float)this.var_2cc) {
                    this.var_1d7 = this.var_1d7 + var1 * (float)this.var_3aa / this.var_3ce;
                    if (this.var_1d7 > (float)this.var_2cc) {
                        this.var_1d7 = (float)this.var_2cc;
                        return;
                    }
                } else if (this.var_1d7 > (float)this.var_2cc) {
                    this.var_1d7 = this.var_1d7 + var1 * (float)this.var_3aa / this.var_3ce;
                    if (this.var_1d7 < (float)this.var_2cc) {
                        this.var_1d7 = (float)this.var_2cc;
                    }
                }
            }
        }
    }

    public final void sub_1ab(Graphics var1) {
        Class_170.sub_1b5(var1, 0, Class_410.var_aa9 - 28);
        if (this.var_f96) {
            this.var_f63.sub_109(var1, (var1.getClipWidth() - this.var_d59) / 2, (var1.getClipHeight() - this.var_d89) / 2);
        } else if (this.var_bc4 <= 0 && this.var_c50 <= 0 && !this.var_e22) {
            if (this.var_e64 && this.var_11b6 != null) {
                this.var_11b6.sub_b6(var1, this.var_ae8);
            }
        } else {
            var1.setColor(6710886);
            var1.fillRect(Class_410.var_a97 / 2 - this.var_d59 / 2, Class_410.var_aa9 / 2 - this.var_d89 / 2, this.var_d59, 20);
            if (this.var_c50 <= 0 && !this.var_e22) {
                if (this.var_bc4 > 0) {
                    int var7 = this.var_bb8[this.var_bc4 - 1];
                    String var10002 = this.var_4ed[var7];
                    var7 = this.var_bb8[this.var_bc4 - 1];
                    Class_410.var_d0
                        .sub_46a(
                            var1,
                            var10002,
                            (Class_410.var_a97 - Class_410.var_d0.sub_215(this.var_4ed[var7])) / 2,
                            Class_410.var_aa9 / 2 + this.var_d89 / 2 - 20
                        );
                }
            } else {
                int var2 = this.var_e22 ? this.var_e49 : this.var_bea[this.var_c50 - 1];
                if (this.var_e22) {
                    Class_410.var_415
                        .sub_47f(
                            var1,
                            Class_410.sub_129(125),
                            (Class_410.var_a97 - Class_410.var_415.sub_277(Class_410.sub_129(125))) / 2,
                            Class_410.var_aa9 / 2 - this.var_d89 / 2 + 2
                        );
                    if (this.var_f02 > 0) {
                        var1.setClip((Class_410.var_a97 - this.var_d59) / 2 + 2, Class_410.var_aa9 / 2 + this.var_d89 / 2 - 48 - 5 - 3, 13, 13);
                        var1.drawImage(this.var_ebe, (Class_410.var_a97 - this.var_d59) / 2 + 2, Class_410.var_aa9 / 2 + this.var_d89 / 2 - 48 - 5 - 3, 20);
                        var1.setClip((Class_410.var_a97 + this.var_d59) / 2 - 2 - 13, Class_410.var_aa9 / 2 + this.var_d89 / 2 - 48 - 5 - 3, 13, 13);
                        var1.drawImage(
                            this.var_ebe, (Class_410.var_a97 + this.var_d59) / 2 - 2 - 13 - 13, Class_410.var_aa9 / 2 + this.var_d89 / 2 - 48 - 5 - 3, 20
                        );
                        var1.setClip(0, 0, Class_410.var_a97, Class_410.var_aa9);
                    }
                }

                String var3 = Class_6af.var_ee9.sub_d3(var2);
                Class_410.var_415
                    .sub_46a(var1, var3, (Class_410.var_a97 - Class_410.var_415.sub_215(var3)) / 2, Class_410.var_aa9 / 2 + this.var_d89 / 2 - 48 - 10);

                for (int var6 = 0; var6 < 4; var6++) {
                    Class_410.var_39e
                        .sub_47f(
                            var1,
                            Class_410.sub_129(var6 + 127),
                            -2 + Class_410.var_a97 / 2 - Class_410.var_37c.sub_277(Class_410.sub_129(var6 + 127)),
                            Class_410.var_aa9 / 2 + this.var_d89 / 2 - 48 + 8 + var6 * 8
                        );

                    for (int var4 = 1; var4 <= Class_6af.var_ee9.sub_20a(var2, var6); var4++) {
                        var1.setColor(255, (6 - var4 << 8) / 6, 0);
                        var1.fillRect(5 + Class_410.var_a97 / 2 + var4 * 7, Class_410.var_aa9 / 2 + this.var_d89 / 2 - 48 + 8 + var6 * 8 + 2, 4, 4);
                        var1.setColor(127, (6 - var4 << 7) / 6, 0);
                        var1.drawRect(5 + Class_410.var_a97 / 2 + var4 * 7, Class_410.var_aa9 / 2 + this.var_d89 / 2 - 48 + 8 + var6 * 8 + 2, 4, 4);
                    }
                }
            }

            var1.setColor(11184810);
            var1.drawRect(Class_410.var_a97 / 2 - this.var_d59 / 2, Class_410.var_aa9 / 2 - this.var_d89 / 2, this.var_d59, this.var_d89);
            short var5 = 139;
            if (this.var_c50 == 0 && this.var_bc4 > 0 && this.var_5ce[this.var_bb8[this.var_bc4 - 1]]) {
                var5 = 188;
            }

            if (this.var_c50 > 0 || this.var_bc4 > 0) {
                Class_410.var_d0
                    .sub_47f(
                        var1,
                        Class_410.sub_129(var5),
                        (Class_410.var_a97 - Class_410.var_d0.sub_277(Class_410.sub_129(var5))) / 2,
                        Class_410.var_aa9 / 2 - this.var_d89 / 2 + 7
                    );
            }
        }
    }

    public final void sub_17e(Graphics var1) {
        if (this.var_9c1 && this.var_809 >= 3) {
            this.sub_229();
            this.var_a22 = true;
            if (var1.getClipWidth() > this.var_7c.getWidth() || var1.getClipHeight() > this.var_7c.getHeight()) {
                var1.setColor(0);
                var1.fillRect(0, 0, var1.getClipWidth(), var1.getClipHeight());
                if (var1.getClipWidth() > this.var_7c.getWidth()) {
                    this.var_1b8 = (float)(-(this.var_7c.getWidth() - var1.getClipWidth()) / 2);
                }

                if (var1.getClipHeight() > this.var_7c.getHeight()) {
                    this.var_1d7 = (float)(-(this.var_7c.getHeight() - var1.getClipHeight()) / 2);
                }
            }

            if (this.var_7c != null) {
                var1.drawImage(this.var_7c, (int)this.var_1b8, (int)this.var_1d7, 20);
            }

            for (int var2 = 0; var2 < this.var_47c.length; var2++) {
                if (this.var_47c[var2][2] >= 0
                    && (this.var_e55 || this.var_1b8 != (float)this.var_252 || this.var_1d7 != (float)this.var_2cc || var2 != this.var_639)) {
                    if (!this.var_5ce[var2]) {
                        if (this.var_af != null) {
                            var1.setClip((int)this.var_1b8 + this.var_47c[var2][0] - 15, (int)this.var_1d7 + this.var_47c[var2][1] - 16, 29, 29);
                            var1.drawImage(
                                this.var_af,
                                (int)this.var_1b8
                                    + this.var_47c[var2][0]
                                    - 15
                                    - (this.var_47c[var2][3] > 0 ? 4 : 0) * 29
                                    - (var2 == this.var_639 ? 29 * (int)this.var_614 : 0),
                                (int)this.var_1d7 + this.var_47c[var2][1] - 15,
                                20
                            );
                        }
                    } else if (this.var_c0 != null) {
                        var1.setClip((int)this.var_1b8 + this.var_47c[var2][0] - 13, (int)this.var_1d7 + this.var_47c[var2][1] - 17, 26, 33);
                        var1.drawImage(
                            this.var_c0,
                            (int)this.var_1b8
                                + this.var_47c[var2][0]
                                - 13
                                - (this.var_47c[var2][3] > 0 ? 4 : 0) * 26
                                - (var2 == this.var_639 ? 26 * (int)this.var_614 : 0),
                            (int)this.var_1d7 + this.var_47c[var2][1] - 17,
                            20
                        );
                    }
                }
            }

            for (int var10 = 0; var10 < this.var_47c.length; var10++) {
                if (this.var_47c[var10][2] >= 0 && !this.var_e55 && var10 == this.var_639) {
                    int var3 = (24 - this.var_81c.sub_54e()) / 2;
                    int var4;
                    if (this.var_5ce[var10]) {
                        var4 = 80;
                    } else {
                        var4 = 24 * (1 + (this.var_47c[var10][2] < this.var_8d0 ? this.var_47c[var10][2] : this.var_8d0));
                    }

                    byte var5 = 0;
                    int var6 = 0;
                    if ((int)this.var_1b8 + this.var_47c[var10][0] + 115 > Class_410.var_a97) {
                        var5 = -115;
                    }

                    if ((int)this.var_1d7 + this.var_47c[var10][1] + var4 > Class_410.var_aa9) {
                        var6 = -var4;
                    }

                    var1.setClip((int)this.var_1b8 + this.var_47c[var10][0] + var5, (int)this.var_1d7 + this.var_47c[var10][1] + var6, 118, var4 + 3);
                    var1.setColor(0);
                    var1.fillRect((int)this.var_1b8 + this.var_47c[var10][0] + var5 + 2, (int)this.var_1d7 + this.var_47c[var10][1] + var6 + 2, 115, var4);
                    if (this.var_81c != null) {
                        if (this.var_5ce[var10]) {
                            var1.setColor(11141120);
                            var1.fillRect((int)this.var_1b8 + this.var_47c[var10][0] + var5, (int)this.var_1d7 + this.var_47c[var10][1] + var6, 115, 24);
                            Class_410.var_39e
                                .sub_47f(
                                    var1,
                                    Class_410.sub_129(192),
                                    (int)this.var_1b8
                                        + this.var_47c[var10][0]
                                        + 115
                                        - this.var_81c.sub_277(Class_410.sub_129(192))
                                        - 5
                                        + var5
                                        + (var6 == 0 ? var5 / 10 : var5 / 20)
                                        - 1,
                                    (int)this.var_1d7 + this.var_47c[var10][1] + 1 + var6 - 1 + var3
                                );
                        } else {
                            var1.setColor(8947848);
                            var1.fillRect((int)this.var_1b8 + this.var_47c[var10][0] + var5, (int)this.var_1d7 + this.var_47c[var10][1] + var6, 115, 24);
                            this.var_81c
                                .sub_46a(
                                    var1,
                                    this.var_4ed[var10],
                                    (int)this.var_1b8
                                        + this.var_47c[var10][0]
                                        + 115
                                        - this.var_81c.sub_215(this.var_4ed[var10])
                                        - 2
                                        + var5
                                        + (var6 == 0 ? var5 / 10 : var5 / 20)
                                        - 1,
                                    (int)this.var_1d7 + this.var_47c[var10][1] + 1 + var6 - 1 + var3
                                );
                        }
                    }

                    var1.setColor(14540253);
                    var1.fillRect((int)this.var_1b8 + this.var_47c[var10][0] + var5, (int)this.var_1d7 + this.var_47c[var10][1] + var6 + 24, 115, var4 - 24);
                    if (this.var_5ce[var10]) {
                        byte[] var13 = Class_410.sub_129(194);
                        this.var_81c
                            .sub_47f(
                                var1,
                                var13,
                                (int)this.var_1b8 + this.var_47c[var10][0] + 10 + var5 - 1,
                                (int)this.var_1d7 + this.var_47c[var10][1] + 24 + 2 + var6 + var3
                            );
                        int var7;
                        if ((var7 = -this.var_6d5[this.var_89a[var10][0]][3] == 1 ? 0 : -this.var_6d5[this.var_89a[var10][0]][3]) == 5) {
                            var7 = 1;
                        }

                        if (var7 == 7) {
                            var7 = 5;
                        }

                        String var8 = this.sub_2a9(var7);
                        var4 = this.var_81c.sub_215(var8);
                        this.var_81c
                            .sub_46a(
                                var1,
                                var8,
                                (int)this.var_1b8 + this.var_47c[var10][0] + 115 - var4 - 7 + var5 - 1,
                                (int)this.var_1d7 + this.var_47c[var10][1] + 48 + 1 + var6 + var3
                            );
                    } else {
                        for (int var15 = 0; var15 < this.var_47c[var10][2]; var15++) {
                            if (var15 == this.var_8e6) {
                                var1.setColor(11184810);
                                var1.fillRect(
                                    (int)this.var_1b8 + this.var_47c[var10][0] + var5 + 1,
                                    (int)this.var_1d7 + this.var_47c[var10][1] + var6 + 24 * (var15 + 1) + 1,
                                    113,
                                    22
                                );
                            }

                            byte[] var16 = this.sub_11d(this.var_6d5[this.var_89a[var10][var15]][0]);
                            if (this.var_81c != null && this.var_838 != null) {
                                int var17 = this.var_81c.sub_277(var16);
                                (!this.var_6f9[this.var_89a[var10][var15]] ? this.var_81c : this.var_838)
                                    .sub_47f(
                                        var1,
                                        var16,
                                        (int)this.var_1b8 + this.var_47c[var10][0] + 115 - var17 - 2 + var5 - 1,
                                        (int)this.var_1d7 + this.var_47c[var10][1] + 24 * (var15 + 1) + 1 + var6 - 1 + var3
                                    );
                            }
                        }
                    }

                    if (!this.var_5ce[var10]) {
                        if (this.var_af != null) {
                            var1.setClip((int)this.var_1b8 + this.var_47c[var10][0] - 15, (int)this.var_1d7 + this.var_47c[var10][1] - 16, 29, 29);
                            var1.drawImage(
                                this.var_af,
                                (int)this.var_1b8
                                    + this.var_47c[var10][0]
                                    - 15
                                    - (this.var_47c[var10][3] > 0 ? 4 : 0) * 29
                                    - (var10 == this.var_639 ? 29 * (int)this.var_614 : 0),
                                (int)this.var_1d7 + this.var_47c[var10][1] - 15,
                                20
                            );
                        }
                    } else if (this.var_c0 != null) {
                        var1.setClip((int)this.var_1b8 + this.var_47c[var10][0] - 13, (int)this.var_1d7 + this.var_47c[var10][1] - 17, 26, 33);
                        var1.drawImage(
                            this.var_c0,
                            (int)this.var_1b8
                                + this.var_47c[var10][0]
                                - 13
                                - (this.var_47c[var10][3] > 0 ? 4 : 0) * 26
                                - (var10 == this.var_639 ? 26 * (int)this.var_614 : 0),
                            (int)this.var_1d7 + this.var_47c[var10][1] - 17,
                            20
                        );
                    }
                }
            }

            var1.setClip(0, 0, Class_410.var_a97, Class_410.var_aa9);
            int var12 = Class_410.var_d0.sub_54e() + 6;
            Class_410.sub_2cf(var1, 0, 0, var1.getClipWidth(), var12, 10066329, 6710886, true);
            var1.setColor(10066329);
            var1.drawLine(0, var12, var1.getClipWidth(), var12);
            Class_410.var_d0.sub_47f(var1, Class_410.sub_129(70), 5, 3);
            Class_410.sub_2cf(var1, var1.getClipWidth() - var12 * 3, 0, var12 * 3, var12, 16777215, 11184810, true);
            String var9 = this.var_a75 + "%";
            Class_410.var_2a6
                .sub_46a(var1, var9, var1.getClipWidth() - (var12 * 3 + Class_410.var_2a6.sub_215(var9)) / 2, (var12 - Class_410.var_2a6.sub_54e()) / 2);
            this.var_a22 = false;
        }
    }

    protected String sub_2a9(int var1) {
        return Class_6af.var_ee9.sub_d3(var1);
    }

    protected byte[] sub_11d(int var1) {
        return Class_410.sub_129(var1 + 202);
    }

    private void sub_2a3() {
        int var1 = this.var_e49;

        do {
            var1 = (var1 + 1) % this.var_b09;
        } while (!this.sub_bb(var1));

        this.var_e49 = var1;
    }

    public void sub_1a5() {
        this.var_61.sub_81e();
    }

    protected final void sub_1ef(int var1) {
        if (this.var_9c1) {
            if (this.var_126d) {
                if (Class_780.sub_299(var1) == -11) {
                    Class_1164.sub_e6(false);
                    this.var_126d = false;
                } else {
                    if (Class_410.sub_18b(var1) == -5 || Class_410.sub_18b(var1) == -6 || Class_410.sub_1e4(var1) == 8) {
                        Class_1164.sub_e6(false);
                        Class_14e6.sub_a89();
                        this.var_126d = false;
                    }
                }
            } else if (this.var_f96) {
                this.var_fb8 = var1;
            } else if (this.var_c50 > 0) {
                this.var_c50--;
            } else if (this.var_bc4 > 0) {
                this.var_bc4--;
                this.var_c98 = null;
            } else if (this.var_e22) {
                if (Class_780.sub_299(var1) != -3) {
                    if (Class_780.sub_299(var1) == -4) {
                        this.sub_2a3();
                    } else if (Class_780.sub_299(var1) == -11) {
                        this.var_e22 = false;
                    } else {
                        if (Class_780.sub_299(var1) == -5) {
                            this.var_e55 = true;
                            this.var_e22 = false;
                            this.var_e64 = false;
                        }
                    }
                } else {
                    Class_15e0 var6 = this;
                    int var8 = this.var_e49;

                    do {
                        var8 = (var8 - 1 + Class_654.var_b.length) % Class_654.var_b.length;
                    } while (!var6.sub_bb(var8));

                    var6.var_e49 = var8;
                }
            } else if (this.var_e64) {
                if (Class_780.sub_299(var1) == -11) {
                    this.var_e64 = false;
                } else {
                    if (Class_780.sub_299(var1) == -5) {
                        if (this.var_5ce[this.var_639] || this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][0] == 6 || this.sub_24e()) {
                            this.var_e55 = true;
                            this.var_e64 = false;
                            return;
                        }

                        this.var_e22 = true;
                    }
                }
            } else if (Class_780.sub_299(var1) == -3) {
                var1 = -1;
                int var7 = 0;

                for (int var9 = 0; var9 < this.var_47c.length; var9++) {
                    if (var9 != this.var_639
                        && this.var_47c[var9][2] >= 0
                        && this.var_47c[var9][0] > var7
                        && this.var_47c[var9][0] < this.var_47c[this.var_639][0]) {
                        var1 = var9;
                        var7 = this.var_47c[var9][0];
                    }
                }

                if (var1 >= 0) {
                    this.var_639 = var1;
                    this.var_614 = 0.0F;
                    this.var_8e6 = 0;
                    this.sub_1ea(this.var_47c[this.var_639][0], this.var_47c[this.var_639][1]);
                }
            } else if (Class_780.sub_299(var1) == -4) {
                var1 = -1;
                int var2 = 1000;

                for (int var3 = 0; var3 < this.var_47c.length; var3++) {
                    if (var3 != this.var_639
                        && this.var_47c[var3][2] >= 0
                        && this.var_47c[var3][0] < var2
                        && this.var_47c[var3][0] > this.var_47c[this.var_639][0]) {
                        var1 = var3;
                        var2 = this.var_47c[var3][0];
                    }
                }

                if (var1 >= 0) {
                    this.var_639 = var1;
                    this.var_614 = 0.0F;
                    this.var_8e6 = 0;
                    this.sub_1ea(this.var_47c[this.var_639][0], this.var_47c[this.var_639][1]);
                }
            } else if (Class_780.sub_299(var1) == -1) {
                this.var_8e6 = (this.var_8e6 - 1 + this.var_47c[this.var_639][2]) % this.var_47c[this.var_639][2];
            } else if (Class_780.sub_299(var1) == -2) {
                this.var_8e6 = (this.var_8e6 + 1) % this.var_47c[this.var_639][2];
            } else if (Class_780.sub_299(var1) == -11) {
                this.sub_1a5();
            } else {
                if (Class_780.sub_299(var1) == -5 && !this.var_e64) {
                    this.sub_2ea();
                }
            }
        }
    }

    private void sub_2ea() {
        this.var_e49 = -10;
        this.sub_31a();

        try {
            if (Class_14d3.var_685 == 0) {
                this.var_11b6 = new Class_148b();
            } else if (Class_14d3.var_685 == 1) {
                this.var_11b6 = new Class_14d3();
            } else if (Class_14d3.var_685 == 2) {
                this.var_11b6 = new Class_19b4();
            } else if (Class_14d3.var_685 == 3) {
                this.var_11b6 = new Class_c7f();
            } else if (Class_14d3.var_685 == 4) {
                this.var_11b6 = new Class_93();
            } else if (Class_14d3.var_685 == 5) {
                this.var_11b6 = new Class_a94();
            } else if (Class_14d3.var_685 == 6) {
                this.var_11b6 = new Class_da5();
            }

            this.var_11b6.sub_36();
            this.var_e49 = Class_14d3.var_723;
            if (!this.var_5ce[this.var_639] && !this.sub_bb(this.var_e49) && !this.sub_24e()) {
                this.sub_2a3();
            }

            String var2 = "/levels/" + this.var_52e[this.var_639];
            this.var_ae8 = Class_14d3.sub_453(var2, "/images/ts.png", false);
        } catch (IOException var3) {
            var3.printStackTrace();
        }

        this.var_e64 = true;
    }

    protected boolean sub_24e() {
        return false;
    }

    private void sub_31a() {
        if (this.var_639 == 15) {
            this.var_e49 = 4;
            this.var_52e[this.var_639] = "8a.map";
        }

        Class_14d3.var_723 = this.var_e49;
        Class_14d3.var_775 = this.var_52e[this.var_639];
        Class_14d3.var_685 = this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][0];
        Class_14d3.var_69c = this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][4];
        Class_14d3.var_9bc = this.var_92e + ".001";
        Class_14d3.var_9e5 = false;
        Class_14d3.var_8cb = this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][5];
        Class_14d3.var_8dd = this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][6];
    }

    protected final void sub_314(int var1) {
        this.var_fb8 = Integer.MAX_VALUE;
    }

    public final int sub_372() {
        return this.var_435;
    }

    public final String sub_3b0(int var1) {
        return this.var_52e[var1];
    }

    public final String sub_3f4(int var1) {
        return this.var_4ed[var1];
    }

    public final int sub_444(int var1) {
        return this.var_5ad[var1];
    }

    public final boolean sub_45a(int var1, int var2) {
        var2 = var2;
        byte var3 = 1;

        for (int var4 = 0; var4 < var2; var4++) {
            var3 <<= 1;
        }

        return (this.var_54d[var1] & var3) > 0;
    }

    public final boolean sub_494(int var1) {
        return this.var_47c[var1][2] >= 0;
    }

    private void sub_4bb() {
        RecordStore var1 = null;
        ByteArrayOutputStream var2 = new ByteArrayOutputStream();
        DataOutputStream var3 = new DataOutputStream(var2);
        byte[] var4 = null;

        try {
            var1 = RecordStore.openRecordStore(this.var_969, true, 0, false);
            var3.writeInt(this.var_7f1);

            for (int var5 = 0; var5 < this.var_6a0; var5++) {
                var3.writeBoolean(this.var_6f9[var5]);
            }

            for (int var34 = 0; var34 < this.var_6a0; var34++) {
                var3.writeInt(this.var_6d5[var34][5]);
            }

            for (int var35 = 0; var35 < this.var_6a0; var35++) {
                var3.writeInt(this.var_6d5[var35][6]);
            }

            for (int var36 = 0; var36 < this.var_6a0; var36++) {
                var3.writeBoolean(this.var_759[var36]);
            }

            for (int var37 = 0; var37 < this.var_6a0; var37++) {
                var3.writeInt(this.var_6d5[var37][7]);
            }

            var4 = Class_e06.sub_606(var2.toByteArray());
            var1.setRecord(1, var4, 0, var4.length);
            return;
        } catch (InvalidRecordIDException var30) {
            try {
                var1.addRecord(var4, 0, var4.length);
            } catch (RecordStoreException var29) {
            }
        } catch (RecordStoreException var31) {
            return;
        } catch (IOException var32) {
            return;
        } finally {
            try {
                if (var1 != null) {
                    var1.closeRecordStore();
                }

                var3.close();
            } catch (RecordStoreNotOpenException var26) {
                var26.printStackTrace();
            } catch (RecordStoreException var27) {
                var27.printStackTrace();
            } catch (IOException var28) {
                var28.printStackTrace();
            }
        }
    }

    // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private void sub_505() {
        RecordStore var1 = null;
        DataInputStream var3 = null;
        boolean var20 = false /* VF: Semaphore variable */;

        label236: {
            label235: {
                try {
                    var20 = true;
                    byte[] var2 = Class_e06.sub_621((var1 = RecordStore.openRecordStore(this.var_969, false, 0, false)).getRecord(1));
                    ByteArrayInputStream var36 = new ByteArrayInputStream(var2);
                    var3 = new DataInputStream(var36);
                    this.var_7f1 = var3.readInt();

                    for (int var37 = 0; var37 < this.var_6a0; var37++) {
                        this.var_6f9[var37] = var3.readBoolean();
                    }

                    for (int var38 = 0; var38 < this.var_6a0; var38++) {
                        this.var_6d5[var38][5] = var3.readInt();
                    }

                    for (int var39 = 0; var39 < this.var_6a0; var39++) {
                        this.var_6d5[var39][6] = var3.readInt();
                    }

                    for (int var40 = 0; var40 < this.var_6a0; var40++) {
                        this.var_759[var40] = var3.readBoolean();
                    }

                    for (int var41 = 0; var41 < this.var_6a0; var41++) {
                        this.var_6d5[var41][7] = var3.readInt();
                    }

                    for (int var42 = 0; var42 < this.var_6a0; var42++) {
                        if (this.var_6f9[var42] && this.var_6d5[var42][3] < 0) {
                            int var4;
                            if ((var4 = -this.var_6d5[var42][3]) == 1) {
                                var4 = 0;
                            }

                            if (var4 == 5) {
                                var4 = 1;
                            }

                            if (var4 == 7) {
                                var4 = 5;
                            }

                            this.var_1215[var4] = true;
                        }
                    }

                    var20 = false;
                    break label236;
                } catch (RecordStoreException var33) {
                    this.sub_4bb();
                    var20 = false;
                } catch (IOException var34) {
                    var20 = false;
                    break label235;
                } finally {
                    if (var20) {
                        try {
                            if (var1 != null) {
                                var1.closeRecordStore();
                            }

                            if (var3 != null) {
                                var3.close();
                            }
                        } catch (RecordStoreNotOpenException var21) {
                            var21.printStackTrace();
                        } catch (RecordStoreException var22) {
                            var22.printStackTrace();
                        } catch (IOException var23) {
                            var23.printStackTrace();
                        }
                    }
                }

                try {
                    if (var1 != null) {
                        var1.closeRecordStore();
                    }

                    if (var3 != null) {
                        var3.close();
                    }

                    return;
                } catch (RecordStoreNotOpenException var27) {
                    var27.printStackTrace();
                    return;
                } catch (RecordStoreException var28) {
                    var28.printStackTrace();
                    return;
                } catch (IOException var29) {
                    var29.printStackTrace();
                    return;
                }
            }

            try {
                if (var1 != null) {
                    var1.closeRecordStore();
                }

                if (var3 != null) {
                    var3.close();
                }

                return;
            } catch (RecordStoreNotOpenException var24) {
                var24.printStackTrace();
                return;
            } catch (RecordStoreException var25) {
                var25.printStackTrace();
                return;
            } catch (IOException var26) {
                var26.printStackTrace();
                return;
            }
        }

        try {
            if (var1 != null) {
                var1.closeRecordStore();
            }

            var3.close();
        } catch (RecordStoreNotOpenException var30) {
            var30.printStackTrace();
        } catch (RecordStoreException var31) {
            var31.printStackTrace();
        } catch (IOException var32) {
            var32.printStackTrace();
        }
    }

    public final int sub_568(Class_14d3 var1) {
        byte var2 = 0;
        int var3 = this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][5];
        int var4 = this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][6];
        this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][5] = var1.sub_32c(this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][5]);
        this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][6] = var1.sub_380(this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][6]);
        if (var3 != this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][5] || var4 != this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][6]) {
            this.var_759[this.var_89a[this.var_639][this.var_8e6]] = false;
        }

        if (!this.var_6f9[this.var_89a[this.var_639][this.var_8e6]] && var1.sub_255()) {
            if (this.var_5ce[this.var_639]) {
                this.sub_52();
            } else {
                this.var_7f1 = this.var_7f1 + this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][3];
            }

            this.var_6f9[this.var_89a[this.var_639][this.var_8e6]] = true;
            this.var_8e6 = 0;
        }

        this.sub_1a1(true);
        this.sub_4bb();
        Class_2b1.sub_279();
        if (var1.sub_255()) {
            this.var_1160 = 0;
            this.sub_dd();
            if (this.var_7f1 == 4 && !this.sub_bb(0)) {
                var2 = -1;
            } else if (this.var_7f1 == 9 && !this.sub_bb(2)) {
                var2 = -2;
            } else if (this.var_7f1 == 18 && !this.sub_bb(3)) {
                var2 = -3;
            } else if (this.var_7f1 == 6 && !this.sub_bb(5)) {
                var2 = -4;
            } else if (this.var_7f1 == 22 && !this.sub_bb(6)) {
                var2 = -5;
            } else if (this.var_7f1 == 27 && !this.sub_bb(4)) {
                return 44;
            }
        }

        return var2;
    }

    protected void sub_52() {
        int var1;
        if ((var1 = -this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][3]) == 1) {
            var1 = 0;
        }

        if (var1 == 5) {
            var1 = 1;
            this.var_7f1++;
        }

        if (var1 == 7) {
            var1 = 5;
        }

        if (!this.sub_bb(var1) || var1 == 1) {
            this.sub_12c(var1);
            this.var_1215[var1] = true;
        }
    }

    public final void sub_e8() {
        if (!this.var_f96 && (this.var_bc4 > 0 || this.var_c50 > 0 || this.var_e22)) {
            this.var_61
                .sub_11()
                .sub_237()
                .setViewport(Class_410.var_a97 / 2 - this.var_d59 / 2, Class_410.var_aa9 / 2 - this.var_d89 / 2, this.var_d59, this.var_d89);
            this.var_61.sub_11().sub_49(this.var_d59, this.var_d89);
            Class_6af.var_146.setColor(0);
            this.var_61.sub_11().sub_d1(Class_6af.var_146);
            if (this.var_c50 > 0 || this.var_e22) {
                Class_6af.var_179.setIdentity();
                Class_6af.var_179.postTranslate(0.0F, 0.2F, -2.5F);
                Class_6af.var_179.postRotate(180.0F, 0.0F, 1.0F, 0.0F);
                Class_6af.var_179.postRotate(60.0F, 1.0F, 0.0F, 0.0F);
                Class_6af.var_179.postRotate(this.var_dc3, 0.0F, 0.0F, 1.0F);
                int var6 = this.var_e22 ? this.var_e49 : this.var_bea[this.var_c50 - 1];
                this.var_61.sub_11().sub_198(Class_6af.var_ee9.sub_b2(var6, this.var_dc3).sub_16c(), Class_6af.var_179);
            } else if (this.var_bc4 > 0) {
                if (this.var_c98 == null) {
                    int var2 = this.var_bb8[this.var_bc4 - 1];
                    Class_15e0 var1 = this;

                    try {
                        String var3 = "/images/tc.png";

                        for (int var4 = 0; var4 < 5; var4++) {
                            if (var1.sub_45a(var2, var4)) {
                                if (var4 == 0 || var4 == 1) {
                                    var3 = "/images/tc.png";
                                } else if (var4 == 2) {
                                    var3 = "/images/tsn.png";
                                } else if (var4 == 3) {
                                    var3 = "/images/td.png";
                                } else if (var4 == 4) {
                                    var3 = "/images/tf.png";
                                }
                                break;
                            }
                        }

                        var1.var_c98 = new Class_1253(Class_14d3.sub_453("/levels/" + var1.var_52e[var2], var3, true));
                    } catch (IOException var5) {
                    }
                }

                Class_6af.var_179.setIdentity();
                Class_6af.var_179.postTranslate(0.0F, 1.0F, -2.5F);
                Class_6af.var_179.postRotate(-45.0F, 1.0F, 0.0F, 0.0F);
                Class_6af.var_179.postRotate(this.var_dc3, 0.0F, 0.0F, 1.0F);
                Class_6af.var_179.postScale(0.6F, 0.6F, 0.6F);
                this.var_c98.sub_145(this.var_61.sub_11(), Class_6af.var_179);
            }

            this.var_61.sub_11().sub_237().setViewport(0, 0, Class_410.var_a97, Class_410.var_aa9);
        } else {
            this.var_61.sub_11().sub_237().setViewport(0, 0, 1, 1);
            this.var_61.sub_11().sub_d1(Class_6af.var_146);
            this.var_61.sub_11().sub_237().setViewport(0, 0, Class_410.var_a97, Class_410.var_aa9);
            this.var_61.sub_11().sub_49(Class_410.var_a97, Class_410.var_aa9);
        }
    }

    public final float sub_5b2() {
        return this.var_1b8;
    }

    public final float sub_5f2() {
        return this.var_1d7;
    }

    public final int sub_613() {
        return this.var_7c.getWidth();
    }

    public final int sub_61d() {
        return this.var_7c.getHeight();
    }

    public final void sub_62d() {
        this.var_7f1 = 0;

        for (int var1 = 0; var1 < this.var_6a0; var1++) {
            this.var_6f9[var1] = false;
        }

        for (int var2 = 0; var2 < this.var_6a0; var2++) {
            this.var_6d5[var2][5] = 0;
        }

        for (int var3 = 0; var3 < this.var_6a0; var3++) {
            this.var_6d5[var3][6] = 0;
        }

        this.sub_1a1(false);
        this.var_1160 = 0;
        this.sub_dd();
        this.sub_4bb();
    }

    public final void sub_65e() {
        RecordStore var1 = null;
        byte[] var2 = null;
        ByteArrayOutputStream var3 = new ByteArrayOutputStream();
        DataOutputStream var4 = new DataOutputStream(var3);

        try {
            try {
                var4.writeByte(111);
                var4.writeUTF(Class_2b1.sub_342());
                var2 = Class_1977.sub_107(var_1074, true, Class_e06.sub_606(var3.toByteArray()));
                var4.close();
                var3.close();
                ByteArrayInputStream var19 = new ByteArrayInputStream(var2);
                DataInputStream var20;
                if (Class_2b1.sub_dbb(var20 = new DataInputStream(var19)).compareTo("OK") != 0) {
                    Class_1164.sub_52d(15);
                    return;
                }

                if (Class_2b1.sub_342().length() == 0) {
                    Class_2b1.sub_3a1(Class_2b1.sub_dbb(var20));
                    Class_2b1.sub_279();
                }

                if (var20.readByte() != 0) {
                    Class_1164.sub_52d(28);
                    return;
                }

                var2 = new byte[var20.readInt()];
                var20.read(var2);
                (var1 = RecordStore.openRecordStore(this.var_969, true, 0, false)).setRecord(1, var2, 0, var2.length);

                try {
                    if (var1 != null) {
                        var1.closeRecordStore();
                    }
                } catch (RecordStoreNotOpenException var13) {
                    var13.printStackTrace();
                } catch (RecordStoreException var14) {
                    var14.printStackTrace();
                }

                this.sub_505();
                this.sub_1a1(false);
                this.var_1160 = 0;
                this.sub_dd();
                Class_2b1.sub_201();
                this.var_61.sub_9ff();
                Class_1164.sub_52d(29);
            } catch (InvalidRecordIDException var15) {
                try {
                    var1.addRecord(var2, 0, var2.length);
                } catch (RecordStoreException var12) {
                    return;
                }
            } catch (RecordStoreException var16) {
                Class_1164.sub_52d(15);
                return;
            } catch (IOException var17) {
                Class_1164.sub_52d(15);
                return;
            }
        } finally {
            ;
        }
    }

    public final void sub_67a() {
        RecordStore var1 = null;
        ByteArrayOutputStream var2 = new ByteArrayOutputStream();
        DataOutputStream var3 = new DataOutputStream(var2);

        try {
            byte[] var4 = (var1 = RecordStore.openRecordStore(this.var_969, false, 0, false)).getRecord(1);
            var3.writeByte(111);
            var3.writeUTF(Class_2b1.sub_342());
            var3.writeInt(var4.length);
            var3.write(var4);
            var4 = Class_1977.sub_107(var_1017, true, Class_e06.sub_606(var2.toByteArray()));
            ByteArrayInputStream var29 = new ByteArrayInputStream(var4);
            DataInputStream var30;
            if (Class_2b1.sub_dbb(var30 = new DataInputStream(var29)).compareTo("OK") != 0) {
                Class_1164.sub_52d(15);
                return;
            }

            if (Class_2b1.sub_342().length() == 0) {
                Class_2b1.sub_3a1(Class_2b1.sub_dbb(var30));
                Class_2b1.sub_279();
            }

            if (var30.readByte() == 0) {
                Class_1164.sub_52d(27);
            } else {
                Class_1164.sub_52d(16);
            }
        } catch (RecordStoreException var26) {
            Class_1164.sub_52d(15);
            return;
        } catch (IOException var27) {
            Class_1164.sub_52d(15);
            return;
        } finally {
            try {
                if (var1 != null) {
                    var1.closeRecordStore();
                }

                var3.close();
            } catch (RecordStoreNotOpenException var23) {
                var23.printStackTrace();
            } catch (RecordStoreException var24) {
                var24.printStackTrace();
            } catch (IOException var25) {
                var25.printStackTrace();
            }
        }
    }

    public final boolean sub_6fa(int var1, int var2) {
        this.var_13e8 = var1;
        this.var_142a = var2;
        return false;
    }

    public final void sub_762(int var1, int var2) {
        if (this.var_13be) {
            this.var_1333 = -1;
            this.var_135a = -1;
            this.var_13be = false;
        } else if (super.sub_6fa(var1, var2)) {
            this.var_1318 = true;
        } else if (this.var_f96) {
            this.var_1318 = this.var_f63.sub_28c(var1 - (Class_410.var_a97 - this.var_d59) / 2, var2 - (Class_410.var_aa9 - this.var_d89) / 2);
        } else if (this.var_bc4 <= 0 && this.var_c50 <= 0) {
            if (this.var_e22) {
                if (var1 >= (Class_410.var_a97 - this.var_d59) / 2 + 2 - 3 - 10
                    && var1 <= (Class_410.var_a97 - this.var_d59) / 2 + 2 + 13 + 6 + 10
                    && var2 >= Class_410.var_aa9 / 2 + this.var_d89 / 2 - 56 - 3 - 10
                    && var2 <= Class_410.var_aa9 / 2 + this.var_d89 / 2 - 43 + 6 + 10) {
                    KORa.sub_178();
                    this.sub_1ef(Class_410.sub_352());
                    this.var_1318 = true;
                } else if (var1 >= (Class_410.var_a97 + this.var_d59) / 2 - 2 - 13 - 3 - 10
                    && var1 <= (Class_410.var_a97 + this.var_d59) / 2 - 2 + 6 + 10
                    && var2 >= Class_410.var_aa9 / 2 + this.var_d89 / 2 - 56 - 3 - 10
                    && var2 <= Class_410.var_aa9 / 2 + this.var_d89 / 2 - 43 + 6 + 10) {
                    KORa.sub_178();
                    this.sub_1ef(Class_410.sub_39a());
                    this.var_1318 = true;
                } else if (var1 >= (Class_410.var_a97 - this.var_d59) / 2
                    && var1 <= (Class_410.var_a97 + this.var_d59) / 2
                    && var2 >= (Class_410.var_aa9 - this.var_d89) / 2
                    && var2 <= (Class_410.var_aa9 + this.var_d89) / 2) {
                    KORa.sub_178();
                    this.var_e55 = true;
                    this.var_e22 = false;
                    this.var_e64 = false;
                } else {
                    this.var_e22 = false;
                }
            } else if (this.var_e64) {
                int var9;
                if ((var9 = 14 + this.var_ae8.getHeight() + 5) < 120) {
                    var9 = 120;
                }

                int var10 = (Class_410.var_a97 - 228) / 2;
                int var12 = (Class_410.var_aa9 - var9) / 2;
                if (var1 >= var10 && var1 <= var10 + 228 && var2 >= var12 && var2 <= var12 + var9) {
                    if (!this.var_5ce[this.var_639] && this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][0] != 6 && !this.sub_24e()) {
                        this.var_e22 = true;
                    } else {
                        this.var_e55 = true;
                        this.var_e64 = false;
                    }

                    KORa.sub_178();
                } else {
                    this.var_e64 = false;
                }
            } else {
                for (int var3 = 0; var3 < this.var_47c.length; var3++) {
                    if (this.var_47c[var3][2] >= 0 && !this.var_e55 && var3 == this.var_639) {
                        byte var4 = 15;
                        if (Class_2b1.sub_4fe()) {
                            var4 = 30;
                        }

                        int var5;
                        if (this.var_5ce[var3]) {
                            var5 = var4 * 30 / 9;
                        } else {
                            var5 = var4 * (1 + (this.var_47c[var3][2] < this.var_8d0 ? this.var_47c[var3][2] : this.var_8d0));
                        }

                        short var6 = 0;
                        int var7 = 0;
                        if ((int)this.var_1b8 + this.var_47c[var3][0] + 145 > Class_410.var_a97) {
                            var6 = -145;
                        }

                        if ((int)this.var_1d7 + this.var_47c[var3][1] + var5 > Class_410.var_aa9) {
                            var7 = -var5;
                        }

                        if (this.var_5ce[var3]
                            && var1 >= (int)this.var_1b8 + this.var_47c[var3][0] + var6 + 2
                            && var1 <= (int)this.var_1b8 + this.var_47c[var3][0] + var6 + 2 + 145
                            && var2 >= (int)this.var_1d7 + this.var_47c[var3][1] + var7 + 2
                            && var2 <= (int)this.var_1d7 + this.var_47c[var3][1] + var7 + 2 + var5) {
                            KORa.sub_178();
                            this.sub_2ea();
                            this.var_1318 = true;
                            return;
                        }

                        for (int var11 = 0; var11 < this.var_47c[var3][2]; var11++) {
                            if (var1 >= (int)this.var_1b8 + this.var_47c[var3][0] + var6
                                && var1 <= (int)this.var_1b8 + this.var_47c[var3][0] + var6 + 145
                                && var2 >= (int)this.var_1d7 + this.var_47c[var3][1] + var7 + var4 * (var11 + 1)
                                && var2 <= (int)this.var_1d7 + this.var_47c[var3][1] + var7 + var4 * (var11 + 1) + var4) {
                                if (this.var_8e6 == var11) {
                                    KORa.sub_178();
                                    this.sub_2ea();
                                } else {
                                    this.var_8e6 = var11;
                                }

                                this.var_1318 = true;
                                return;
                            }
                        }
                    }
                }

                for (int var8 = 0; var8 < this.var_47c.length; var8++) {
                    if (var8 != this.var_639
                        && this.var_47c[var8][2] >= 0
                        && var1 >= (int)this.var_1b8 + this.var_47c[var8][0] - 25
                        && var1 <= (int)this.var_1b8 + this.var_47c[var8][0] - 25 + 49
                        && var2 >= (int)this.var_1d7 + this.var_47c[var8][1] - 26
                        && var2 <= (int)this.var_1d7 + this.var_47c[var8][1] - 26 + 49) {
                        KORa.sub_178();
                        this.var_639 = var8;
                        this.var_614 = 0.0F;
                        this.var_8e6 = 0;
                        this.sub_1ea(this.var_47c[this.var_639][0], this.var_47c[this.var_639][1]);
                        this.var_1318 = true;
                        return;
                    }
                }
            }
        } else {
            this.sub_1ef(0);
        }
    }

    public final void sub_72d(int var1, int var2) {
        for (int var3 = 0; var3 < this.var_47c.length; var3++) {
            if (this.var_47c[var3][2] >= 0 && !this.var_e55 && var3 == this.var_639) {
                byte var4 = 9;
                if (Class_2b1.sub_4fe()) {
                    var4 = 16;
                }

                int var5;
                if (this.var_5ce[var3]) {
                    var5 = var4 * 30 / 9;
                } else {
                    var5 = var4 * (1 + (this.var_47c[var3][2] < this.var_8d0 ? this.var_47c[var3][2] : this.var_8d0));
                }

                byte var6 = 0;
                int var7 = 0;
                if ((int)this.var_1b8 + this.var_47c[var3][0] + 95 > Class_410.var_a97) {
                    var6 = -95;
                }

                if ((int)this.var_1d7 + this.var_47c[var3][1] + var5 > Class_410.var_aa9) {
                    var7 = -var5;
                }

                for (int var8 = 0; var8 < this.var_47c[var3][2]; var8++) {
                    if (var1 >= (int)this.var_1b8 + this.var_47c[var3][0] + var6
                        && var1 <= (int)this.var_1b8 + this.var_47c[var3][0] + var6 + 95
                        && var2 >= (int)this.var_1d7 + this.var_47c[var3][1] + var7 + var4 * (var8 + 1)
                        && var2 <= (int)this.var_1d7 + this.var_47c[var3][1] + var7 + var4 * (var8 + 1) + var4) {
                        this.var_8e6 = var8;
                        return;
                    }
                }
            }
        }

        if (this.var_1333 >= 0 && this.var_135a >= 0) {
            this.var_252 = this.var_252 + (var1 - this.var_1333);
            this.var_2cc = this.var_2cc + (var2 - this.var_135a);
            this.sub_229();
            this.var_39f = 1000 * (this.var_252 - (int)this.var_1b8);
            this.var_3aa = 1000 * (this.var_2cc - (int)this.var_1d7);
        }

        this.var_1333 = var1;
        this.var_135a = var2;
        if (Math.abs(var2 - this.var_142a) > 20 || Math.abs(var1 - this.var_13e8) > 20) {
            this.var_13be = true;
        }
    }
}
