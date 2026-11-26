import java.io.IOException;
import java.io.InputStream;
import java.util.Random;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.m3g.Background;
import javax.microedition.m3g.Transform;

public class Class_14d3 extends Class_172d {
    protected int var_100 = 0;
    protected int var_1e7 = 0;
    private Image var_200 = null;
    protected String[] var_222 = null;
    protected int[] var_259 = null;
    protected String var_2d1 = "";
    protected Class_a04 var_2e7 = null;
    protected int var_34b = 0;
    protected Class_a40 var_359 = null;
    public static byte var_3ab = 21;
    protected static int var_423 = 0;
    protected int[] var_508 = null;
    protected String[] var_526 = new String[]{"PLAYER", "JILL", "JOHN", "JIMM", "JAMES", "JUSTIN"};
    private int var_54c = 0;
    public int var_599 = 20;
    protected Class_e06 var_5f3 = null;
    private boolean var_646 = true;
    public static int var_685 = 0;
    public static int var_69c = 0;
    public static int var_723 = 0;
    public static String var_775 = null;
    public static int var_7bd = 0;
    public static int var_7d6 = 0;
    public static int var_814 = 0;
    public static int var_843 = 0;
    public static int[] var_869 = null;
    public static int var_88f = 0;
    public static int var_8cb = 0;
    public static int var_8dd = 0;
    public static boolean var_934 = false;
    public static String var_9bc = "";
    public static boolean var_9e5 = false;
    private Background var_a49 = null;
    private float var_a71 = 0.0F;
    private Class_1253[] var_aa0 = null;
    private int var_ac5 = 0;
    private Transform var_b0f = null;
    private float var_b4f = 7.0F;
    protected Image var_b8a = null;
    protected Image var_baf = null;
    protected float var_bbb = 0.0F;
    private int[] var_bd4 = null;
    private int[] var_c00 = null;
    private float var_c4c = 0.0F;
    private int var_c8e = 64;
    protected int var_caa = 33;
    private int var_d09 = 0;
    protected boolean var_d1e = true;
    protected boolean var_d78 = false;
    private Class_bcd var_d86 = null;
    protected int var_d91 = 92;
    public boolean var_ddc = false;
    private static int var_e7b = 0;
    private boolean var_ea4 = false;
    private Image var_eca = null;
    private Image var_f03 = null;
    public static int var_f30 = 0;

    public Class_14d3() {
        var_3ab = 21;
        Class_1022.var_13af = false;
    }

    public Class_14d3(Class_14e6 var1) {
        var_3ab = 21;
        var_9e5 = false;
        this.var_61 = var1;
        this.sub_2bf();
        Class_1022.var_13af = false;
    }

    public void sub_36() {
        InputStream var1;
        (var1 = Class_869.sub_2a(var_9bc)).skip((long)var_69c);
        var_814 = 2;
        var_7d6 = Class_6fa.sub_8a(var1);
        var_934 = Class_6fa.sub_8a(var1) > 0;
        if (var_723 == -10) {
            var_723 = Class_6fa.sub_8a(var1);
        } else {
            Class_6fa.sub_8a(var1);
        }

        var_88f = Class_6fa.sub_8a(var1);
        var_869 = new int[var_843 = Class_6fa.sub_8a(var1)];
        if (var_843 > 3) {
            boolean var2;
            for (int var3 = 0; var3 < 4; var3++) {
                do {
                    var2 = true;
                    var_869[var3] = KORa.var_38f.nextInt(5);
                    if (var_869[var3] == var_723) {
                        var2 = false;
                    } else {
                        for (int var4 = 0; var4 < var3; var4++) {
                            if (var_869[var3] == var_869[var4]) {
                                var2 = false;
                            }
                        }
                    }
                } while (var2);
            }

            var_869[4] = var_723;
        } else {
            boolean var5;
            for (int var6 = 0; var6 < var_843; var6++) {
                do {
                    var5 = true;
                    int var7 = var_88f;
                    if (var_88f == 3) {
                        var7 = 4;
                    }

                    if ((var7 = KORa.var_38f.nextInt(4) + var7 - 1) == 3) {
                        var7 = 2;
                    } else if (var7 == 4) {
                        var7 = 3;
                    } else if (var7 == 5) {
                        var7 = 4;
                    } else if (var7 == 2) {
                        var7 = 5;
                    }

                    var_869[var6] = var7;
                    if (var_869[var6] == var_723) {
                        var5 = false;
                    } else {
                        for (int var9 = 0; var9 < var6; var9++) {
                            if (var_869[var6] == var_869[var9]) {
                                var5 = false;
                            }
                        }
                    }
                } while (var5);
            }
        }

        var1.close();
    }

    protected void sub_170() {
        this.var_5f3 = new Class_1124(this.var_61.getWidth(), this.var_61.getHeight());
        this.var_5f3.sub_1d4(this.var_2e7.sub_381());

        for (int var1 = 0; var1 < this.var_1e7; var1++) {
            this.var_5f3.sub_1c0(this.var_359.sub_1df(var1));
        }

        this.var_5f3.sub_3e3((byte)0);
        this.var_5f3.sub_25e(var_8cb);
    }

