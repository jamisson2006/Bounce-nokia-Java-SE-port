/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public final class Class_e8d {
    private byte[][] var_32 = new byte[Class_410.var_8ff][];

    public Class_e8d(String string, Class_13d4 class_13d4) {
        this.sub_63(string, class_13d4);
    }

    public final void sub_63(String object, Class_13d4 class_13d4) {
        try {
            object = this.getClass().getResourceAsStream((String)object);
            object = new InputStreamReader((InputStream)object, "UTF-8");
            int n = 0;
            String string = "";
            int n2 = 0;
            boolean bl = true;
            while (n != -1) {
                n = ((InputStreamReader)object).read();
                if (n == 58 && bl) {
                    n2 = Integer.valueOf(string);
                    bl = false;
                    string = "";
                    continue;
                }
                if (n == 10 || n == -1 && !bl) {
                    if (n2 == 231) {
                        Class_2b1.var_c82 = string;
                    }
                    this.var_32[n2] = class_13d4.sub_365(string);
                    string = "";
                    bl = true;
                    continue;
                }
                string = string + (char)n;
            }
            return;
        }
        catch (IOException iOException) {
            return;
        }
    }

    public final byte[] sub_a4(int n) {
        return this.var_32[n];
    }

    public final void sub_106(int n, String string) {
        this.var_32[n] = Class_410.var_d0.sub_365(string);
    }
}

