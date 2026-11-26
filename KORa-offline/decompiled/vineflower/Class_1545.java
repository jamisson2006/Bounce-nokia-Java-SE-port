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

    public Class_1545(int var1, Class_13d4 var2) {
        this.var_17d = var2;
        this.var_11d = var1;
        this.var_1f = new byte[127][];
    }

    public Class_1545(String var1, int var2) {
        this(var1, var2, Class_410.var_f7);
    }

    public Class_1545(String var1, int var2, Class_13d4 var3) {
        this(var2, var3);
        this.var_20e = var1;
        this.sub_119(var1);
    }

    public Class_1545(int var1, String var2) {
        this(var1, Class_410.var_f7);
        this.var_23f = var2;
        this.sub_102(var2);
    }

    public void sub_d5() {
        this.var_c5 = 0;
        this.var_11d = Class_410.var_a97 - 15;
        if (this.var_20e != null) {
            this.sub_119(this.var_20e);
        } else {
            if (this.var_23f != null) {
                this.sub_102(this.var_23f);
            }
        }
    }

    public boolean sub_119(String var1) {
        try {
            this.var_c5 = 0;
            InputStream var5 = this.getClass().getResourceAsStream(var1);
            InputStreamReader var6 = new InputStreamReader(var5, "UTF-8");
            int var2 = 0;
            String var3 = "";

            while (var2 != -1) {
                if ((var2 = var6.read()) != -1) {
                    if ((char)var2 == '\n') {
                        this.sub_147(var3);
                        var3 = "";
                    } else {
                        var3 = var3 + (char)var2;
                    }
                }
            }

            this.sub_147(var3);
        } catch (IOException var4) {
            return false;
        }

        return this.var_c5 > 0;
    }

    protected final void sub_45() {
        if (this.var_c5 < 127) {
            this.var_c5++;
        }
    }

    protected final void sub_6e(byte[] var1, int var2, int var3) {
        if (this.var_c5 >= 0 && this.var_c5 < 127 && var3 > 0) {
            this.var_1f[this.var_c5 - 1] = new byte[var3];

            for (int var4 = 0; var4 < var3; var4++) {
                this.var_1f[this.var_c5 - 1][var4] = var1[var4 + var2];
            }
        }
    }

    protected void sub_147(String var1) {
        this.sub_15f(this.var_17d.sub_365(var1), true);
    }

    protected final void sub_d2(byte[] var1) {
        this.sub_15f(var1, true);
    }

    protected final void sub_102(String var1) {
        String var2 = "";

        for (int var3 = 0; var3 < var1.length(); var3++) {
            char var4;
            if ((var4 = var1.charAt(var3)) != -1) {
                if (var4 == '{') {
                    var2 = var2 + '»';
                } else if (var4 == '}') {
                    var2 = var2 + '¼';
                } else if (var4 == '~') {
                    var2 = var2 + '½';
                } else if (var4 == '\n') {
                    this.sub_147(var2);
                    var2 = "";
                } else {
                    var2 = var2 + var4;
                }
            }
        }

        this.sub_147(var2);
    }

    protected void sub_15f(byte[] var1, boolean var2) {
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        Class_13d4 var7 = this.var_17d;

        for (int var8 = 0; var8 < var1.length; var8++) {
            if (var1[var8] == this.var_17d.sub_50(' ')) {
                if (var5 > this.var_11d) {
                    this.sub_45();
                    if (this.var_c5 >= 127) {
                        break;
                    }

                    this.sub_6e(var1, var3, var4 - var3);
                    var6 = var5 -= var6;
                    var3 = var4 + 1;
                    var4 = var8;
                    continue;
                }

                var4 = var8;
                var6 = var5;
            }

            var5 += var7.sub_2f6(var1[var8]);
        }

        if (var5 > this.var_11d) {
            this.sub_45();
            this.sub_6e(var1, var3, var4 - var3);
            var3 = var4 + 1;
        }

        if (var2) {
            this.sub_45();
        }

        this.sub_6e(var1, var3, var1.length - var3);
    }

    public final byte[] sub_155(int var1) {
        return var1 >= this.var_1f.length ? null : this.var_1f[var1];
    }

    public final byte sub_1a1() {
        return (byte)this.var_c5;
    }

    public final void sub_1bb() {
        for (int var1 = 0; var1 < this.var_1f.length; var1++) {
            this.var_1f[var1] = null;
        }

        this.var_1f = null;
    }
}