    public final int sub_67() {
        return this.var_100;
    }

    public final int sub_7b() {
        return this.var_1e7;
    }

    public final String sub_c1(int var1) {
        return var1 >= this.var_1e7 ? "" : this.var_222[var1];
    }

    public final int sub_11f(int var1) {
        return var1 >= this.var_1e7 ? -1 : this.var_259[var1];
    }

    public final Class_a04 sub_137() {
        return this.var_2e7;
    }

    public final int sub_162() {
        return 0;
    }

    public void sub_3b6() {
        this.var_ea4 = false;
        if (!this.var_d78) {
            this.sub_42d();
        }

        var_3ab = 20;
        this.var_c4c = 0.0F;
    }

    public void sub_42d() {
        try {
            if (!var_9e5) {
                try {
                    this.sub_36();
                } catch (IOException var2) {
                }

                var_9e5 = true;
            }

            this.var_2d1 = var_775;
            this.var_100 = var_814;
            this.var_1e7 = var_843 + 1;
            this.var_222 = new String[this.var_1e7];
            if (var_723 < 50) {
                this.var_222[0] = Class_654.var_b[var_723];
            }

            for (int var1 = 0; var1 < var_843; var1++) {
                this.var_222[var1 + 1] = Class_654.var_b[var_869[var1]];
            }

            this.var_259 = new int[this.var_1e7];
            this.var_508 = new int[this.var_1e7];

            for (int var4 = 0; var4 < this.var_1e7; this.var_508[var4] = var4++) {
                this.var_259[var4] = var4;
            }

            this.var_259[0] = var_e7b;
            this.var_259[var_e7b] = 0;
            var_e7b = 0;
            this.var_d78 = true;
        } catch (Exception var3) {
            var3.printStackTrace();
        }
    }

    public int sub_16b() {
        return -1;
    }

    public void sub_40a() {
        if (this.var_359 != null) {
            this.var_359.sub_419();
        }

        this.var_359 = null;
        this.var_5f3 = null;
        Class_670.sub_96();
        this.var_d78 = false;
        System.gc();
    }

    public final void sub_3d7() {
        if (var_3ab == 24 || var_3ab == 25) {
            this.var_359.sub_3d7();
        }
    }

    public final void sub_28b() {
        if (var_3ab == 25) {
            var_3ab = 24;
            this.var_359.sub_28b();
        }
    }

    public static int sub_17a() {
        return var_3ab;
    }

    public void sub_83(float var1) {
        try {
            this.var_5f3.sub_492(var1);

            for (int var4 = 1; var4 < this.var_1e7; var4++) {
                int var2;
                if (this.var_359.sub_1df(var4).sub_7e6()
                    && (var2 = this.var_359.sub_1df(var4).sub_5f0()) < this.var_bd4.length
                    && var2 >= 0
                    && this.var_bd4[var2] < 0) {
                    this.var_bd4[var2] = this.var_359.sub_1df(var4).sub_610();
                    if (this.var_c00[var2] >= 0) {
                        this.var_5f3.sub_17(this.var_c00[var2] - this.var_bd4[var2]);
                    }
                }
            }

            int var5;
            if (this.var_359.sub_1df(0).sub_7e6() && (var5 = this.var_359.sub_1df(0).sub_5f0()) < this.var_c00.length && var5 >= 0 && this.var_c00[var5] < 0) {
                this.var_c00[var5] = this.var_359.sub_1df(0).sub_610();
                if (this.var_bd4[var5] >= 0) {
                    this.var_5f3.sub_17(this.var_c00[var5] - this.var_bd4[var5]);
                }
            }
        } catch (Exception var3) {
        }
    }

    protected void sub_2bf() {
        if (Class_2b1.var_8f9.length() > 0) {
            this.var_526[0] = Class_2b1.var_8f9;
        }
    }

