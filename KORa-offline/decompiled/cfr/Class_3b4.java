/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;

public final class Class_3b4 {
    private Class_94a[] var_27 = new Class_94a[50];
    private int var_35 = 0;

    public Class_3b4() {
        this.sub_1d();
    }

    private void sub_1d() {
        this.var_27[0] = null;
        int n = 0;
        this.var_35 = 0;
        try {
            char c;
            InputStream inputStream = this.getClass().getResourceAsStream("/lists/hd_list");
            String string = "";
            while ((c = inputStream.read()) > '\u0000') {
                Class_94a class_94a;
                char c2 = c;
                c = c2;
                if (c2 != '\n') {
                    string = string + c;
                    continue;
                }
                this.var_27[n] = class_94a = new Class_94a("/tiles/" + string);
                string = "";
                ++n;
                ++this.var_35;
            }
            inputStream.close();
            return;
        }
        catch (IOException iOException) {
            return;
        }
    }

    public final Class_94a sub_61(int n) {
        if (n == 0 || Class_2b1.sub_669() <= 1) {
            return null;
        }
        if (!this.var_27[n - 1].sub_bf()) {
            this.var_27[n - 1].sub_5a(Class_670.var_191);
        }
        return this.var_27[n - 1];
    }

    public final void sub_9d() {
        for (int i = 0; i < this.var_35; ++i) {
            this.var_27[i].sub_119();
            this.var_27[i] = null;
        }
        this.var_27 = null;
    }
}

