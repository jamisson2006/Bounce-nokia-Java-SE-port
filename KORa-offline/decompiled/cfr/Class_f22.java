/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;

public final class Class_f22 {
    private short[] var_19 = null;
    private byte[] var_51 = null;

    public Class_f22(String string) {
        this.sub_2d(string);
    }

    private void sub_2d(String object) {
        int n;
        boolean bl = ((InputStream)(object = Class_869.sub_2a((String)object))).read() > 0;
        int n2 = ((InputStream)object).read();
        this.var_19 = new short[n2];
        this.var_51 = new byte[n2];
        for (n = 0; n < (int)this.var_51.length; n = (byte)(n + 1)) {
            this.var_51[n] = n;
        }
        for (n = 0; n < n2; ++n) {
            this.var_19[n] = (short)(((InputStream)object).read() + 256 * ((InputStream)object).read());
            if (!bl) continue;
            this.var_51[n] = (byte)((InputStream)object).read();
        }
        ((InputStream)object).close();
    }

    public final byte sub_3b(char c) {
        c = c;
        int n = 0;
        int n2 = this.var_19.length - 1;
        while (n <= n2) {
            int n3 = (n + n2) / 2;
            if (c < this.var_19[n3]) {
                n2 = n3 - 1;
                continue;
            }
            if (c > this.var_19[n3]) {
                n = n3 + 1;
                continue;
            }
            return (byte)n3;
        }
        return 0;
    }

    public final char sub_7d(byte by) {
        if ((by & 0xFF) >= this.var_19.length) {
            return '\u0000';
        }
        return (char)this.var_19[by];
    }
}