    public void sub_2f1(float var1) {
        this.sub_2bf();
        if (var_3ab >= 24 && var_3ab < 200) {
            this.var_359.sub_2f1(var1);
            this.sub_83(var1);
            if (var_3ab == 27) {
                this.var_bbb = this.var_bbb - var1 * (this.var_bbb + 3.0F) * 7.0F;
                if (this.var_bbb < 0.0F) {
                    this.var_bbb = 0.0F;
                    return;
                }
            }
        } else {
            if (var_3ab == 23) {
                float var2 = var1 * 3.0F;
                this.var_a71 = this.var_a71 + this.var_a71 * var2 * (this.var_a71 + 0.3F) / 3.5F;
                if (this.var_a71 > this.var_b4f * 2.0F) {
                    var_3ab = 24;
                }

                return;
            }

            if (var_3ab == 20 && this.var_c4c < (float)this.var_caa) {
                this.var_c4c = this.var_c4c + (float)this.var_caa * var1 * 10.0F;
                if (this.var_c4c >= (float)this.var_caa) {
                    this.var_c4c = (float)this.var_caa;
                    Class_14d3 var4 = this;

                    try {
                        var_3ab = 21;
                        var4.sub_2df();
                        if (var4.var_d1e) {
                            var4.var_d09++;
                            Class_14e6.sub_155();
                        }

                        if (var4.var_646) {
                            if (!Class_2b1.var_610) {
                                System.gc();
                            }

                            var4.var_646 = false;
                        }

                        var4.sub_1ab(var4.var_61.sub_48());
                        var4.var_61.flushGraphics();
                        Class_2b1.sub_c65(var_7d6);
                        Class_670.sub_1c();
                        var4.sub_f8();
                        if (var4.var_d1e) {
                            var4.var_d09++;
                            Class_14e6.sub_155();
                        }

                        var4.sub_2c9();
                        if (var4.var_d1e) {
                            var4.var_d09++;
                            Class_14e6.sub_155();
                        }

                        var4.sub_32b();
                        var4.sub_170();
                        var4.sub_3e();
                        var4.var_359.sub_3b6();
                        if (var4.var_d1e) {
                            var4.var_d09++;
                            Class_14e6.sub_155();
                        }

                        var_3ab = 22;
                        if (var4.var_d1e) {
                            var4.var_d09++;
                            Class_14e6.sub_155();
                        }

                        return;
                    } catch (Exception var3) {
                        var3.printStackTrace();
                    }
                }
            }
        }
    }

    protected final void sub_1bf(Graphics var1) {
        if (this.sub_255()) {
            if (this.var_eca == null) {
                try {
                    if (Class_410.var_a97 > 200) {
                        this.var_eca = Image.createImage(Class_869.sub_2a("/images/w.png"));
                    } else {
                        this.var_eca = Image.createImage(Class_869.sub_2a("/images/ws.png"));
                    }
                } catch (IOException var2) {
                }
            }

            if (Class_2b1.sub_9fc() == 0) {
                var1.drawRegion(
                    this.var_eca,
                    0,
                    0,
                    this.var_eca.getWidth(),
                    this.var_eca.getHeight(),
                    0,
                    (var1.getClipWidth() - this.var_eca.getWidth()) / 2,
                    var1.getClipHeight() / 12,
                    20
                );
            } else {
                var1.drawRegion(
                    this.var_eca,
                    0,
                    0,
                    this.var_eca.getWidth(),
                    this.var_eca.getHeight(),
                    5,
                    11 * var1.getClipWidth() / 12 - this.var_eca.getHeight(),
                    (var1.getClipHeight() - this.var_eca.getWidth()) / 2,
                    20
                );
            }
        } else {
            if (this.var_f03 == null) {
                try {
                    if (Class_410.var_a97 > 200) {
                        this.var_f03 = Image.createImage(Class_869.sub_2a("/images/lo.png"));
                    } else {
                        this.var_f03 = Image.createImage(Class_869.sub_2a("/images/los.png"));
                    }
                } catch (IOException var3) {
                }
            }

            if (Class_2b1.sub_9fc() == 0) {
                var1.drawRegion(
                    this.var_f03,
                    0,
                    0,
                    this.var_f03.getWidth(),
                    this.var_f03.getHeight(),
                    0,
                    (var1.getClipWidth() - this.var_f03.getWidth()) / 2,
                    var1.getClipHeight() / 12,
                    20
                );
            } else {
                var1.drawRegion(
                    this.var_f03,
                    0,
                    0,
                    this.var_f03.getWidth(),
                    this.var_f03.getHeight(),
                    5,
                    11 * var1.getClipWidth() / 12 - this.var_f03.getHeight(),
                    (var1.getClipHeight() - this.var_f03.getWidth()) / 2,
                    20
                );
            }
        }
    }

    public void sub_e8() {
        if (var_3ab >= 24 && this.var_359 != null) {
            this.var_359.sub_e8();
        } else {
            if (var_3ab == 23) {
                this.var_61.sub_11().sub_d1(this.var_a49);
                this.var_61.sub_11().sub_d1(this.var_a49);
                this.var_b0f.setIdentity();
                this.var_b0f.postTranslate(0.0F, 0.0F, -3.0F);
                this.var_b0f.postRotate(0.0F, 1.0F, 0.0F, 0.0F);
                this.var_b0f.postScale(this.var_a71, this.var_a71, 0.0F);
                this.var_aa0[0].sub_145(this.var_61.sub_11(), this.var_b0f);
            }
        }
    }

    protected void sub_22() {
    }

