/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public final class Class_1103
extends Class_1545 {
    private int var_44 = -1;

    public Class_1103(int n, int n2) {
        super("/ui/bob.txt", n, Class_410.var_84a);
        Class_1103 class_1103 = this;
        this.var_44 = n2;
        class_1103.sub_119("/ui/bob.txt");
    }

    public final void sub_d5() {
    }

    public final boolean sub_119(String object) {
        try {
            this.var_c5 = 0;
            object = this.getClass().getResourceAsStream((String)object);
            object = new InputStreamReader((InputStream)object, "UTF-8");
            int n = 0;
            String string = "";
            int n2 = 0;
            while (n != -1) {
                n = ((InputStreamReader)object).read();
                if (n == -1) continue;
                if ((char)n == '%') {
                    string = string + Class_2b1.sub_474();
                    continue;
                }
                if ((char)n == '&') {
                    string = string + Class_2b1.var_ac3;
                    continue;
                }
                if ((char)n == '*') {
                    string = string + Class_410.sub_117(Class_410.sub_25d(Class_2b1.sub_aee(0)));
                    continue;
                }
                if ((char)n == '+') {
                    string = string + Class_410.sub_117(Class_410.sub_25d(Class_2b1.sub_aee(1)));
                    continue;
                }
                if ((char)n == '#') {
                    string = string + Class_410.sub_117(Class_410.sub_25d(Class_2b1.sub_aee(2)));
                    continue;
                }
                if ((char)n == '~') {
                    string = string + Class_1204.var_c52;
                    continue;
                }
                if ((char)n == '^') {
                    string = string + Class_410.sub_117(Class_410.sub_25d(Class_2b1.sub_aee(3)));
                    continue;
                }
                if ((char)n == '\n') {
                    if (n2 == this.var_44) {
                        this.sub_147(string);
                        return this.var_c5 > 0;
                    }
                    string = "";
                    ++n2;
                    continue;
                }
                string = string + (char)n;
            }
            this.sub_147(string);
        }
        catch (IOException iOException) {
            return false;
        }
        return false;
    }

    protected final void sub_147(String string) {
        this.var_c5 = 0;
        super.sub_147(string.substring(4));
    }

    protected final void sub_15f(byte[] byArray, boolean bl) {
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        Class_13d4 class_13d4 = this.var_17d;
        for (int i = 0; i < byArray.length; ++i) {
            if (byArray[i] == this.var_17d.sub_50(' ')) {
                if (n3 > this.var_11d) {
                    this.sub_45();
                    if (this.var_c5 >= 127) break;
                    this.sub_6e(byArray, n, n2 - n);
                    n4 = n3 -= n4;
                    n = n2 + 1;
                    n2 = i;
                    continue;
                }
                n2 = i;
                n4 = n3;
            }
            n3 += class_13d4.sub_2f6(byArray[i]);
        }
        if (n3 > this.var_11d) {
            this.sub_45();
            this.sub_6e(byArray, n, n2 - n);
            n = n2 + 1;
        }
        if (bl) {
            this.sub_45();
        }
        this.sub_6e(byArray, n, byArray.length - n);
    }
}

