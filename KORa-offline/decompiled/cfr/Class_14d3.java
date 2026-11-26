/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;
import java.util.Random;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.m3g.Background;
import javax.microedition.m3g.Transform;

public class Class_14d3
extends Class_172d {
    protected int var_100 = 0;
    protected int var_1e7 = 0;
    private Image var_200 = null;
    protected String[] var_222 = null;
    protected int[] var_259 = null;
    protected String var_2d1 = "";
    protected Class_a04 var_2e7 = null;
    protected int var_34b = 0;
    protected Class_a40 var_359 = null;
    public static byte var_3ab = (byte)21;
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
    private float var_a71 = 0.0f;
    private Class_1253[] var_aa0 = null;
    private int var_ac5 = 0;
    private Transform var_b0f = null;
    private float var_b4f = 7.0f;
    protected Image var_b8a = null;
    protected Image var_baf = null;
    protected float var_bbb = 0.0f;
    private int[] var_bd4 = null;
    private int[] var_c00 = null;
    private float var_c4c = 0.0f;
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
        var_3ab = (byte)21;
        Class_1022.var_13af = false;
    }

    public Class_14d3(Class_14e6 class_14e6) {
        var_3ab = (byte)21;
        var_9e5 = false;
        this.var_61 = class_14e6;
        this.sub_2bf();
        Class_1022.var_13af = false;
    }

    public void sub_36() {
        InputStream inputStream = Class_869.sub_2a(var_9bc);
        inputStream.skip(var_69c);
        var_814 = 2;
        var_7d6 = Class_6fa.sub_8a(inputStream);
        boolean bl = var_934 = Class_6fa.sub_8a(inputStream) > 0;
        if (var_723 == -10) {
            var_723 = Class_6fa.sub_8a(inputStream);
        } else {
            Class_6fa.sub_8a(inputStream);
        }
        var_88f = Class_6fa.sub_8a(inputStream);
        var_843 = Class_6fa.sub_8a(inputStream);
        var_869 = new int[var_843];
        if (var_843 > 3) {
            for (int i = 0; i < 4; ++i) {
                boolean bl2;
                do {
                    bl2 = true;
                    Class_14d3.var_869[i] = KORa.var_38f.nextInt(5);
                    if (var_869[i] == var_723) {
                        bl2 = false;
                        continue;
                    }
                    for (int j = 0; j < i; ++j) {
                        if (var_869[i] != var_869[j]) continue;
                        bl2 = false;
                    }
                } while (!bl2);
            }
            Class_14d3.var_869[4] = var_723;
        } else {
            for (int i = 0; i < var_843; ++i) {
                boolean bl3;
                do {
                    bl3 = true;
                    int n = var_88f;
                    if (n == 3) {
                        n = 4;
                    }
                    if ((n = KORa.var_38f.nextInt(4) + n - 1) == 3) {
                        n = 2;
                    } else if (n == 4) {
                        n = 3;
                    } else if (n == 5) {
                        n = 4;
                    } else if (n == 2) {
                        n = 5;
                    }
                    Class_14d3.var_869[i] = n;
                    if (var_869[i] == var_723) {
                        bl3 = false;
                        continue;
                    }
                    for (n = 0; n < i; ++n) {
                        if (var_869[i] != var_869[n]) continue;
                        bl3 = false;
                    }
                } while (!bl3);
            }
        }
        inputStream.close();
    }

    protected void sub_170() {
        this.var_5f3 = new Class_1124(this.var_61.getWidth(), this.var_61.getHeight());
        this.var_5f3.sub_1d4(this.var_2e7.sub_381());
        int n = 0;
        while (true) {
            Class_14d3 class_14d3 = this;
            if (n >= class_14d3.var_1e7) break;
            this.var_5f3.sub_1c0(this.var_359.sub_1df(n));
            ++n;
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

    public final String sub_c1(int n) {
        if (n >= this.var_1e7) {
            return "";
        }
        return this.var_222[n];
    }

    public final int sub_11f(int n) {
        if (n >= this.var_1e7) {
            return -1;
        }
        return this.var_259[n];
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
        Class_14d3 class_14d3 = this;
        var_3ab = (byte)20;
        class_14d3.var_c4c = 0.0f;
    }

    public void sub_42d() {
        try {
            int n;
            if (!var_9e5) {
                try {
                    this.sub_36();
                }
                catch (IOException iOException) {}
                var_9e5 = true;
            }
            this.var_2d1 = var_775;
            this.var_100 = var_814;
            this.var_1e7 = var_843 + 1;
            this.var_222 = new String[this.var_1e7];
            if (var_723 < 50) {
                this.var_222[0] = Class_654.var_b[var_723];
            }
            for (n = 0; n < var_843; ++n) {
                this.var_222[n + 1] = Class_654.var_b[var_869[n]];
            }
            this.var_259 = new int[this.var_1e7];
            this.var_508 = new int[this.var_1e7];
            for (n = 0; n < this.var_1e7; ++n) {
                this.var_259[n] = n;
                this.var_508[n] = n;
            }
            this.var_259[0] = var_e7b;
            this.var_259[Class_14d3.var_e7b] = 0;
            var_e7b = 0;
            this.var_d78 = true;
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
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
            var_3ab = (byte)24;
            this.var_359.sub_28b();
        }
    }

    public static int sub_17a() {
        return var_3ab;
    }

    public void sub_83(float f) {
        try {
            int n;
            this.var_5f3.sub_492(f);
            for (n = 1; n < this.var_1e7; ++n) {
                int n2;
                if (!this.var_359.sub_1df(n).sub_7e6() || (n2 = this.var_359.sub_1df(n).sub_5f0()) >= this.var_bd4.length || n2 < 0 || this.var_bd4[n2] >= 0) continue;
                this.var_bd4[n2] = this.var_359.sub_1df(n).sub_610();
                if (this.var_c00[n2] < 0) continue;
                this.var_5f3.sub_17(this.var_c00[n2] - this.var_bd4[n2]);
            }
            if (this.var_359.sub_1df(0).sub_7e6() && (n = this.var_359.sub_1df(0).sub_5f0()) < this.var_c00.length && n >= 0 && this.var_c00[n] < 0) {
                this.var_c00[n] = this.var_359.sub_1df(0).sub_610();
                if (this.var_bd4[n] >= 0) {
                    this.var_5f3.sub_17(this.var_c00[n] - this.var_bd4[n]);
                }
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    protected void sub_2bf() {
        if (Class_2b1.var_8f9.length() > 0) {
            this.var_526[0] = Class_2b1.var_8f9;
        }
    }

    public void sub_2f1(float f) {
        this.sub_2bf();
        if (var_3ab >= 24 && var_3ab < 200) {
            this.var_359.sub_2f1(f);
            this.sub_83(f);
            if (var_3ab == 27) {
                this.var_bbb -= f * (this.var_bbb + 3.0f) * 7.0f;
                if (this.var_bbb < 0.0f) {
                    this.var_bbb = 0.0f;
                    return;
                }
            }
        } else {
            if (var_3ab == 23) {
                float f2 = f;
                Class_14d3 class_14d3 = this;
                class_14d3.var_a71 += class_14d3.var_a71 * (f2 *= 3.0f) * (class_14d3.var_a71 + 0.3f) / 3.5f;
                if (class_14d3.var_a71 > class_14d3.var_b4f * 2.0f) {
                    var_3ab = (byte)24;
                }
                return;
            }
            if (var_3ab == 20 && this.var_c4c < (float)this.var_caa) {
                this.var_c4c += (float)this.var_caa * f * 10.0f;
                if (this.var_c4c >= (float)this.var_caa) {
                    this.var_c4c = this.var_caa;
                    Class_14d3 class_14d3 = this;
                    try {
                        var_3ab = (byte)21;
                        class_14d3.sub_2df();
                        if (class_14d3.var_d1e) {
                            ++class_14d3.var_d09;
                            Class_14e6.sub_155();
                        }
                        Class_14d3 class_14d32 = class_14d3;
                        if (class_14d32.var_646) {
                            if (!Class_2b1.var_610) {
                                System.gc();
                            }
                            class_14d32.var_646 = false;
                        }
                        class_14d32 = class_14d3;
                        class_14d32.sub_1ab(class_14d32.var_61.sub_48());
                        class_14d32.var_61.flushGraphics();
                        Class_2b1.sub_c65(var_7d6);
                        Class_670.sub_1c();
                        class_14d3.sub_f8();
                        if (class_14d3.var_d1e) {
                            ++class_14d3.var_d09;
                            Class_14e6.sub_155();
                        }
                        class_14d3.sub_2c9();
                        if (class_14d3.var_d1e) {
                            ++class_14d3.var_d09;
                            Class_14e6.sub_155();
                        }
                        class_14d3.sub_32b();
                        class_14d3.sub_170();
                        class_14d3.sub_3e();
                        class_14d3.var_359.sub_3b6();
                        if (class_14d3.var_d1e) {
                            ++class_14d3.var_d09;
                            Class_14e6.sub_155();
                        }
                        var_3ab = (byte)22;
                        if (class_14d3.var_d1e) {
                            ++class_14d3.var_d09;
                            Class_14e6.sub_155();
                        }
                        return;
                    }
                    catch (Exception exception) {
                        Exception exception2 = exception;
                        exception.printStackTrace();
                    }
                }
            }
        }
    }

    protected final void sub_1bf(Graphics graphics) {
        if (this.sub_255()) {
            if (this.var_eca == null) {
                try {
                    this.var_eca = Class_410.var_a97 > 200 ? Image.createImage((InputStream)Class_869.sub_2a("/images/w.png")) : Image.createImage((InputStream)Class_869.sub_2a("/images/ws.png"));
                }
                catch (IOException iOException) {}
            }
            if (Class_2b1.sub_9fc() == 0) {
                graphics.drawRegion(this.var_eca, 0, 0, this.var_eca.getWidth(), this.var_eca.getHeight(), 0, (graphics.getClipWidth() - this.var_eca.getWidth()) / 2, graphics.getClipHeight() / 12, 20);
                return;
            }
            graphics.drawRegion(this.var_eca, 0, 0, this.var_eca.getWidth(), this.var_eca.getHeight(), 5, 11 * graphics.getClipWidth() / 12 - this.var_eca.getHeight(), (graphics.getClipHeight() - this.var_eca.getWidth()) / 2, 20);
            return;
        }
        if (this.var_f03 == null) {
            try {
                this.var_f03 = Class_410.var_a97 > 200 ? Image.createImage((InputStream)Class_869.sub_2a("/images/lo.png")) : Image.createImage((InputStream)Class_869.sub_2a("/images/los.png"));
            }
            catch (IOException iOException) {}
        }
        if (Class_2b1.sub_9fc() == 0) {
            graphics.drawRegion(this.var_f03, 0, 0, this.var_f03.getWidth(), this.var_f03.getHeight(), 0, (graphics.getClipWidth() - this.var_f03.getWidth()) / 2, graphics.getClipHeight() / 12, 20);
            return;
        }
        graphics.drawRegion(this.var_f03, 0, 0, this.var_f03.getWidth(), this.var_f03.getHeight(), 5, 11 * graphics.getClipWidth() / 12 - this.var_f03.getHeight(), (graphics.getClipHeight() - this.var_f03.getWidth()) / 2, 20);
    }

    public void sub_e8() {
        if (var_3ab >= 24 && this.var_359 != null) {
            this.var_359.sub_e8();
            return;
        }
        if (var_3ab == 23) {
            this.var_61.sub_11().sub_d1(this.var_a49);
            Class_14d3 class_14d3 = this;
            class_14d3.var_61.sub_11().sub_d1(class_14d3.var_a49);
            class_14d3.var_b0f.setIdentity();
            class_14d3.var_b0f.postTranslate(0.0f, 0.0f, -3.0f);
            class_14d3.var_b0f.postRotate(0.0f, 1.0f, 0.0f, 0.0f);
            class_14d3.var_b0f.postScale(class_14d3.var_a71, class_14d3.var_a71, 0.0f);
            class_14d3.var_aa0[0].sub_145(class_14d3.var_61.sub_11(), class_14d3.var_b0f);
        }
    }

    protected void sub_22() {
    }

    protected void sub_180(Graphics graphics) {
        if (this.var_359 == null) {
            return;
        }
        Class_14d3 class_14d3 = this;
        Class_1022 class_1022 = this.var_359.sub_1df(0);
        int n = 0;
        int n2 = 1;
        while (true) {
            class_14d3 = this;
            if (n2 >= class_14d3.var_1e7) break;
            if (this.var_359.sub_1df(n2).sub_914() > class_1022.sub_914()) {
                ++n;
            }
            ++n2;
        }
        this.var_5f3.sub_3a8(n);
        this.var_5f3.sub_50f(class_1022.sub_93f());
        this.var_5f3.sub_207(this.sub_109());
        this.var_5f3.sub_244(class_1022.sub_870());
        this.sub_22();
        this.var_5f3.sub_30e(this.var_359.sub_f7());
        this.var_5f3.sub_358((int)(class_1022.sub_63b().sub_6a7() * 100.0f));
        this.var_5f3.sub_377((int)(class_1022.sub_63b().sub_6a7() / class_1022.sub_b6().sub_b0() * 100.0f));
        this.var_5f3.sub_4f2(graphics);
    }

    protected int sub_109() {
        Object object = this;
        object = this.var_359.sub_1df(0);
        return ((Class_1022)object).sub_870();
    }

    public final Class_e06 sub_21d() {
        return this.var_5f3;
    }

    protected void sub_1d6(Graphics graphics) {
        for (int i = 0; i < this.var_1e7 && i < 4; ++i) {
            int n;
            int n2 = i;
            Graphics graphics2 = graphics;
            Class_14d3 class_14d3 = this;
            int n3 = 30;
            if (Class_410.var_aa9 <= 240) {
                n3 = 22;
            }
            if ((n = class_14d3.var_1e7) > 3) {
                n = 3;
            }
            if ((n = (Class_2b1.sub_9fc() == 0 ? graphics2.getClipHeight() - (n * n3 << 1) - class_14d3.var_599 : graphics2.getClipWidth() - (n * n3 << 1) - class_14d3.var_599) / 7) > 16) {
                n = 16;
            }
            if (Class_410.var_aa9 <= 240) {
                n = 5;
            }
            int n4 = n3 * 2 + n;
            if (Class_2b1.sub_9fc() % 2 == 1 && (class_14d3.var_baf == null || class_14d3.var_baf.getWidth() < Class_410.var_a97 - 20)) {
                class_14d3.var_baf = Image.createImage((int)(graphics2.getClipWidth() - 20), (int)(n3 * 2));
            }
            if (class_14d3.var_b8a == null || class_14d3.var_b8a.getWidth() != graphics2.getClipWidth() - 20) {
                class_14d3.var_b8a = Image.createImage((int)(graphics2.getClipWidth() - 20), (int)(n3 * 2));
                Graphics graphics3 = class_14d3.var_b8a.getGraphics();
                Class_410.sub_2cf(graphics3, 0, 0, graphics2.getClipWidth() - 20, n3 << 1, 0x555555, 0x999999, true);
                graphics3.setColor(0x999999);
                graphics3.fillRect(n3 * 2 - 1, n3, graphics2.getClipWidth() - 20 - n3 * 2, n3);
                graphics3.setColor(0x777777);
                graphics3.drawRect(0, 0, graphics2.getClipWidth() - 20 - 1, (n3 << 1) - 1);
            }
            int n5 = (int)(n2 % 2 == 0 ? -class_14d3.var_bbb : class_14d3.var_bbb);
            if (Class_2b1.sub_9fc() == 0) {
                graphics2.drawImage(class_14d3.var_b8a, n5 + 10, n2 * n4 + n, 20);
                Class_410.var_29a.sub_42f(graphics2, n2 + 1, n5 + 10 + n3 - 6, n2 * n4 + n + (n3 * 2 - Class_410.var_29a.sub_54e()) / 2 + 1);
                Class_410.var_f7.sub_46a(graphics2, class_14d3.var_526[class_14d3.var_508[n2]], n5 + graphics2.getClipWidth() - 10 - (n3 - 7) / 2 - Class_410.var_f7.sub_215(class_14d3.var_526[class_14d3.var_508[n2]]), n2 * n4 + n + (n3 - 7) / 2 - 8 + 4);
                if (n2 == 0) {
                    int n6 = class_14d3.var_359.sub_1df(class_14d3.var_508[n2]).sub_8a7();
                    Class_410.var_f7.sub_668(graphics2, n6, n5 + graphics2.getClipWidth() - 10 - (n3 - 7) / 2 - Class_410.var_f7.sub_6fe(n6), n2 * n4 + n + n3 + (n3 - 7) / 2 - 8 + 4);
                    continue;
                }
                class_14d3.sub_53(graphics2, n2, n5, 10, n3, n4, n + 4, 0);
                continue;
            }
            Graphics graphics4 = class_14d3.var_baf.getGraphics();
            graphics4.drawImage(class_14d3.var_b8a, 0, 0, 20);
            Class_410.var_29a.sub_42f(graphics4, n2 + 1, n5 + n3 - 6, (n3 * 2 - Class_410.var_29a.sub_54e()) / 2 + 1);
            Class_410.var_f7.sub_46a(graphics4, class_14d3.var_526[class_14d3.var_508[n2]], graphics4.getClipWidth() - (n3 - 7) / 2 - Class_410.var_f7.sub_215(class_14d3.var_526[class_14d3.var_508[n2]]), (n3 - 7) / 2);
            if (n2 == 0) {
                int n7 = class_14d3.var_359.sub_1df(class_14d3.var_508[n2]).sub_8a7();
                Class_410.var_f7.sub_668(graphics4, n7, n5 + graphics4.getClipWidth() - (n3 - 7) / 2 - Class_410.var_f7.sub_6fe(n7), n3 + (n3 - 7) / 2);
            } else {
                class_14d3.sub_53(graphics4, 0, n5, 0, n3, n4, 0, 0);
            }
            graphics2.drawRegion(class_14d3.var_baf, 0, 0, class_14d3.var_baf.getWidth(), class_14d3.var_baf.getHeight(), 5, graphics2.getClipWidth() - (n + n4 * n2) - class_14d3.var_baf.getHeight(), (graphics2.getClipHeight() - class_14d3.var_baf.getWidth()) / 2, 20);
        }
    }

    public void sub_b6(Graphics graphics, Image image) {
        int n = 14 + image.getHeight() + 5;
        if (n < 120) {
            n = 120;
        }
        int n2 = (graphics.getClipWidth() - 228) / 2;
        int n3 = (graphics.getClipHeight() - n) / 2;
        graphics.setColor(0);
        graphics.fillRect(n2 + 2, n3 + 2, 228, n);
        graphics.setColor(0xDDDDDD);
        graphics.fillRect(n2, n3, 228, n);
        graphics.setColor(0x444444);
        graphics.fillRect(n2, n3, 228, 20);
        byte[] byArray = Class_410.sub_129(this.var_d91);
        Class_410.var_415.sub_47f(graphics, byArray, n2 + 228 - Class_410.var_3b9.sub_277(byArray) - 5, (n3 += 3) - 1);
        int n4 = n3 + 25;
        graphics.drawImage(image, n2 + 228 - image.getWidth() - 3 - 5, n4, 20);
        byte[] byArray2 = Class_410.sub_129(91);
        int n5 = Class_410.var_3b9.sub_277(byArray2);
        int n6 = Class_410.var_3b9.sub_256(var_423) + 1;
        Class_410.var_3b9.sub_47f(graphics, byArray2, n2 += 8, n3 += 21);
        Class_410.var_3b9.sub_42f(graphics, var_423, n2 + n5 + 5, n3);
        Class_410.var_3b9.sub_47f(graphics, Class_410.sub_129(59), n2 + n5 + n6 + 5, n3);
        byArray2 = Class_410.sub_129(60);
        Class_410.var_3b9.sub_47f(graphics, byArray2, n2, n3 += Class_410.var_3b9.sub_54e() + 5);
        Class_410.var_3b9.sub_42f(graphics, var_843, n2 + n5 + 5, n3);
        byArray2 = Class_410.sub_129(165);
        Class_410.var_3b9.sub_47f(graphics, byArray2, n2, n3 += Class_410.var_3b9.sub_54e() + 5);
        Class_410.var_3b9.sub_47f(graphics, Class_410.sub_129(76 + var_7d6), n2 + n5 + 5, n3);
        byArray2 = Class_410.sub_129(138);
        Class_410.var_3b9.sub_47f(graphics, byArray2, n2, n3 += Class_410.var_3b9.sub_54e() + 5);
        Class_410.var_3b9.sub_47f(graphics, Class_410.sub_129(133 + var_88f), n2 + n5 + 5, n3);
    }

    protected void sub_23f(Graphics graphics) {
        if (Class_2b1.sub_9db() == 0) {
            graphics.getClipHeight();
        }
    }

    public int sub_2a4() {
        if (var_3ab <= 21) {
            return 55;
        }
        if (var_3ab > 24) {
            return 63;
        }
        return 62;
    }

    public void sub_1ab(Graphics graphics) {
        if (var_3ab >= 24) {
            this.var_359.sub_1ab(graphics);
        }
        if (var_3ab == 25) {
            return;
        }
        if (var_3ab == 24) {
            this.sub_180(graphics);
            return;
        }
        if (var_3ab == 21 || var_3ab == 22) {
            this.sub_23f(graphics);
        } else if (var_3ab == 27) {
            this.sub_1d6(graphics);
        }
        byte[] byArray = Class_410.sub_129(this.sub_2a4());
        if (Class_2b1.sub_9fc() == 0) {
            Class_410.sub_2cf(graphics, 0, graphics.getClipHeight() - Class_410.var_f7.sub_54e() - this.var_599, graphics.getClipWidth(), Class_410.var_f7.sub_54e() + this.var_599, 0x555555, 0x999999, true);
            graphics.setColor(0x999999);
            graphics.drawLine(0, graphics.getClipHeight() - Class_410.var_f7.sub_54e() - this.var_599, graphics.getClipWidth(), graphics.getClipHeight() - Class_410.var_f7.sub_54e() - this.var_599);
            if (this.var_d1e && (var_3ab == 21 || var_3ab == 22 || var_3ab == 23)) {
                if (this.var_d86 == null) {
                    this.var_d86 = new Class_d98(null, -1);
                }
                this.var_d86.sub_29(this.var_d09);
                this.var_d86.sub_109(graphics, 0, graphics.getClipHeight() - Class_410.var_f7.sub_54e() - this.var_599);
            }
            if (Class_2b1.sub_3b()) {
                Class_410.var_f7.sub_47f(graphics, byArray, graphics.getClipWidth() - Class_410.var_f7.sub_277(byArray) - 5, this.var_599 / 2);
            } else {
                Class_410.var_f7.sub_47f(graphics, byArray, graphics.getClipWidth() - Class_410.var_f7.sub_277(byArray) - 5, graphics.getClipHeight() - Class_410.var_f7.sub_54e() - this.var_599 / 2);
            }
            if (var_3ab >= 26) {
                if (Class_2b1.sub_3b()) {
                    byArray = Class_410.sub_129(48);
                    Class_410.var_f7.sub_47f(graphics, byArray, graphics.getClipWidth() - Class_410.var_f7.sub_277(byArray) - 5, graphics.getClipHeight() - Class_410.var_f7.sub_54e() - this.var_599 / 2);
                    return;
                }
                Class_410.var_f7.sub_47f(graphics, Class_410.sub_129(48), 5, graphics.getClipHeight() - Class_410.var_f7.sub_54e() - this.var_599 / 2);
                return;
            }
        } else {
            if (this.var_200 == null) {
                this.var_200 = Image.createImage((int)graphics.getClipHeight(), (int)(this.var_599 + Class_410.var_f7.sub_54e()));
            }
            Graphics graphics2 = this.var_200.getGraphics();
            Class_410.sub_2cf(graphics2, 0, 0, graphics2.getClipWidth(), Class_410.var_f7.sub_54e() + this.var_599, 0x555555, 0x999999, true);
            graphics2.setColor(0x999999);
            graphics2.drawLine(0, this.var_599 + Class_410.var_f7.sub_54e(), graphics2.getClipWidth(), this.var_599 + Class_410.var_f7.sub_54e());
            if (this.var_d1e && (var_3ab == 21 || var_3ab == 22 || var_3ab == 23)) {
                if (this.var_d86 == null) {
                    this.var_d86 = new Class_d98(null, -1);
                }
                this.var_d86.sub_29(this.var_d09);
                this.var_d86.sub_109(graphics2, 0, 1);
            }
            Class_410.var_f7.sub_47f(graphics2, byArray, graphics2.getClipWidth() - Class_410.var_f7.sub_277(byArray) - 5, this.var_599 / 2);
            if (var_3ab >= 26) {
                Class_410.var_f7.sub_47f(graphics2, Class_410.sub_129(48), 5, this.var_599 / 2);
            }
            graphics.drawRegion(this.var_200, 0, 0, this.var_200.getWidth(), this.var_200.getHeight(), 5, 0, 0, 20);
        }
    }

    protected void sub_53(Graphics graphics, int n, int n2, int n3, int n4, int n5, int n6, int n7) {
        n7 = this.var_359.sub_1df(this.var_508[n]).sub_8a7() - this.var_359.sub_1df(this.var_508[0]).sub_8a7();
        n2 = n2 + graphics.getClipWidth() - n3 - (n4 - 7) / 2 - Class_410.var_f7.sub_789(n7);
        Class_410.var_f7.sub_731(graphics, n7, n2, n * n5 + n6 + n4 + (n4 - 7) / 2 - 8);
    }

    public static void sub_267() {
        var_3ab = (byte)27;
    }

    public final void sub_296() {
        var_3ab = (byte)27;
        this.var_bbb = Class_410.var_a97;
    }

    public final void sub_2d6(int n) {
        for (int i = this.var_54c + 1; i < this.var_1e7; ++i) {
            if (this.var_508[i] != n) continue;
            this.var_508[i] = this.var_508[this.var_54c];
        }
        this.var_508[this.var_54c] = n;
        ++this.var_54c;
    }

    public void sub_1ef(int n) {
        if (var_3ab == 24) {
            if (Class_410.sub_18b(n) == -6 || Class_410.sub_18b(n) == -7) {
                var_3ab = (byte)25;
                this.var_61.sub_7c7();
                return;
            }
            this.var_359.sub_1ef(n);
            return;
        }
        if (var_3ab == 22) {
            var_3ab = (byte)24;
            return;
        }
        if (var_3ab == 26 || var_3ab == 27) {
            if (Class_410.sub_18b(n) == -6) {
                n = 0;
                for (int i = 0; i < this.var_1e7; ++i) {
                    if (this.var_508[i] != 0) continue;
                    n = i;
                    break;
                }
                var_e7b = this.var_1e7 - n - 1;
                this.var_61.sub_687();
                return;
            }
            if (Class_410.sub_18b(n) == -7 || Class_410.sub_18b(n) == -5) {
                if (var_3ab == 26) {
                    var_3ab = (byte)27;
                    return;
                }
                if (var_3ab == 27) {
                    this.var_61.sub_73d();
                }
            }
        }
    }

    public final void sub_314(int n) {
        if (var_3ab == 24) {
            this.var_359.sub_314(n);
        }
    }

    public void sub_3e() {
        this.var_bd4 = new int[this.var_2e7.sub_5e() * this.var_100];
        this.var_c00 = new int[this.var_2e7.sub_5e() * this.var_100];
        for (int i = 0; i < this.var_2e7.sub_5e() * this.var_100; ++i) {
            this.var_bd4[i] = -1;
            this.var_c00[i] = -1;
        }
    }

    protected void sub_2df() {
        Class_14d3.sub_34b(Class_869.sub_2a("/levels/" + this.var_2d1));
    }

    protected void sub_2c9() {
        this.var_2e7 = new Class_a04(Class_670.var_15b, Class_869.sub_2a("/levels/" + this.var_2d1), var_934);
    }

    protected void sub_32b() {
        if (var_723 >= 50) {
            int n = var_723 - 49;
            this.var_359 = new Class_a40(this.var_61, this, Class_869.sub_2a("/cars/" + n + ".car"));
            return;
        }
        this.var_359 = new Class_a40(this.var_61, this);
    }

    public static void sub_34b(InputStream inputStream) {
        try {
            int n = Class_6fa.sub_8a(inputStream);
            int n2 = Class_6fa.sub_8a(inputStream);
            var_423 = 0;
            for (int i = 1; i < n2 + 1; ++i) {
                for (int j = 1; j < n + 1; ++j) {
                    int n3;
                    byte by = (byte)Class_6fa.sub_8a(inputStream);
                    if ((by & Class_14d3.sub_3fc(0)) != 0 && (n3 = Class_6fa.sub_8a(inputStream)) > 0) {
                        var_423 += 10;
                        if (n3 == 15) {
                            var_423 += 10;
                        }
                    }
                    for (n3 = 1; n3 <= 6; ++n3) {
                        if ((by & Class_14d3.sub_3fc(n3)) == 0) continue;
                        Class_6fa.sub_8a(inputStream);
                        Class_6fa.sub_8a(inputStream);
                    }
                }
            }
            inputStream.close();
            return;
        }
        catch (IOException iOException) {
            return;
        }
    }

    private static int sub_3a4(int n) {
        int n2;
        for (n2 = 1; n2 < n; n2 <<= 1) {
        }
        return n2;
    }

    public static int sub_3fc(int n) {
        int n2 = 1;
        for (int i = 0; i < n; ++i) {
            n2 <<= 1;
        }
        return n2;
    }

    public static Image sub_453(String object, String string, boolean bl) {
        object = Class_869.sub_2a((String)object);
        return Class_14d3.sub_466((InputStream)object, string, bl);
    }

    public static Image sub_466(InputStream inputStream, String imageArray, boolean n) {
        try {
            int n2;
            int n3;
            int n4;
            int n5 = Class_6fa.sub_8a(inputStream);
            int n6 = Class_6fa.sub_8a(inputStream);
            imageArray = Image.createImage((InputStream)Class_869.sub_2a((String)imageArray));
            imageArray = new Image[]{imageArray, Class_410.sub_282((Image)imageArray, 90), Class_410.sub_282((Image)imageArray, 180), Class_410.sub_282((Image)imageArray, 270)};
            int n7 = imageArray[0].getWidth() / 8;
            int n8 = n != 0 ? Class_14d3.sub_3a4((n5 + 2) * n7) : (n5 + 2) * n7;
            int n9 = n4 = n != 0 ? Class_14d3.sub_3a4((n6 + 2) * n7) : (n6 + 2) * n7;
            if (n8 > 128) {
                n8 = 128;
            }
            if (n4 > 128) {
                n4 = 128;
            }
            Image image = Image.createImage((int)n8, (int)n4);
            Graphics graphics = image.getGraphics();
            Random random = new Random();
            if (n == 0) {
                graphics.setColor(0xEAEAEA);
                graphics.drawRect(0, 0, n8 - 1, n4 - 1);
                graphics.setColor(0x888888);
                graphics.drawRect(1, 1, n8 - 2, n4 - 2);
                Class_410.sub_2cf(graphics, 1, 1, n8 - 3, n4 - 2, 0xCCCCCC, 0x999999, true);
            } else {
                n3 = 0;
                while (n3 * n7 < n4) {
                    n2 = 0;
                    while (n2 * n7 < n8) {
                        Class_14d3.sub_480(imageArray, graphics, n2, n3, 0, random.nextInt(4), n7, 0, 0);
                        ++n2;
                    }
                    ++n3;
                }
            }
            n3 = (n8 - (n5 + 2) * n7) / 2;
            n2 = (n4 - (n6 + 2) * n7) / 2;
            var_423 = 0;
            for (n8 = 1; n8 < n6 + 1; ++n8) {
                for (n4 = 1; n4 < n5 + 1; ++n4) {
                    byte by = (byte)Class_6fa.sub_8a(inputStream);
                    if ((by & Class_14d3.sub_3fc(0)) != 0) {
                        n = Class_6fa.sub_8a(inputStream);
                        Class_14d3.sub_480(imageArray, graphics, n4, n8, n, Class_6fa.sub_8a(inputStream), n7, n3, n2);
                        if (n > 0) {
                            var_423 += 10;
                            if (n == 15) {
                                var_423 += 10;
                            }
                        }
                    }
                    for (n = 1; n <= 6; ++n) {
                        if ((by & Class_14d3.sub_3fc(n)) == 0) continue;
                        Class_6fa.sub_8a(inputStream);
                        Class_6fa.sub_8a(inputStream);
                    }
                }
            }
            inputStream.close();
            imageArray[0] = null;
            imageArray[1] = null;
            imageArray[2] = null;
            imageArray[3] = null;
            if (!Class_2b1.var_610) {
                System.gc();
            }
            return image;
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return null;
        }
    }

    private static void sub_480(Image[] imageArray, Graphics graphics, int n, int n2, int n3, int n4, int n5, int n6, int n7) {
        int n8 = graphics.getClipWidth();
        int n9 = graphics.getClipHeight();
        n4 = (n4 + Class_2b1.sub_9db()) % 4;
        if (Class_2b1.sub_9db() == 1) {
            int n10 = n2;
            n2 = n;
            n = n8 / n5 - n10 - 1;
        } else if (Class_2b1.sub_9db() == 3) {
            int n11 = n2;
            n2 = n9 / n5 - n - 1;
            n = n11;
        }
        graphics.setClip(n6 + n * n5, n7 + n2 * n5, n5, n5);
        if (n4 == 0) {
            graphics.drawImage(imageArray[n4], n6 + n * n5 - n5 * (n3 % 8), n7 + n2 * n5 - n5 * (n3 / 8), 20);
        } else if (n4 == 1) {
            graphics.drawImage(imageArray[n4], n6 + n * n5 - n5 * (7 - n3 / 8), n7 + n2 * n5 - n5 * (n3 % 8), 20);
        } else if (n4 == 2) {
            graphics.drawImage(imageArray[n4], n6 + n * n5 - n5 * (7 - n3 % 8), n7 + n2 * n5 - n5 * (7 - n3 / 8), 20);
        } else if (n4 == 3) {
            graphics.drawImage(imageArray[n4], n6 + n * n5 - n5 * (n3 / 8), n7 + n2 * n5 - n5 * (7 - n3 % 8), 20);
        }
        graphics.setClip(0, 0, n8, n9);
    }

    public boolean sub_255() {
        return this.var_508[0] == 0;
    }

    protected void sub_f8() {
        try {
            this.var_aa0 = new Class_1253[2];
            this.var_aa0[0] = Class_14e6.var_8c7 ? new Class_1253("/tex/md2.jpg") : new Class_1253("/tex/md.jpg");
            this.var_b0f = new Transform();
            this.var_a49 = new Background();
            this.var_a49.setColor(0);
            this.var_b4f = 5880.0f / (float)Class_410.var_aa9;
            this.var_a71 = 2.75f;
            return;
        }
        catch (IOException iOException) {
            return;
        }
    }

    public int sub_2a8() {
        return this.var_359.sub_1df(0).sub_8a7();
    }

    public int sub_2e6() {
        return 0;
    }

    public int sub_32c(int n) {
        if (n <= 0 || this.sub_2a8() > 0 && this.sub_2a8() < n) {
            return this.sub_2a8();
        }
        return n;
    }

    public int sub_380(int n) {
        return 0;
    }

    public final boolean sub_6fa(int n, int n2) {
        if (var_3ab >= 26) {
            this.var_ea4 = true;
        }
        if (var_3ab != 24) {
            return true;
        }
        if (this.var_359 != null) {
            return this.var_359.sub_6fa(n, n2);
        }
        return false;
    }

    public final void sub_72d(int n, int n2) {
        if (var_3ab != 24) {
            return;
        }
        if (this.var_359 != null) {
            this.var_359.sub_72d(n, n2);
        }
    }

    public final void sub_762(int n, int n2) {
        if (var_3ab == 22) {
            this.sub_1ef(-203);
            return;
        }
        if (var_3ab >= 26 && this.var_ea4) {
            if (Class_2b1.sub_9fc() == 0) {
                if (n < 100 && n2 > Class_410.var_aa9 - 150) {
                    this.sub_1ef(-202);
                }
                if (n > Class_410.var_a97 - 100 && n2 > Class_410.var_aa9 - 150) {
                    this.sub_1ef(-203);
                    return;
                }
            } else {
                if (n2 < 100 && n < 150) {
                    this.sub_1ef(-202);
                }
                if (n2 > Class_410.var_aa9 - 100 && n < 150) {
                    this.sub_1ef(-203);
                }
            }
            return;
        }
        if (var_3ab != 24) {
            if (super.sub_6fa(n, n2)) {
                return;
            }
        } else if (Class_2b1.sub_9db() == 0) {
            if (n > Class_410.var_a97 - 70 && n2 < 70) {
                this.sub_1ef(-202);
                return;
            }
        } else if (n > Class_410.var_a97 - 70 && n2 > Class_410.var_aa9 - 70) {
            this.sub_1ef(-202);
            return;
        }
        if (this.var_359 != null) {
            this.var_359.sub_762(n, n2);
        }
    }
}

