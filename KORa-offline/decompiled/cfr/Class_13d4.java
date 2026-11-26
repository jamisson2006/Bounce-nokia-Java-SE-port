/*
 * Decompiled with CFR 0.152.
 */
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

    public Class_13d4(Class_13d4 class_13d4) {
        Class_13d4 class_13d42 = class_13d4;
        class_13d4 = this;
        Class_13d4 class_13d43 = class_13d42;
        this.var_1a1 = class_13d43.var_1a1;
        class_13d4.var_224 = class_13d42.var_224;
        class_13d4.var_12b = class_13d42.var_12b;
        class_13d4.var_33a = class_13d42.var_33a;
        class_13d4.var_38e = class_13d42.var_38e;
        class_13d4.var_2b2 = class_13d42.var_2b2;
        class_13d4.var_7ee = class_13d42.var_7ee;
        class_13d4.var_316 = class_13d42.var_316;
        class_13d4.var_78f = class_13d42.var_78f;
        class_13d4.sub_5b();
    }

    public final void sub_5b() {
        try {
            this.var_2b2 = Class_410.sub_282(this.var_2b2, (Class_2b1.sub_a07() - this.var_78f + 360) % 360);
            this.var_78f = Class_2b1.sub_a07();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void sub_88(String string, Class_f22 class_f22, int n) {
        int n2;
        InputStream inputStream = Class_869.sub_2a(string);
        int n3 = inputStream.read();
        this.var_12b = new byte[n3];
        this.var_1a1 = class_f22;
        for (n2 = 0; n2 < n3; ++n2) {
            this.var_12b[n2] = (byte)inputStream.read();
        }
        this.var_224 = (byte)inputStream.read();
        this.var_316 = n;
        this.var_2b2 = Image.createImage((InputStream)Class_869.sub_2a(string + ".png"));
        this.var_33a = new byte[n3];
        this.var_38e = new byte[n3];
        n2 = 0;
        int n4 = 0;
        for (n = 0; n < n3; ++n) {
            if (n2 + this.var_12b[n] > this.var_2b2.getWidth()) {
                n2 = 0;
                n4 = (short)(n4 + 1);
            }
            this.var_33a[n] = (byte)n2;
            this.var_38e[n] = (byte)(n4 * this.var_224);
            n2 = (short)(n2 + this.var_12b[n]);
        }
        inputStream.close();
        this.sub_5b();
    }

    public final void sub_b9() {
        int n = this.var_8ed = (int)this.sub_50(' ');
        this.var_12b[n] = (byte)(this.var_12b[n] + 3);
    }

    public Class_13d4(String string, Class_f22 class_f22, int n) {
        this.sub_88(string, class_f22, n);
    }

    public Class_13d4(String string, Class_f22 class_f22, int n, int n2) {
        this.sub_88(string, class_f22, n);
        this.var_84b = n2;
    }

    public final void sub_e4(int n) {
        this.var_7ee = 2;
    }

    public int sub_10f(byte by) {
        if ((by & 0xFF) >= this.var_12b.length) {
            return 0;
        }
        return this.var_12b[by];
    }

    public int sub_149(byte by) {
        return this.sub_10f(by) - this.var_7ee;
    }

    protected int sub_1a8(byte by) {
        if ((by & 0xFF) >= this.var_33a.length) {
            return 0;
        }
        return this.var_33a[by];
    }

    protected int sub_1ff(byte by) {
        if ((by & 0xFF) >= this.var_38e.length) {
            return 0;
        }
        return this.var_38e[by];
    }

    public final int sub_215(String string) {
        if (string == null || string.length() == 0) {
            return 0;
        }
        int n = 0;
        for (int i = 0; i < string.length(); ++i) {
            n += this.sub_149(this.sub_50(string.charAt(i))) + this.var_316;
        }
        return n - this.var_316;
    }

    public final int sub_256(int n) {
        if (n <= 0) {
            return this.sub_149(this.sub_50('0'));
        }
        int n2 = 0;
        while (n > 0) {
            n2 += this.sub_149(this.sub_50((char)(n % 10 + 48))) + this.var_316;
            n /= 10;
        }
        return n2 - this.var_316;
    }

    public final int sub_277(byte[] byArray) {
        return this.sub_287(byArray, 0, byArray.length);
    }

    private int sub_287(byte[] byArray, int n, int n2) {
        int n3;
        if (byArray == null || byArray.length == 0) {
            return 0;
        }
        int n4 = 0;
        for (int i = 0; i < n2 && (n3 = i + n) < byArray.length; ++i) {
            if ((byArray[n3] & 0xFF) > Class_410.var_89f) {
                n4 += this.sub_149(this.sub_50(' ')) + this.var_316;
                continue;
            }
            n4 += this.sub_149(byArray[n3]) + this.var_316;
        }
        return n4 - this.var_316;
    }

    public final int sub_2b2(char c) {
        return this.sub_149(this.sub_50(c));
    }

    public final int sub_2f6(byte by) {
        return this.sub_10f(by) + this.var_316;
    }

    public final String sub_329(byte[] byArray) {
        byte by;
        int n = byArray.length;
        boolean bl = false;
        byte[] byArray2 = byArray;
        Class_13d4 class_13d4 = this;
        Object object = "";
        for (int i = 0; i < n && (by = i + 0) < byArray2.length; ++i) {
            if ((byArray2[by] & 0xFF) <= 0 || (byArray2[by] & 0xFF) > Class_410.var_89f) continue;
            StringBuffer stringBuffer = new StringBuffer().append((String)object);
            by = byArray2[by];
            object = class_13d4;
            object = stringBuffer.append(((Class_13d4)object).var_1a1.sub_7d(by)).toString();
        }
        return object;
    }

    public final byte[] sub_365(String string) {
        byte[] byArray = new byte[string.length()];
        this.sub_3a2(string, byArray);
        return byArray;
    }

    private int sub_3a2(String string, byte[] byArray) {
        if (string == null) {
            return 0;
        }
        for (int i = 0; i < string.length() && i < byArray.length; ++i) {
            byArray[i] = this.sub_50(string.charAt(i));
        }
        return string.length();
    }

    private int sub_3d3(int n, int n2) {
        if (n <= 0) {
            var_518 = 1;
            Class_13d4.var_39c[n2] = this.sub_50('0');
            return var_518;
        }
        var_518 = 0;
        while (n > 0) {
            var_550 = n % 10;
            n /= 10;
            Class_13d4.var_39c[n2 - Class_13d4.var_518] = this.sub_50((char)(48 + var_550));
            ++var_518;
        }
        return var_518;
    }

    public final void sub_42f(Graphics graphics, int n, int n2, int n3) {
        n = this.sub_3d3(n, 32);
        this.sub_4c4(graphics, var_39c, 32 - n + 1, n, n2, n3, 10);
    }

    public final void sub_46a(Graphics object, String string, int n, int n2) {
        Graphics graphics = object;
        object = this;
        this.sub_4c4(graphics, var_39c, 0, object.sub_3a2(string, var_39c), n, n2, 10);
    }

    public final void sub_47f(Graphics graphics, byte[] byArray, int n, int n2) {
        if (byArray == null) {
            return;
        }
        this.sub_4c4(graphics, byArray, 0, byArray.length, n, n2, 10);
    }

    public final void sub_4c4(Graphics object, byte[] object2, int n, int n2, int n3, int n4, int n5) {
        boolean bl;
        object.getClipX();
        object.getClipWidth();
        object.getClipY();
        object.getClipHeight();
        n5 = n4;
        n4 = n3;
        n3 = n2;
        n2 = n;
        byte[] byArray = object2;
        object2 = object;
        object = this;
        if (byArray == null) {
            bl = false;
        } else {
            var_566 = object2.getClipX();
            var_588 = object2.getClipY();
            var_5c9 = object2.getClipWidth();
            var_5e0 = object2.getClipHeight();
            var_61d = 0;
            var_4ab = 0;
            var_63c = 0;
            for (var_662 = 0; var_662 < n3; ++var_662) {
                var_4ab = n2 + var_662;
                var_63c = byArray[var_4ab];
                if ((var_63c & 0xFF) > Class_410.var_89f) {
                    var_61d += super.sub_50f(((Class_13d4)object).sub_50(' '), n4, n5, (Graphics)object2, var_566, var_588, var_5c9, var_5e0, var_61d);
                    continue;
                }
                if (var_4ab >= byArray.length || var_63c < 0) continue;
                var_61d += super.sub_50f(var_63c, n4, n5, (Graphics)object2, var_566, var_588, var_5c9, var_5e0, var_61d);
            }
            object2.setClip(var_566, var_588, var_5c9, var_5e0);
            bl = false;
        }
    }

    private int sub_50f(byte by, int n, int n2, Graphics graphics, int n3, int n4, int n5, int n6, int n7) {
        ++n;
        if (by < 86) {
            ++n2;
        }
        if (this.var_863) {
            n2 += this.var_84b / 2;
        }
        if (this.var_78f != Class_2b1.sub_a07()) {
            this.sub_5b();
        }
        var_6b0 = n + n7;
        var_73a = this.sub_10f(by);
        var_71e = n2;
        var_749 = this.var_224;
        if (Class_2b1.sub_9db() % 2 == 1) {
            if (Class_2b1.sub_9db() == 1) {
                var_71e = n - var_749;
                var_6b0 = n2 + n7;
            } else {
                var_71e = n;
                var_6b0 = n2 + n7 - var_73a;
            }
            if (var_6b0 < n4) {
                var_73a -= n4 - var_6b0;
                var_6b0 = n4;
                if (var_73a < 0) {
                    var_73a = 0;
                }
            }
            if (var_71e < n3) {
                var_749 -= n3 - var_71e;
                var_71e = n3;
                if (var_749 < 0) {
                    var_749 = 0;
                }
            }
            if (var_71e + var_749 > n3 + n5) {
                var_749 = -var_71e + n3 + n5;
            }
            if (var_6b0 + var_73a > n4 + n6) {
                var_73a = -var_6b0 + n4 + n6;
            }
        }
        if (Class_2b1.sub_9db() == 1) {
            graphics.setClip(var_71e, var_6b0, var_749, var_73a);
            if (by != this.var_8ed) {
                graphics.drawImage(this.var_2b2, n + this.sub_1ff(by), n2 - (256 + this.sub_1a8(by)) % 256 + n7, 24);
            }
            return this.sub_149(by) + this.var_316;
        }
        if (Class_2b1.sub_9db() == 3) {
            graphics.setClip(var_71e, var_6b0, var_749, var_73a);
            if (by != this.var_8ed) {
                graphics.drawImage(this.var_2b2, n - this.sub_1ff(by), n2 + (256 + this.sub_1a8(by)) % 256 + n7, 36);
            }
            return -(this.sub_149(by) + this.var_316);
        }
        if (var_6b0 < n3) {
            var_73a -= n3 - var_6b0;
            var_6b0 = n3;
            if (var_73a < 0) {
                var_73a = 0;
            }
        }
        if (var_71e < n4) {
            var_749 -= n4 - var_71e;
            var_71e = n4;
            if (var_749 < 0) {
                var_749 = 0;
            }
        }
        if (var_6b0 + var_73a > n3 + n5) {
            var_73a = -var_6b0 + n3 + n5;
        }
        if (var_71e + var_749 > n4 + n6) {
            var_749 = -var_71e + n4 + n6;
        }
        graphics.setClip(var_6b0, var_71e, var_73a, var_749);
        if (by != this.var_8ed) {
            graphics.drawImage(this.var_2b2, n - (256 + this.sub_1a8(by)) % 256 + n7, n2 - this.sub_1ff(by), 20);
        }
        return this.sub_149(by) + this.var_316;
    }

    public final byte sub_54e() {
        return this.sub_57b(this.var_863);
    }

    public final byte sub_57b(boolean bl) {
        return (byte)(this.var_224 + (bl ? this.var_84b : 0));
    }

    public byte sub_50(char c) {
        return this.var_1a1.sub_3b(c);
    }

    public final void sub_5cd(int n, boolean bl) {
        int[] nArray = new int[this.var_2b2.getWidth() * this.var_2b2.getHeight()];
        this.var_2b2.getRGB(nArray, 0, this.var_2b2.getWidth(), 0, 0, this.var_2b2.getWidth(), this.var_2b2.getHeight());
        for (int i = 0; i < nArray.length; ++i) {
            if ((nArray[i] & 0xFF000000) != 0) {
                if (nArray[i] == -1) {
                    nArray[i] = n;
                    continue;
                }
                if (nArray[i] != -16777216) continue;
            }
            nArray[i] = 0;
        }
        this.var_2b2 = Image.createRGBImage((int[])nArray, (int)this.var_2b2.getWidth(), (int)this.var_2b2.getHeight(), (boolean)true);
    }

    public final void sub_622(Graphics graphics, int n, int n2, int n3) {
        int n4 = (n /= 60) % 60;
        int n5 = (n /= 60) % 24;
        byte[] byArray = Class_410.sub_129(170);
        var_4dd = 0;
        Class_13d4.var_39c[32 - Class_13d4.var_4dd] = byArray[2];
        ++var_4dd;
        if (n4 > 0 || n5 > 0 || (n /= 24) > 0) {
            n4 = this.sub_3d3(n4, 32 - var_4dd);
            var_4dd += n4;
            if (n4 < 2) {
                if (n4 <= 0) {
                    Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('0');
                    ++var_4dd;
                }
                Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('0');
                ++var_4dd;
            }
        } else {
            Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('1');
            Class_13d4.var_39c[32 - ++Class_13d4.var_4dd] = this.sub_50('<');
            ++var_4dd;
        }
        if (n5 > 0 || n > 0) {
            Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50(' ');
            Class_13d4.var_39c[32 - ++Class_13d4.var_4dd] = byArray[1];
            n4 = this.sub_3d3(n5, 32 - ++var_4dd);
            var_4dd += n4;
        }
        if (n > 0) {
            Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50(' ');
            Class_13d4.var_39c[32 - ++Class_13d4.var_4dd] = byArray[0];
            n4 = this.sub_3d3(n, 32 - ++var_4dd);
            var_4dd += n4;
        }
        this.sub_4c4(graphics, var_39c, 32 - var_4dd + 1, var_4dd, n2, n3, 10);
    }

    public final void sub_668(Graphics graphics, long l, int n, int n2) {
        int n3 = (int)(l / 10L % 100L);
        int n4 = (int)((l /= 1000L) / 60L);
        int n5 = (int)(l % 60L);
        var_4dd = this.sub_3d3(n3, 32);
        if (var_4dd < 2) {
            if (var_4dd <= 0) {
                Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('0');
                ++var_4dd;
            }
            Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('0');
            ++var_4dd;
        }
        Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('.');
        n5 = this.sub_3d3(n5, 32 - ++var_4dd);
        var_4dd += n5;
        if (n5 < 2) {
            if (n5 <= 0) {
                Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('0');
                ++var_4dd;
            }
            Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('0');
            ++var_4dd;
        }
        Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50(':');
        n5 = this.sub_3d3(n4, 32 - ++var_4dd);
        var_4dd += n5;
        if (n5 < 2) {
            if (n5 <= 0) {
                Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('0');
                ++var_4dd;
            }
            Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('0');
            ++var_4dd;
        }
        this.sub_4c4(graphics, var_39c, 32 - var_4dd + 1, var_4dd, n, n2, 10);
    }

    public final int sub_6b6(int n) {
        int n2 = (n /= 60) % 60;
        int n3 = (n /= 60) % 24;
        byte[] byArray = Class_410.sub_129(170);
        var_4dd = 0;
        Class_13d4.var_39c[32 - Class_13d4.var_4dd] = byArray[2];
        ++var_4dd;
        if (n2 > 0 || n3 > 0 || (n /= 24) > 0) {
            n2 = this.sub_3d3(n2, 32 - var_4dd);
            var_4dd += n2;
            if (n2 < 2) {
                if (n2 <= 0) {
                    Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('0');
                    ++var_4dd;
                }
                Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('0');
                ++var_4dd;
            }
        } else {
            Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('1');
            Class_13d4.var_39c[32 - ++Class_13d4.var_4dd] = this.sub_50('<');
            ++var_4dd;
        }
        if (n3 > 0 || n > 0) {
            Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50(' ');
            Class_13d4.var_39c[32 - ++Class_13d4.var_4dd] = byArray[1];
            n2 = this.sub_3d3(n3, 32 - ++var_4dd);
            var_4dd += n2;
        }
        if (n > 0) {
            Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50(' ');
            Class_13d4.var_39c[32 - ++Class_13d4.var_4dd] = byArray[0];
            n2 = this.sub_3d3(n, 32 - ++var_4dd);
            var_4dd += n2;
        }
        return this.sub_287(var_39c, 32 - var_4dd + 1, var_4dd);
    }

    public final int sub_6fe(long l) {
        int n = (int)(l / 10L % 100L);
        int n2 = (int)((l /= 1000L) / 60L);
        int n3 = (int)(l % 60L);
        var_4dd = this.sub_3d3(n, 32);
        if (var_4dd < 2) {
            if (var_4dd <= 0) {
                Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('0');
                ++var_4dd;
            }
            Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('0');
            ++var_4dd;
        }
        Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('.');
        n3 = this.sub_3d3(n3, 32 - ++var_4dd);
        var_4dd += n3;
        if (n3 < 2) {
            if (n3 <= 0) {
                Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('0');
                ++var_4dd;
            }
            Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('0');
            ++var_4dd;
        }
        Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50(':');
        n3 = this.sub_3d3(n2, 32 - ++var_4dd);
        var_4dd += n3;
        if (n3 < 2) {
            if (n3 <= 0) {
                Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('0');
                ++var_4dd;
            }
            Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('0');
            ++var_4dd;
        }
        return this.sub_287(var_39c, 32 - var_4dd + 1, var_4dd);
    }

    public final void sub_731(Graphics graphics, long l, int n, int n2) {
        long l2 = l;
        if (l < 0L) {
            l2 = -l;
        }
        int n3 = (int)(l2 / 10L % 100L);
        int n4 = (int)((l2 /= 1000L) / 60L);
        int n5 = (int)(l2 % 60L);
        var_4dd = 0;
        int n6 = n3 % 10;
        if (n6 > 0) {
            var_4dd = this.sub_3d3(n6, 32);
        }
        if ((var_4dd += this.sub_3d3(n6 = n3 / 10, 32 - var_4dd)) <= 0) {
            Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('0');
            ++var_4dd;
        }
        Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('.');
        n5 = this.sub_3d3(n5, 32 - ++var_4dd);
        var_4dd += n5;
        if (n5 < 2 && n4 > 0) {
            if (n5 <= 0) {
                Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('0');
                ++var_4dd;
            }
            Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('0');
            ++var_4dd;
        }
        if (n4 > 0) {
            Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50(':');
            n5 = this.sub_3d3(n4, 32 - ++var_4dd);
            var_4dd += n5;
            if (n5 < 2) {
                Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('0');
                ++var_4dd;
            }
        }
        Class_13d4.var_39c[32 - Class_13d4.var_4dd] = l >= 0L ? this.sub_50('+') : this.sub_50('-');
        this.sub_4c4(graphics, var_39c, 32 - ++var_4dd + 1, var_4dd, n, n2, 10);
    }

    public final int sub_789(long l) {
        int n = (int)(l / 10L % 100L);
        int n2 = (int)((l /= 1000L) / 60L);
        int n3 = (int)(l % 60L);
        var_4dd = 0;
        int n4 = n % 10;
        if (n4 > 0) {
            var_4dd = this.sub_3d3(n4, 32);
        }
        if ((var_4dd += this.sub_3d3(n4 = n / 10, 32 - var_4dd)) <= 0) {
            Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('0');
            ++var_4dd;
        }
        Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('.');
        n = this.sub_3d3(n3, 32 - ++var_4dd);
        var_4dd += n;
        if (n < 2 && n2 > 0) {
            if (n <= 0) {
                Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('0');
                ++var_4dd;
            }
            Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('0');
            ++var_4dd;
        }
        if (n2 > 0) {
            Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50(':');
            n = this.sub_3d3(n2, 32 - ++var_4dd);
            var_4dd += n;
            if (n < 2) {
                Class_13d4.var_39c[32 - Class_13d4.var_4dd] = this.sub_50('0');
                ++var_4dd;
            }
        }
        Class_13d4.var_39c[32 - Class_13d4.var_4dd] = l > 0L ? this.sub_50('+') : this.sub_50('-');
        return this.sub_287(var_39c, 32 - ++var_4dd + 1, var_4dd);
    }
}

