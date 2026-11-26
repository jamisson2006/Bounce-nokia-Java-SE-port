/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;

public final class Class_6fa {
    private static byte[] var_38 = new byte[4];

    public static String sub_5e(InputStream inputStream) {
        String string = "";
        try {
            int n = inputStream.read();
            for (int i = 0; i < n; ++i) {
                string = string + (char)inputStream.read();
            }
        }
        catch (Exception exception) {
            System.err.println(exception.getMessage());
            return "";
        }
        return string;
    }

    public static int sub_8a(InputStream inputStream) {
        int n;
        try {
            n = inputStream.read();
        }
        catch (Exception exception) {
            return -1;
        }
        return n;
    }

    public static byte sub_a1(InputStream inputStream) {
        return (byte)inputStream.read();
    }

    public static short sub_ba(InputStream inputStream) {
        InputStream inputStream2 = inputStream;
        int n = inputStream2.read();
        inputStream2 = inputStream;
        n = inputStream2.read() + (n << 8);
        return (short)n;
    }

    public static int sub_ec(InputStream inputStream) {
        inputStream.read(var_38);
        return Class_410.sub_ca(var_38, 0);
    }
}