    protected void sub_180(Graphics var1) {
        if (this.var_359 != null) {
            Class_1022 var2 = this.var_359.sub_1df(0);
            int var3 = 0;

            for (int var4 = 1; var4 < this.var_1e7; var4++) {
                if (this.var_359.sub_1df(var4).sub_914() > var2.sub_914()) {
                    var3++;
                }
            }

            this.var_5f3.sub_3a8(var3);
            this.var_5f3.sub_50f(var2.sub_93f());
            this.var_5f3.sub_207(this.sub_109());
            this.var_5f3.sub_244(var2.sub_870());
            this.sub_22();
            this.var_5f3.sub_30e(this.var_359.sub_f7());
            this.var_5f3.sub_358((int)(var2.sub_63b().sub_6a7() * 100.0F));
            this.var_5f3.sub_377((int)(var2.sub_63b().sub_6a7() / var2.sub_b6().sub_b0() * 100.0F));
            this.var_5f3.sub_4f2(var1);
        }
    }

    protected int sub_109() {
        return this.var_359.sub_1df(0).sub_870();
    }

    public final Class_e06 sub_21d() {
        return this.var_5f3;
    }

    protected void sub_1d6(Graphics var1) {
        for (int var2 = 0; var2 < this.var_1e7 && var2 < 4; var2++) {
            byte var6 = 30;
            if (Class_410.var_aa9 <= 240) {
                var6 = 22;
            }

            int var7 = this.var_1e7;
            if (this.var_1e7 > 3) {
                var7 = 3;
            }

            if ((
                    var7 = (
                            Class_2b1.sub_9fc() == 0
                                ? var1.getClipHeight() - (var7 * var6 << 1) - this.var_599
                                : var1.getClipWidth() - (var7 * var6 << 1) - this.var_599
                        )
                        / 7
                )
                > 16) {
                var7 = 16;
            }

            if (Class_410.var_aa9 <= 240) {
                var7 = 5;
            }

            int var8 = var6 * 2 + var7;
            if (Class_2b1.sub_9fc() % 2 == 1 && (this.var_baf == null || this.var_baf.getWidth() < Class_410.var_a97 - 20)) {
                this.var_baf = Image.createImage(var1.getClipWidth() - 20, var6 * 2);
            }

            if (this.var_b8a == null || this.var_b8a.getWidth() != var1.getClipWidth() - 20) {
                this.var_b8a = Image.createImage(var1.getClipWidth() - 20, var6 * 2);
                Graphics var9;
                Class_410.sub_2cf(var9 = this.var_b8a.getGraphics(), 0, 0, var1.getClipWidth() - 20, var6 << 1, 5592405, 10066329, true);
                var9.setColor(10066329);
                var9.fillRect(var6 * 2 - 1, var6, var1.getClipWidth() - 20 - var6 * 2, var6);
                var9.setColor(7829367);
                var9.drawRect(0, 0, var1.getClipWidth() - 20 - 1, (var6 << 1) - 1);
            }

            int var13 = (int)(var2 % 2 == 0 ? -this.var_bbb : this.var_bbb);
            if (Class_2b1.sub_9fc() == 0) {
                var1.drawImage(this.var_b8a, var13 + 10, var2 * var8 + var7, 20);
                Class_410.var_29a.sub_42f(var1, var2 + 1, var13 + 10 + var6 - 6, var2 * var8 + var7 + (var6 * 2 - Class_410.var_29a.sub_54e()) / 2 + 1);
                Class_410.var_f7
                    .sub_46a(
                        var1,
                        this.var_526[this.var_508[var2]],
                        var13 + var1.getClipWidth() - 10 - (var6 - 7) / 2 - Class_410.var_f7.sub_215(this.var_526[this.var_508[var2]]),
                        var2 * var8 + var7 + (var6 - 7) / 2 - 8 + 4
                    );
                if (var2 == 0) {
                    int var10 = this.var_359.sub_1df(this.var_508[var2]).sub_8a7();
                    Class_410.var_f7
                        .sub_668(
                            var1,
                            (long)var10,
                            var13 + var1.getClipWidth() - 10 - (var6 - 7) / 2 - Class_410.var_f7.sub_6fe((long)var10),
                            var2 * var8 + var7 + var6 + (var6 - 7) / 2 - 8 + 4
                        );
                } else {
                    this.sub_53(var1, var2, var13, 10, var6, var8, var7 + 4, 0);
                }
            } else {
                Graphics var14;
                (var14 = this.var_baf.getGraphics()).drawImage(this.var_b8a, 0, 0, 20);
                Class_410.var_29a.sub_42f(var14, var2 + 1, var13 + var6 - 6, (var6 * 2 - Class_410.var_29a.sub_54e()) / 2 + 1);
                Class_410.var_f7
                    .sub_46a(
                        var14,
                        this.var_526[this.var_508[var2]],
                        var14.getClipWidth() - (var6 - 7) / 2 - Class_410.var_f7.sub_215(this.var_526[this.var_508[var2]]),
                        (var6 - 7) / 2
                    );
                if (var2 == 0) {
                    int var11 = this.var_359.sub_1df(this.var_508[var2]).sub_8a7();
                    Class_410.var_f7
                        .sub_668(
                            var14, (long)var11, var13 + var14.getClipWidth() - (var6 - 7) / 2 - Class_410.var_f7.sub_6fe((long)var11), var6 + (var6 - 7) / 2
                        );
                } else {
                    this.sub_53(var14, 0, var13, 0, var6, var8, 0, 0);
                }

                var1.drawRegion(
                    this.var_baf,
                    0,
                    0,
                    this.var_baf.getWidth(),
                    this.var_baf.getHeight(),
                    5,
                    var1.getClipWidth() - (var7 + var8 * var2) - this.var_baf.getHeight(),
                    (var1.getClipHeight() - this.var_baf.getWidth()) / 2,
                    20
                );
            }
        }
    }

