import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public final class Class_e8d {
    private byte[][] var_32 = null;

    public Class_e8d(String var1, Class_13d4 var2) {
        this.var_32 = new byte[Class_410.var_8ff][];
        this.sub_63(var1, var2);
    }

    public final void sub_63(String var1, Class_13d4 var2) {
        try {
            InputStream var8 = this.getClass().getResourceAsStream(var1);
            InputStreamReader var9 = new InputStreamReader(var8, "UTF-8");
            int var3 = 0;
            String var4 = "";
            int var5 = 0;
            boolean var6 = true;

            while (var3 != -1) {
                if ((var3 = var9.read()) == 58 && var6) {
                    var5 = Integer.valueOf(var4);
                    var6 = false;
                    var4 = "";
                } else if (var3 == 10 || var3 == -1 && !var6) {
                    if (var5 == 231) {
                        Class_2b1.var_c82 = var4;
                    }

                    this.var_32[var5] = var2.sub_365(var4);
                    var4 = "";
                    var6 = true;
                } else {
                    var4 = var4 + (char)var3;
                }
            }
        } catch (IOException var7) {
        }
    }

    public final byte[] sub_a4(int var1) {
        return this.var_32[var1];
    }

    public final void sub_106(int var1, String var2) {
        this.var_32[var1] = Class_410.var_d0.sub_365(var2);
    }
}
