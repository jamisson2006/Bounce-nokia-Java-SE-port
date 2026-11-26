/*
 * Decompiled with CFR 0.152.
 */
public final class Class_670 {
    public static Class_730 var_58 = null;
    public static Class_da var_99 = null;
    public static Class_3b4 var_13e = null;
    public static Class_d5e var_15b = null;
    public static Class_c8c var_191 = null;
    public static Class_1886 var_1bd = null;

    public static void sub_1c() {
        if (var_15b == null) {
            var_15b = new Class_d5e();
            var_1bd = new Class_1886(var_15b);
        }
        var_58 = new Class_730(var_15b);
        var_99 = new Class_da(var_15b);
        var_13e = new Class_3b4();
        var_191 = new Class_c8c(var_15b);
    }

    public static void sub_96() {
        try {
            if (var_15b != null && !Class_2b1.sub_193()) {
                var_1bd.sub_256();
                var_15b.sub_27d();
                var_1bd = null;
                var_15b = null;
            }
            var_58.sub_11d();
            var_99.sub_6e();
            var_13e.sub_9d();
            var_191.sub_b3();
            var_58 = null;
            var_99 = null;
            var_13e = null;
            var_191 = null;
            return;
        }
        catch (Exception exception) {
            var_58 = null;
            var_99 = null;
            var_13e = null;
            var_191 = null;
            return;
        }
    }
}

