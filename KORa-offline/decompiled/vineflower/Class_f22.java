import java.io.InputStream;

public final class Class_f22 {
    private short[] var_19 = null;
    private byte[] var_51 = null;

    public Class_f22(String var1) {
        this.sub_2d(var1);
    }

    private void sub_2d(String var1) {
        InputStream var5;
        boolean var2 = (var5 = Class_869.sub_2a(var1)).read() > 0;
        int var3 = var5.read();
        this.var_19 = new short[var3];
        this.var_51 = new byte[var3];
        byte var4 = 0;

        while (var4 < (byte)this.var_51.length) {
            this.var_51[var4] = var4++;
        }

        for (int var6 = 0; var6 < var3; var6++) {
            this.var_19[var6] = (short)(var5.read() + 256 * var5.read());
            if (var2) {
                this.var_51[var6] = (byte)var5.read();
            }
        }

        var5.close();
    }

    public final byte sub_3b(char var1) {
        short var5 = (short)var1;
        int var2 = 0;
        int var3 = this.var_19.length - 1;

        while (var2 <= var3) {
            int var4 = (var2 + var3) / 2;
            if (var5 < this.var_19[var4]) {
                var3 = var4 - 1;
            } else {
                if (var5 <= this.var_19[var4]) {
                    return (byte)var4;
                }

                var2 = var4 + 1;
            }
        }

        return 0;
    }

    public final char sub_7d(byte var1) {
        return (var1 & 255) >= this.var_19.length ? '\u0000' : (char)this.var_19[var1];
    }
}
