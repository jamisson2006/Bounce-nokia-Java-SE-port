import java.io.InputStream;

public final class Class_6fa {
    private static byte[] var_38 = new byte[4];

    public static String sub_5e(InputStream var0) {
        String var2 = "";

        try {
            int var1 = var0.read();

            for (int var3 = 0; var3 < var1; var3++) {
                var2 = var2 + (char)var0.read();
            }

            return var2;
        } catch (Exception var4) {
            System.err.println(var4.getMessage());
            return "";
        }
    }

    public static int sub_8a(InputStream var0) {
        try {
            return var0.read();
        } catch (Exception var1) {
            return -1;
        }
    }

    public static byte sub_a1(InputStream var0) {
        return (byte)var0.read();
    }

    public static short sub_ba(InputStream var0) {
        int var1 = var0.read();
        return (short)(var0.read() + (var1 << 8));
    }

    public static int sub_ec(InputStream var0) {
        var0.read(var_38);
        return Class_410.sub_ca(var_38, 0);
    }
}
