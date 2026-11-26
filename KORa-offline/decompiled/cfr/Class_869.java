/*
 * Decompiled with CFR 0.152.
 */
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

    private Class_869(String object) {
        this.var_14a = object;
        try {
            object = this.getClass().getResourceAsStream((String)object);
            int n = Class_6fa.sub_ba((InputStream)object);
            this.var_fe = Class_6fa.sub_ec((InputStream)object);
            this.var_172 = new String[n];
            this.var_17e = new int[n];
            for (int i = 0; i < n; ++i) {
                this.var_172[i] = Class_6fa.sub_5e((InputStream)object);
                this.var_17e[i] = Class_6fa.sub_ec((InputStream)object);
            }
            ((InputStream)object).close();
            return;
        }
        catch (IOException iOException) {
            return;
        }
    }

    private InputStream sub_1a(String string) {
        for (int i = 0; i < this.var_172.length; ++i) {
            if (string.compareTo("/" + this.var_172[i]) != 0) continue;
            int n = this.var_17e[i] / this.var_fe;
            i = this.var_17e[i] - this.var_fe * n;
            try {
                this.var_1a2 = this.getClass().getResourceAsStream(this.var_14a + "." + n);
                this.var_1a2.skip(i);
                return this.var_1a2;
            }
            catch (Exception exception) {
                Exception exception2 = exception;
                exception.printStackTrace();
                return null;
            }
        }
        return null;
    }

    public static InputStream sub_2a(String string) {
        if (var_127 == null) {
            var_127 = new Class_869("data");
        }
        if (string.indexOf(".lvl") >= 0) {
            return var_127.getClass().getResourceAsStream(string.trim());
        }
        return var_127.sub_1a(string.trim());
    }
}

