import java.io.InputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class Class_13d4 {
    private byte[] var_12b = null;
    private Class_f22 var_1a1 = null;
    protected byte var_224 = 0;
    protected Image var_2b2 = null;
    public int var_316 = 0;
    private byte[] var_33a = null;
    private byte[] var_38e = null;
    private static byte[] var_39c = new byte[255];
    private static int var_4ab = 0;
    private static int var_4dd = 0;
    private static int var_518 = 0;
    private static int var_550 = 0;
    private static int var_566 = 0;
    private static int var_588 = 0;
    private static int var_5c9 = 0;
    private static int var_5e0 = 0;
    private static int var_61d = 0;
    private static byte var_63c = 0;
    private static int var_662 = 0;
    private static int var_6b0;
    private static int var_71e;
    private static int var_73a;
    private static int var_749;
    protected int var_78f = 0;
    private int var_7ee = 0;
    private int var_84b = 0;
    private boolean var_863 = false;
    private int var_8ed = -1000;

    public Class_13d4() {
    }

    public final void sub_14() {
        this.var_863 = true;
    }

    public final void sub_35() {
        this.var_863 = false;
    }

    public Class_13d4(Class_13d4 var1) {
        this.var_1a1 = var1.var_1a1;
        this.var_224 = var1.var_224;
        this.var_12b = var1.var_12b;
        this.var_33a = var1.var_33a;
        this.var_38e = var1.var_38e;
        this.var_2b2 = var1.var_2b2;
        this.var_7ee = var1.var_7ee;
        this.var_316 = var1.var_316;
        this.var_78f = var1.var_78f;
        this.sub_5b();
    }

    public final void sub_5b() {
        try {
            this.var_2b2 = Class_410.sub_282(this.var_2b2, (Class_2b1.sub_a07() - this.var_78f + 360) % 360);
            this.var_78f = Class_2b1.sub_a07();
        } catch (Exception var1) {
        }
    }

    private void sub_88(String var1, Class_f22 var2, int var3) {
        InputStream var4;
        int var5 = (var4 = Class_869.sub_2a(var1)).read();
        this.var_12b = new byte[var5];
        this.var_1a1 = var2;

        for (int var7 = 0; var7 < var5; var7++) {
            this.var_12b[var7] = (byte)var4.read();
        }

        this.var_224 = (byte)var4.read();
        this.var_316 = var3;
        this.var_2b2 = Image.createImage(Class_869.sub_2a(var1 + ".png"));
        this.var_33a = new byte[var5];
        this.var_38e = new byte[var5];
        short var8 = 0;
        short var6 = 0;

        for (int var9 = 0; var9 < var5; var9++) {
            if (var8 + this.var_12b[var9] > this.var_2b2.getWidth()) {
                var8 = 0;
                var6++;
            }

            this.var_33a[var9] = (byte)var8;
            this.var_38e[var9] = (byte)(var6 * this.var_224);
            var8 = (short)(var8 + this.var_12b[var9]);
        }

        var4.close();
        this.sub_5b();
    }

    public final void sub_b9() {
        this.var_8ed = this.sub_50(' ');
        this.var_12b[this.var_8ed] = (byte)(this.var_12b[this.var_8ed] + 3);
    }

    public Class_13d4(String var1, Class_f22 var2, int var3) {
        this.sub_88(var1, var2, var3);
    }

    public Class_13d4(String var1, Class_f22 var2, int var3, int var4) {
        this.sub_88(var1, var2, var3);
        this.var_84b = var4;
    }

    public final void sub_e4(int var1) {
        this.var_7ee = 2;
    }

    public int sub_10f(byte var1) {
        return (var1 & 0xFF) >= this.var_12b.length ? 0 : this.var_12b[var1];
    }

    public int sub_149(byte var1) {
        return this.sub_10f(var1) - this.var_7ee;
    }

    protected int sub_1a8(byte var1) {
        return (var1 & 0xFF) >= this.var_33a.length ? 0 : this.var_33a[var1];
    }

    protected int sub_1ff(byte var1) {
        return (var1 & 0xFF) >= this.var_38e.length ? 0 : this.var_38e[var1];
    }

    public final int sub_215(String var1) {
        if (var1 != null && var1.length() != 0) {
            int var2 = 0;

            for (int var3 = 0; var3 < var1.length(); var3++) {
                var2 += this.sub_149(this.sub_50(var1.charAt(var3))) + this.var_316;
            }

            return var2 - this.var_316;
        } else {
            return 0;
        }
    }

    public final int sub_256(int var1) {
        if (var1 <= 0) {
            return this.sub_149(this.sub_50((char)48));
        } else {
            int var2;
            for (var2 = 0; var1 > 0; var1 /= 10) {
                var2 += this.sub_149(this.sub_50((char)(var1 % 10 + 48))) + this.var_316;
            }

            return var2 - this.var_316;
        }
    }

    public final int sub_277(byte[] var1) {
        return this.sub_287(var1, 0, var1.length);
    }

    private int sub_287(byte[] var1, int var2, int var3) {
        if (var1 != null && var1.length != 0) {
            int var4 = 0;

            int var5;
            for (int var6 = 0; var6 < var3 && (var5 = var6 + var2) < var1.length; var6++) {
                if ((var1[var5] & 255) > Class_410.var_89f) {
                    var4 += this.sub_149(this.sub_50(' ')) + this.var_316;
                } else {
                    var4 += this.sub_149(var1[var5]) + this.var_316;
                }
            }

            return var4 - this.var_316;
        } else {
            return 0;
        }
    }

    public final int sub_2b2(char var1) {
        return this.sub_149(this.sub_50(var1));
    }

    public final int sub_2f6(byte var1) {
        return this.sub_10f(var1) + this.var_316;
    }

    public final String sub_329(byte[] var1) {
        int var3 = var1.length;
        boolean var7 = false;
        byte[] var2 = var1;
        Class_13d4 var8 = this;
        String var4 = "";

        int var5;
        for (int var6 = 0; var6 < var3 && (var5 = var6 + 0) < var2.length; var6++) {
            if ((var2[var5] & 255) > 0 && (var2[var5] & 255) <= Class_410.var_89f) {
                StringBuffer var10000 = new StringBuffer().append(var4);
                byte var9 = var2[var5];
                var4 = var10000.append(var8.var_1a1.sub_7d(var9)).toString();
            }
        }

        return var4;
    }

    public final byte[] sub_365(String var1) {
        byte[] var2 = new byte[var1.length()];
        this.sub_3a2(var1, var2);
        return var2;
    }

    private int sub_3a2(String var1, byte[] var2) {
        if (var1 == null) {
            return 0;
        } else {
            for (int var3 = 0; var3 < var1.length() && var3 < var2.length; var3++) {
                var2[var3] = this.sub_50(var1.charAt(var3));
            }

            return var1.length();
        }
    }

    private int sub_3d3(int var1, int var2) {
        if (var1 <= 0) {
            var_518 = 1;
            var_39c[var2] = this.sub_50('0');
            return var_518;
        } else {
            for (var_518 = 0; var1 > 0; var_518++) {
                var_550 = var1 % 10;
                var1 /= 10;
                var_39c[var2 - var_518] = this.sub_50((char)(48 + var_550));
            }

            return var_518;
        }
    }

    public final void sub_42f(Graphics var1, int var2, int var3, int var4) {
        var2 = this.sub_3d3(var2, 32);
        this.sub_4c4(var1, var_39c, 32 - var2 + 1, var2, var3, var4, 10);
    }

    public final void sub_46a(Graphics var1, String var2, int var3, int var4) {
        this.sub_4c4(var1, var_39c, 0, this.sub_3a2(var2, var_39c), var3, var4, 10);
    }

    public final void sub_47f(Graphics var1, byte[] var2, int var3, int var4) {
        if (var2 != null) {
            this.sub_4c4(var1, var2, 0, var2.length, var3, var4, 10);
        }
    }

    public final void sub_4c4(Graphics var1, byte[] var2, int var3, int var4, int var5, int var6, int var7) {
        var1.getClipX();
        var1.getClipWidth();
        var1.getClipY();
        var1.getClipHeight();
        var7 = var6;
        var6 = var5;
        var5 = var4;
        var4 = var3;
        byte[] var10 = var2;
        Graphics var9 = var1;
        Class_13d4 var8 = this;
        if (var2 == null) {
            boolean var10000 = false;
        } else {
            var_566 = var1.getClipX();
            var_588 = var1.getClipY();
            var_5c9 = var1.getClipWidth();
            var_5e0 = var1.getClipHeight();
            var_61d = 0;
            var_4ab = 0;
            var_63c = 0;

            for (var_662 = 0; var_662 < var5; var_662++) {
                var_4ab = var4 + var_662;
                if (((var_63c = var10[var_4ab]) & 255) > Class_410.var_89f) {
                    var_61d = var_61d + var8.sub_50f(var8.sub_50(' '), var6, var7, var9, var_566, var_588, var_5c9, var_5e0, var_61d);
                } else if (var_4ab < var10.length && var_63c >= 0) {
                    var_61d = var_61d + var8.sub_50f(var_63c, var6, var7, var9, var_566, var_588, var_5c9, var_5e0, var_61d);
                }
            }

            var9.setClip(var_566, var_588, var_5c9, var_5e0);
            boolean var15 = false;
        }
    }

    private int sub_50f(byte var1, int var2, int var3, Graphics var4, int var5, int var6, int var7, int var8, int var9) {
        var2++;
        if (var1 < 86) {
            var3++;
        }

        if (this.var_863) {
            var3 += this.var_84b / 2;
        }

        if (this.var_78f != Class_2b1.sub_a07()) {
            this.sub_5b();
        }

        var_6b0 = var2 + var9;
        var_73a = this.sub_10f(var1);
        var_71e = var3;
        var_749 = this.var_224;
        if (Class_2b1.sub_9db() % 2 == 1) {
            if (Class_2b1.sub_9db() == 1) {
                var_71e = var2 - var_749;
                var_6b0 = var3 + var9;
            } else {
                var_71e = var2;
                var_6b0 = var3 + var9 - var_73a;
            }

            if (var_6b0 < var6) {
                var_73a = var_73a - (var6 - var_6b0);
                var_6b0 = var6;
                if (var_73a < 0) {
                    var_73a = 0;
                }
            }

            if (var_71e < var5) {
                var_749 = var_749 - (var5 - var_71e);
                var_71e = var5;
                if (var_749 < 0) {
                    var_749 = 0;
                }
            }

            if (var_71e + var_749 > var5 + var7) {
                var_749 = -var_71e + var5 + var7;
            }

            if (var_6b0 + var_73a > var6 + var8) {
                var_73a = -var_6b0 + var6 + var8;
            }
        }

        if (Class_2b1.sub_9db() == 1) {
            var4.setClip(var_71e, var_6b0, var_749, var_73a);
            if (var1 != this.var_8ed) {
                var4.drawImage(this.var_2b2, var2 + this.sub_1ff(var1), var3 - (256 + this.sub_1a8(var1)) % 256 + var9, 24);
            }

            return this.sub_149(var1) + this.var_316;
        } else if (Class_2b1.sub_9db() == 3) {
            var4.setClip(var_71e, var_6b0, var_749, var_73a);
            if (var1 != this.var_8ed) {
                var4.drawImage(this.var_2b2, var2 - this.sub_1ff(var1), var3 + (256 + this.sub_1a8(var1)) % 256 + var9, 36);
            }

            return -(this.sub_149(var1) + this.var_316);
        } else {
            if (var_6b0 < var5) {
                var_73a = var_73a - (var5 - var_6b0);
                var_6b0 = var5;
                if (var_73a < 0) {
                    var_73a = 0;
                }
            }

            if (var_71e < var6) {
                var_749 = var_749 - (var6 - var_71e);
                var_71e = var6;
                if (var_749 < 0) {
                    var_749 = 0;
                }
            }

            if (var_6b0 + var_73a > var5 + var7) {
                var_73a = -var_6b0 + var5 + var7;
            }

            if (var_71e + var_749 > var6 + var8) {
                var_749 = -var_71e + var6 + var8;
            }

            var4.setClip(var_6b0, var_71e, var_73a, var_749);
            if (var1 != this.var_8ed) {
                var4.drawImage(this.var_2b2, var2 - (256 + this.sub_1a8(var1)) % 256 + var9, var3 - this.sub_1ff(var1), 20);
            }

            return this.sub_149(var1) + this.var_316;
        }
    }

    public final byte sub_54e() {
        return this.sub_57b(this.var_863);
    }

    public final byte sub_57b(boolean var1) {
        return (byte)(this.var_224 + (var1 ? this.var_84b : 0));
    }

    public byte sub_50(char var1) {
        return this.var_1a1.sub_3b(var1);
    }

    public final void sub_5cd(int var1, boolean var2) {
        int[] var4 = new int[this.var_2b2.getWidth() * this.var_2b2.getHeight()];
        this.var_2b2.getRGB(var4, 0, this.var_2b2.getWidth(), 0, 0, this.var_2b2.getWidth(), this.var_2b2.getHeight());

        for (int var3 = 0; var3 < var4.length; var3++) {
            if ((var4[var3] & 0xFF000000) != 0) {
                if (var4[var3] == -1) {
                    var4[var3] = var1;
                    continue;
                }

                if (var4[var3] != -16777216) {
                    continue;
                }
            }

            var4[var3] = 0;
        }

        this.var_2b2 = Image.createRGBImage(var4, this.var_2b2.getWidth(), this.var_2b2.getHeight(), true);
    }

    public final void sub_622(Graphics var1, int var2, int var3, int var4) {
        int var8;
        int var5 = (var8 = var2 / 60) % 60;
        int var6 = (var2 = var8 / 60) % 24;
        var2 /= 24;
        byte[] var7 = Class_410.sub_129(170);
        var_4dd = 0;
        var_39c[32 - var_4dd] = var7[2];
        var_4dd++;
        if (var5 <= 0 && var6 <= 0 && var2 <= 0) {
            var_39c[32 - var_4dd] = this.sub_50('1');
            var_4dd++;
            var_39c[32 - var_4dd] = this.sub_50('<');
            var_4dd++;
        } else {
            var5 = this.sub_3d3(var5, 32 - var_4dd);
            var_4dd += var5;
            if (var5 < 2) {
                if (var5 <= 0) {
                    var_39c[32 - var_4dd] = this.sub_50('0');
                    var_4dd++;
                }

                var_39c[32 - var_4dd] = this.sub_50('0');
                var_4dd++;
            }
        }

        if (var6 > 0 || var2 > 0) {
            var_39c[32 - var_4dd] = this.sub_50(' ');
            var_4dd++;
            var_39c[32 - var_4dd] = var7[1];
            var_4dd++;
            var5 = this.sub_3d3(var6, 32 - var_4dd);
            var_4dd += var5;
        }

        if (var2 > 0) {
            var_39c[32 - var_4dd] = this.sub_50(' ');
            var_4dd++;
            var_39c[32 - var_4dd] = var7[0];
            var_4dd++;
            var5 = this.sub_3d3(var2, 32 - var_4dd);
            var_4dd += var5;
        }

        this.sub_4c4(var1, var_39c, 32 - var_4dd + 1, var_4dd, var3, var4, 10);
    }

    public final void sub_668(Graphics var1, long var2, int var4, int var5) {
        int var6 = (int)(var2 / 10L % 100L);
        long var8;
        int var7 = (int)((var8 = var2 / 1000L) / 60L);
        int var9 = (int)(var8 % 60L);
        if ((var_4dd = this.sub_3d3(var6, 32)) < 2) {
            if (var_4dd <= 0) {
                var_39c[32 - var_4dd] = this.sub_50('0');
                var_4dd++;
            }

            var_39c[32 - var_4dd] = this.sub_50('0');
            var_4dd++;
        }

        var_39c[32 - var_4dd] = this.sub_50('.');
        var_4dd++;
        int var10 = this.sub_3d3(var9, 32 - var_4dd);
        var_4dd += var10;
        if (var10 < 2) {
            if (var10 <= 0) {
                var_39c[32 - var_4dd] = this.sub_50('0');
                var_4dd++;
            }

            var_39c[32 - var_4dd] = this.sub_50('0');
            var_4dd++;
        }

        var_39c[32 - var_4dd] = this.sub_50(':');
        var_4dd++;
        int var11 = this.sub_3d3(var7, 32 - var_4dd);
        var_4dd += var11;
        if (var11 < 2) {
            if (var11 <= 0) {
                var_39c[32 - var_4dd] = this.sub_50('0');
                var_4dd++;
            }

            var_39c[32 - var_4dd] = this.sub_50('0');
            var_4dd++;
        }

        this.sub_4c4(var1, var_39c, 32 - var_4dd + 1, var_4dd, var4, var5, 10);
    }

    public final int sub_6b6(int var1) {
        int var5;
        int var2 = (var5 = var1 / 60) % 60;
        int var3 = (var1 = var5 / 60) % 24;
        var1 /= 24;
        byte[] var4 = Class_410.sub_129(170);
        var_4dd = 0;
        var_39c[32 - var_4dd] = var4[2];
        var_4dd++;
        if (var2 <= 0 && var3 <= 0 && var1 <= 0) {
            var_39c[32 - var_4dd] = this.sub_50('1');
            var_4dd++;
            var_39c[32 - var_4dd] = this.sub_50('<');
            var_4dd++;
        } else {
            var2 = this.sub_3d3(var2, 32 - var_4dd);
            var_4dd += var2;
            if (var2 < 2) {
                if (var2 <= 0) {
                    var_39c[32 - var_4dd] = this.sub_50('0');
                    var_4dd++;
                }

                var_39c[32 - var_4dd] = this.sub_50('0');
                var_4dd++;
            }
        }

        if (var3 > 0 || var1 > 0) {
            var_39c[32 - var_4dd] = this.sub_50(' ');
            var_4dd++;
            var_39c[32 - var_4dd] = var4[1];
            var_4dd++;
            var2 = this.sub_3d3(var3, 32 - var_4dd);
            var_4dd += var2;
        }

        if (var1 > 0) {
            var_39c[32 - var_4dd] = this.sub_50(' ');
            var_4dd++;
            var_39c[32 - var_4dd] = var4[0];
            var_4dd++;
            var2 = this.sub_3d3(var1, 32 - var_4dd);
            var_4dd += var2;
        }

        return this.sub_287(var_39c, 32 - var_4dd + 1, var_4dd);
    }

    public final int sub_6fe(long var1) {
        int var3 = (int)(var1 / 10L % 100L);
        long var5;
        int var4 = (int)((var5 = var1 / 1000L) / 60L);
        int var6 = (int)(var5 % 60L);
        if ((var_4dd = this.sub_3d3(var3, 32)) < 2) {
            if (var_4dd <= 0) {
                var_39c[32 - var_4dd] = this.sub_50('0');
                var_4dd++;
            }

            var_39c[32 - var_4dd] = this.sub_50('0');
            var_4dd++;
        }

        var_39c[32 - var_4dd] = this.sub_50('.');
        var_4dd++;
        int var7 = this.sub_3d3(var6, 32 - var_4dd);
        var_4dd += var7;
        if (var7 < 2) {
            if (var7 <= 0) {
                var_39c[32 - var_4dd] = this.sub_50('0');
                var_4dd++;
            }

            var_39c[32 - var_4dd] = this.sub_50('0');
            var_4dd++;
        }

        var_39c[32 - var_4dd] = this.sub_50(':');
        var_4dd++;
        int var8 = this.sub_3d3(var4, 32 - var_4dd);
        var_4dd += var8;
        if (var8 < 2) {
            if (var8 <= 0) {
                var_39c[32 - var_4dd] = this.sub_50('0');
                var_4dd++;
            }

            var_39c[32 - var_4dd] = this.sub_50('0');
            var_4dd++;
        }

        return this.sub_287(var_39c, 32 - var_4dd + 1, var_4dd);
    }

    public final void sub_731(Graphics var1, long var2, int var4, int var5) {
        long var6 = var2;
        if (var2 < 0L) {
            var6 = -var2;
        }

        int var8 = (int)(var6 / 10L % 100L);
        long var10;
        int var9 = (int)((var10 = var6 / 1000L) / 60L);
        int var11 = (int)(var10 % 60L);
        var_4dd = 0;
        int var7;
        if ((var7 = var8 % 10) > 0) {
            var_4dd = this.sub_3d3(var7, 32);
        }

        var7 = var8 / 10;
        if ((var_4dd = var_4dd + this.sub_3d3(var7, 32 - var_4dd)) <= 0) {
            var_39c[32 - var_4dd] = this.sub_50('0');
            var_4dd++;
        }

        var_39c[32 - var_4dd] = this.sub_50('.');
        var_4dd++;
        int var12 = this.sub_3d3(var11, 32 - var_4dd);
        var_4dd += var12;
        if (var12 < 2 && var9 > 0) {
            if (var12 <= 0) {
                var_39c[32 - var_4dd] = this.sub_50('0');
                var_4dd++;
            }

            var_39c[32 - var_4dd] = this.sub_50('0');
            var_4dd++;
        }

        if (var9 > 0) {
            var_39c[32 - var_4dd] = this.sub_50(':');
            var_4dd++;
            int var13 = this.sub_3d3(var9, 32 - var_4dd);
            var_4dd += var13;
            if (var13 < 2) {
                var_39c[32 - var_4dd] = this.sub_50('0');
                var_4dd++;
            }
        }

        if (var2 >= 0L) {
            var_39c[32 - var_4dd] = this.sub_50('+');
        } else {
            var_39c[32 - var_4dd] = this.sub_50('-');
        }

        var_4dd++;
        this.sub_4c4(var1, var_39c, 32 - var_4dd + 1, var_4dd, var4, var5, 10);
    }

    public final int sub_789(long var1) {
        int var3 = (int)(var1 / 10L % 100L);
        long var7;
        int var4 = (int)((var7 = var1 / 1000L) / 60L);
        int var5 = (int)(var7 % 60L);
        var_4dd = 0;
        int var6;
        if ((var6 = var3 % 10) > 0) {
            var_4dd = this.sub_3d3(var6, 32);
        }

        var6 = var3 / 10;
        if ((var_4dd = var_4dd + this.sub_3d3(var6, 32 - var_4dd)) <= 0) {
            var_39c[32 - var_4dd] = this.sub_50('0');
            var_4dd++;
        }

        var_39c[32 - var_4dd] = this.sub_50('.');
        var_4dd++;
        var3 = this.sub_3d3(var5, 32 - var_4dd);
        var_4dd += var3;
        if (var3 < 2 && var4 > 0) {
            if (var3 <= 0) {
                var_39c[32 - var_4dd] = this.sub_50('0');
                var_4dd++;
            }

            var_39c[32 - var_4dd] = this.sub_50('0');
            var_4dd++;
        }

        if (var4 > 0) {
            var_39c[32 - var_4dd] = this.sub_50(':');
            var_4dd++;
            var3 = this.sub_3d3(var4, 32 - var_4dd);
            var_4dd += var3;
            if (var3 < 2) {
                var_39c[32 - var_4dd] = this.sub_50('0');
                var_4dd++;
            }
        }

        if (var7 > 0L) {
            var_39c[32 - var_4dd] = this.sub_50('+');
        } else {
            var_39c[32 - var_4dd] = this.sub_50('-');
        }

        var_4dd++;
        return this.sub_287(var_39c, 32 - var_4dd + 1, var_4dd);
    }
}
