import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public final class Class_1103 extends Class_1545 {
    private int var_44 = -1;

    public Class_1103(int var1, int var2) {
        super("/ui/bob.txt", var1, Class_410.var_84a);
        this.var_44 = var2;
        this.sub_119("/ui/bob.txt");
    }

    public final void sub_d5() {
    }

    public final boolean sub_119(String var1) {
        try {
            this.var_c5 = 0;
            InputStream var6 = this.getClass().getResourceAsStream(var1);
            InputStreamReader var7 = new InputStreamReader(var6, "UTF-8");
            int var2 = 0;
            String var3 = "";
            int var4 = 0;

            while (var2 != -1) {
                if ((var2 = var7.read()) != -1) {
                    if ((char)var2 == '%') {
                        var3 = var3 + Class_2b1.sub_474();
                    } else if ((char)var2 == '&') {
                        var3 = var3 + Class_2b1.var_ac3;
                    } else if ((char)var2 == '*') {
                        var3 = var3 + Class_410.sub_117(Class_410.sub_25d(Class_2b1.sub_aee(0)));
                    } else if ((char)var2 == '+') {
                        var3 = var3 + Class_410.sub_117(Class_410.sub_25d(Class_2b1.sub_aee(1)));
                    } else if ((char)var2 == '#') {
                        var3 = var3 + Class_410.sub_117(Class_410.sub_25d(Class_2b1.sub_aee(2)));
                    } else if ((char)var2 == '~') {
                        var3 = var3 + Class_1204.var_c52;
                    } else if ((char)var2 == '^') {
                        var3 = var3 + Class_410.sub_117(Class_410.sub_25d(Class_2b1.sub_aee(3)));
                    } else if ((char)var2 == '\n') {
                        if (var4 == this.var_44) {
                            this.sub_147(var3);
                            if (this.var_c5 > 0) {
                                return true;
                            }

                            return false;
                        }

                        var3 = "";
                        var4++;
                    } else {
                        var3 = var3 + (char)var2;
                    }
                }
            }

            this.sub_147(var3);
            return false;
        } catch (IOException var5) {
            return false;
        }
    }

    protected final void sub_147(String var1) {
        this.var_c5 = 0;
        super.sub_147(var1.substring(4));
    }

    protected final void sub_15f(byte[] var1, boolean var2) {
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
}