    public void sub_b6(Graphics var1, Image var2) {
        int var3;
        if ((var3 = 14 + var2.getHeight() + 5) < 120) {
            var3 = 120;
        }

        int var4 = (var1.getClipWidth() - 228) / 2;
        int var5 = (var1.getClipHeight() - var3) / 2;
        var1.setColor(0);
        var1.fillRect(var4 + 2, var5 + 2, 228, var3);
        var1.setColor(14540253);
        var1.fillRect(var4, var5, 228, var3);
        var1.setColor(4473924);
        var1.fillRect(var4, var5, 228, 20);
        var5 += 3;
        byte[] var8 = Class_410.sub_129(this.var_d91);
        Class_410.var_415.sub_47f(var1, var8, var4 + 228 - Class_410.var_3b9.sub_277(var8) - 5, var5 - 1);
        var3 = var5 + 25;
        var1.drawImage(var2, var4 + 228 - var2.getWidth() - 3 - 5, var3, 20);
        var5 += 21;
        byte[] var10 = Class_410.sub_129(91);
        int var7 = Class_410.var_3b9.sub_277(var10);
        int var6 = Class_410.var_3b9.sub_256(var_423) + 1;
        var4 += 8;
        Class_410.var_3b9.sub_47f(var1, var10, var4, var5);
        Class_410.var_3b9.sub_42f(var1, var_423, var4 + var7 + 5, var5);
        Class_410.var_3b9.sub_47f(var1, Class_410.sub_129(59), var4 + var7 + var6 + 5, var5);
        var5 += Class_410.var_3b9.sub_54e() + 5;
        byte[] var11 = Class_410.sub_129(60);
        Class_410.var_3b9.sub_47f(var1, var11, var4, var5);
        Class_410.var_3b9.sub_42f(var1, var_843, var4 + var7 + 5, var5);
        var5 += Class_410.var_3b9.sub_54e() + 5;
        byte[] var12 = Class_410.sub_129(165);
        Class_410.var_3b9.sub_47f(var1, var12, var4, var5);
        Class_410.var_3b9.sub_47f(var1, Class_410.sub_129(76 + var_7d6), var4 + var7 + 5, var5);
        var5 += Class_410.var_3b9.sub_54e() + 5;
        byte[] var13 = Class_410.sub_129(138);
        Class_410.var_3b9.sub_47f(var1, var13, var4, var5);
        Class_410.var_3b9.sub_47f(var1, Class_410.sub_129(133 + var_88f), var4 + var7 + 5, var5);
    }

    protected void sub_23f(Graphics var1) {
        if (Class_2b1.sub_9db() == 0) {
            var1.getClipHeight();
        }
    }

    public int sub_2a4() {
        if (var_3ab <= 21) {
            return 55;
        } else {
            return var_3ab > 24 ? 63 : 62;
        }
    }

