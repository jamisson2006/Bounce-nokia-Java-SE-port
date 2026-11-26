import java.io.IOException;
import java.io.InputStream;

public final class Class_730 {
    private Class_46d[] var_41 = null;
    private Class_d5e var_5e = null;
    private int var_bb = 0;

    public Class_730(Class_d5e var1) {
        this.var_41 = new Class_46d[200];
        this.var_5e = var1;
        this.sub_aa();
    }

    private void sub_5c(Class_46d var1) {
        this.var_41[this.var_bb] = var1;
        this.var_bb++;
    }

    private void sub_aa() {
        Class_46d var1;
        (var1 = new Class_46d()).sub_1f4();
        this.sub_5c(var1);

        try {
            InputStream var2 = this.getClass().getResourceAsStream("/lists/tile_list");
            StringBuffer var3 = new StringBuffer();

            while ((var5 = var2.read()) > 0) {
                char var6;
                if ((var6 = (char)var5) != '\n') {
                    var3.append(var6);
                } else {
                    var1 = new Class_46d("/tiles/" + var3.deleteCharAt(var3.length() - 1).toString());
                    this.sub_5c(var1);
                    var3 = new StringBuffer();
                }
            }

            var2.close();
        } catch (IOException var4) {
        }
    }

    public final Class_46d sub_da(int var1) {
        if (!this.var_41[var1].sub_a6()) {
            this.var_41[var1].sub_58(this.var_5e);
        }

        return this.var_41[var1];
    }

    public final void sub_11d() {
        for (int var1 = 0; var1 < this.var_bb; var1++) {
            this.var_41[var1].sub_264();
            this.var_41[var1] = null;
        }

        this.var_41 = null;
    }
}
