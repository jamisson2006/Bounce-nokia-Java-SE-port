/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class Class_1545 {
    private byte[][] var_1f = null;
    protected short var_c5 = 0;
    protected int var_11d = 0;
    protected Class_13d4 var_17d = null;
    private String var_20e = null;
    private String var_23f = null;

    public Class_1545(int n, Class_13d4 class_13d4) {
        this.var_17d = class_13d4;
        this.var_11d = n;
        this.var_1f = new byte[127][];
    }

    public Class_1545(String string, int n) {
        this(string, n, Class_410.var_f7);
    }

    public Class_1545(String string, int n, Class_13d4 class_13d4) {
        this(n, class_13d4);
        this.var_20e = string;
        this.sub_119(string);
    }

    public Class_1545(int n, String string) {
        this(n, Class_410.var_f7);
        this.var_23f = string;
        this.sub_102(string);
    }

    public void sub_d5() {
        this.var_c5 = 0;
        this.var_11d = Class_410.var_a97 - 15;
        if (this.var_20e != null) {
            this.sub_119(this.var_20e);
            return;
        }
        if (this.var_23f != null) {
            this.sub_102(this.var_23f);
        }
    }

    public boolean sub_119(String object) {
        try {
            this.var_c5 = 0;
            object = this.getClass().getResourceAsStream((String)object);
            object = new InputStreamReader((InputStream)object, "UTF-8");
            int n = 0;
            String string = "";
            while (n != -1) {
                n = ((InputStreamReader)object).read();
                if (n == -1) continue;
                if ((char)n == '\n') {
                    this.sub_147(string);
                    string = "";
                    continue;
                }
                string = string + (char)n;
            }
            this.sub_147(string);
        }
        catch (IOException iOException) {
            return false;
        }
        return this.var_c5 > 0;
    }

    protected final void sub_45() {
        if (this.var_c5 >= 127) {
            return;
        }
        this.var_c5 = (short)(this.var_c5 + 1);
    }

    protected final void sub_6e(byte[] byArray, int n, int n2) {
        if (this.var_c5 < 0 || this.var_c5 >= 127 || n2 <= 0) {
            return;
        }
        this.var_1f[this.var_c5 - 1] = new byte[n2];
        for (int i = 0; i < n2; ++i) {
            this.var_1f[this.var_c5 - 1][i] = byArray[i + n];
        }
    }

    protected void sub_147(String string) {
        this.sub_15f(this.var_17d.sub_365(string), true);
    }

    protected final void sub_d2(byte[] byArray) {
        this.sub_15f(byArray, true);
    }

    protected final void sub_102(String string) {
        String string2 = "";
        for (int i = 0; i < string.length(); ++i) {
            char c = string.charAt(i);
            if (c == '\uffffffff') continue;
            if (c == '{') {
                string2 = string2 + '\u00bb';
                continue;
            }
            if (c == '}') {
                string2 = string2 + '\u00bc';
                continue;
            }
            if (c == '~') {
                string2 = string2 + '\u00bd';
                continue;
            }
            if (c == '\n') {
                this.sub_147(string2);
                string2 = "";
                continue;
            }
            string2 = string2 + c;
        }
        this.sub_147(string2);
    }

    protected void sub_15f(byte[] byArray, boolean bl) {
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        Class_13d4 class_13d4 = this.var_17d;
        for (int i = 0; i < byArray.length; ++i) {
            if (byArray[i] == this.var_17d.sub_50(' ')) {
                if (n3 > this.var_11d) {
                    this.sub_45();
                    if (this.var_c5 >= 127) break;
                    this.sub_6e(byArray, n, n2 - n);
                    n4 = n3 -= n4;
                    n = n2 + 1;
                    n2 = i;
                    continue;
                }
                n2 = i;
                n4 = n3;
            }
            n3 += class_13d4.sub_2f6(byArray[i]);
        }
        if (n3 > this.var_11d) {
            this.sub_45();
            this.sub_6e(byArray, n, n2 - n);
            n = n2 + 1;
        }
        if (bl) {
            this.sub_45();
        }
        this.sub_6e(byArray, n, byArray.length - n);
    }

    public final byte[] sub_155(int n) {
        if (n >= this.var_1f.length) {
            return null;
        }
        return this.var_1f[n];
    }

    public final byte sub_1a1() {
        return (byte)this.var_c5;
    }

    public final void sub_1bb() {
        for (int i = 0; i < this.var_1f.length; ++i) {
            this.var_1f[i] = null;
        }
        this.var_1f = null;
    }
}

