import java.io.InputStream;

public final class Class_93 extends Class_148b {
    public Class_93() {
        this.var_d91 = 196;
    }

    public Class_93(Class_14e6 var1) {
        super(var1);
    }

    public final void sub_36() {
        InputStream var1;
        (var1 = Class_869.sub_2a(var_9bc)).skip((long)var_69c);
        var_814 = Class_6fa.sub_8a(var1);
        var_7d6 = Class_6fa.sub_8a(var1);
        var_934 = Class_6fa.sub_8a(var1) > 0;
        var_88f = Class_6fa.sub_8a(var1);
        var_843 = 1;
        var_869 = new int[1];

        boolean var2;
        for (int var3 = 0; var3 < var_843; var3++) {
            do {
                var2 = true;
                var_869[var3] = KORa.var_38f.nextInt(4);
                if (var_869[var3] == var_723) {
                    var2 = false;
                } else {
                    for (int var4 = 0; var4 < var3; var4++) {
                        if (var_869[var3] == var_869[var4]) {
                            var2 = false;
                        }
                    }
                }
            } while (var2);
        }

        var1.close();
    }
}
