/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;

public final class Class_730 {
    private Class_46d[] var_41 = new Class_46d[200];
    private Class_d5e var_5e = null;
    private int var_bb = 0;

    public Class_730(Class_d5e class_d5e) {
        this.var_5e = class_d5e;
        this.sub_aa();
    }

    private void sub_5c(Class_46d class_46d) {
        this.var_41[this.var_bb] = class_46d;
        ++this.var_bb;
    }

    private void sub_aa() {
        Class_46d class_46d = new Class_46d();
        class_46d.sub_1f4();
        this.sub_5c(class_46d);
        try {
            char c;
            InputStream inputStream = this.getClass().getResourceAsStream("/lists/tile_list");
            StringBuffer stringBuffer = new StringBuffer();
            while ((c = inputStream.read()) > '\u0000') {
                char c2 = c;
                c = c2;
                if (c2 != '\n') {
                    stringBuffer.append(c);
                    continue;
                }
                Class_46d class_46d2 = new Class_46d("/tiles/" + stringBuffer.deleteCharAt(stringBuffer.length() - 1).toString());
                this.sub_5c(class_46d2);
                stringBuffer = new StringBuffer();
            }
            inputStream.close();
            return;
        }
        catch (IOException iOException) {
            return;
        }
    }

    public final Class_46d sub_da(int n) {
        if (!this.var_41[n].sub_a6()) {
            this.var_41[n].sub_58(this.var_5e);
        }
        return this.var_41[n];
    }

    public final void sub_11d() {
        for (int i = 0; i < this.var_bb; ++i) {
            this.var_41[i].sub_264();
            this.var_41[i] = null;
        }
        this.var_41 = null;
    }
}