    public void sub_1ab(Graphics var1) {
        if (var_3ab >= 24) {
            this.var_359.sub_1ab(var1);
        }

        if (var_3ab != 25) {
            if (var_3ab == 24) {
                this.sub_180(var1);
            } else {
                if (var_3ab == 21 || var_3ab == 22) {
                    this.sub_23f(var1);
                } else if (var_3ab == 27) {
                    this.sub_1d6(var1);
                }

                byte[] var2 = Class_410.sub_129(this.sub_2a4());
                if (Class_2b1.sub_9fc() == 0) {
                    Class_410.sub_2cf(
                        var1,
                        0,
                        var1.getClipHeight() - Class_410.var_f7.sub_54e() - this.var_599,
                        var1.getClipWidth(),
                        Class_410.var_f7.sub_54e() + this.var_599,
                        5592405,
                        10066329,
                        true
                    );
                    var1.setColor(10066329);
                    var1.drawLine(
                        0,
                        var1.getClipHeight() - Class_410.var_f7.sub_54e() - this.var_599,
                        var1.getClipWidth(),
                        var1.getClipHeight() - Class_410.var_f7.sub_54e() - this.var_599
                    );
                    if (this.var_d1e && (var_3ab == 21 || var_3ab == 22 || var_3ab == 23)) {
                        if (this.var_d86 == null) {
                            this.var_d86 = new Class_d98(null, -1);
                        }

                        this.var_d86.sub_29(this.var_d09);
                        this.var_d86.sub_109(var1, 0, var1.getClipHeight() - Class_410.var_f7.sub_54e() - this.var_599);
                    }

                    if (Class_2b1.sub_3b()) {
                        Class_410.var_f7.sub_47f(var1, var2, var1.getClipWidth() - Class_410.var_f7.sub_277(var2) - 5, this.var_599 / 2);
                    } else {
                        Class_410.var_f7
                            .sub_47f(
                                var1,
                                var2,
                                var1.getClipWidth() - Class_410.var_f7.sub_277(var2) - 5,
                                var1.getClipHeight() - Class_410.var_f7.sub_54e() - this.var_599 / 2
                            );
                    }

                    if (var_3ab >= 26) {
                        if (Class_2b1.sub_3b()) {
                            var2 = Class_410.sub_129(48);
                            Class_410.var_f7
                                .sub_47f(
                                    var1,
                                    var2,
                                    var1.getClipWidth() - Class_410.var_f7.sub_277(var2) - 5,
                                    var1.getClipHeight() - Class_410.var_f7.sub_54e() - this.var_599 / 2
                                );
                            return;
                        }

                        Class_410.var_f7.sub_47f(var1, Class_410.sub_129(48), 5, var1.getClipHeight() - Class_410.var_f7.sub_54e() - this.var_599 / 2);
                        return;
                    }
                } else {
                    if (this.var_200 == null) {
                        this.var_200 = Image.createImage(var1.getClipHeight(), this.var_599 + Class_410.var_f7.sub_54e());
                    }

                    Graphics var3;
                    Class_410.sub_2cf(
                        var3 = this.var_200.getGraphics(), 0, 0, var3.getClipWidth(), Class_410.var_f7.sub_54e() + this.var_599, 5592405, 10066329, true
                    );
                    var3.setColor(10066329);
                    var3.drawLine(0, this.var_599 + Class_410.var_f7.sub_54e(), var3.getClipWidth(), this.var_599 + Class_410.var_f7.sub_54e());
                    if (this.var_d1e && (var_3ab == 21 || var_3ab == 22 || var_3ab == 23)) {
                        if (this.var_d86 == null) {
                            this.var_d86 = new Class_d98(null, -1);
                        }

                        this.var_d86.sub_29(this.var_d09);
                        this.var_d86.sub_109(var3, 0, 1);
                    }

                    Class_410.var_f7.sub_47f(var3, var2, var3.getClipWidth() - Class_410.var_f7.sub_277(var2) - 5, this.var_599 / 2);
                    if (var_3ab >= 26) {
                        Class_410.var_f7.sub_47f(var3, Class_410.sub_129(48), 5, this.var_599 / 2);
                    }

                    var1.drawRegion(this.var_200, 0, 0, this.var_200.getWidth(), this.var_200.getHeight(), 5, 0, 0, 20);
                }
            }
        }
    }

    protected void sub_53(Graphics var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        var8 = this.var_359.sub_1df(this.var_508[var2]).sub_8a7() - this.var_359.sub_1df(this.var_508[0]).sub_8a7();
        var3 = var3 + var1.getClipWidth() - var4 - (var5 - 7) / 2 - Class_410.var_f7.sub_789((long)var8);
        Class_410.var_f7.sub_731(var1, (long)var8, var3, var2 * var6 + var7 + var5 + (var5 - 7) / 2 - 8);
    }

    public static void sub_267() {
        var_3ab = 27;
    }

    public final void sub_296() {
        var_3ab = 27;
        this.var_bbb = (float)Class_410.var_a97;
    }

    public final void sub_2d6(int var1) {
        for (int var2 = this.var_54c + 1; var2 < this.var_1e7; var2++) {
            if (this.var_508[var2] == var1) {
                this.var_508[var2] = this.var_508[this.var_54c];
            }
        }

        this.var_508[this.var_54c] = var1;
        this.var_54c++;
    }

    public void sub_1ef(int var1) {
        if (var_3ab == 24) {
            if (Class_410.sub_18b(var1) != -6 && Class_410.sub_18b(var1) != -7) {
                this.var_359.sub_1ef(var1);
            } else {
                var_3ab = 25;
                this.var_61.sub_7c7();
            }
        } else if (var_3ab == 22) {
            var_3ab = 24;
        } else {
            if (var_3ab == 26 || var_3ab == 27) {
                if (Class_410.sub_18b(var1) == -6) {
                    var1 = 0;

                    for (int var2 = 0; var2 < this.var_1e7; var2++) {
                        if (this.var_508[var2] == 0) {
                            var1 = var2;
                            break;
                        }
                    }

                    var_e7b = this.var_1e7 - var1 - 1;
                    this.var_61.sub_687();
                    return;
                }

                if (Class_410.sub_18b(var1) == -7 || Class_410.sub_18b(var1) == -5) {
                    if (var_3ab == 26) {
                        var_3ab = 27;
                        return;
                    }

                    if (var_3ab == 27) {
                        this.var_61.sub_73d();
                    }
                }
            }
        }
    }

    public final void sub_314(int var1) {
        if (var_3ab == 24) {
            this.var_359.sub_314(var1);
        }
    }

