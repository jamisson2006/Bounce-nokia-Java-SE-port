/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;

public final class Class_93
extends Class_148b {
    public Class_93() {
        this.var_d91 = 196;
    }

    public Class_93(Class_14e6 class_14e6) {
        super(class_14e6);
    }

    public final void sub_36() {
        InputStream inputStream = Class_869.sub_2a(var_9bc);
        inputStream.skip(var_69c);
        var_814 = Class_6fa.sub_8a(inputStream);
        var_7d6 = Class_6fa.sub_8a(inputStream);
        var_934 = Class_6fa.sub_8a(inputStream) > 0;
        var_88f = Class_6fa.sub_8a(inputStream);
        var_843 = 1;
        var_869 = new int[1];
        for (int i = 0; i < var_843; ++i) {
            boolean bl;
            do {
                bl = true;
                Class_93.var_869[i] = KORa.var_38f.nextInt(4);
                if (var_869[i] == var_723) {
                    bl = false;
                    continue;
                }
                for (int j = 0; j < i; ++j) {
                    if (var_869[i] != var_869[j]) continue;
                    bl = false;
                }
            } while (!bl);
        }
        inputStream.close();
    }
}

