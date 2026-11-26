import java.io.IOException;
import java.io.InputStream;

public final class Class_da {
    private Class_695[] var_24 = null;
    private int var_4a = 0;
    private Class_d5e var_5d = null;

    public Class_da(Class_d5e var1) {
        this.var_24 = new Class_695[100];
        this.var_5d = var1;
        this.sub_50();
    }

    private void sub_50() {
        this.var_24[0] = null;
        int var2 = 0;
        this.var_4a = 0;

        try {
            InputStream var3 = this.getClass().getResourceAsStream("/lists/md_list");
            String var4 = "";

            int var1;
            while ((var1 = var3.read()) > 0) {
                char var6;
                if ((var6 = (char)var1) != '\n') {
                    var4 = var4 + var6;
                } else {
                    Class_695 var7 = new Class_695("/tiles/" + var4);
                    this.var_24[var2] = var7;
                    var4 = "";
                    var2++;
                    this.var_4a++;
                }
            }

            var3.close();
        } catch (IOException var5) {
        }
    }

    public final Class_695 sub_64(int var1) {
        if (var1 != 0 && Class_2b1.sub_669() > 0) {
            if (!this.var_24[var1 - 1].sub_63()) {
                this.var_24[var1 - 1].sub_31(this.var_5d);
            }

            return this.var_24[var1 - 1];
        } else {
            return null;
        }
    }

    public final void sub_6e() {
        for (int var1 = 0; var1 < this.var_4a; var1++) {
            this.var_24[var1].sub_fd();
            this.var_24[var1] = null;
        }

        this.var_24 = null;
        this.var_5d = null;
    }
}