    public void sub_3e() {
        this.var_bd4 = new int[this.var_2e7.sub_5e() * this.var_100];
        this.var_c00 = new int[this.var_2e7.sub_5e() * this.var_100];

        for (int var1 = 0; var1 < this.var_2e7.sub_5e() * this.var_100; var1++) {
            this.var_bd4[var1] = -1;
            this.var_c00[var1] = -1;
        }
    }

    protected void sub_2df() {
        sub_34b(Class_869.sub_2a("/levels/" + this.var_2d1));
    }

    protected void sub_2c9() {
        this.var_2e7 = new Class_a04(Class_670.var_15b, Class_869.sub_2a("/levels/" + this.var_2d1), var_934);
    }

    protected void sub_32b() {
        if (var_723 >= 50) {
            int var1 = var_723 - 49;
            this.var_359 = new Class_a40(this.var_61, this, Class_869.sub_2a("/cars/" + var1 + ".car"));
        } else {
            this.var_359 = new Class_a40(this.var_61, this);
        }
    }

    public static void sub_34b(InputStream var0) {
        try {
            int var1 = Class_6fa.sub_8a(var0);
            int var2 = Class_6fa.sub_8a(var0);
            var_423 = 0;

            for (int var4 = 1; var4 < var2 + 1; var4++) {
                for (int var5 = 1; var5 < var1 + 1; var5++) {
                    int var3;
                    byte var6;
                    if (((var6 = (byte)Class_6fa.sub_8a(var0)) & sub_3fc(0)) != 0 && (var3 = Class_6fa.sub_8a(var0)) > 0) {
                        var_423 += 10;
                        if (var3 == 15) {
                            var_423 += 10;
                        }
                    }

                    for (int var8 = 1; var8 <= 6; var8++) {
                        if ((var6 & sub_3fc(var8)) != 0) {
                            Class_6fa.sub_8a(var0);
                            Class_6fa.sub_8a(var0);
                        }
                    }
                }
            }

            var0.close();
        } catch (IOException var7) {
        }
    }

    private static int sub_3a4(int var0) {
        byte var1 = 1;

        while (var1 < var0) {
            var1 <<= 1;
        }

        return var1;
    }

    public static int sub_3fc(int var0) {
        byte var1 = 1;

        for (int var2 = 0; var2 < var0; var2++) {
            var1 <<= 1;
        }

        return var1;
    }

    public static Image sub_453(String var0, String var1, boolean var2) {
        return sub_466(Class_869.sub_2a(var0), var1, var2);
    }

    public static Image sub_466(InputStream var0, String var1, boolean var2) {
        try {
            int var3 = Class_6fa.sub_8a(var0);
            int var4 = Class_6fa.sub_8a(var0);
            Image var14 = Image.createImage(Class_869.sub_2a(var1));
            Image[] var15;
            int var5 = (var15 = new Image[]{var14, Class_410.sub_282(var14, 90), Class_410.sub_282(var14, 180), Class_410.sub_282(var14, 270)})[0].getWidth()
                / 8;
            int var6 = var2 ? sub_3a4((var3 + 2) * var5) : (var3 + 2) * var5;
            int var7 = var2 ? sub_3a4((var4 + 2) * var5) : (var4 + 2) * var5;
            if (var6 > 128) {
                var6 = 128;
            }

            if (var7 > 128) {
                var7 = 128;
            }

            Image var8;
            Graphics var9 = (var8 = Image.createImage(var6, var7)).getGraphics();
            Random var10 = new Random();
            if (!var2) {
                var9.setColor(15395562);
                var9.drawRect(0, 0, var6 - 1, var7 - 1);
                var9.setColor(8947848);
                var9.drawRect(1, 1, var6 - 2, var7 - 2);
                Class_410.sub_2cf(var9, 1, 1, var6 - 3, var7 - 2, 13421772, 10066329, true);
            } else {
                for (int var11 = 0; var11 * var5 < var7; var11++) {
                    for (int var12 = 0; var12 * var5 < var6; var12++) {
                        sub_480(var15, var9, var12, var11, 0, var10.nextInt(4), var5, 0, 0);
                    }
                }
            }

            int var21 = (var6 - (var3 + 2) * var5) / 2;
            int var22 = (var7 - (var4 + 2) * var5) / 2;
            var_423 = 0;

            for (int var18 = 1; var18 < var4 + 1; var18++) {
                for (int var19 = 1; var19 < var3 + 1; var19++) {
                    byte var20;
                    if (((var20 = (byte)Class_6fa.sub_8a(var0)) & sub_3fc(0)) != 0) {
                        var2 = Class_6fa.sub_8a(var0);
                        sub_480(var15, var9, var19, var18, var2, Class_6fa.sub_8a(var0), var5, var21, var22);
                        if (var2 > 0) {
                            var_423 += 10;
                            if (var2 == 15) {
                                var_423 += 10;
                            }
                        }
                    }

                    for (int var17 = 1; var17 <= 6; var17++) {
                        if ((var20 & sub_3fc(var17)) != 0) {
                            Class_6fa.sub_8a(var0);
                            Class_6fa.sub_8a(var0);
                        }
                    }
                }
            }

            var0.close();
            var15[0] = null;
            var15[1] = null;
            var15[2] = null;
            var15[3] = null;
            if (!Class_2b1.var_610) {
                System.gc();
            }

            return var8;
        } catch (IOException var13) {
            var13.printStackTrace();
            return null;
        }
    }

