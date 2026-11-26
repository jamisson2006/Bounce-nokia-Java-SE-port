/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;

public final class Class_da {
    private Class_695[] var_24 = new Class_695[100];
    private int var_4a = 0;
    private Class_d5e var_5d = null;

    public Class_da(Class_d5e class_d5e) {
        this.var_5d = class_d5e;
        this.sub_50();
    }

    private void sub_50() {
        this.var_24[0] = null;
        int n = 0;
        this.var_4a = 0;
        try {
            char c;
            InputStream inputStream = this.getClass().getResourceAsStream("/lists/md_list");
            String string = "";
            while ((c = inputStream.read()) > '\u0000') {
                Class_695 class_695;
                char c2 = c;
                c = c2;
                if (c2 != '\n') {
                    string = string + c;
                    continue;
                }
                this.var_24[n] = class_695 = new Class_695("/tiles/" + string);
                string = "";
                ++n;
                ++this.var_4a;
            }
            inputStream.close();
            return;
        }
        catch (IOException iOException) {
            return;
        }
    }

    public final Class_695 sub_64(int n) {
        if (n == 0 || Class_2b1.sub_669() <= 0) {
            return null;
        }
        if (!this.var_24[n - 1].sub_63()) {
            this.var_24[n - 1].sub_31(this.var_5d);
        }
        return this.var_24[n - 1];
    }

    public final void sub_6e() {
        for (int i = 0; i < this.var_4a; ++i) {
            this.var_24[i].sub_fd();
            this.var_24[i] = null;
        }
        this.var_24 = null;
        this.var_5d = null;
    }
}

