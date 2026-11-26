import java.io.IOException;
import java.io.InputStream;

public final class Class_3b4 {
    private Class_94a[] var_27 = null;
    private int var_35 = 0;

    public Class_3b4() {
        this.var_27 = new Class_94a[50];
        this.sub_1d();
    }

    private void sub_1d() {
        this.var_27[0] = null;
        int var2 = 0;
        this.var_35 = 0;

        try {
            InputStream var3 = this.getClass().getResourceAsStream("/lists/hd_list");
            String var4 = "";

            int var1;
            while ((var1 = var3.read()) > 0) {
                char var6;
                if ((var6 = (char)var1) != '\n') {
                    var4 = var4 + var6;
                } else {
                    Class_94a var7 = new Class_94a("/tiles/" + var4);
                    this.var_27[var2] = var7;
                    var4 = "";
                    var2++;
                    this.var_35++;
                }
            }

            var3.close();
        } catch (IOException var5) {
        }
    }

    public final Class_94a sub_61(int var1) {
        if (var1 != 0 && Class_2b1.sub_669() > 1) {
            if (!this.var_27[var1 - 1].sub_bf()) {
                this.var_27[var1 - 1].sub_5a(Class_670.var_191);
            }

            return this.var_27[var1 - 1];
        } else {
            return null;
        }
    }

    public final void sub_9d() {
        for (int var1 = 0; var1 < this.var_35; var1++) {
            this.var_27[var1].sub_119();
            this.var_27[var1] = null;
        }

        this.var_27 = null;
    }
}