    private static void sub_480(Image[] var0, Graphics var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        int var9 = var1.getClipWidth();
        int var10 = var1.getClipHeight();
        var5 = (var5 + Class_2b1.sub_9db()) % 4;
        if (Class_2b1.sub_9db() == 1) {
            int var11 = var3;
            var3 = var2;
            var2 = var9 / var6 - var11 - 1;
        } else if (Class_2b1.sub_9db() == 3) {
            int var13 = var3;
            var3 = var10 / var6 - var2 - 1;
            var2 = var13;
        }

        var1.setClip(var7 + var2 * var6, var8 + var3 * var6, var6, var6);
        if (var5 == 0) {
            var1.drawImage(var0[var5], var7 + var2 * var6 - var6 * (var4 % 8), var8 + var3 * var6 - var6 * (var4 / 8), 20);
        } else if (var5 == 1) {
            var1.drawImage(var0[var5], var7 + var2 * var6 - var6 * (7 - var4 / 8), var8 + var3 * var6 - var6 * (var4 % 8), 20);
        } else if (var5 == 2) {
            var1.drawImage(var0[var5], var7 + var2 * var6 - var6 * (7 - var4 % 8), var8 + var3 * var6 - var6 * (7 - var4 / 8), 20);
        } else if (var5 == 3) {
            var1.drawImage(var0[var5], var7 + var2 * var6 - var6 * (var4 / 8), var8 + var3 * var6 - var6 * (7 - var4 % 8), 20);
        }

        var1.setClip(0, 0, var9, var10);
    }

    public boolean sub_255() {
        return this.var_508[0] == 0;
    }

    protected void sub_f8() {
        try {
            this.var_aa0 = new Class_1253[2];
            if (Class_14e6.var_8c7) {
                this.var_aa0[0] = new Class_1253("/tex/md2.jpg");
            } else {
                this.var_aa0[0] = new Class_1253("/tex/md.jpg");
            }

            this.var_b0f = new Transform();
            this.var_a49 = new Background();
            this.var_a49.setColor(0);
            this.var_b4f = 5880.0F / (float)Class_410.var_aa9;
            this.var_a71 = 2.75F;
        } catch (IOException var1) {
        }
    }

    public int sub_2a8() {
        return this.var_359.sub_1df(0).sub_8a7();
    }

    public int sub_2e6() {
        return 0;
    }

    public int sub_32c(int var1) {
        return var1 > 0 && (this.sub_2a8() <= 0 || this.sub_2a8() >= var1) ? var1 : this.sub_2a8();
    }

    public int sub_380(int var1) {
        return 0;
    }

    public final boolean sub_6fa(int var1, int var2) {
        if (var_3ab >= 26) {
            this.var_ea4 = true;
        }

        if (var_3ab != 24) {
            return true;
        } else {
            return this.var_359 != null ? this.var_359.sub_6fa(var1, var2) : false;
        }
    }

    public final void sub_72d(int var1, int var2) {
        if (var_3ab == 24) {
            if (this.var_359 != null) {
                this.var_359.sub_72d(var1, var2);
            }
        }
    }

    public final void sub_762(int var1, int var2) {
        if (var_3ab == 22) {
            this.sub_1ef(-203);
        } else if (var_3ab >= 26 && this.var_ea4) {
            if (Class_2b1.sub_9fc() == 0) {
                if (var1 < 100 && var2 > Class_410.var_aa9 - 150) {
                    this.sub_1ef(-202);
                }

                if (var1 > Class_410.var_a97 - 100 && var2 > Class_410.var_aa9 - 150) {
                    this.sub_1ef(-203);
                    return;
                }
            } else {
                if (var2 < 100 && var1 < 150) {
                    this.sub_1ef(-202);
                }

                if (var2 > Class_410.var_aa9 - 100 && var1 < 150) {
                    this.sub_1ef(-203);
                }
            }
        } else {
            if (var_3ab != 24) {
                if (super.sub_6fa(var1, var2)) {
                    return;
                }
            } else if (Class_2b1.sub_9db() == 0) {
                if (var1 > Class_410.var_a97 - 70 && var2 < 70) {
                    this.sub_1ef(-202);
                    return;
                }
            } else if (var1 > Class_410.var_a97 - 70 && var2 > Class_410.var_aa9 - 70) {
                this.sub_1ef(-202);
                return;
            }

            if (this.var_359 != null) {
                this.var_359.sub_762(var1, var2);
            }
        }
    }
}
