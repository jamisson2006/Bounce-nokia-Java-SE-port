/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayOutputStream;
import java.io.IOException;

final class Class_ecd {
    ByteArrayOutputStream var_9d = new ByteArrayOutputStream();
    private byte[] var_ba = new byte[1];
    byte var_cf;

    Class_ecd() {
        this.var_ba[0] = 0;
        this.var_cf = 0;
    }

    final void sub_52(byte by) {
        this.var_ba[0] = (byte)(this.var_ba[0] << 1);
        this.var_ba[0] = (byte)(this.var_ba[0] + by);
        this.var_cf = (byte)(this.var_cf + 1);
        if (this.var_cf == 8) {
            this.var_9d.write(this.var_ba);
            this.var_ba[0] = 0;
            this.var_cf = 0;
        }
    }

    final byte[] sub_94() {
        try {
            this.var_9d.flush();
            return this.var_9d.toByteArray();
        }
        catch (IOException iOException) {
            return null;
        }
    }
}

