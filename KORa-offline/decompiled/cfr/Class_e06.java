/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class Class_e06 {
    protected int var_73;
    protected int var_104;
    protected int var_183;
    protected int var_1d8;
    private int var_238;
    private boolean var_260;
    private int var_289;
    private Image var_2a7;
    private Image var_2e4;
    private Image var_31b;
    private Image var_34d;
    private Image var_383;
    protected int var_3f4;
    protected int var_489;
    private int var_4b5;
    private int var_4d9;
    protected int var_553;
    protected int var_5b5;
    protected int var_617;
    protected int var_637;
    private int var_65b;
    private int var_689;
    private int var_6d4;
    private Image var_6e2;
    private Class_1022[] var_6f8;
    private int[] var_71c;
    private int var_746;
    private int var_795;
    private int var_7a4;
    private byte var_7f5;
    private int var_820;
    private int var_84d;
    private float var_87b;
    private Image var_8a9;
    protected int var_8fc;
    private int var_92f;
    private int var_967;
    private float var_973;
    private int var_99e;
    private String var_9f1;
    private float var_a46;
    private int var_a61;
    private int var_ab8;
    private Image var_ada;
    private Image var_b19;
    private Image var_b66;
    private Image var_ba9;
    private Image var_bfc;
    private int var_c12;

    public Class_e06(int n, int n2) {
        this.var_73 = 0;
        this.var_104 = 0;
        this.var_183 = 0;
        this.var_1d8 = 0;
        this.var_238 = 0;
        this.var_260 = false;
        this.var_289 = 2;
        this.var_2a7 = null;
        this.var_2e4 = null;
        this.var_31b = null;
        this.var_34d = null;
        this.var_383 = null;
        this.var_3f4 = 0;
        this.var_489 = 0;
        this.var_4b5 = 0;
        this.var_4d9 = 0;
        this.var_553 = 0;
        this.var_5b5 = 0;
        this.var_617 = 0;
        this.var_637 = 0;
        this.var_65b = 0;
        this.var_689 = 0;
        this.var_6d4 = 0;
        int[][] nArrayArray = new int[][]{{0, 17}, {4, 9}, {11, 3}, {20, 0}, {32, 0}, {41, 3}, {48, 9}, {52, 17}};
        this.var_6e2 = null;
        this.var_6f8 = null;
        this.var_71c = null;
        this.var_746 = 0;
        this.var_795 = 0;
        this.var_7a4 = 0;
        this.var_7f5 = (byte)5;
        this.var_820 = 0;
        this.var_84d = 0;
        this.var_87b = -100.0f;
        this.var_8a9 = null;
        this.var_8fc = 0;
        this.var_92f = 0;
        this.var_967 = 0;
        this.var_973 = 0.0f;
        this.var_99e = 0;
        this.var_9f1 = "";
        this.var_a46 = 0.0f;
        this.var_a61 = 0;
        this.var_ab8 = 0;
        this.var_ada = null;
        this.var_b19 = null;
        this.var_b66 = null;
        this.var_ba9 = null;
        this.var_bfc = null;
        this.var_c12 = -1;
        this.var_73 = n;
        this.var_104 = n2;
        Class_e06 class_e06 = this;
        try {
            class_e06.var_2a7 = Image.createImage((InputStream)Class_869.sub_2a("/images/ww.png"));
            class_e06.var_2e4 = Image.createImage((InputStream)Class_869.sub_2a("/images/f.png"));
            class_e06.var_31b = Image.createImage((InputStream)Class_869.sub_2a("/images/v.png"));
            class_e06.var_34d = Image.createImage((InputStream)Class_869.sub_2a("/images/s.png"));
            class_e06.var_383 = Image.createImage((InputStream)Class_869.sub_2a("/images/l.png"));
            if (Class_2b1.sub_4fe()) {
                class_e06.sub_1aa();
                class_e06.sub_1b5();
                class_e06.sub_13f();
                class_e06.sub_10c();
                class_e06.sub_4fc();
            }
        }
        catch (Exception exception) {}
        class_e06.sub_3c();
    }

    public final void sub_17(int n) {
        this.var_967 = n;
        this.var_973 = 2.0f;
    }

    public final void sub_69(int n) {
        this.var_99e = n;
    }

    public void sub_3c() {
        this.var_73 = Class_410.var_a97;
        this.var_104 = Class_410.var_aa9;
        this.var_3f4 = 0;
        this.var_489 = 30;
        this.var_4b5 = this.var_73 - 60;
        this.var_4d9 = this.var_104 - 35;
        this.var_553 = this.var_73 - 43;
        if (Class_2b1.sub_4fe()) {
            this.var_553 -= 28;
            this.var_5b5 = 5;
        } else {
            this.var_5b5 = 3;
        }
        this.var_617 = 1;
        this.var_637 = 3;
        this.var_65b = 5;
        this.var_689 = this.var_104 - 45;
        if (Class_2b1.sub_9db() == 1) {
            this.var_3f4 = this.var_73 - 30;
            this.var_489 = 0;
            this.var_4d9 = this.var_104 - 60;
            this.var_4b5 = 35;
            this.var_5b5 = this.var_104 - 43;
            if (Class_2b1.sub_4fe()) {
                this.var_5b5 -= 28;
                this.var_553 = this.var_73 - 5;
            } else {
                this.var_553 = this.var_73 - 3;
            }
            this.var_637 = 1;
            this.var_617 = this.var_73 - 3;
            this.var_689 = 5;
            this.var_65b = 45;
        } else if (Class_2b1.sub_9db() == 3) {
            this.var_3f4 = 30;
            this.var_489 = this.var_104;
            this.var_4d9 = 60;
            this.var_4b5 = this.var_73 - 35;
            this.var_5b5 = 43;
            this.var_553 = 3;
            this.var_637 = this.var_104 - 1;
            this.var_617 = 3;
            this.var_689 = this.var_104 - 10;
            this.var_65b = this.var_73 - 45;
        }
        try {
            this.var_2a7 = Class_410.sub_282(this.var_2a7, (Class_2b1.sub_a07() - this.var_84d + 360) % 360);
            this.var_2e4 = Class_410.sub_282(this.var_2e4, (Class_2b1.sub_a07() - this.var_84d + 360) % 360);
            this.var_31b = Class_410.sub_282(this.var_31b, (Class_2b1.sub_a07() - this.var_84d + 360) % 360);
            this.var_34d = Class_410.sub_282(this.var_34d, (Class_2b1.sub_a07() - this.var_84d + 360) % 360);
            this.var_383 = Class_410.sub_282(this.var_383, (Class_2b1.sub_a07() - this.var_84d + 360) % 360);
            if (this.var_6e2 != null) {
                this.var_6e2 = Class_410.sub_282(this.var_6e2, (Class_2b1.sub_a07() - this.var_84d + 360) % 360);
            }
            if (this.var_8a9 != null) {
                this.var_8a9 = Class_410.sub_282(this.var_8a9, (Class_2b1.sub_a07() - this.var_84d + 360) % 360);
            }
            if (this.var_ada != null) {
                this.var_ada = Class_410.sub_282(this.var_ada, (Class_2b1.sub_a07() - this.var_84d + 360) % 360);
            }
            if (this.var_b19 != null) {
                this.var_b19 = Class_410.sub_282(this.var_b19, (Class_2b1.sub_a07() - this.var_84d + 360) % 360);
            }
            if (this.var_ba9 != null) {
                this.var_ba9 = Class_410.sub_282(this.var_ba9, (Class_2b1.sub_a07() - this.var_84d + 360) % 360);
            }
            if (this.var_bfc != null) {
                this.var_bfc = Class_410.sub_282(this.var_bfc, (Class_2b1.sub_a07() - this.var_84d + 360) % 360);
            }
            this.var_84d = Class_2b1.sub_a07();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private Image sub_10c() {
        if (this.var_bfc == null) {
            try {
                this.var_bfc = Image.createImage((InputStream)Class_869.sub_2a("/images/pause.png"));
            }
            catch (Exception exception) {
                Exception exception2 = exception;
                exception.printStackTrace();
            }
        }
        return this.var_bfc;
    }

    private Image sub_13f() {
        if (this.var_ba9 == null) {
            try {
                this.var_ba9 = Image.createImage((InputStream)Class_869.sub_2a("/images/bp.png"));
            }
            catch (Exception exception) {
                Exception exception2 = exception;
                exception.printStackTrace();
            }
        }
        return this.var_ba9;
    }

    private Image sub_1aa() {
        if (this.var_ada == null) {
            try {
                this.var_ada = Image.createImage((InputStream)Class_869.sub_2a("/images/left.png"));
            }
            catch (Exception exception) {
                Exception exception2 = exception;
                exception.printStackTrace();
            }
        }
        return this.var_ada;
    }

    private Image sub_1b5() {
        if (this.var_b19 == null) {
            try {
                this.var_b19 = Image.createImage((InputStream)Class_869.sub_2a("/images/right.png"));
            }
            catch (Exception exception) {
                Exception exception2 = exception;
                exception.printStackTrace();
            }
        }
        return this.var_b19;
    }

    public final void sub_1c0(Class_1022 class_1022) {
        if (this.var_746 == 0) {
            this.var_6f8 = new Class_1022[6];
            this.var_71c = new int[12];
        }
        this.var_6f8[this.var_746] = class_1022;
        this.var_71c[2 * this.var_746] = class_1022.sub_9dc();
        this.var_71c[2 * this.var_746 + 1] = class_1022.sub_9e9();
        ++this.var_746;
        ++this.var_99e;
    }

    public final void sub_1d4(Image image) {
        this.var_6e2 = image;
        try {
            this.var_6e2 = Class_410.sub_282(this.var_6e2, Class_2b1.sub_a07());
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final void sub_207(int n) {
        this.var_183 = n;
    }

    public final void sub_244(int n) {
        this.var_92f = n;
    }

    public final void sub_25e(int n) {
        this.var_1d8 = n;
    }

    public final void sub_2de(int n) {
        this.var_c12 = n;
    }

    public final void sub_30e(boolean bl) {
        this.var_260 = bl;
    }

    public final void sub_358(int n) {
        this.var_238 = n;
    }

    public final void sub_377(int n) {
        this.var_6d4 = n;
        if (this.var_6d4 > 8) {
            this.var_6d4 = 8;
        }
    }

    public final void sub_3a8(int n) {
        this.var_795 = n;
    }

    public final void sub_3e3(byte by) {
        this.var_7f5 = by;
    }

    protected void sub_70(Graphics graphics) {
        if (Class_2b1.sub_9db() == 0) {
            Class_410.var_154.sub_668(graphics, this.var_183, this.var_3f4 + 7, this.var_489 + 5);
            if (Class_2b1.var_1da == 2) {
                Class_410.var_1ad.sub_668(graphics, this.var_1d8, this.var_3f4 + 7, this.var_489 + 15);
                return;
            }
        } else if (Class_2b1.sub_9db() == 1) {
            Class_410.var_154.sub_668(graphics, this.var_183, this.var_3f4 - 5, this.var_489 + 7);
            if (Class_2b1.var_1da == 2) {
                Class_410.var_1ad.sub_668(graphics, this.var_1d8, this.var_3f4 - 15, this.var_489 + 7);
                return;
            }
        } else if (Class_2b1.sub_9db() == 3) {
            Class_410.var_154.sub_668(graphics, this.var_183, this.var_3f4 + 5, this.var_489 - 7);
            if (Class_2b1.var_1da == 2) {
                Class_410.var_1ad.sub_668(graphics, this.var_1d8, this.var_3f4 + 15, this.var_489 - 7);
            }
        }
    }

    protected void sub_a5(Graphics graphics) {
        if (Class_2b1.sub_9db() == 0) {
            Class_410.var_29a.sub_42f(graphics, this.var_795 + 1, this.var_553 + 7 + 10 - Class_410.var_29a.sub_256(this.var_795 + 1), this.var_5b5 + 4);
            Class_410.var_1f0.sub_42f(graphics, this.var_99e, this.var_553 + 23, this.var_5b5 + 5);
            graphics.setClip(this.var_553 + 20, this.var_5b5 + 5, 5, 7);
            graphics.drawImage(this.var_383, this.var_553 + 20, this.var_5b5 + 5, 20);
            graphics.setClip(this.var_553 + 16, this.var_5b5 + 13, 20, 7);
            graphics.drawImage(this.var_383, this.var_553 - 8, this.var_5b5 + 13, 20);
            return;
        }
        if (Class_2b1.sub_9db() == 1) {
            Class_410.var_348.sub_42f(graphics, this.var_795 + 1, this.var_553 - 5, this.var_5b5 + 7);
            Class_410.var_1f0.sub_42f(graphics, this.var_99e, this.var_553 - 5, this.var_5b5 + 23);
            graphics.setClip(this.var_553 - 5 - 7, this.var_5b5 + 20, 7, 5);
            graphics.drawImage(this.var_383, this.var_553 - 5, this.var_5b5 + 20, 24);
            graphics.setClip(this.var_553 - 13 - 7, this.var_5b5 + 16, 7, 20);
            graphics.drawImage(this.var_383, this.var_553 - 13, this.var_5b5 - 8, 24);
            return;
        }
        if (Class_2b1.sub_9db() == 3) {
            Class_410.var_348.sub_42f(graphics, this.var_795 + 1, this.var_553 + 5, this.var_5b5 - 7);
            Class_410.var_1f0.sub_42f(graphics, this.var_99e, this.var_553 + 5, this.var_5b5 - 23);
            graphics.setClip(this.var_553 + 5, this.var_5b5 - 20 - 5 + 2, 7, 5);
            graphics.drawImage(this.var_383, this.var_553 + 5, this.var_5b5 - 20 + 2, 36);
            graphics.setClip(this.var_553 + 13, this.var_5b5 - 16 - 20, 7, 20);
            graphics.drawImage(this.var_383, this.var_553 + 13, this.var_5b5 + 8, 36);
        }
    }

    protected void sub_43b(Graphics graphics) {
        if (this.var_973 > 0.0f) {
            if (Class_2b1.sub_9db() == 0) {
                (this.var_967 > 9 ? Class_410.var_2f9 : Class_410.var_2dc).sub_731(graphics, this.var_967, (this.var_73 - Class_410.var_29a.sub_789(this.var_967)) / 2, graphics.getClipHeight() / 4);
                return;
            }
            if (Class_2b1.sub_9db() == 1) {
                (this.var_967 > 9 ? Class_410.var_2f9 : Class_410.var_2dc).sub_731(graphics, this.var_967, 3 * graphics.getClipWidth() / 4, (graphics.getClipHeight() - Class_410.var_29a.sub_789(this.var_967)) / 2);
                return;
            }
            if (Class_2b1.sub_9db() == 3) {
                (this.var_967 > 9 ? Class_410.var_2f9 : Class_410.var_2dc).sub_731(graphics, this.var_967, 1 * graphics.getClipWidth() / 4, (graphics.getClipHeight() + Class_410.var_29a.sub_789(this.var_967)) / 2);
            }
        }
    }

    public final void sub_492(float f) {
        if (this.var_973 > 0.0f) {
            this.var_973 -= f;
        }
        this.var_a46 -= f;
    }

    public void sub_4dd(Graphics graphics) {
        int n = this.var_92f * this.var_289 / 1000 % 60;
        if (Class_2b1.sub_9db() == 0) {
            if (this.var_260 && this.var_2a7 != null && n % 2 == 0) {
                graphics.drawImage(this.var_2a7, (this.var_73 - this.var_2a7.getWidth()) / 2, 5, 20);
            }
            Class_410.var_29a.sub_42f(graphics, this.var_7a4 + 1, this.var_617 + 7 + 10 - Class_410.var_29a.sub_256(this.var_7a4 + 1), this.var_637 + 4);
            Class_410.var_1f0.sub_42f(graphics, this.var_820, this.var_617 + 23, this.var_637 + 5);
            graphics.setClip(this.var_617 + 20, this.var_637 + 5, 5, 7);
            graphics.drawImage(this.var_383, this.var_617 + 20, this.var_637 + 5, 20);
            graphics.setClip(this.var_617 + 16, this.var_637 + 13, 19, 7);
            graphics.drawImage(this.var_383, this.var_617 + 11, this.var_637 + 13, 20);
            return;
        }
        if (Class_2b1.sub_9db() == 1) {
            if (this.var_260 && this.var_2a7 != null && n % 2 == 0) {
                graphics.drawImage(this.var_2a7, this.var_73 - 5, (this.var_104 - this.var_2a7.getHeight()) / 2, 24);
            }
            Class_410.var_348.sub_42f(graphics, this.var_7a4 + 1, this.var_617 - 5, this.var_637 + 7);
            Class_410.var_1f0.sub_42f(graphics, this.var_820, this.var_617 - 5, this.var_637 + 23);
            graphics.setClip(this.var_617 - 5 - 7, this.var_637 + 20, 7, 5);
            graphics.drawImage(this.var_383, this.var_617 - 5, this.var_637 + 20, 24);
            graphics.setClip(this.var_617 - 13 - 7, this.var_637 + 16, 7, 19);
            graphics.drawImage(this.var_383, this.var_617 - 13, this.var_637 + 11, 24);
            return;
        }
        if (this.var_260 && this.var_2a7 != null && n % 2 == 0) {
            graphics.drawImage(this.var_2a7, 5, (this.var_104 + this.var_2a7.getHeight()) / 2, 36);
        }
        Class_410.var_348.sub_42f(graphics, this.var_7a4 + 1, this.var_617 + 5, this.var_637 - 7);
        Class_410.var_1f0.sub_42f(graphics, this.var_820, this.var_617 + 5, this.var_637 - 23);
        graphics.setClip(this.var_617 + 5, this.var_637 - 20 - 5 + 1, 7, 5);
        graphics.drawImage(this.var_383, this.var_617 + 5, this.var_637 - 20 + 1, 36);
        graphics.setClip(this.var_617 + 13, this.var_637 - 16 - 19, 7, 19);
        graphics.drawImage(this.var_383, this.var_617 + 13, this.var_637 - 11, 36);
    }

    public final void sub_4f2(Graphics graphics) {
        int n;
        int n2;
        Class_e06 class_e06;
        Graphics graphics2;
        if (this.var_84d != Class_2b1.sub_a07() || Class_410.var_a97 != this.var_73) {
            this.sub_3c();
        }
        if (this.var_7f5 < 4) {
            String string = String.valueOf(3 - this.var_7f5);
            if (Class_2b1.sub_9db() == 0) {
                Class_410.var_138.sub_46a(graphics, string, (Class_410.var_a97 - Class_410.var_138.sub_215(string)) / 2, Class_410.var_aa9 / 3);
                return;
            }
            if (Class_2b1.sub_9db() == 1) {
                Class_410.var_138.sub_46a(graphics, string, 2 * Class_410.var_a97 / 3, (Class_410.var_aa9 - Class_410.var_138.sub_215(string)) / 2);
                return;
            }
            Class_410.var_138.sub_46a(graphics, string, Class_410.var_a97 / 3, (Class_410.var_aa9 + Class_410.var_138.sub_215(string)) / 2);
            return;
        }
        if (Class_2b1.var_1da == 0) {
            return;
        }
        int n3 = graphics.getClipX();
        int n4 = graphics.getClipY();
        int n5 = graphics.getClipWidth();
        int n6 = graphics.getClipHeight();
        if (this.var_87b > -100.0f) {
            graphics2 = graphics;
            class_e06 = this;
            if (class_e06.var_8a9 == null) {
                Class_e06 class_e062 = class_e06;
                class_e06.var_8a9 = Image.createImage((int)80, (int)6);
                Graphics graphics3 = class_e062.var_8a9.getGraphics();
                Class_410.sub_2cf(graphics3, 0, 0, 20, 6, 0xD00000, 0xF0F000, false);
                Class_410.sub_2cf(graphics3, 20, 0, 20, 6, 0xF0F000, 6472704, false);
                Class_410.sub_2cf(graphics3, 40, 0, 20, 6, 6472704, 0xF0F000, false);
                Class_410.sub_2cf(graphics3, 60, 0, 20, 6, 0xF0F000, 0xD00000, false);
                class_e062.var_8a9 = Class_410.sub_282(class_e062.var_8a9, Class_2b1.sub_a07());
            }
            n2 = ((Class_2b1.sub_9db() == 0 ? Class_410.var_a97 : Class_410.var_aa9) - 80) / 2;
            graphics2.setColor(0);
            if (Class_2b1.sub_9db() == 0) {
                graphics2.drawRect(n2 - 1, 5, 81, 7);
            } else if (Class_2b1.sub_9db() == 1) {
                graphics2.drawRect(Class_410.var_a97 - 5 - 6 - 2, n2 - 1, 7, 81);
            } else if (Class_2b1.sub_9db() == 3) {
                graphics2.drawRect(5, Class_410.var_aa9 - (n2 + 80 + 1), 7, 81);
            }
            if (!(Math.abs(class_e06.var_87b) < 0.001f)) {
                if (class_e06.var_87b < 0.0f) {
                    if (Class_2b1.sub_9db() == 0) {
                        graphics2.setClip(n2 + 40, 6, (int)(40.0f * -class_e06.var_87b), 6);
                    } else if (Class_2b1.sub_9db() == 1) {
                        graphics2.setClip(Class_410.var_a97 - 6 - 6, n2 + 40, 6, (int)(40.0f * -class_e06.var_87b));
                    } else if (Class_2b1.sub_9db() == 3) {
                        graphics2.setClip(6, Class_410.var_aa9 - (n2 + 40 + (int)(40.0f * -class_e06.var_87b)), 6, (int)(40.0f * -class_e06.var_87b));
                    }
                } else {
                    n = (int)(40.0f * class_e06.var_87b);
                    if (Class_2b1.sub_9db() == 0) {
                        graphics2.setClip(n2 + 40 - n, 6, n, 6);
                    } else if (Class_2b1.sub_9db() == 1) {
                        graphics2.setClip(Class_410.var_a97 - 6 - 6, n2 + 40 - n, 6, n);
                    } else if (Class_2b1.sub_9db() == 3) {
                        graphics2.setClip(6, Class_410.var_aa9 - (n2 + 40), 6, n);
                    }
                }
                if (Class_2b1.sub_9db() == 0) {
                    graphics2.drawImage(class_e06.var_8a9, n2, 6, 20);
                } else if (Class_2b1.sub_9db() == 1) {
                    graphics2.drawImage(class_e06.var_8a9, Class_410.var_a97 - 6, n2, 24);
                } else if (Class_2b1.sub_9db() == 3) {
                    graphics2.drawImage(class_e06.var_8a9, 6, Class_410.var_aa9 - n2, 36);
                }
                graphics2.setClip(0, 0, Class_410.var_a97, Class_410.var_aa9);
            }
        }
        if (Class_2b1.sub_4fe()) {
            if (Class_2b1.sub_9db() == 0) {
                if (this.var_c12 == 0 && Class_2b1.sub_b2e() == 0) {
                    graphics.drawImage(this.sub_4fc(), 8 - (this.sub_4fc().getWidth() - this.sub_1aa().getWidth()) / 2, (Class_410.var_aa9 - this.sub_4fc().getHeight()) / 2, 20);
                } else if (this.var_c12 == 1 && Class_2b1.sub_b2e() == 0) {
                    graphics.drawImage(this.sub_4fc(), Class_410.var_a97 - (8 - (this.sub_4fc().getWidth() - this.sub_1aa().getWidth()) / 2), (Class_410.var_aa9 - this.sub_4fc().getHeight()) / 2, 24);
                } else if (this.var_c12 == 2) {
                    graphics.drawImage(this.sub_4fc(), (Class_410.var_a97 - this.sub_4fc().getWidth()) / 2, Class_410.var_aa9 - 40 - (this.sub_4fc().getHeight() - this.sub_13f().getHeight()) / 2, 20);
                } else if (this.var_c12 == 3) {
                    graphics.drawImage(this.sub_4fc(), Class_410.var_a97 - this.sub_10c().getWidth() - 6 - (this.sub_4fc().getWidth() - this.sub_10c().getWidth()) / 2, 6 - (this.sub_4fc().getHeight() - this.sub_10c().getHeight()) / 2, 20);
                }
                if (Class_2b1.sub_b2e() == 0) {
                    graphics.drawImage(this.sub_1aa(), 8, (Class_410.var_aa9 - this.sub_1aa().getHeight()) / 2, 20);
                }
                if (Class_2b1.sub_b2e() == 0) {
                    graphics.drawImage(this.sub_1b5(), Class_410.var_a97 - 8, (Class_410.var_aa9 - this.sub_1b5().getHeight()) / 2, 24);
                }
                graphics.drawImage(this.sub_13f(), (Class_410.var_a97 - this.sub_13f().getWidth()) / 2, Class_410.var_aa9 - 40, 20);
                graphics.drawImage(this.sub_10c(), Class_410.var_a97 - this.sub_10c().getWidth() - 6, 6, 20);
            } else {
                if (this.var_c12 == 0) {
                    graphics.drawImage(this.sub_4fc(), (Class_410.var_a97 - this.sub_4fc().getHeight()) / 2, 8 - (this.sub_4fc().getWidth() - this.sub_1aa().getWidth()) / 2, 20);
                } else if (this.var_c12 == 1) {
                    graphics.drawImage(this.sub_4fc(), (Class_410.var_a97 - this.sub_4fc().getHeight()) / 2, Class_410.var_aa9 - (8 - (this.sub_4fc().getWidth() - this.sub_1aa().getWidth()) / 2), 36);
                } else if (this.var_c12 == 2) {
                    graphics.drawImage(this.sub_4fc(), 40 + (this.sub_4fc().getWidth() - this.sub_13f().getWidth()) / 2, (Class_410.var_aa9 - this.sub_4fc().getHeight()) / 2, 24);
                } else if (this.var_c12 == 3) {
                    graphics.drawImage(this.sub_4fc(), Class_410.var_a97 - 6 + (this.sub_4fc().getWidth() - this.sub_10c().getWidth()) / 2, Class_410.var_aa9 - 6 + (this.sub_4fc().getHeight() - this.sub_10c().getHeight()) / 2, 40);
                }
                graphics.drawImage(this.sub_1aa(), (Class_410.var_a97 - this.sub_1aa().getHeight()) / 2, 8, 20);
                graphics.drawImage(this.sub_1b5(), (Class_410.var_a97 - this.sub_1b5().getHeight()) / 2, Class_410.var_aa9 - 8, 36);
                graphics.drawImage(this.sub_13f(), 40, (Class_410.var_aa9 - this.sub_13f().getHeight()) / 2, 24);
                graphics.drawImage(this.sub_10c(), Class_410.var_a97 - 6, Class_410.var_aa9 - 6, 40);
            }
        }
        this.sub_70(graphics);
        this.sub_5b1(graphics);
        this.sub_a5(graphics);
        graphics.setClip(n3, n4, n5, n6);
        this.sub_4dd(graphics);
        graphics.setClip(n3, n4, n5, n6);
        graphics2 = graphics;
        class_e06 = this;
        if (Class_2b1.var_1da == 2) {
            n2 = graphics2.getClipX();
            n = graphics2.getClipY();
            int n7 = graphics2.getClipWidth();
            n3 = graphics2.getClipHeight();
            if (Class_2b1.sub_9db() == 0) {
                graphics2.setClip(class_e06.var_4b5, class_e06.var_4d9, class_e06.var_31b.getWidth() / 9, class_e06.var_31b.getHeight());
                graphics2.drawImage(class_e06.var_31b, class_e06.var_4b5 - class_e06.var_6d4 * class_e06.var_31b.getWidth() / 9, class_e06.var_4d9, 20);
                graphics2.setClip(n2, n, n7, n3);
                graphics2.drawImage(class_e06.var_34d, class_e06.var_4b5 + 12, class_e06.var_4d9 + 9, 20);
            } else if (Class_2b1.sub_9db() == 1) {
                graphics2.setClip(class_e06.var_4b5 - class_e06.var_31b.getWidth(), class_e06.var_4d9, class_e06.var_31b.getWidth(), class_e06.var_31b.getHeight() / 9);
                graphics2.drawImage(class_e06.var_31b, class_e06.var_4b5, class_e06.var_4d9 - class_e06.var_6d4 * class_e06.var_31b.getHeight() / 9, 24);
                graphics2.setClip(n2, n, n7, n3);
                graphics2.drawImage(class_e06.var_34d, class_e06.var_4b5 - 9, class_e06.var_4d9 + 12, 24);
            } else {
                graphics2.setClip(class_e06.var_4b5, class_e06.var_4d9 - class_e06.var_31b.getHeight() / 9, class_e06.var_31b.getWidth(), class_e06.var_31b.getHeight() / 9);
                graphics2.drawImage(class_e06.var_31b, class_e06.var_4b5, class_e06.var_4d9 + class_e06.var_6d4 * class_e06.var_31b.getHeight() / 9, 36);
                graphics2.setClip(n2, n, n7, n3);
                graphics2.drawImage(class_e06.var_34d, class_e06.var_4b5 + 9, class_e06.var_4d9 - 12, 36);
            }
            if (Class_2b1.sub_9db() == 0) {
                Class_410.var_20c.sub_42f(graphics2, class_e06.var_238, 40 + class_e06.var_4b5 - Class_410.var_20c.sub_256(class_e06.var_238) - 1, class_e06.var_4d9 + 12 - 1);
            } else if (Class_2b1.sub_9db() == 1) {
                Class_410.var_20c.sub_42f(graphics2, class_e06.var_238, -12 + class_e06.var_4b5 - 1, class_e06.var_4d9 + 40 - Class_410.var_20c.sub_256(class_e06.var_238) - 1);
            } else {
                Class_410.var_20c.sub_42f(graphics2, class_e06.var_238, 12 + class_e06.var_4b5 - 1, class_e06.var_4d9 - 40 + Class_410.var_20c.sub_256(class_e06.var_238) - 1);
            }
        }
        graphics2 = graphics;
        class_e06 = this;
        if (class_e06.var_6e2 != null && Class_2b1.var_1da == 2) {
            n2 = class_e06.var_6e2.getWidth();
            n = class_e06.var_6e2.getHeight();
            if (Class_2b1.sub_9db() != 0) {
                n2 = n;
                n = class_e06.var_6e2.getWidth();
            }
            int n8 = -((int)(3.0f * (class_e06.var_6f8[0].sub_63b().sub_89() / Class_46d.var_cc + 0.5f)) - n2 / 2);
            n3 = -((int)(3.0f * (class_e06.var_6f8[0].sub_63b().sub_a2() / Class_46d.var_cc + 0.5f)) - n / 2);
            if (n2 <= 32) {
                n8 = 0;
            } else {
                n4 = n2 / 2 - Math.abs(n8);
                if (n4 < 16) {
                    n8 = (n8 < 0 ? -1 : 1) * (n2 / 2 - 16);
                }
            }
            if (n < 32) {
                n3 = 0;
            } else {
                n4 = n / 2 - Math.abs(n3);
                if (n4 < 16) {
                    n3 = (n3 < 0 ? -1 : 1) * (n / 2 - 16);
                }
            }
            n8 -= n2 / 2 - 16;
            n3 -= n / 2 - 16;
            if (Class_2b1.sub_9db() == 0) {
                graphics2.setColor(0x4E4E4E);
                graphics2.fillRect(class_e06.var_65b - 1, class_e06.var_689 - 1, 34, 34);
                graphics2.setColor(0);
                graphics2.drawRect(class_e06.var_65b - 2, class_e06.var_689 - 2, 35, 35);
                graphics2.setClip(class_e06.var_65b, class_e06.var_689, 32, 32);
            } else if (Class_2b1.sub_9db() == 1) {
                graphics2.setColor(0x4E4E4E);
                graphics2.fillRect(class_e06.var_65b - 1 - 32 + 1, class_e06.var_689 - 1, 34, 34);
                graphics2.setColor(0);
                graphics2.drawRect(class_e06.var_65b - 2 - 32 + 1, class_e06.var_689 - 2, 35, 35);
                graphics2.setClip(class_e06.var_65b - 32, class_e06.var_689, 32, 32);
                n4 = n8;
                n8 = -n3;
                n3 = n4;
            } else {
                graphics2.setColor(0x4E4E4E);
                graphics2.fillRect(class_e06.var_65b - 1, class_e06.var_689 - 1 - 32 + 2, 34, 34);
                graphics2.setColor(0);
                graphics2.drawRect(class_e06.var_65b - 2, class_e06.var_689 - 2 - 32 + 2, 35, 35);
                graphics2.setClip(class_e06.var_65b, class_e06.var_689 - 32, 32, 32);
                n4 = n8;
                n8 = n3;
                n3 = -n4;
            }
            graphics2.drawImage(class_e06.var_6e2, class_e06.var_65b + n8 - (Class_2b1.sub_9db() == 1 ? class_e06.var_6e2.getWidth() : 0), class_e06.var_689 + n3 - (Class_2b1.sub_9db() == 3 ? class_e06.var_6e2.getHeight() : 0), 20);
            for (n = class_e06.var_746 - 1; n >= 0; --n) {
                float f = class_e06.var_6f8[n].sub_63b().sub_89() / Class_46d.var_cc + 0.5f;
                float f2 = class_e06.var_6f8[n].sub_63b().sub_a2() / Class_46d.var_cc + 0.5f;
                n2 = (int)f;
                n6 = (int)f2;
                f -= (float)n2;
                f2 -= (float)n6;
                ++n2;
                int n9 = class_e06.var_65b;
                int n10 = class_e06.var_689;
                if (Class_2b1.sub_9db() == 1) {
                    n10 -= 2;
                    ++n9;
                }
                if (Class_2b1.sub_9db() == 3) {
                    ++n9;
                    n10 += 4;
                }
                graphics2.setColor(class_e06.var_71c[n * 2]);
                if (Class_2b1.sub_9db() == 0) {
                    graphics2.drawRect(n9 + n2 * 3 + (int)(f * 3.0f) - 1 + n8 - 3, n10 + n6 * 3 + (int)(f2 * 3.0f) - 1 + n3, 2, 2);
                } else if (Class_2b1.sub_9db() == 1) {
                    graphics2.drawRect(n9 - (n6 * 3 + (int)(f2 * 3.0f) - 1) - 3 + n8 - 1, n10 + (n2 * 3 + (int)(f * 3.0f) - 1) + n3 - 1, 2, 2);
                } else {
                    graphics2.drawRect(n9 + n6 * 3 + (int)(f2 * 3.0f) - 1 + n8 - 1, n10 - (n2 * 3 + (int)(f * 3.0f) - 1) - 3 + n3 - 1, 2, 2);
                }
                graphics2.setColor(class_e06.var_71c[n * 2 + 1]);
                if (Class_2b1.sub_9db() == 0) {
                    graphics2.fillRect(n9 + n2 * 3 + (int)(f * 3.0f) + n8 - 3, n10 + n6 * 3 + (int)(f2 * 3.0f) + n3, 1, 1);
                    continue;
                }
                if (Class_2b1.sub_9db() == 1) {
                    graphics2.fillRect(n9 - (n6 * 3 + (int)(f2 * 3.0f)) - 1 + n8 - 1, n10 + (n2 * 3 + (int)(f * 3.0f)) + n3 - 1, 1, 1);
                    continue;
                }
                graphics2.fillRect(n9 + n6 * 3 + (int)(f2 * 3.0f) + n8 - 1, n10 - (n2 * 3 + (int)(f * 3.0f)) - 1 + n3 - 1, 1, 1);
            }
            graphics2.setClip(0, 0, Class_410.var_a97, Class_410.var_aa9);
        }
        this.sub_43b(graphics);
        if (this.var_a46 > 0.0f) {
            if (Class_2b1.sub_9db() == 0) {
                Class_410.var_f7.sub_46a(graphics, this.var_9f1, (graphics.getClipWidth() - this.var_ab8) / 2, 11);
                Class_410.var_f7.sub_47f(graphics, Class_410.sub_129(198), (graphics.getClipWidth() - this.var_ab8) / 2 + this.var_a61, 11);
                return;
            }
            if (Class_2b1.sub_9db() == 1) {
                Class_410.var_d0.sub_46a(graphics, this.var_9f1, graphics.getClipWidth() - 11, (graphics.getClipHeight() - this.var_ab8) / 2);
                Class_410.var_d0.sub_47f(graphics, Class_410.sub_129(198), graphics.getClipWidth() - 11, (graphics.getClipHeight() - this.var_ab8) / 2 + this.var_a61);
                return;
            }
            if (Class_2b1.sub_9db() == 3) {
                Class_410.var_d0.sub_46a(graphics, this.var_9f1, 11, graphics.getClipHeight() - (graphics.getClipHeight() - this.var_ab8) / 2);
                Class_410.var_d0.sub_47f(graphics, Class_410.sub_129(198), 11, graphics.getClipHeight() - ((graphics.getClipHeight() - this.var_ab8) / 2 + this.var_a61));
            }
        }
    }

    private Image sub_4fc() {
        if (this.var_b66 == null) {
            try {
                this.var_b66 = Image.createImage((InputStream)Class_869.sub_2a("/images/touched.png"));
            }
            catch (Exception exception) {
                Exception exception2 = exception;
                exception.printStackTrace();
            }
        }
        return this.var_b66;
    }

    public final void sub_50f(int n) {
        this.var_7a4 = n;
    }

    public final void sub_566(int n) {
        this.var_820 = n;
    }

    public final void sub_58a(int n) {
        this.var_8fc = n;
    }

    protected void sub_5b1(Graphics graphics) {
    }

    public final void sub_5d8(String string) {
        this.var_9f1 = string + " ";
        this.var_a61 = Class_410.var_f7.sub_215(this.var_9f1);
        this.var_ab8 = this.var_a61 + Class_410.var_f7.sub_277(Class_410.sub_129(198));
        this.var_a46 = 2.0f;
    }

    public Class_e06() {
    }

    public static byte[] sub_606(byte[] object) {
        int n;
        Class_ecd class_ecd = new Class_ecd();
        int n2 = 0;
        int n3 = 0x7FFFFF;
        int n4 = 0;
        int n5 = 0;
        int[] nArray = new int[257];
        for (n = 0; n < 257; ++n) {
            nArray[n] = 1;
        }
        int n6 = 257;
        try {
            for (n = 0; n < ((byte[])object).length + 1; ++n) {
                int n7;
                int n8;
                if (n == ((byte[])object).length) {
                    n8 = n6 - 1;
                    n7 = n6;
                } else {
                    n5 = object[n] & 0xFF;
                    n8 = 0;
                    for (n7 = 0; n7 < n5; ++n7) {
                        n8 += nArray[n7];
                    }
                    n7 = n8 + nArray[n5];
                }
                int n9 = (n3 - n2 + 1) / n6;
                n3 = n2 + n9 * n7 - 1;
                n2 += n9 * n8;
                while (n3 < 0x400000 || n2 >= 0x400000) {
                    if (n3 < 0x400000) {
                        class_ecd.sub_52((byte)0);
                        n2 <<= 1;
                        n3 = (n3 << 1) + 1;
                        while (n4 > 0) {
                            class_ecd.sub_52((byte)1);
                            --n4;
                        }
                        continue;
                    }
                    if (n2 < 0x400000) continue;
                    class_ecd.sub_52((byte)1);
                    n2 = n2 - 0x400000 << 1;
                    n3 = (n3 - 0x400000 << 1) + 1;
                    while (n4 > 0) {
                        class_ecd.sub_52((byte)0);
                        --n4;
                    }
                }
                while (0x200000 <= n2 && n3 < 0x600000) {
                    ++n4;
                    n2 = n2 - 0x200000 << 1;
                    n3 = (n3 - 0x200000 << 1) + 1;
                }
                int n10 = n5;
                nArray[n10] = nArray[n10] + 1;
                ++n6;
            }
            if (n2 < 0x200000) {
                class_ecd.sub_52((byte)0);
                for (n = 0; n < n4 + 1; ++n) {
                    class_ecd.sub_52((byte)1);
                }
            } else {
                class_ecd.sub_52((byte)1);
            }
            object = class_ecd;
            while (((Class_ecd)object).var_cf != 0) {
                ((Class_ecd)object).sub_52((byte)0);
            }
            ((Class_ecd)object).var_9d.flush();
        }
        catch (IOException iOException) {
            return null;
        }
        return class_ecd.sub_94();
    }

    public static byte[] sub_621(byte[] byArray) {
        int n;
        int n2;
        if (byArray == null || byArray.length == 0) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int[] nArray = new int[257];
        for (n2 = 0; n2 < 257; ++n2) {
            nArray[n2] = 1;
        }
        n2 = 257;
        int n3 = 0;
        int n4 = 0x7FFFFF;
        int n5 = 0;
        Class_17a6 class_17a6 = new Class_17a6(byArray);
        for (n = 0; n < 23; ++n) {
            n5 *= 2;
            n5 += class_17a6.sub_e2();
        }
        while (true) {
            int n6 = (n4 - n3 + 1) / n2;
            n4 = (n5 - n3) / n6;
            int n7 = 0;
            for (n = 0; n < 256 && n7 + nArray[n] <= n4; ++n) {
                n7 += nArray[n];
            }
            if (n == 256) break;
            byteArrayOutputStream.write(n);
            n4 = n7 + nArray[n];
            n4 = n3 + n6 * n4 - 1;
            n3 += n6 * n7;
            while (n4 < 0x400000 || n3 >= 0x400000) {
                if (n4 < 0x400000) {
                    n3 <<= 1;
                    n4 = (n4 << 1) + 1;
                    n5 *= 2;
                } else if (n3 >= 0x400000) {
                    n3 = 2 * (n3 - 0x400000);
                    n4 = 2 * (n4 - 0x400000) + 1;
                    n5 = 2 * (n5 - 0x400000);
                }
                n5 += class_17a6.sub_e2();
            }
            while (0x200000 <= n3 && n4 < 0x600000) {
                n3 = 2 * (n3 - 0x200000);
                n4 = 2 * (n4 - 0x200000) + 1;
                n5 = 2 * (n5 - 0x200000);
                n5 += class_17a6.sub_e2();
            }
            int n8 = n;
            nArray[n8] = nArray[n8] + 1;
            ++n2;
        }
        return byteArrayOutputStream.toByteArray();
    }
}

