import java.io.ByteArrayOutputStream;
import java.io.IOException;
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

    public Class_e06(int var1, int var2) {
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
        int[][] var10000 = new int[][]{{0, 17}, {4, 9}, {11, 3}, {20, 0}, {32, 0}, {41, 3}, {48, 9}, {52, 17}};
        this.var_6e2 = null;
        this.var_6f8 = null;
        this.var_71c = null;
        this.var_746 = 0;
        this.var_795 = 0;
        this.var_7a4 = 0;
        this.var_7f5 = 5;
        this.var_820 = 0;
        this.var_84d = 0;
        this.var_87b = -100.0F;
        this.var_8a9 = null;
        this.var_8fc = 0;
        this.var_92f = 0;
        this.var_967 = 0;
        this.var_973 = 0.0F;
        this.var_99e = 0;
        this.var_9f1 = "";
        this.var_a46 = 0.0F;
        this.var_a61 = 0;
        this.var_ab8 = 0;
        this.var_ada = null;
        this.var_b19 = null;
        this.var_b66 = null;
        this.var_ba9 = null;
        this.var_bfc = null;
        this.var_c12 = -1;
        this.var_73 = var1;
        this.var_104 = var2;
        Class_e06 var4 = this;

        try {
            var4.var_2a7 = Image.createImage(Class_869.sub_2a("/images/ww.png"));
            var4.var_2e4 = Image.createImage(Class_869.sub_2a("/images/f.png"));
            var4.var_31b = Image.createImage(Class_869.sub_2a("/images/v.png"));
            var4.var_34d = Image.createImage(Class_869.sub_2a("/images/s.png"));
            var4.var_383 = Image.createImage(Class_869.sub_2a("/images/l.png"));
            if (Class_2b1.sub_4fe()) {
                var4.sub_1aa();
                var4.sub_1b5();
                var4.sub_13f();
                var4.sub_10c();
                var4.sub_4fc();
            }
        } catch (Exception var3) {
        }

        this.sub_3c();
    }

    public final void sub_17(int var1) {
        this.var_967 = var1;
        this.var_973 = 2.0F;
    }

    public final void sub_69(int var1) {
        this.var_99e = var1;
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
        } catch (Exception var1) {
        }
    }

    private Image sub_10c() {
        if (this.var_bfc == null) {
            try {
                this.var_bfc = Image.createImage(Class_869.sub_2a("/images/pause.png"));
            } catch (Exception var2) {
                var2.printStackTrace();
            }
        }

        return this.var_bfc;
    }

    private Image sub_13f() {
        if (this.var_ba9 == null) {
            try {
                this.var_ba9 = Image.createImage(Class_869.sub_2a("/images/bp.png"));
            } catch (Exception var2) {
                var2.printStackTrace();
            }
        }

        return this.var_ba9;
    }

    private Image sub_1aa() {
        if (this.var_ada == null) {
            try {
                this.var_ada = Image.createImage(Class_869.sub_2a("/images/left.png"));
            } catch (Exception var2) {
                var2.printStackTrace();
            }
        }

        return this.var_ada;
    }

    private Image sub_1b5() {
        if (this.var_b19 == null) {
            try {
                this.var_b19 = Image.createImage(Class_869.sub_2a("/images/right.png"));
            } catch (Exception var2) {
                var2.printStackTrace();
            }
        }

        return this.var_b19;
    }

    public final void sub_1c0(Class_1022 var1) {
        if (this.var_746 == 0) {
            this.var_6f8 = new Class_1022[6];
            this.var_71c = new int[12];
        }

        this.var_6f8[this.var_746] = var1;
        this.var_71c[2 * this.var_746] = var1.sub_9dc();
        this.var_71c[2 * this.var_746 + 1] = var1.sub_9e9();
        this.var_746++;
        this.var_99e++;
    }

    public final void sub_1d4(Image var1) {
        this.var_6e2 = var1;

        try {
            this.var_6e2 = Class_410.sub_282(this.var_6e2, Class_2b1.sub_a07());
        } catch (Exception var2) {
        }
    }

    public final void sub_207(int var1) {
        this.var_183 = var1;
    }

    public final void sub_244(int var1) {
        this.var_92f = var1;
    }

    public final void sub_25e(int var1) {
        this.var_1d8 = var1;
    }

    public final void sub_2de(int var1) {
        this.var_c12 = var1;
    }

    public final void sub_30e(boolean var1) {
        this.var_260 = var1;
    }

    public final void sub_358(int var1) {
        this.var_238 = var1;
    }

    public final void sub_377(int var1) {
        this.var_6d4 = var1;
        if (this.var_6d4 > 8) {
            this.var_6d4 = 8;
        }
    }

    public final void sub_3a8(int var1) {
        this.var_795 = var1;
    }

    public final void sub_3e3(byte var1) {
        this.var_7f5 = var1;
    }

    protected void sub_70(Graphics var1) {
        if (Class_2b1.sub_9db() == 0) {
            Class_410.var_154.sub_668(var1, (long)this.var_183, this.var_3f4 + 7, this.var_489 + 5);
            if (Class_2b1.var_1da == 2) {
                Class_410.var_1ad.sub_668(var1, (long)this.var_1d8, this.var_3f4 + 7, this.var_489 + 15);
                return;
            }
        } else if (Class_2b1.sub_9db() == 1) {
            Class_410.var_154.sub_668(var1, (long)this.var_183, this.var_3f4 - 5, this.var_489 + 7);
            if (Class_2b1.var_1da == 2) {
                Class_410.var_1ad.sub_668(var1, (long)this.var_1d8, this.var_3f4 - 15, this.var_489 + 7);
                return;
            }
        } else if (Class_2b1.sub_9db() == 3) {
            Class_410.var_154.sub_668(var1, (long)this.var_183, this.var_3f4 + 5, this.var_489 - 7);
            if (Class_2b1.var_1da == 2) {
                Class_410.var_1ad.sub_668(var1, (long)this.var_1d8, this.var_3f4 + 15, this.var_489 - 7);
            }
        }
    }

    protected void sub_a5(Graphics var1) {
        if (Class_2b1.sub_9db() == 0) {
            Class_410.var_29a.sub_42f(var1, this.var_795 + 1, this.var_553 + 7 + 10 - Class_410.var_29a.sub_256(this.var_795 + 1), this.var_5b5 + 4);
            Class_410.var_1f0.sub_42f(var1, this.var_99e, this.var_553 + 23, this.var_5b5 + 5);
            var1.setClip(this.var_553 + 20, this.var_5b5 + 5, 5, 7);
            var1.drawImage(this.var_383, this.var_553 + 20, this.var_5b5 + 5, 20);
            var1.setClip(this.var_553 + 16, this.var_5b5 + 13, 20, 7);
            var1.drawImage(this.var_383, this.var_553 - 8, this.var_5b5 + 13, 20);
        } else if (Class_2b1.sub_9db() == 1) {
            Class_410.var_348.sub_42f(var1, this.var_795 + 1, this.var_553 - 5, this.var_5b5 + 7);
            Class_410.var_1f0.sub_42f(var1, this.var_99e, this.var_553 - 5, this.var_5b5 + 23);
            var1.setClip(this.var_553 - 5 - 7, this.var_5b5 + 20, 7, 5);
            var1.drawImage(this.var_383, this.var_553 - 5, this.var_5b5 + 20, 24);
            var1.setClip(this.var_553 - 13 - 7, this.var_5b5 + 16, 7, 20);
            var1.drawImage(this.var_383, this.var_553 - 13, this.var_5b5 - 8, 24);
        } else {
            if (Class_2b1.sub_9db() == 3) {
                Class_410.var_348.sub_42f(var1, this.var_795 + 1, this.var_553 + 5, this.var_5b5 - 7);
                Class_410.var_1f0.sub_42f(var1, this.var_99e, this.var_553 + 5, this.var_5b5 - 23);
                var1.setClip(this.var_553 + 5, this.var_5b5 - 20 - 5 + 2, 7, 5);
                var1.drawImage(this.var_383, this.var_553 + 5, this.var_5b5 - 20 + 2, 36);
                var1.setClip(this.var_553 + 13, this.var_5b5 - 16 - 20, 7, 20);
                var1.drawImage(this.var_383, this.var_553 + 13, this.var_5b5 + 8, 36);
            }
        }
    }

    protected void sub_43b(Graphics var1) {
        if (this.var_973 > 0.0F) {
            if (Class_2b1.sub_9db() == 0) {
                (this.var_967 > 9 ? Class_410.var_2f9 : Class_410.var_2dc)
                    .sub_731(var1, (long)this.var_967, (this.var_73 - Class_410.var_29a.sub_789((long)this.var_967)) / 2, var1.getClipHeight() / 4);
                return;
            }

            if (Class_2b1.sub_9db() == 1) {
                (this.var_967 > 9 ? Class_410.var_2f9 : Class_410.var_2dc)
                    .sub_731(var1, (long)this.var_967, 3 * var1.getClipWidth() / 4, (var1.getClipHeight() - Class_410.var_29a.sub_789((long)this.var_967)) / 2);
                return;
            }

            if (Class_2b1.sub_9db() == 3) {
                (this.var_967 > 9 ? Class_410.var_2f9 : Class_410.var_2dc)
                    .sub_731(var1, (long)this.var_967, 1 * var1.getClipWidth() / 4, (var1.getClipHeight() + Class_410.var_29a.sub_789((long)this.var_967)) / 2);
            }
        }
    }

    public final void sub_492(float var1) {
        if (this.var_973 > 0.0F) {
            this.var_973 -= var1;
        }

        this.var_a46 -= var1;
    }

    public void sub_4dd(Graphics var1) {
        int var2 = this.var_92f * this.var_289 / 1000 % 60;
        if (Class_2b1.sub_9db() == 0) {
            if (this.var_260 && this.var_2a7 != null && var2 % 2 == 0) {
                var1.drawImage(this.var_2a7, (this.var_73 - this.var_2a7.getWidth()) / 2, 5, 20);
            }

            Class_410.var_29a.sub_42f(var1, this.var_7a4 + 1, this.var_617 + 7 + 10 - Class_410.var_29a.sub_256(this.var_7a4 + 1), this.var_637 + 4);
            Class_410.var_1f0.sub_42f(var1, this.var_820, this.var_617 + 23, this.var_637 + 5);
            var1.setClip(this.var_617 + 20, this.var_637 + 5, 5, 7);
            var1.drawImage(this.var_383, this.var_617 + 20, this.var_637 + 5, 20);
            var1.setClip(this.var_617 + 16, this.var_637 + 13, 19, 7);
            var1.drawImage(this.var_383, this.var_617 + 11, this.var_637 + 13, 20);
        } else if (Class_2b1.sub_9db() == 1) {
            if (this.var_260 && this.var_2a7 != null && var2 % 2 == 0) {
                var1.drawImage(this.var_2a7, this.var_73 - 5, (this.var_104 - this.var_2a7.getHeight()) / 2, 24);
            }

            Class_410.var_348.sub_42f(var1, this.var_7a4 + 1, this.var_617 - 5, this.var_637 + 7);
            Class_410.var_1f0.sub_42f(var1, this.var_820, this.var_617 - 5, this.var_637 + 23);
            var1.setClip(this.var_617 - 5 - 7, this.var_637 + 20, 7, 5);
            var1.drawImage(this.var_383, this.var_617 - 5, this.var_637 + 20, 24);
            var1.setClip(this.var_617 - 13 - 7, this.var_637 + 16, 7, 19);
            var1.drawImage(this.var_383, this.var_617 - 13, this.var_637 + 11, 24);
        } else {
            if (this.var_260 && this.var_2a7 != null && var2 % 2 == 0) {
                var1.drawImage(this.var_2a7, 5, (this.var_104 + this.var_2a7.getHeight()) / 2, 36);
            }

            Class_410.var_348.sub_42f(var1, this.var_7a4 + 1, this.var_617 + 5, this.var_637 - 7);
            Class_410.var_1f0.sub_42f(var1, this.var_820, this.var_617 + 5, this.var_637 - 23);
            var1.setClip(this.var_617 + 5, this.var_637 - 20 - 5 + 1, 7, 5);
            var1.drawImage(this.var_383, this.var_617 + 5, this.var_637 - 20 + 1, 36);
            var1.setClip(this.var_617 + 13, this.var_637 - 16 - 19, 7, 19);
            var1.drawImage(this.var_383, this.var_617 + 13, this.var_637 - 11, 36);
        }
    }

    public final void sub_4f2(Graphics var1) {
        if (this.var_84d != Class_2b1.sub_a07() || Class_410.var_a97 != this.var_73) {
            this.sub_3c();
        }

        if (this.var_7f5 < 4) {
            String var16 = String.valueOf(3 - this.var_7f5);
            if (Class_2b1.sub_9db() == 0) {
                Class_410.var_138.sub_46a(var1, var16, (Class_410.var_a97 - Class_410.var_138.sub_215(var16)) / 2, Class_410.var_aa9 / 3);
            } else if (Class_2b1.sub_9db() == 1) {
                Class_410.var_138.sub_46a(var1, var16, 2 * Class_410.var_a97 / 3, (Class_410.var_aa9 - Class_410.var_138.sub_215(var16)) / 2);
            } else {
                Class_410.var_138.sub_46a(var1, var16, Class_410.var_a97 / 3, (Class_410.var_aa9 + Class_410.var_138.sub_215(var16)) / 2);
            }
        } else if (Class_2b1.var_1da != 0) {
            int var2 = var1.getClipX();
            int var3 = var1.getClipY();
            int var4 = var1.getClipWidth();
            int var5 = var1.getClipHeight();
            if (this.var_87b > -100.0F) {
                if (this.var_8a9 == null) {
                    this.var_8a9 = Image.createImage(80, 6);
                    Graphics var8;
                    Class_410.sub_2cf(var8 = this.var_8a9.getGraphics(), 0, 0, 20, 6, 13631488, 15790080, false);
                    Class_410.sub_2cf(var8, 20, 0, 20, 6, 15790080, 6472704, false);
                    Class_410.sub_2cf(var8, 40, 0, 20, 6, 6472704, 15790080, false);
                    Class_410.sub_2cf(var8, 60, 0, 20, 6, 15790080, 13631488, false);
                    this.var_8a9 = Class_410.sub_282(this.var_8a9, Class_2b1.sub_a07());
                }

                int var24 = ((Class_2b1.sub_9db() == 0 ? Class_410.var_a97 : Class_410.var_aa9) - 80) / 2;
                var1.setColor(0);
                if (Class_2b1.sub_9db() == 0) {
                    var1.drawRect(var24 - 1, 5, 81, 7);
                } else if (Class_2b1.sub_9db() == 1) {
                    var1.drawRect(Class_410.var_a97 - 5 - 6 - 2, var24 - 1, 7, 81);
                } else if (Class_2b1.sub_9db() == 3) {
                    var1.drawRect(5, Class_410.var_aa9 - (var24 + 80 + 1), 7, 81);
                }

                if (!(Math.abs(this.var_87b) < 0.001F)) {
                    if (this.var_87b < 0.0F) {
                        if (Class_2b1.sub_9db() == 0) {
                            var1.setClip(var24 + 40, 6, (int)(40.0F * -this.var_87b), 6);
                        } else if (Class_2b1.sub_9db() == 1) {
                            var1.setClip(Class_410.var_a97 - 6 - 6, var24 + 40, 6, (int)(40.0F * -this.var_87b));
                        } else if (Class_2b1.sub_9db() == 3) {
                            var1.setClip(6, Class_410.var_aa9 - (var24 + 40 + (int)(40.0F * -this.var_87b)), 6, (int)(40.0F * -this.var_87b));
                        }
                    } else {
                        int var9 = (int)(40.0F * this.var_87b);
                        if (Class_2b1.sub_9db() == 0) {
                            var1.setClip(var24 + 40 - var9, 6, var9, 6);
                        } else if (Class_2b1.sub_9db() == 1) {
                            var1.setClip(Class_410.var_a97 - 6 - 6, var24 + 40 - var9, 6, var9);
                        } else if (Class_2b1.sub_9db() == 3) {
                            var1.setClip(6, Class_410.var_aa9 - (var24 + 40), 6, var9);
                        }
                    }

                    if (Class_2b1.sub_9db() == 0) {
                        var1.drawImage(this.var_8a9, var24, 6, 20);
                    } else if (Class_2b1.sub_9db() == 1) {
                        var1.drawImage(this.var_8a9, Class_410.var_a97 - 6, var24, 24);
                    } else if (Class_2b1.sub_9db() == 3) {
                        var1.drawImage(this.var_8a9, 6, Class_410.var_aa9 - var24, 36);
                    }

                    var1.setClip(0, 0, Class_410.var_a97, Class_410.var_aa9);
                }
            }

            if (Class_2b1.sub_4fe()) {
                if (Class_2b1.sub_9db() == 0) {
                    if (this.var_c12 == 0 && Class_2b1.sub_b2e() == 0) {
                        var1.drawImage(
                            this.sub_4fc(),
                            8 - (this.sub_4fc().getWidth() - this.sub_1aa().getWidth()) / 2,
                            (Class_410.var_aa9 - this.sub_4fc().getHeight()) / 2,
                            20
                        );
                    } else if (this.var_c12 == 1 && Class_2b1.sub_b2e() == 0) {
                        var1.drawImage(
                            this.sub_4fc(),
                            Class_410.var_a97 - (8 - (this.sub_4fc().getWidth() - this.sub_1aa().getWidth()) / 2),
                            (Class_410.var_aa9 - this.sub_4fc().getHeight()) / 2,
                            24
                        );
                    } else if (this.var_c12 == 2) {
                        var1.drawImage(
                            this.sub_4fc(),
                            (Class_410.var_a97 - this.sub_4fc().getWidth()) / 2,
                            Class_410.var_aa9 - 40 - (this.sub_4fc().getHeight() - this.sub_13f().getHeight()) / 2,
                            20
                        );
                    } else if (this.var_c12 == 3) {
                        var1.drawImage(
                            this.sub_4fc(),
                            Class_410.var_a97 - this.sub_10c().getWidth() - 6 - (this.sub_4fc().getWidth() - this.sub_10c().getWidth()) / 2,
                            6 - (this.sub_4fc().getHeight() - this.sub_10c().getHeight()) / 2,
                            20
                        );
                    }

                    if (Class_2b1.sub_b2e() == 0) {
                        var1.drawImage(this.sub_1aa(), 8, (Class_410.var_aa9 - this.sub_1aa().getHeight()) / 2, 20);
                    }

                    if (Class_2b1.sub_b2e() == 0) {
                        var1.drawImage(this.sub_1b5(), Class_410.var_a97 - 8, (Class_410.var_aa9 - this.sub_1b5().getHeight()) / 2, 24);
                    }

                    var1.drawImage(this.sub_13f(), (Class_410.var_a97 - this.sub_13f().getWidth()) / 2, Class_410.var_aa9 - 40, 20);
                    var1.drawImage(this.sub_10c(), Class_410.var_a97 - this.sub_10c().getWidth() - 6, 6, 20);
                } else {
                    if (this.var_c12 == 0) {
                        var1.drawImage(
                            this.sub_4fc(),
                            (Class_410.var_a97 - this.sub_4fc().getHeight()) / 2,
                            8 - (this.sub_4fc().getWidth() - this.sub_1aa().getWidth()) / 2,
                            20
                        );
                    } else if (this.var_c12 == 1) {
                        var1.drawImage(
                            this.sub_4fc(),
                            (Class_410.var_a97 - this.sub_4fc().getHeight()) / 2,
                            Class_410.var_aa9 - (8 - (this.sub_4fc().getWidth() - this.sub_1aa().getWidth()) / 2),
                            36
                        );
                    } else if (this.var_c12 == 2) {
                        var1.drawImage(
                            this.sub_4fc(),
                            40 + (this.sub_4fc().getWidth() - this.sub_13f().getWidth()) / 2,
                            (Class_410.var_aa9 - this.sub_4fc().getHeight()) / 2,
                            24
                        );
                    } else if (this.var_c12 == 3) {
                        var1.drawImage(
                            this.sub_4fc(),
                            Class_410.var_a97 - 6 + (this.sub_4fc().getWidth() - this.sub_10c().getWidth()) / 2,
                            Class_410.var_aa9 - 6 + (this.sub_4fc().getHeight() - this.sub_10c().getHeight()) / 2,
                            40
                        );
                    }

                    var1.drawImage(this.sub_1aa(), (Class_410.var_a97 - this.sub_1aa().getHeight()) / 2, 8, 20);
                    var1.drawImage(this.sub_1b5(), (Class_410.var_a97 - this.sub_1b5().getHeight()) / 2, Class_410.var_aa9 - 8, 36);
                    var1.drawImage(this.sub_13f(), 40, (Class_410.var_aa9 - this.sub_13f().getHeight()) / 2, 24);
                    var1.drawImage(this.sub_10c(), Class_410.var_a97 - 6, Class_410.var_aa9 - 6, 40);
                }
            }

            this.sub_70(var1);
            this.sub_5b1(var1);
            this.sub_a5(var1);
            var1.setClip(var2, var3, var4, var5);
            this.sub_4dd(var1);
            var1.setClip(var2, var3, var4, var5);
            if (Class_2b1.var_1da == 2) {
                int var25 = var1.getClipX();
                int var29 = var1.getClipY();
                int var10 = var1.getClipWidth();
                var2 = var1.getClipHeight();
                if (Class_2b1.sub_9db() == 0) {
                    var1.setClip(this.var_4b5, this.var_4d9, this.var_31b.getWidth() / 9, this.var_31b.getHeight());
                    var1.drawImage(this.var_31b, this.var_4b5 - this.var_6d4 * this.var_31b.getWidth() / 9, this.var_4d9, 20);
                    var1.setClip(var25, var29, var10, var2);
                    var1.drawImage(this.var_34d, this.var_4b5 + 12, this.var_4d9 + 9, 20);
                } else if (Class_2b1.sub_9db() == 1) {
                    var1.setClip(this.var_4b5 - this.var_31b.getWidth(), this.var_4d9, this.var_31b.getWidth(), this.var_31b.getHeight() / 9);
                    var1.drawImage(this.var_31b, this.var_4b5, this.var_4d9 - this.var_6d4 * this.var_31b.getHeight() / 9, 24);
                    var1.setClip(var25, var29, var10, var2);
                    var1.drawImage(this.var_34d, this.var_4b5 - 9, this.var_4d9 + 12, 24);
                } else {
                    var1.setClip(this.var_4b5, this.var_4d9 - this.var_31b.getHeight() / 9, this.var_31b.getWidth(), this.var_31b.getHeight() / 9);
                    var1.drawImage(this.var_31b, this.var_4b5, this.var_4d9 + this.var_6d4 * this.var_31b.getHeight() / 9, 36);
                    var1.setClip(var25, var29, var10, var2);
                    var1.drawImage(this.var_34d, this.var_4b5 + 9, this.var_4d9 - 12, 36);
                }

                if (Class_2b1.sub_9db() == 0) {
                    Class_410.var_20c.sub_42f(var1, this.var_238, 40 + this.var_4b5 - Class_410.var_20c.sub_256(this.var_238) - 1, this.var_4d9 + 12 - 1);
                } else if (Class_2b1.sub_9db() == 1) {
                    Class_410.var_20c.sub_42f(var1, this.var_238, -12 + this.var_4b5 - 1, this.var_4d9 + 40 - Class_410.var_20c.sub_256(this.var_238) - 1);
                } else {
                    Class_410.var_20c.sub_42f(var1, this.var_238, 12 + this.var_4b5 - 1, this.var_4d9 - 40 + Class_410.var_20c.sub_256(this.var_238) - 1);
                }
            }

            Graphics var7 = var1;
            Class_e06 var6 = this;
            if (this.var_6e2 != null && Class_2b1.var_1da == 2) {
                int var26 = this.var_6e2.getWidth();
                int var30 = this.var_6e2.getHeight();
                if (Class_2b1.sub_9db() != 0) {
                    var26 = var30;
                    var30 = this.var_6e2.getWidth();
                }

                int var32 = -((int)(3.0F * (this.var_6f8[0].sub_63b().sub_89() / Class_46d.var_cc + 0.5F)) - var26 / 2);
                var2 = -((int)(3.0F * (this.var_6f8[0].sub_63b().sub_a2() / Class_46d.var_cc + 0.5F)) - var30 / 2);
                if (var26 <= 32) {
                    var32 = 0;
                } else if (var26 / 2 - Math.abs(var32) < 16) {
                    var32 = (var32 < 0 ? -1 : 1) * (var26 / 2 - 16);
                }

                if (var30 < 32) {
                    var2 = 0;
                } else if (var30 / 2 - Math.abs(var2) < 16) {
                    var2 = (var2 < 0 ? -1 : 1) * (var30 / 2 - 16);
                }

                var32 -= var26 / 2 - 16;
                var2 -= var30 / 2 - 16;
                if (Class_2b1.sub_9db() == 0) {
                    var1.setColor(5131854);
                    var1.fillRect(this.var_65b - 1, this.var_689 - 1, 34, 34);
                    var1.setColor(0);
                    var1.drawRect(this.var_65b - 2, this.var_689 - 2, 35, 35);
                    var1.setClip(this.var_65b, this.var_689, 32, 32);
                } else if (Class_2b1.sub_9db() == 1) {
                    var1.setColor(5131854);
                    var1.fillRect(this.var_65b - 1 - 32 + 1, this.var_689 - 1, 34, 34);
                    var1.setColor(0);
                    var1.drawRect(this.var_65b - 2 - 32 + 1, this.var_689 - 2, 35, 35);
                    var1.setClip(this.var_65b - 32, this.var_689, 32, 32);
                    var3 = var32;
                    var32 = -var2;
                    var2 = var3;
                } else {
                    var1.setColor(5131854);
                    var1.fillRect(this.var_65b - 1, this.var_689 - 1 - 32 + 2, 34, 34);
                    var1.setColor(0);
                    var1.drawRect(this.var_65b - 2, this.var_689 - 2 - 32 + 2, 35, 35);
                    var1.setClip(this.var_65b, this.var_689 - 32, 32, 32);
                    var3 = var32;
                    var32 = var2;
                    var2 = -var3;
                }

                var1.drawImage(
                    this.var_6e2,
                    this.var_65b + var32 - (Class_2b1.sub_9db() == 1 ? this.var_6e2.getWidth() : 0),
                    this.var_689 + var2 - (Class_2b1.sub_9db() == 3 ? this.var_6e2.getHeight() : 0),
                    20
                );

                for (int var31 = this.var_746 - 1; var31 >= 0; var31--) {
                    float var19 = var6.var_6f8[var31].sub_63b().sub_89() / Class_46d.var_cc + 0.5F;
                    float var21 = var6.var_6f8[var31].sub_63b().sub_a2() / Class_46d.var_cc + 0.5F;
                    var26 = (int)var19;
                    var5 = (int)var21;
                    float var20 = var19 - (float)var26;
                    float var22 = var21 - (float)var5;
                    var26++;
                    int var11 = var6.var_65b;
                    int var12 = var6.var_689;
                    if (Class_2b1.sub_9db() == 1) {
                        var12 -= 2;
                        var11++;
                    }

                    if (Class_2b1.sub_9db() == 3) {
                        var11++;
                        var12 += 4;
                    }

                    var7.setColor(var6.var_71c[var31 * 2]);
                    if (Class_2b1.sub_9db() == 0) {
                        var7.drawRect(var11 + var26 * 3 + (int)(var20 * 3.0F) - 1 + var32 - 3, var12 + var5 * 3 + (int)(var22 * 3.0F) - 1 + var2, 2, 2);
                    } else if (Class_2b1.sub_9db() == 1) {
                        var7.drawRect(
                            var11 - (var5 * 3 + (int)(var22 * 3.0F) - 1) - 3 + var32 - 1, var12 + (var26 * 3 + (int)(var20 * 3.0F) - 1) + var2 - 1, 2, 2
                        );
                    } else {
                        var7.drawRect(
                            var11 + var5 * 3 + (int)(var22 * 3.0F) - 1 + var32 - 1, var12 - (var26 * 3 + (int)(var20 * 3.0F) - 1) - 3 + var2 - 1, 2, 2
                        );
                    }

                    var7.setColor(var6.var_71c[var31 * 2 + 1]);
                    if (Class_2b1.sub_9db() == 0) {
                        var7.fillRect(var11 + var26 * 3 + (int)(var20 * 3.0F) + var32 - 3, var12 + var5 * 3 + (int)(var22 * 3.0F) + var2, 1, 1);
                    } else if (Class_2b1.sub_9db() == 1) {
                        var7.fillRect(var11 - (var5 * 3 + (int)(var22 * 3.0F)) - 1 + var32 - 1, var12 + var26 * 3 + (int)(var20 * 3.0F) + var2 - 1, 1, 1);
                    } else {
                        var7.fillRect(var11 + var5 * 3 + (int)(var22 * 3.0F) + var32 - 1, var12 - (var26 * 3 + (int)(var20 * 3.0F)) - 1 + var2 - 1, 1, 1);
                    }
                }

                var7.setClip(0, 0, Class_410.var_a97, Class_410.var_aa9);
            }

            this.sub_43b(var1);
            if (this.var_a46 > 0.0F) {
                if (Class_2b1.sub_9db() == 0) {
                    Class_410.var_f7.sub_46a(var1, this.var_9f1, (var1.getClipWidth() - this.var_ab8) / 2, 11);
                    Class_410.var_f7.sub_47f(var1, Class_410.sub_129(198), (var1.getClipWidth() - this.var_ab8) / 2 + this.var_a61, 11);
                    return;
                }

                if (Class_2b1.sub_9db() == 1) {
                    Class_410.var_d0.sub_46a(var1, this.var_9f1, var1.getClipWidth() - 11, (var1.getClipHeight() - this.var_ab8) / 2);
                    Class_410.var_d0.sub_47f(var1, Class_410.sub_129(198), var1.getClipWidth() - 11, (var1.getClipHeight() - this.var_ab8) / 2 + this.var_a61);
                    return;
                }

                if (Class_2b1.sub_9db() == 3) {
                    Class_410.var_d0.sub_46a(var1, this.var_9f1, 11, var1.getClipHeight() - (var1.getClipHeight() - this.var_ab8) / 2);
                    Class_410.var_d0
                        .sub_47f(var1, Class_410.sub_129(198), 11, var1.getClipHeight() - ((var1.getClipHeight() - this.var_ab8) / 2 + this.var_a61));
                }
            }
        }
    }

    private Image sub_4fc() {
        if (this.var_b66 == null) {
            try {
                this.var_b66 = Image.createImage(Class_869.sub_2a("/images/touched.png"));
            } catch (Exception var2) {
                var2.printStackTrace();
            }
        }

        return this.var_b66;
    }

    public final void sub_50f(int var1) {
        this.var_7a4 = var1;
    }

    public final void sub_566(int var1) {
        this.var_820 = var1;
    }

    public final void sub_58a(int var1) {
        this.var_8fc = var1;
    }

    protected void sub_5b1(Graphics var1) {
    }

    public final void sub_5d8(String var1) {
        this.var_9f1 = var1 + " ";
        this.var_a61 = Class_410.var_f7.sub_215(this.var_9f1);
        this.var_ab8 = this.var_a61 + Class_410.var_f7.sub_277(Class_410.sub_129(198));
        this.var_a46 = 2.0F;
    }

    public Class_e06() {
    }

    public static byte[] sub_606(byte[] var0) {
        Class_ecd var1 = new Class_ecd();
        int var5 = 0;
        int var6 = 8388607;
        int var8 = 0;
        int var9 = 0;
        int[] var10 = new int[257];

        for (int var11 = 0; var11 < 257; var11++) {
            var10[var11] = 1;
        }

        int var4 = 257;

        try {
            for (int var15 = 0; var15 < var0.length + 1; var15++) {
                int var2;
                int var14;
                if (var15 == var0.length) {
                    var2 = var4 - 1;
                    var14 = var4;
                } else {
                    var9 = var0[var15] & 255;
                    var2 = 0;

                    for (int var3 = 0; var3 < var9; var3++) {
                        var2 += var10[var3];
                    }

                    var14 = var2 + var10[var9];
                }

                int var7 = (var6 - var5 + 1) / var4;
                var6 = var5 + var7 * var14 - 1;
                var5 += var7 * var2;

                while (var6 < 4194304 || var5 >= 4194304) {
                    if (var6 < 4194304) {
                        var1.sub_52((byte)0);
                        var5 <<= 1;

                        for (var6 = (var6 << 1) + 1; var8 > 0; var8--) {
                            var1.sub_52((byte)1);
                        }
                    } else if (var5 >= 4194304) {
                        var1.sub_52((byte)1);
                        var5 = var5 - 4194304 << 1;

                        for (var6 = (var6 - 4194304 << 1) + 1; var8 > 0; var8--) {
                            var1.sub_52((byte)0);
                        }
                    }
                }

                while (2097152 <= var5 && var6 < 6291456) {
                    var8++;
                    var5 = var5 - 2097152 << 1;
                    var6 = (var6 - 2097152 << 1) + 1;
                }

                var10[var9]++;
                var4++;
            }

            if (var5 < 2097152) {
                var1.sub_52((byte)0);

                for (int var16 = 0; var16 < var8 + 1; var16++) {
                    var1.sub_52((byte)1);
                }
            } else {
                var1.sub_52((byte)1);
            }

            Class_ecd var13 = var1;

            while (var13.var_cf != 0) {
                var13.sub_52((byte)0);
            }

            var13.var_9d.flush();
        } catch (IOException var12) {
            return null;
        }

        return var1.sub_94();
    }

    public static byte[] sub_621(byte[] var0) {
        if (var0 != null && var0.length != 0) {
            ByteArrayOutputStream var1 = new ByteArrayOutputStream();
            int[] var2 = new int[257];

            for (int var3 = 0; var3 < 257; var3++) {
                var2[var3] = 1;
            }

            int var12 = 257;
            int var6 = 0;
            int var4 = 8388607;
            int var8 = 0;
            Class_17a6 var9 = new Class_17a6(var0);

            for (int var10 = 0; var10 < 23; var10++) {
                int var15;
                var8 = (var15 = var8 * 2) + var9.sub_e2();
            }

            while (true) {
                int var7 = (var4 - var6 + 1) / var12;
                var4 = (var8 - var6) / var7;
                int var5 = 0;

                for (var11 = 0; var11 < 256 && var5 + var2[var11] <= var4; var11++) {
                    var5 += var2[var11];
                }

                if (var11 == 256) {
                    return var1.toByteArray();
                }

                var1.write(var11);
                var4 = var5 + var2[var11];
                var4 = var6 + var7 * var4 - 1;

                for (var6 += var7 * var5; var4 < 4194304 || var6 >= 4194304; var8 += var9.sub_e2()) {
                    if (var4 < 4194304) {
                        var6 <<= 1;
                        var4 = (var4 << 1) + 1;
                        var8 *= 2;
                    } else if (var6 >= 4194304) {
                        var6 = 2 * (var6 - 4194304);
                        var4 = 2 * (var4 - 4194304) + 1;
                        var8 = 2 * (var8 - 4194304);
                    }
                }

                while (2097152 <= var6 && var4 < 6291456) {
                    var6 = 2 * (var6 - 2097152);
                    var4 = 2 * (var4 - 2097152) + 1;
                    int var16;
                    var8 = (var16 = 2 * (var8 - 2097152)) + var9.sub_e2();
                }

                var2[var11]++;
                var12++;
            }
        } else {
            return new byte[0];
        }
    }
}
