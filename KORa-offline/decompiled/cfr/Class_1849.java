/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Date;

public final class Class_1849 {
    private int var_170 = -1;
    private int var_1c6 = -1;
    private long var_209 = 0L;
    private int var_263 = 0;
    private String var_29c = null;
    private boolean var_2a9 = true;
    private boolean var_2ed = false;

    public final void sub_15(DataInputStream dataInputStream) {
        this.var_170 = dataInputStream.readInt();
        this.var_1c6 = dataInputStream.readInt();
        int n = dataInputStream.readInt();
        long l = new Date().getTime() / 1000L;
        this.var_209 = l + (long)n;
        this.var_263 = dataInputStream.readInt();
        this.var_29c = Class_2b1.sub_dbb(dataInputStream);
        this.var_2a9 = dataInputStream.readByte() != 0;
        this.var_2ed = dataInputStream.readByte() != 0;
    }

    public final void sub_64(DataOutputStream dataOutputStream) {
        dataOutputStream.writeInt(this.var_170);
        dataOutputStream.writeInt(this.var_1c6);
        dataOutputStream.writeLong(this.var_209);
        dataOutputStream.writeInt(this.var_263);
        dataOutputStream.writeUTF(this.var_29c);
        dataOutputStream.writeBoolean(this.var_2a9);
        dataOutputStream.writeBoolean(this.var_2ed);
    }

    public final String toString() {
        return this.var_170 + " " + this.var_29c;
    }
}

