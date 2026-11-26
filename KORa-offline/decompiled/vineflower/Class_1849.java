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

    public final void sub_15(DataInputStream var1) {
        this.var_170 = var1.readInt();
        this.var_1c6 = var1.readInt();
        int var2 = var1.readInt();
        long var3 = new Date().getTime() / 1000L;
        this.var_209 = var3 + (long)var2;
        this.var_263 = var1.readInt();
        this.var_29c = Class_2b1.sub_dbb(var1);
        this.var_2a9 = var1.readByte() != 0;
        this.var_2ed = var1.readByte() != 0;
    }

    public final void sub_64(DataOutputStream var1) {
        var1.writeInt(this.var_170);
        var1.writeInt(this.var_1c6);
        var1.writeLong(this.var_209);
        var1.writeInt(this.var_263);
        var1.writeUTF(this.var_29c);
        var1.writeBoolean(this.var_2a9);
        var1.writeBoolean(this.var_2ed);
    }

    public final String toString() {
        return this.var_170 + " " + this.var_29c;
    }
}
