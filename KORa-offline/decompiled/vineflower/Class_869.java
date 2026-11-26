import java.io.IOException;
import java.io.InputStream;

public final class Class_869 {
    private int var_fe = 0;
    private static Class_869 var_127 = null;
    private String var_14a = null;
    private String[] var_172 = null;
    private int[] var_17e = null;
    private InputStream var_1a2 = null;

    public Class_869() {
    }

    private Class_869(String var1) {
        this.var_14a = var1;

        try {
            InputStream var5;
            short var2 = Class_6fa.sub_ba(var5 = this.getClass().getResourceAsStream(var1));
            this.var_fe = Class_6fa.sub_ec(var5);
            this.var_172 = new String[var2];
            this.var_17e = new int[var2];

            for (int var3 = 0; var3 < var2; var3++) {
                this.var_172[var3] = Class_6fa.sub_5e(var5);
                this.var_17e[var3] = Class_6fa.sub_ec(var5);
            }

            var5.close();
        } catch (IOException var4) {
        }
    }

    private InputStream sub_1a(String var1) {
        for (int var2 = 0; var2 < this.var_172.length; var2++) {
            if (var1.compareTo("/" + this.var_172[var2]) == 0) {
                int var4 = this.var_17e[var2] / this.var_fe;
                var2 = this.var_17e[var2] - this.var_fe * var4;

                try {
                    this.var_1a2 = this.getClass().getResourceAsStream(this.var_14a + "." + var4);
                    this.var_1a2.skip((long)var2);
                    return this.var_1a2;
                } catch (Exception var3) {
                    var3.printStackTrace();
                    return null;
                }
            }
        }

        return null;
    }

    public static InputStream sub_2a(String var0) {
        if (var_127 == null) {
            var_127 = new Class_869("data");
        }

        return var0.indexOf(".lvl") >= 0 ? var_127.getClass().getResourceAsStream(var0.trim()) : var_127.sub_1a(var0.trim());
    }
}
