/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.m3g.Node;
import javax.microedition.rms.InvalidRecordIDException;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreNotOpenException;

public class Class_15e0
extends Class_172d {
    protected Image var_7c = null;
    protected Image var_af = null;
    protected Image var_c0 = null;
    private float var_1b8 = 0.0f;
    private float var_1d7 = 0.0f;
    private int var_252 = 0;
    private int var_2cc = 0;
    private int var_39f = 0;
    private int var_3aa = 0;
    private float var_3ce = 0.5f;
    private int var_435 = 0;
    private int[][] var_47c = null;
    private String[] var_4ed = null;
    private String[] var_52e = null;
    private int[] var_54d = null;
    private int[] var_5ad = null;
    private boolean[] var_5ce = null;
    private float var_614 = 0.5f;
    private int var_639 = 0;
    private int var_671 = 1;
    protected int var_6a0 = 0;
    private int[][] var_6d5 = null;
    private boolean[] var_6f9 = null;
    private boolean[] var_759 = null;
    private int var_7ba = 0;
    protected int var_7f1 = 0;
    private byte var_809 = (byte)3;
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
    private float var_dc3 = 60.0f;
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

    public Class_15e0(Class_14e6 class_14e6) {
        super(class_14e6);
    }

    public Class_15e0(Class_14e6 class_14e6, String string) {
        super(class_14e6);
        this.var_bb8 = new int[10];
        this.var_bc4 = 0;
        this.var_bea = new int[7];
        this.var_c50 = 0;
        this.var_92e = string;
        this.sub_41();
    }

    public void sub_151() {
        try {
            if (!Class_2b1.sub_193() || this.var_7c == null) {
                this.var_7c = Image.createImage((InputStream)Class_869.sub_2a("/images/map.jpg"));
                this.var_af = Image.createImage((InputStream)Class_869.sub_2a("/images/st.png"));
                this.var_c0 = Image.createImage((InputStream)Class_869.sub_2a("/images/qm.png"));
                this.var_81c = Class_410.var_3b9;
                this.var_838 = Class_410.var_472;
                this.var_ebe = Image.createImage((InputStream)Class_869.sub_2a("/images/a.png"));
            }
            this.var_9c1 = true;
            return;
        }
        catch (IOException iOException) {
            return;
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
            int n;
            this.sub_151();
            InputStream inputStream = Class_869.sub_2a(this.var_92e + ".000");
            this.var_435 = Class_6fa.sub_8a(inputStream);
            this.var_47c = new int[this.var_435][];
            this.var_4ed = new String[this.var_435];
            this.var_52e = new String[this.var_435];
            this.var_54d = new int[this.var_435];
            this.var_5ad = new int[this.var_435];
            this.var_5ce = new boolean[this.var_435];
            for (n = 0; n < this.var_435; ++n) {
                this.var_47c[n] = new int[5];
                this.var_47c[n][0] = Class_6fa.sub_ba(inputStream);
                this.var_47c[n][1] = Class_6fa.sub_ba(inputStream);
                this.var_47c[n][2] = -1;
                this.var_47c[n][3] = 0;
                this.var_47c[n][4] = Integer.MAX_VALUE;
                this.var_4ed[n] = Class_6fa.sub_5e(inputStream);
                this.var_52e[n] = Class_6fa.sub_5e(inputStream);
                this.var_54d[n] = Class_6fa.sub_a1(inputStream);
                this.var_5ad[n] = Class_6fa.sub_a1(inputStream);
                boolean bl = this.var_5ce[n] = Class_6fa.sub_a1(inputStream) != 0;
                if (n != 15) continue;
                this.var_52e[n] = "8.map";
            }
            this.var_b09 = Class_6fa.sub_8a(inputStream) + 1;
            this.var_b28 = new int[this.var_b09];
            this.var_1215 = new boolean[this.var_b09];
            for (n = 0; n < this.var_b09 - 1; ++n) {
                this.var_b28[n] = Class_6fa.sub_ec(inputStream);
                this.var_1215[n] = false;
            }
            this.var_1215[1] = true;
            this.var_10b8 = Class_6fa.sub_8a(inputStream);
            this.var_10c7 = new int[this.var_10b8];
            this.var_1124 = new String[this.var_10b8];
            for (n = 0; n < this.var_10b8; ++n) {
                this.var_10c7[n] = Class_6fa.sub_ec(inputStream);
                this.var_1124[n] = Class_6fa.sub_5e(inputStream);
            }
            this.var_6a0 = Class_6fa.sub_8a(inputStream);
            this.var_6d5 = new int[this.var_6a0][];
            this.var_6f9 = new boolean[this.var_6a0];
            this.var_759 = new boolean[this.var_6a0];
            for (n = 0; n < this.var_6a0; ++n) {
                this.var_6d5[n] = new int[8];
                this.var_6d5[n][0] = Class_6fa.sub_8a(inputStream);
                this.var_6d5[n][1] = Class_6fa.sub_8a(inputStream);
                this.var_6d5[n][2] = Class_6fa.sub_ec(inputStream);
                this.var_6d5[n][3] = Class_6fa.sub_ec(inputStream);
                this.var_6d5[n][4] = Class_6fa.sub_ec(inputStream);
                this.var_6d5[n][5] = 0;
                this.var_6d5[n][6] = 0;
                this.var_6d5[n][7] = -1;
                this.var_6f9[n] = false;
                this.var_759[n] = false;
            }
            inputStream.close();
            this.sub_505();
            this.sub_1a1(false);
            this.var_1160 = 0;
            this.sub_dd();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public boolean sub_bb(int n) {
        if (n == 7 && Class_2b1.var_cb6) {
            return true;
        }
        if (n >= this.var_1215.length) {
            return false;
        }
        return this.var_1215[n];
    }

    private void sub_dd() {
        for (int i = 0; i < this.var_47c.length; ++i) {
            if (this.var_47c[i][2] <= 0 || this.var_47c[i][3] <= 0) continue;
            this.sub_1ea(this.var_47c[i][0], this.var_47c[i][1]);
            this.var_639 = i;
            return;
        }
        this.sub_1ea(this.var_47c[0][0], this.var_47c[0][1]);
        this.var_639 = 0;
    }

    protected final void sub_12c(int n) {
        this.var_bea[this.var_c50] = n;
        ++this.var_c50;
    }

    public final void sub_18b() {
        this.sub_1a1(true);
        this.var_1160 = 0;
        this.sub_dd();
    }

    private void sub_1a1(boolean bl) {
        Class_15e0 class_15e0;
        int n;
        for (n = 0; n < this.var_435; ++n) {
            this.var_47c[n][2] = -1;
            this.var_47c[n][3] = 0;
        }
        this.var_a75 = 0;
        for (n = 0; n < this.var_6a0; ++n) {
            if (this.var_6d5[n][2] > this.var_7f1 || !Class_2b1.sub_f98() && this.var_6d5[n][2] >= this.var_1139 && (!this.var_5ce[this.var_6d5[n][1]] || this.var_6d5[n][2] != this.var_1139)) continue;
            if (this.var_47c[this.var_6d5[n][1]][2] < 0) {
                if (this.var_6d5[n][2] < this.var_47c[this.var_6d5[n][1]][4]) {
                    this.var_47c[this.var_6d5[n][1]][4] = this.var_6d5[n][2];
                }
                this.var_47c[this.var_6d5[n][1]][2] = 0;
            }
            if (!this.var_6f9[n]) {
                int[] nArray = this.var_47c[this.var_6d5[n][1]];
                nArray[3] = nArray[3] + 1;
            } else if (!this.var_5ce[this.var_6d5[n][1]]) {
                ++this.var_a75;
            }
            int[] nArray = this.var_47c[this.var_6d5[n][1]];
            nArray[2] = nArray[2] + 1;
        }
        this.sub_70();
        this.var_89a = new int[this.var_435][];
        for (n = 0; n < this.var_435; ++n) {
            int n2;
            if (this.var_47c[n][2] < 0) continue;
            this.var_89a[n] = new int[this.var_47c[n][2]];
            int n3 = n;
            class_15e0 = this;
            int n4 = 0;
            for (n2 = 0; n2 < class_15e0.var_6a0; ++n2) {
                if (class_15e0.var_6d5[n2][2] > class_15e0.var_7f1 || !Class_2b1.sub_f98() && class_15e0.var_6d5[n2][2] >= class_15e0.var_1139 && (!class_15e0.var_5ce[class_15e0.var_6d5[n2][1]] || class_15e0.var_6d5[n2][2] != class_15e0.var_1139) || class_15e0.var_6d5[n2][1] != n3 || class_15e0.var_6f9[n2]) continue;
                class_15e0.var_89a[n3][n4] = n2;
                ++n4;
            }
            for (n2 = 0; n2 < class_15e0.var_6a0; ++n2) {
                if (class_15e0.var_6d5[n2][2] > class_15e0.var_7f1 || !Class_2b1.sub_f98() && class_15e0.var_6d5[n2][2] >= class_15e0.var_1139 && (!class_15e0.var_5ce[class_15e0.var_6d5[n2][1]] || class_15e0.var_6d5[n2][2] != class_15e0.var_1139) || class_15e0.var_6d5[n2][1] != n3 || !class_15e0.var_6f9[n2]) continue;
                class_15e0.var_89a[n3][n4] = n2;
                ++n4;
            }
            if (!bl || this.var_47c[n][4] <= var_b72) continue;
            n3 = n;
            class_15e0 = this;
            class_15e0.var_bb8[class_15e0.var_bc4] = n3;
            ++class_15e0.var_bc4;
        }
        this.var_f02 = 0;
        for (n = 0; n < this.var_b09; ++n) {
            if (!this.sub_bb(n)) continue;
            ++this.var_f02;
        }
        for (n = 0; n < this.var_10b8; ++n) {
            if (this.var_10c7[n] > this.var_7f1 || !bl || this.var_10c7[n] <= var_b72) continue;
            String string = "/ui/" + this.var_1124[n];
            class_15e0 = this;
            this.var_f96 = true;
            if (class_15e0.var_f63 == null) {
                if (class_15e0.var_d59 > Class_410.var_a97) {
                    class_15e0.var_d59 = Class_410.var_a97;
                }
                class_15e0.var_f63 = new Class_1288(class_15e0.var_d59, class_15e0.var_d89);
            }
            class_15e0.var_f63.sub_2db(new Class_1545(string, class_15e0.var_d59 - 10, Class_410.var_d0));
            class_15e0.var_f63.sub_24(true);
        }
        if (this.var_1139 <= this.var_7f1 && !Class_2b1.sub_f98() && bl && this.var_1139 > var_b72) {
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

    private void sub_1ea(int n, int n2) {
        int n3;
        ++this.var_1160;
        int n4 = Class_410.var_a97 / 2;
        int n5 = Class_410.var_aa9 / 2;
        if (n4 < 110) {
            n4 = 110;
        }
        if (n5 < (n3 = 9 * (1 + (this.var_47c[this.var_639][2] < this.var_8d0 ? this.var_47c[this.var_639][2] : this.var_8d0)) + 5) + 30) {
            n5 = n3 + 30;
        }
        n = n4 - n;
        n2 = n5 - n2;
        this.var_252 = n;
        this.var_2cc = n2;
        this.sub_229();
        this.var_39f = this.var_252 - (int)this.var_1b8;
        this.var_3aa = this.var_2cc - (int)this.var_1d7;
    }

    private void sub_229() {
        if (this.var_7c == null) {
            this.sub_151();
        }
        int n = this.var_252;
        int n2 = this.var_2cc;
        if (n > 0) {
            n = 0;
        } else if (n < -(this.var_7c.getWidth() - Class_410.var_a97)) {
            n = -(this.var_7c.getWidth() - Class_410.var_a97);
        }
        if (n2 > 0) {
            n2 = 0;
        } else if (n2 < -(this.var_7c.getHeight() - Class_410.var_aa9)) {
            n2 = -(this.var_7c.getHeight() - Class_410.var_aa9);
        }
        this.var_252 = n;
        this.var_2cc = n2;
        if (this.var_1160 == 1) {
            this.var_1b8 = this.var_252;
            this.var_1d7 = this.var_2cc;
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
            boolean bl = false;
            Class_15e0 class_15e0 = this;
            this.var_fb8 = Integer.MAX_VALUE;
            this.var_1318 = false;
        }
    }

    public final void sub_2f1(float f) {
        if (!this.var_9c1) {
            return;
        }
        if (this.var_126d && this.var_12c0) {
            this.var_12c0 = false;
            this.var_126d = false;
            this.var_61.sub_285();
            this.sub_1a5();
        }
        if (this.var_e55) {
            this.var_e55 = false;
            Class_15e0 class_15e0 = this;
            class_15e0.sub_31a();
            this.var_61.sub_4bf();
            return;
        }
        if (this.var_f96) {
            this.var_f63.sub_139(this.var_fb8);
            if (Class_780.sub_299(this.var_fb8) == -11 || Class_780.sub_299(this.var_fb8) == -5) {
                this.var_f96 = false;
            }
            return;
        }
        if (this.var_c50 > 0 || this.var_bc4 > 0 || this.var_e22) {
            this.var_dc3 += 10.0f * f;
            if (this.var_dc3 > 360.0f) {
                this.var_dc3 -= 360.0f;
            }
        }
        Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
        Class_170.sub_20d().sub_dc(Class_170.var_c1, -7);
        this.var_614 += (float)this.var_671 * f * 9.0f;
        if (this.var_614 > 3.8f) {
            this.var_614 = 3.8f;
            this.var_671 = -this.var_671;
        }
        if (this.var_614 < 0.2f) {
            this.var_614 = 0.2f;
            this.var_671 = -this.var_671;
        }
        if (this.var_1b8 < (float)this.var_252) {
            this.var_1b8 += f * (float)this.var_39f / this.var_3ce;
            if (this.var_1b8 >= (float)this.var_252) {
                this.var_1b8 = this.var_252;
            }
        } else if (this.var_1b8 > (float)this.var_252) {
            this.var_1b8 += f * (float)this.var_39f / this.var_3ce;
            if (this.var_1b8 <= (float)this.var_252) {
                this.var_1b8 = this.var_252;
            }
        }
        if (this.var_1d7 < (float)this.var_2cc) {
            this.var_1d7 += f * (float)this.var_3aa / this.var_3ce;
            if (this.var_1d7 > (float)this.var_2cc) {
                this.var_1d7 = this.var_2cc;
                return;
            }
        } else if (this.var_1d7 > (float)this.var_2cc) {
            this.var_1d7 += f * (float)this.var_3aa / this.var_3ce;
            if (this.var_1d7 < (float)this.var_2cc) {
                this.var_1d7 = this.var_2cc;
            }
        }
    }

    public final void sub_1ab(Graphics graphics) {
        Class_170.sub_1b5(graphics, 0, Class_410.var_aa9 - 28);
        if (this.var_f96) {
            this.var_f63.sub_109(graphics, (graphics.getClipWidth() - this.var_d59) / 2, (graphics.getClipHeight() - this.var_d89) / 2);
            return;
        }
        if (this.var_bc4 > 0 || this.var_c50 > 0 || this.var_e22) {
            int n;
            graphics.setColor(0x666666);
            graphics.fillRect(Class_410.var_a97 / 2 - this.var_d59 / 2, Class_410.var_aa9 / 2 - this.var_d89 / 2, this.var_d59, 20);
            if (this.var_c50 > 0 || this.var_e22) {
                int n2 = n = this.var_e22 ? this.var_e49 : this.var_bea[this.var_c50 - 1];
                if (this.var_e22) {
                    Class_410.var_415.sub_47f(graphics, Class_410.sub_129(125), (Class_410.var_a97 - Class_410.var_415.sub_277(Class_410.sub_129(125))) / 2, Class_410.var_aa9 / 2 - this.var_d89 / 2 + 2);
                    if (this.var_f02 > 0) {
                        graphics.setClip((Class_410.var_a97 - this.var_d59) / 2 + 2, Class_410.var_aa9 / 2 + this.var_d89 / 2 - 48 - 5 - 3, 13, 13);
                        graphics.drawImage(this.var_ebe, (Class_410.var_a97 - this.var_d59) / 2 + 2, Class_410.var_aa9 / 2 + this.var_d89 / 2 - 48 - 5 - 3, 20);
                        graphics.setClip((Class_410.var_a97 + this.var_d59) / 2 - 2 - 13, Class_410.var_aa9 / 2 + this.var_d89 / 2 - 48 - 5 - 3, 13, 13);
                        graphics.drawImage(this.var_ebe, (Class_410.var_a97 + this.var_d59) / 2 - 2 - 13 - 13, Class_410.var_aa9 / 2 + this.var_d89 / 2 - 48 - 5 - 3, 20);
                        graphics.setClip(0, 0, Class_410.var_a97, Class_410.var_aa9);
                    }
                }
                String string = Class_6af.var_ee9.sub_d3(n);
                Class_410.var_415.sub_46a(graphics, string, (Class_410.var_a97 - Class_410.var_415.sub_215(string)) / 2, Class_410.var_aa9 / 2 + this.var_d89 / 2 - 48 - 10);
                for (int i = 0; i < 4; ++i) {
                    Class_410.var_39e.sub_47f(graphics, Class_410.sub_129(i + 127), -2 + Class_410.var_a97 / 2 - Class_410.var_37c.sub_277(Class_410.sub_129(i + 127)), Class_410.var_aa9 / 2 + this.var_d89 / 2 - 48 + 8 + i * 8);
                    for (int j = 1; j <= Class_6af.var_ee9.sub_20a(n, i); ++j) {
                        graphics.setColor(255, (6 - j << 8) / 6, 0);
                        graphics.fillRect(5 + Class_410.var_a97 / 2 + j * 7, Class_410.var_aa9 / 2 + this.var_d89 / 2 - 48 + 8 + i * 8 + 2, 4, 4);
                        graphics.setColor(127, (6 - j << 7) / 6, 0);
                        graphics.drawRect(5 + Class_410.var_a97 / 2 + j * 7, Class_410.var_aa9 / 2 + this.var_d89 / 2 - 48 + 8 + i * 8 + 2, 4, 4);
                    }
                }
            } else if (this.var_bc4 > 0) {
                int n3 = this.var_bb8[this.var_bc4 - 1];
                Class_15e0 class_15e0 = this;
                String string = class_15e0.var_4ed[n3];
                n3 = this.var_bb8[this.var_bc4 - 1];
                class_15e0 = this;
                Class_410.var_d0.sub_46a(graphics, string, (Class_410.var_a97 - Class_410.var_d0.sub_215(class_15e0.var_4ed[n3])) / 2, Class_410.var_aa9 / 2 + this.var_d89 / 2 - 20);
            }
            graphics.setColor(0xAAAAAA);
            graphics.drawRect(Class_410.var_a97 / 2 - this.var_d59 / 2, Class_410.var_aa9 / 2 - this.var_d89 / 2, this.var_d59, this.var_d89);
            n = 139;
            if (this.var_c50 == 0 && this.var_bc4 > 0 && this.var_5ce[this.var_bb8[this.var_bc4 - 1]]) {
                n = 188;
            }
            if (this.var_c50 > 0 || this.var_bc4 > 0) {
                Class_410.var_d0.sub_47f(graphics, Class_410.sub_129(n), (Class_410.var_a97 - Class_410.var_d0.sub_277(Class_410.sub_129(n))) / 2, Class_410.var_aa9 / 2 - this.var_d89 / 2 + 7);
            }
            return;
        }
        if (this.var_e64 && this.var_11b6 != null) {
            this.var_11b6.sub_b6(graphics, this.var_ae8);
        }
    }

    public final void sub_17e(Graphics object) {
        int n;
        int n2;
        if (!this.var_9c1 || this.var_809 < 3) {
            return;
        }
        this.sub_229();
        this.var_a22 = true;
        if (object.getClipWidth() > this.var_7c.getWidth() || object.getClipHeight() > this.var_7c.getHeight()) {
            object.setColor(0);
            object.fillRect(0, 0, object.getClipWidth(), object.getClipHeight());
            if (object.getClipWidth() > this.var_7c.getWidth()) {
                this.var_1b8 = -(this.var_7c.getWidth() - object.getClipWidth()) / 2;
            }
            if (object.getClipHeight() > this.var_7c.getHeight()) {
                this.var_1d7 = -(this.var_7c.getHeight() - object.getClipHeight()) / 2;
            }
        }
        if (this.var_7c != null) {
            object.drawImage(this.var_7c, (int)this.var_1b8, (int)this.var_1d7, 20);
        }
        for (n2 = 0; n2 < this.var_47c.length; ++n2) {
            if (this.var_47c[n2][2] < 0 || !this.var_e55 && this.var_1b8 == (float)this.var_252 && this.var_1d7 == (float)this.var_2cc && n2 == this.var_639) continue;
            if (!this.var_5ce[n2]) {
                if (this.var_af == null) continue;
                object.setClip((int)this.var_1b8 + this.var_47c[n2][0] - 15, (int)this.var_1d7 + this.var_47c[n2][1] - 16, 29, 29);
                object.drawImage(this.var_af, (int)this.var_1b8 + this.var_47c[n2][0] - 15 - (this.var_47c[n2][3] > 0 ? 4 : 0) * 29 - (n2 == this.var_639 ? 29 * (int)this.var_614 : 0), (int)this.var_1d7 + this.var_47c[n2][1] - 15, 20);
                continue;
            }
            if (this.var_c0 == null) continue;
            object.setClip((int)this.var_1b8 + this.var_47c[n2][0] - 13, (int)this.var_1d7 + this.var_47c[n2][1] - 17, 26, 33);
            object.drawImage(this.var_c0, (int)this.var_1b8 + this.var_47c[n2][0] - 13 - (this.var_47c[n2][3] > 0 ? 4 : 0) * 26 - (n2 == this.var_639 ? 26 * (int)this.var_614 : 0), (int)this.var_1d7 + this.var_47c[n2][1] - 17, 20);
        }
        for (n2 = 0; n2 < this.var_47c.length; ++n2) {
            if (this.var_47c[n2][2] < 0 || this.var_e55 || n2 != this.var_639) continue;
            n = (24 - this.var_81c.sub_54e()) / 2;
            int n3 = this.var_5ce[n2] ? 80 : 24 * (1 + (this.var_47c[n2][2] < this.var_8d0 ? this.var_47c[n2][2] : this.var_8d0));
            int n4 = 0;
            int n5 = 0;
            if ((int)this.var_1b8 + this.var_47c[n2][0] + 115 > Class_410.var_a97) {
                n4 = -115;
            }
            if ((int)this.var_1d7 + this.var_47c[n2][1] + n3 > Class_410.var_aa9) {
                n5 = -n3;
            }
            object.setClip((int)this.var_1b8 + this.var_47c[n2][0] + n4, (int)this.var_1d7 + this.var_47c[n2][1] + n5, 118, n3 + 3);
            object.setColor(0);
            object.fillRect((int)this.var_1b8 + this.var_47c[n2][0] + n4 + 2, (int)this.var_1d7 + this.var_47c[n2][1] + n5 + 2, 115, n3);
            if (this.var_81c != null) {
                if (this.var_5ce[n2]) {
                    object.setColor(0xAA0000);
                    object.fillRect((int)this.var_1b8 + this.var_47c[n2][0] + n4, (int)this.var_1d7 + this.var_47c[n2][1] + n5, 115, 24);
                    Class_410.var_39e.sub_47f((Graphics)object, Class_410.sub_129(192), (int)this.var_1b8 + this.var_47c[n2][0] + 115 - this.var_81c.sub_277(Class_410.sub_129(192)) - 5 + n4 + (n5 == 0 ? n4 / 10 : n4 / 20) - 1, (int)this.var_1d7 + this.var_47c[n2][1] + 1 + n5 - 1 + n);
                } else {
                    object.setColor(0x888888);
                    object.fillRect((int)this.var_1b8 + this.var_47c[n2][0] + n4, (int)this.var_1d7 + this.var_47c[n2][1] + n5, 115, 24);
                    this.var_81c.sub_46a((Graphics)object, this.var_4ed[n2], (int)this.var_1b8 + this.var_47c[n2][0] + 115 - this.var_81c.sub_215(this.var_4ed[n2]) - 2 + n4 + (n5 == 0 ? n4 / 10 : n4 / 20) - 1, (int)this.var_1d7 + this.var_47c[n2][1] + 1 + n5 - 1 + n);
                }
            }
            object.setColor(0xDDDDDD);
            object.fillRect((int)this.var_1b8 + this.var_47c[n2][0] + n4, (int)this.var_1d7 + this.var_47c[n2][1] + n5 + 24, 115, n3 - 24);
            if (this.var_5ce[n2]) {
                byte[] byArray = Class_410.sub_129(194);
                this.var_81c.sub_47f((Graphics)object, byArray, (int)this.var_1b8 + this.var_47c[n2][0] + 10 + n4 - 1, (int)this.var_1d7 + this.var_47c[n2][1] + 24 + 2 + n5 + n);
                int n6 = -this.var_6d5[this.var_89a[n2][0]][3] == 1 ? 0 : -this.var_6d5[this.var_89a[n2][0]][3];
                if (n6 == 5) {
                    n6 = 1;
                }
                if (n6 == 7) {
                    n6 = 5;
                }
                String string = this.sub_2a9(n6);
                n3 = this.var_81c.sub_215(string);
                this.var_81c.sub_46a((Graphics)object, string, (int)this.var_1b8 + this.var_47c[n2][0] + 115 - n3 - 7 + n4 - 1, (int)this.var_1d7 + this.var_47c[n2][1] + 48 + 1 + n5 + n);
            } else {
                for (n3 = 0; n3 < this.var_47c[n2][2]; ++n3) {
                    if (n3 == this.var_8e6) {
                        object.setColor(0xAAAAAA);
                        object.fillRect((int)this.var_1b8 + this.var_47c[n2][0] + n4 + 1, (int)this.var_1d7 + this.var_47c[n2][1] + n5 + 24 * (n3 + 1) + 1, 113, 22);
                    }
                    byte[] byArray = this.sub_11d(this.var_6d5[this.var_89a[n2][n3]][0]);
                    if (this.var_81c == null || this.var_838 == null) continue;
                    int n7 = this.var_81c.sub_277(byArray);
                    (!this.var_6f9[this.var_89a[n2][n3]] ? this.var_81c : this.var_838).sub_47f((Graphics)object, byArray, (int)this.var_1b8 + this.var_47c[n2][0] + 115 - n7 - 2 + n4 - 1, (int)this.var_1d7 + this.var_47c[n2][1] + 24 * (n3 + 1) + 1 + n5 - 1 + n);
                }
            }
            if (!this.var_5ce[n2]) {
                if (this.var_af == null) continue;
                object.setClip((int)this.var_1b8 + this.var_47c[n2][0] - 15, (int)this.var_1d7 + this.var_47c[n2][1] - 16, 29, 29);
                object.drawImage(this.var_af, (int)this.var_1b8 + this.var_47c[n2][0] - 15 - (this.var_47c[n2][3] > 0 ? 4 : 0) * 29 - (n2 == this.var_639 ? 29 * (int)this.var_614 : 0), (int)this.var_1d7 + this.var_47c[n2][1] - 15, 20);
                continue;
            }
            if (this.var_c0 == null) continue;
            object.setClip((int)this.var_1b8 + this.var_47c[n2][0] - 13, (int)this.var_1d7 + this.var_47c[n2][1] - 17, 26, 33);
            object.drawImage(this.var_c0, (int)this.var_1b8 + this.var_47c[n2][0] - 13 - (this.var_47c[n2][3] > 0 ? 4 : 0) * 26 - (n2 == this.var_639 ? 26 * (int)this.var_614 : 0), (int)this.var_1d7 + this.var_47c[n2][1] - 17, 20);
        }
        object.setClip(0, 0, Class_410.var_a97, Class_410.var_aa9);
        Graphics graphics = object;
        object = this;
        n = Class_410.var_d0.sub_54e() + 6;
        Class_410.sub_2cf(graphics, 0, 0, graphics.getClipWidth(), n, 0x999999, 0x666666, true);
        graphics.setColor(0x999999);
        graphics.drawLine(0, n, graphics.getClipWidth(), n);
        Class_410.var_d0.sub_47f(graphics, Class_410.sub_129(70), 5, 3);
        Class_410.sub_2cf(graphics, graphics.getClipWidth() - n * 3, 0, n * 3, n, 0xFFFFFF, 0xAAAAAA, true);
        object = object.var_a75 + "%";
        Class_410.var_2a6.sub_46a(graphics, (String)object, graphics.getClipWidth() - (n * 3 + Class_410.var_2a6.sub_215((String)object)) / 2, (n - Class_410.var_2a6.sub_54e()) / 2);
        this.var_a22 = false;
    }

    protected String sub_2a9(int n) {
        return Class_6af.var_ee9.sub_d3(n);
    }

    protected byte[] sub_11d(int n) {
        return Class_410.sub_129(n + 202);
    }

    private void sub_2a3() {
        int n = this.var_e49;
        while (!this.sub_bb(n = (n + 1) % this.var_b09)) {
        }
        this.var_e49 = n;
    }

    public void sub_1a5() {
        this.var_61.sub_81e();
    }

    protected final void sub_1ef(int n) {
        if (!this.var_9c1) {
            return;
        }
        if (this.var_126d) {
            if (Class_780.sub_299(n) == -11) {
                Class_1164.sub_e6(false);
                this.var_126d = false;
                return;
            }
            if (Class_410.sub_18b(n) == -5 || Class_410.sub_18b(n) == -6 || Class_410.sub_1e4(n) == 8) {
                Class_1164.sub_e6(false);
                Class_14e6.sub_a89();
                this.var_126d = false;
            }
            return;
        }
        if (this.var_f96) {
            this.var_fb8 = n;
            return;
        }
        if (this.var_c50 > 0) {
            --this.var_c50;
            return;
        }
        if (this.var_bc4 > 0) {
            --this.var_bc4;
            this.var_c98 = null;
            return;
        }
        if (this.var_e22) {
            if (Class_780.sub_299(n) == -3) {
                Class_15e0 class_15e0 = this;
                int n2 = class_15e0.var_e49;
                while (!class_15e0.sub_bb(n2 = (n2 - 1 + Class_654.var_b.length) % Class_654.var_b.length)) {
                }
                class_15e0.var_e49 = n2;
                return;
            }
            if (Class_780.sub_299(n) == -4) {
                this.sub_2a3();
                return;
            }
            if (Class_780.sub_299(n) == -11) {
                this.var_e22 = false;
                return;
            }
            if (Class_780.sub_299(n) == -5) {
                this.var_e55 = true;
                this.var_e22 = false;
                this.var_e64 = false;
            }
            return;
        }
        if (this.var_e64) {
            if (Class_780.sub_299(n) == -11) {
                this.var_e64 = false;
                return;
            }
            if (Class_780.sub_299(n) == -5) {
                if (this.var_5ce[this.var_639] || this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][0] == 6 || this.sub_24e()) {
                    this.var_e55 = true;
                    this.var_e64 = false;
                    return;
                }
                this.var_e22 = true;
            }
            return;
        }
        if (Class_780.sub_299(n) == -3) {
            n = -1;
            int n3 = 0;
            for (int i = 0; i < this.var_47c.length; ++i) {
                if (i == this.var_639 || this.var_47c[i][2] < 0 || this.var_47c[i][0] <= n3 || this.var_47c[i][0] >= this.var_47c[this.var_639][0]) continue;
                n = i;
                n3 = this.var_47c[i][0];
            }
            if (n >= 0) {
                this.var_639 = n;
                this.var_614 = 0.0f;
                this.var_8e6 = 0;
                this.sub_1ea(this.var_47c[this.var_639][0], this.var_47c[this.var_639][1]);
            }
            return;
        }
        if (Class_780.sub_299(n) == -4) {
            n = -1;
            int n4 = 1000;
            for (int i = 0; i < this.var_47c.length; ++i) {
                if (i == this.var_639 || this.var_47c[i][2] < 0 || this.var_47c[i][0] >= n4 || this.var_47c[i][0] <= this.var_47c[this.var_639][0]) continue;
                n = i;
                n4 = this.var_47c[i][0];
            }
            if (n >= 0) {
                this.var_639 = n;
                this.var_614 = 0.0f;
                this.var_8e6 = 0;
                this.sub_1ea(this.var_47c[this.var_639][0], this.var_47c[this.var_639][1]);
            }
            return;
        }
        if (Class_780.sub_299(n) == -1) {
            this.var_8e6 = (this.var_8e6 - 1 + this.var_47c[this.var_639][2]) % this.var_47c[this.var_639][2];
            return;
        }
        if (Class_780.sub_299(n) == -2) {
            this.var_8e6 = (this.var_8e6 + 1) % this.var_47c[this.var_639][2];
            return;
        }
        if (Class_780.sub_299(n) == -11) {
            this.sub_1a5();
            return;
        }
        if (Class_780.sub_299(n) == -5 && !this.var_e64) {
            this.sub_2ea();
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
            if (!(this.var_5ce[this.var_639] || this.sub_bb(this.var_e49) || this.sub_24e())) {
                this.sub_2a3();
            }
            Class_15e0 class_15e0 = this;
            String string = "/levels/" + class_15e0.var_52e[class_15e0.var_639];
            class_15e0.var_ae8 = Class_14d3.sub_453(string, "/images/ts.png", false);
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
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

    protected final void sub_314(int n) {
        this.var_fb8 = Integer.MAX_VALUE;
    }

    public final int sub_372() {
        return this.var_435;
    }

    public final String sub_3b0(int n) {
        return this.var_52e[n];
    }

    public final String sub_3f4(int n) {
        return this.var_4ed[n];
    }

    public final int sub_444(int n) {
        return this.var_5ad[n];
    }

    public final boolean sub_45a(int n, int n2) {
        int n3 = 1;
        for (int i = 0; i < n2; ++i) {
            n3 <<= 1;
        }
        n2 = n3;
        return (n = this.var_54d[n] & n2) > 0;
    }

    public final boolean sub_494(int n) {
        return this.var_47c[n][2] >= 0;
    }

    /*
     * Loose catch block
     */
    private void sub_4bb() {
        int n;
        Throwable throwable = null;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        byte[] byArray = null;
        throwable = RecordStore.openRecordStore((String)this.var_969, (boolean)true, (int)0, (boolean)false);
        dataOutputStream.writeInt(this.var_7f1);
        for (n = 0; n < this.var_6a0; ++n) {
            dataOutputStream.writeBoolean(this.var_6f9[n]);
        }
        for (n = 0; n < this.var_6a0; ++n) {
            dataOutputStream.writeInt(this.var_6d5[n][5]);
        }
        for (n = 0; n < this.var_6a0; ++n) {
            dataOutputStream.writeInt(this.var_6d5[n][6]);
        }
        for (n = 0; n < this.var_6a0; ++n) {
            dataOutputStream.writeBoolean(this.var_759[n]);
        }
        for (n = 0; n < this.var_6a0; ++n) {
            dataOutputStream.writeInt(this.var_6d5[n][7]);
        }
        byArray = Class_e06.sub_606(byteArrayOutputStream.toByteArray());
        throwable.setRecord(1, byArray, 0, byArray.length);
        try {
            if (throwable != null) {
                throwable.closeRecordStore();
            }
            dataOutputStream.close();
            return;
        }
        catch (RecordStoreNotOpenException recordStoreNotOpenException) {
            RecordStoreNotOpenException recordStoreNotOpenException2 = recordStoreNotOpenException;
            recordStoreNotOpenException.printStackTrace();
            return;
        }
        catch (RecordStoreException recordStoreException) {
            RecordStoreException recordStoreException2 = recordStoreException;
            recordStoreException.printStackTrace();
            return;
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return;
        }
        catch (InvalidRecordIDException invalidRecordIDException) {
            try {
                throwable.addRecord(byArray, 0, byArray.length);
            }
            catch (RecordStoreException recordStoreException) {}
            try {
                if (throwable != null) {
                    throwable.closeRecordStore();
                }
                dataOutputStream.close();
                return;
            }
            catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                RecordStoreNotOpenException recordStoreNotOpenException3 = recordStoreNotOpenException;
                recordStoreNotOpenException.printStackTrace();
                return;
            }
            catch (RecordStoreException recordStoreException) {
                RecordStoreException recordStoreException3 = recordStoreException;
                recordStoreException.printStackTrace();
                return;
            }
            catch (IOException iOException) {
                IOException iOException3 = iOException;
                iOException.printStackTrace();
                return;
            }
        }
        catch (RecordStoreException recordStoreException) {
            try {
                if (throwable != null) {
                    throwable.closeRecordStore();
                }
                dataOutputStream.close();
                return;
            }
            catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                RecordStoreNotOpenException recordStoreNotOpenException4 = recordStoreNotOpenException;
                recordStoreNotOpenException.printStackTrace();
                return;
            }
            catch (RecordStoreException recordStoreException4) {
                RecordStoreException recordStoreException5 = recordStoreException4;
                recordStoreException4.printStackTrace();
                return;
            }
            catch (IOException iOException) {
                IOException iOException4 = iOException;
                iOException.printStackTrace();
                return;
            }
        }
        catch (IOException iOException) {
            try {
                if (throwable != null) {
                    throwable.closeRecordStore();
                }
                dataOutputStream.close();
                return;
            }
            catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                RecordStoreNotOpenException recordStoreNotOpenException5 = recordStoreNotOpenException;
                recordStoreNotOpenException.printStackTrace();
                return;
            }
            catch (RecordStoreException recordStoreException) {
                RecordStoreException recordStoreException6 = recordStoreException;
                recordStoreException.printStackTrace();
                return;
            }
            catch (IOException iOException5) {
                IOException iOException6 = iOException5;
                iOException5.printStackTrace();
                return;
            }
        }
        {
            catch (Throwable throwable2) {
                try {
                    if (throwable != null) {
                        throwable.closeRecordStore();
                    }
                    dataOutputStream.close();
                }
                catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                    throwable = recordStoreNotOpenException;
                    recordStoreNotOpenException.printStackTrace();
                }
                catch (RecordStoreException recordStoreException) {
                    throwable = recordStoreException;
                    recordStoreException.printStackTrace();
                }
                catch (IOException iOException) {
                    throwable = iOException;
                    iOException.printStackTrace();
                }
                throw throwable2;
            }
        }
    }

    /*
     * Loose catch block
     */
    private void sub_505() {
        int n;
        Throwable throwable = null;
        FilterInputStream filterInputStream = null;
        throwable = RecordStore.openRecordStore((String)this.var_969, (boolean)false, (int)0, (boolean)false);
        Object object = Class_e06.sub_621(throwable.getRecord(1));
        object = new ByteArrayInputStream((byte[])object);
        filterInputStream = new DataInputStream((InputStream)object);
        this.var_7f1 = ((DataInputStream)filterInputStream).readInt();
        for (n = 0; n < this.var_6a0; ++n) {
            this.var_6f9[n] = ((DataInputStream)filterInputStream).readBoolean();
        }
        for (n = 0; n < this.var_6a0; ++n) {
            this.var_6d5[n][5] = ((DataInputStream)filterInputStream).readInt();
        }
        for (n = 0; n < this.var_6a0; ++n) {
            this.var_6d5[n][6] = ((DataInputStream)filterInputStream).readInt();
        }
        for (n = 0; n < this.var_6a0; ++n) {
            this.var_759[n] = ((DataInputStream)filterInputStream).readBoolean();
        }
        for (n = 0; n < this.var_6a0; ++n) {
            this.var_6d5[n][7] = ((DataInputStream)filterInputStream).readInt();
        }
        for (n = 0; n < this.var_6a0; ++n) {
            if (!this.var_6f9[n] || this.var_6d5[n][3] >= 0) continue;
            int n2 = -this.var_6d5[n][3];
            if (n2 == 1) {
                n2 = 0;
            }
            if (n2 == 5) {
                n2 = 1;
            }
            if (n2 == 7) {
                n2 = 5;
            }
            this.var_1215[n2] = true;
        }
        try {
            if (throwable != null) {
                throwable.closeRecordStore();
            }
            filterInputStream.close();
            return;
        }
        catch (RecordStoreNotOpenException recordStoreNotOpenException) {
            RecordStoreNotOpenException recordStoreNotOpenException2 = recordStoreNotOpenException;
            recordStoreNotOpenException.printStackTrace();
            return;
        }
        catch (RecordStoreException recordStoreException) {
            RecordStoreException recordStoreException2 = recordStoreException;
            recordStoreException.printStackTrace();
            return;
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return;
        }
        catch (RecordStoreException recordStoreException) {
            this.sub_4bb();
            try {
                if (throwable != null) {
                    throwable.closeRecordStore();
                }
                if (filterInputStream != null) {
                    filterInputStream.close();
                }
                return;
            }
            catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                RecordStoreNotOpenException recordStoreNotOpenException3 = recordStoreNotOpenException;
                recordStoreNotOpenException.printStackTrace();
                return;
            }
            catch (RecordStoreException recordStoreException3) {
                RecordStoreException recordStoreException4 = recordStoreException3;
                recordStoreException3.printStackTrace();
                return;
            }
            catch (IOException iOException) {
                IOException iOException3 = iOException;
                iOException.printStackTrace();
                return;
            }
        }
        catch (IOException iOException) {
            try {
                if (throwable != null) {
                    throwable.closeRecordStore();
                }
                if (filterInputStream != null) {
                    filterInputStream.close();
                }
                return;
            }
            catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                RecordStoreNotOpenException recordStoreNotOpenException4 = recordStoreNotOpenException;
                recordStoreNotOpenException.printStackTrace();
                return;
            }
            catch (RecordStoreException recordStoreException) {
                RecordStoreException recordStoreException5 = recordStoreException;
                recordStoreException.printStackTrace();
                return;
            }
            catch (IOException iOException4) {
                IOException iOException5 = iOException4;
                iOException4.printStackTrace();
                return;
            }
        }
        {
            catch (Throwable throwable2) {
                try {
                    if (throwable != null) {
                        throwable.closeRecordStore();
                    }
                    if (filterInputStream != null) {
                        filterInputStream.close();
                    }
                }
                catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                    throwable = recordStoreNotOpenException;
                    recordStoreNotOpenException.printStackTrace();
                }
                catch (RecordStoreException recordStoreException) {
                    throwable = recordStoreException;
                    recordStoreException.printStackTrace();
                }
                catch (IOException iOException) {
                    throwable = iOException;
                    iOException.printStackTrace();
                }
                throw throwable2;
            }
        }
    }

    public final int sub_568(Class_14d3 class_14d3) {
        int n = 0;
        int n2 = this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][5];
        int n3 = this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][6];
        this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][5] = class_14d3.sub_32c(this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][5]);
        this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][6] = class_14d3.sub_380(this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][6]);
        if (n2 != this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][5] || n3 != this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][6]) {
            this.var_759[this.var_89a[this.var_639][this.var_8e6]] = false;
        }
        if (!this.var_6f9[this.var_89a[this.var_639][this.var_8e6]] && class_14d3.sub_255()) {
            if (this.var_5ce[this.var_639]) {
                this.sub_52();
            } else {
                this.var_7f1 += this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][3];
            }
            this.var_6f9[this.var_89a[this.var_639][this.var_8e6]] = true;
            this.var_8e6 = 0;
        }
        this.sub_1a1(true);
        this.sub_4bb();
        Class_2b1.sub_279();
        if (class_14d3.sub_255()) {
            this.var_1160 = 0;
            this.sub_dd();
            if (this.var_7f1 == 4 && !this.sub_bb(0)) {
                n = -1;
            } else if (this.var_7f1 == 9 && !this.sub_bb(2)) {
                n = -2;
            } else if (this.var_7f1 == 18 && !this.sub_bb(3)) {
                n = -3;
            } else if (this.var_7f1 == 6 && !this.sub_bb(5)) {
                n = -4;
            } else if (this.var_7f1 == 22 && !this.sub_bb(6)) {
                n = -5;
            } else if (this.var_7f1 == 27 && !this.sub_bb(4)) {
                return 44;
            }
        }
        return n;
    }

    protected void sub_52() {
        int n = -this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][3];
        if (n == 1) {
            n = 0;
        }
        if (n == 5) {
            n = 1;
            ++this.var_7f1;
        }
        if (n == 7) {
            n = 5;
        }
        if (!this.sub_bb(n) || n == 1) {
            this.sub_12c(n);
            this.var_1215[n] = true;
        }
    }

    public final void sub_e8() {
        if (!this.var_f96 && (this.var_bc4 > 0 || this.var_c50 > 0 || this.var_e22)) {
            this.var_61.sub_11().sub_237().setViewport(Class_410.var_a97 / 2 - this.var_d59 / 2, Class_410.var_aa9 / 2 - this.var_d89 / 2, this.var_d59, this.var_d89);
            this.var_61.sub_11().sub_49(this.var_d59, this.var_d89);
            Class_6af.var_146.setColor(0);
            this.var_61.sub_11().sub_d1(Class_6af.var_146);
            if (this.var_c50 > 0 || this.var_e22) {
                Class_6af.var_179.setIdentity();
                Class_6af.var_179.postTranslate(0.0f, 0.2f, -2.5f);
                Class_6af.var_179.postRotate(180.0f, 0.0f, 1.0f, 0.0f);
                Class_6af.var_179.postRotate(60.0f, 1.0f, 0.0f, 0.0f);
                Class_6af.var_179.postRotate(this.var_dc3, 0.0f, 0.0f, 1.0f);
                int n = this.var_e22 ? this.var_e49 : this.var_bea[this.var_c50 - 1];
                this.var_61.sub_11().sub_198((Node)Class_6af.var_ee9.sub_b2(n, this.var_dc3).sub_16c(), Class_6af.var_179);
            } else if (this.var_bc4 > 0) {
                if (this.var_c98 == null) {
                    int n = this.var_bb8[this.var_bc4 - 1];
                    Class_15e0 class_15e0 = this;
                    try {
                        String string = "/images/tc.png";
                        for (int i = 0; i < 5; ++i) {
                            if (!class_15e0.sub_45a(n, i)) continue;
                            if (i == 0 || i == 1) {
                                string = "/images/tc.png";
                                break;
                            }
                            if (i == 2) {
                                string = "/images/tsn.png";
                                break;
                            }
                            if (i == 3) {
                                string = "/images/td.png";
                                break;
                            }
                            if (i != 4) break;
                            string = "/images/tf.png";
                            break;
                        }
                        Class_15e0 class_15e02 = class_15e0;
                        class_15e02.var_c98 = new Class_1253(Class_14d3.sub_453("/levels/" + class_15e0.var_52e[n], string, true));
                    }
                    catch (IOException iOException) {}
                }
                Class_6af.var_179.setIdentity();
                Class_6af.var_179.postTranslate(0.0f, 1.0f, -2.5f);
                Class_6af.var_179.postRotate(-45.0f, 1.0f, 0.0f, 0.0f);
                Class_6af.var_179.postRotate(this.var_dc3, 0.0f, 0.0f, 1.0f);
                Class_6af.var_179.postScale(0.6f, 0.6f, 0.6f);
                this.var_c98.sub_145(this.var_61.sub_11(), Class_6af.var_179);
            }
            this.var_61.sub_11().sub_237().setViewport(0, 0, Class_410.var_a97, Class_410.var_aa9);
            return;
        }
        this.var_61.sub_11().sub_237().setViewport(0, 0, 1, 1);
        this.var_61.sub_11().sub_d1(Class_6af.var_146);
        this.var_61.sub_11().sub_237().setViewport(0, 0, Class_410.var_a97, Class_410.var_aa9);
        this.var_61.sub_11().sub_49(Class_410.var_a97, Class_410.var_aa9);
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
        int n;
        this.var_7f1 = 0;
        for (n = 0; n < this.var_6a0; ++n) {
            this.var_6f9[n] = false;
        }
        for (n = 0; n < this.var_6a0; ++n) {
            this.var_6d5[n][5] = 0;
        }
        for (n = 0; n < this.var_6a0; ++n) {
            this.var_6d5[n][6] = 0;
        }
        this.sub_1a1(false);
        this.var_1160 = 0;
        this.sub_dd();
        this.sub_4bb();
    }

    public final void sub_65e() {
        RecordStore recordStore = null;
        byte[] byArray = null;
        Object object = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream((OutputStream)object);
        try {
            int n;
            dataOutputStream.writeByte(111);
            dataOutputStream.writeUTF(Class_2b1.sub_342());
            byArray = Class_1977.sub_107(var_1074, true, Class_e06.sub_606(object.toByteArray()));
            dataOutputStream.close();
            object.close();
            object = new ByteArrayInputStream(byArray);
            object = new DataInputStream((InputStream)object);
            if (Class_2b1.sub_dbb((DataInputStream)object).compareTo("OK") != 0) {
                Class_1164.sub_52d(15);
                return;
            }
            if (Class_2b1.sub_342().length() == 0) {
                Class_2b1.sub_3a1(Class_2b1.sub_dbb((DataInputStream)object));
                Class_2b1.sub_279();
            }
            if ((n = ((DataInputStream)object).readByte()) == 0) {
                n = ((DataInputStream)object).readInt();
                byArray = new byte[n];
                ((DataInputStream)object).read(byArray);
                recordStore = RecordStore.openRecordStore((String)this.var_969, (boolean)true, (int)0, (boolean)false);
                recordStore.setRecord(1, byArray, 0, byArray.length);
                try {
                    if (recordStore != null) {
                        recordStore.closeRecordStore();
                    }
                }
                catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                    object = recordStoreNotOpenException;
                    recordStoreNotOpenException.printStackTrace();
                }
                catch (RecordStoreException recordStoreException) {
                    object = recordStoreException;
                    recordStoreException.printStackTrace();
                }
            } else {
                Class_1164.sub_52d(28);
                return;
            }
            this.sub_505();
            this.sub_1a1(false);
            this.var_1160 = 0;
            this.sub_dd();
            Class_2b1.sub_201();
            this.var_61.sub_9ff();
            Class_1164.sub_52d(29);
        }
        catch (InvalidRecordIDException invalidRecordIDException) {
            try {
                recordStore.addRecord(byArray, 0, byArray.length);
            }
            catch (RecordStoreException recordStoreException) {
                return;
            }
        }
        catch (RecordStoreException recordStoreException) {
            Class_1164.sub_52d(15);
            return;
        }
        catch (IOException iOException) {
            Class_1164.sub_52d(15);
            return;
        }
    }

    /*
     * Loose catch block
     */
    public final void sub_67a() {
        Object object;
        DataOutputStream dataOutputStream;
        Throwable throwable;
        block35: {
            byte by;
            Object object2;
            block34: {
                throwable = null;
                object2 = new ByteArrayOutputStream();
                dataOutputStream = new DataOutputStream((OutputStream)object2);
                throwable = RecordStore.openRecordStore((String)this.var_969, (boolean)false, (int)0, (boolean)false);
                object = throwable.getRecord(1);
                dataOutputStream.writeByte(111);
                dataOutputStream.writeUTF(Class_2b1.sub_342());
                dataOutputStream.writeInt(((Object)object).length);
                dataOutputStream.write((byte[])object);
                object = Class_1977.sub_107(var_1017, true, Class_e06.sub_606(object2.toByteArray()));
                object2 = new ByteArrayInputStream((byte[])object);
                object2 = new DataInputStream((InputStream)object2);
                if (Class_2b1.sub_dbb((DataInputStream)object2).compareTo("OK") == 0) break block34;
                Class_1164.sub_52d(15);
                try {
                    if (throwable != null) {
                        throwable.closeRecordStore();
                    }
                    dataOutputStream.close();
                    return;
                }
                catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                    object2 = recordStoreNotOpenException;
                    recordStoreNotOpenException.printStackTrace();
                    return;
                }
                catch (RecordStoreException recordStoreException) {
                    object2 = recordStoreException;
                    recordStoreException.printStackTrace();
                    return;
                }
                catch (IOException iOException) {
                    object2 = iOException;
                    iOException.printStackTrace();
                    return;
                }
            }
            if (Class_2b1.sub_342().length() == 0) {
                Class_2b1.sub_3a1(Class_2b1.sub_dbb((DataInputStream)object2));
                Class_2b1.sub_279();
            }
            if ((by = ((DataInputStream)object2).readByte()) == 0) {
                Class_1164.sub_52d(27);
                break block35;
            }
            Class_1164.sub_52d(16);
        }
        try {
            if (throwable != null) {
                throwable.closeRecordStore();
            }
            dataOutputStream.close();
            return;
        }
        catch (RecordStoreNotOpenException recordStoreNotOpenException) {
            object = recordStoreNotOpenException;
            recordStoreNotOpenException.printStackTrace();
            return;
        }
        catch (RecordStoreException recordStoreException) {
            object = recordStoreException;
            recordStoreException.printStackTrace();
            return;
        }
        catch (IOException iOException) {
            object = iOException;
            iOException.printStackTrace();
            return;
        }
        catch (RecordStoreException recordStoreException) {
            Class_1164.sub_52d(15);
            try {
                if (throwable != null) {
                    throwable.closeRecordStore();
                }
                dataOutputStream.close();
                return;
            }
            catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                object = recordStoreNotOpenException;
                recordStoreNotOpenException.printStackTrace();
                return;
            }
            catch (RecordStoreException recordStoreException2) {
                object = recordStoreException2;
                recordStoreException2.printStackTrace();
                return;
            }
            catch (IOException iOException) {
                object = iOException;
                iOException.printStackTrace();
                return;
            }
        }
        catch (IOException iOException) {
            Class_1164.sub_52d(15);
            {
                catch (Throwable throwable2) {
                    try {
                        if (throwable != null) {
                            throwable.closeRecordStore();
                        }
                        dataOutputStream.close();
                    }
                    catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                        throwable = recordStoreNotOpenException;
                        recordStoreNotOpenException.printStackTrace();
                    }
                    catch (RecordStoreException recordStoreException) {
                        throwable = recordStoreException;
                        recordStoreException.printStackTrace();
                    }
                    catch (IOException iOException2) {
                        throwable = iOException2;
                        iOException2.printStackTrace();
                    }
                    throw throwable2;
                }
            }
            try {
                if (throwable != null) {
                    throwable.closeRecordStore();
                }
                dataOutputStream.close();
                return;
            }
            catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                object = recordStoreNotOpenException;
                recordStoreNotOpenException.printStackTrace();
                return;
            }
            catch (RecordStoreException recordStoreException) {
                object = recordStoreException;
                recordStoreException.printStackTrace();
                return;
            }
            catch (IOException iOException3) {
                object = iOException3;
                iOException3.printStackTrace();
                return;
            }
        }
    }

    public final boolean sub_6fa(int n, int n2) {
        this.var_13e8 = n;
        this.var_142a = n2;
        return false;
    }

    public final void sub_762(int n, int n2) {
        int n3;
        if (this.var_13be) {
            this.var_1333 = -1;
            this.var_135a = -1;
            this.var_13be = false;
            return;
        }
        if (super.sub_6fa(n, n2)) {
            this.var_1318 = true;
            return;
        }
        if (this.var_f96) {
            this.var_1318 = this.var_f63.sub_28c(n - (Class_410.var_a97 - this.var_d59) / 2, n2 - (Class_410.var_aa9 - this.var_d89) / 2);
            return;
        }
        if (this.var_bc4 > 0 || this.var_c50 > 0) {
            this.sub_1ef(0);
            return;
        }
        if (this.var_e22) {
            if (n >= (Class_410.var_a97 - this.var_d59) / 2 + 2 - 3 - 10 && n <= (Class_410.var_a97 - this.var_d59) / 2 + 2 + 13 + 6 + 10 && n2 >= Class_410.var_aa9 / 2 + this.var_d89 / 2 - 56 - 3 - 10 && n2 <= Class_410.var_aa9 / 2 + this.var_d89 / 2 - 43 + 6 + 10) {
                KORa.sub_178();
                this.sub_1ef(Class_410.sub_352());
                this.var_1318 = true;
                return;
            }
            if (n >= (Class_410.var_a97 + this.var_d59) / 2 - 2 - 13 - 3 - 10 && n <= (Class_410.var_a97 + this.var_d59) / 2 - 2 + 6 + 10 && n2 >= Class_410.var_aa9 / 2 + this.var_d89 / 2 - 56 - 3 - 10 && n2 <= Class_410.var_aa9 / 2 + this.var_d89 / 2 - 43 + 6 + 10) {
                KORa.sub_178();
                this.sub_1ef(Class_410.sub_39a());
                this.var_1318 = true;
                return;
            }
            if (n >= (Class_410.var_a97 - this.var_d59) / 2 && n <= (Class_410.var_a97 + this.var_d59) / 2 && n2 >= (Class_410.var_aa9 - this.var_d89) / 2 && n2 <= (Class_410.var_aa9 + this.var_d89) / 2) {
                KORa.sub_178();
                this.var_e55 = true;
                this.var_e22 = false;
                this.var_e64 = false;
                return;
            }
            this.var_e22 = false;
            return;
        }
        if (this.var_e64) {
            int n4 = 14 + this.var_ae8.getHeight() + 5;
            if (n4 < 120) {
                n4 = 120;
            }
            int n5 = (Class_410.var_a97 - 228) / 2;
            int n6 = (Class_410.var_aa9 - n4) / 2;
            if (n >= n5 && n <= n5 + 228 && n2 >= n6 && n2 <= n6 + n4) {
                if (this.var_5ce[this.var_639] || this.var_6d5[this.var_89a[this.var_639][this.var_8e6]][0] == 6 || this.sub_24e()) {
                    this.var_e55 = true;
                    this.var_e64 = false;
                } else {
                    this.var_e22 = true;
                }
                KORa.sub_178();
                return;
            }
            this.var_e64 = false;
            return;
        }
        for (n3 = 0; n3 < this.var_47c.length; ++n3) {
            if (this.var_47c[n3][2] < 0 || this.var_e55 || n3 != this.var_639) continue;
            int n7 = 15;
            if (Class_2b1.sub_4fe()) {
                n7 = 30;
            }
            int n8 = this.var_5ce[n3] ? n7 * 30 / 9 : n7 * (1 + (this.var_47c[n3][2] < this.var_8d0 ? this.var_47c[n3][2] : this.var_8d0));
            int n9 = 0;
            int n10 = 0;
            if ((int)this.var_1b8 + this.var_47c[n3][0] + 145 > Class_410.var_a97) {
                n9 = -145;
            }
            if ((int)this.var_1d7 + this.var_47c[n3][1] + n8 > Class_410.var_aa9) {
                n10 = -n8;
            }
            if (this.var_5ce[n3] && n >= (int)this.var_1b8 + this.var_47c[n3][0] + n9 + 2 && n <= (int)this.var_1b8 + this.var_47c[n3][0] + n9 + 2 + 145 && n2 >= (int)this.var_1d7 + this.var_47c[n3][1] + n10 + 2 && n2 <= (int)this.var_1d7 + this.var_47c[n3][1] + n10 + 2 + n8) {
                KORa.sub_178();
                this.sub_2ea();
                this.var_1318 = true;
                return;
            }
            for (n8 = 0; n8 < this.var_47c[n3][2]; ++n8) {
                if (n < (int)this.var_1b8 + this.var_47c[n3][0] + n9 || n > (int)this.var_1b8 + this.var_47c[n3][0] + n9 + 145 || n2 < (int)this.var_1d7 + this.var_47c[n3][1] + n10 + n7 * (n8 + 1) || n2 > (int)this.var_1d7 + this.var_47c[n3][1] + n10 + n7 * (n8 + 1) + n7) continue;
                if (this.var_8e6 == n8) {
                    KORa.sub_178();
                    this.sub_2ea();
                } else {
                    this.var_8e6 = n8;
                }
                this.var_1318 = true;
                return;
            }
        }
        for (n3 = 0; n3 < this.var_47c.length; ++n3) {
            if (n3 == this.var_639 || this.var_47c[n3][2] < 0 || n < (int)this.var_1b8 + this.var_47c[n3][0] - 25 || n > (int)this.var_1b8 + this.var_47c[n3][0] - 25 + 49 || n2 < (int)this.var_1d7 + this.var_47c[n3][1] - 26 || n2 > (int)this.var_1d7 + this.var_47c[n3][1] - 26 + 49) continue;
            KORa.sub_178();
            this.var_639 = n3;
            this.var_614 = 0.0f;
            this.var_8e6 = 0;
            this.sub_1ea(this.var_47c[this.var_639][0], this.var_47c[this.var_639][1]);
            this.var_1318 = true;
            return;
        }
    }

    public final void sub_72d(int n, int n2) {
        for (int i = 0; i < this.var_47c.length; ++i) {
            if (this.var_47c[i][2] < 0 || this.var_e55 || i != this.var_639) continue;
            int n3 = 9;
            if (Class_2b1.sub_4fe()) {
                n3 = 16;
            }
            int n4 = this.var_5ce[i] ? n3 * 30 / 9 : n3 * (1 + (this.var_47c[i][2] < this.var_8d0 ? this.var_47c[i][2] : this.var_8d0));
            int n5 = 0;
            int n6 = 0;
            if ((int)this.var_1b8 + this.var_47c[i][0] + 95 > Class_410.var_a97) {
                n5 = -95;
            }
            if ((int)this.var_1d7 + this.var_47c[i][1] + n4 > Class_410.var_aa9) {
                n6 = -n4;
            }
            for (n4 = 0; n4 < this.var_47c[i][2]; ++n4) {
                if (n < (int)this.var_1b8 + this.var_47c[i][0] + n5 || n > (int)this.var_1b8 + this.var_47c[i][0] + n5 + 95 || n2 < (int)this.var_1d7 + this.var_47c[i][1] + n6 + n3 * (n4 + 1) || n2 > (int)this.var_1d7 + this.var_47c[i][1] + n6 + n3 * (n4 + 1) + n3) continue;
                this.var_8e6 = n4;
                return;
            }
        }
        if (this.var_1333 >= 0 && this.var_135a >= 0) {
            this.var_252 += n - this.var_1333;
            this.var_2cc += n2 - this.var_135a;
            this.sub_229();
            this.var_39f = 1000 * (this.var_252 - (int)this.var_1b8);
            this.var_3aa = 1000 * (this.var_2cc - (int)this.var_1d7);
        }
        this.var_1333 = n;
        this.var_135a = n2;
        if (Math.abs(n2 - this.var_142a) > 20 || Math.abs(n - this.var_13e8) > 20) {
            this.var_13be = true;
        }
    }
}

