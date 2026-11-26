/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class Class_1977 {
    private String var_a8 = Class_2b1.var_7c1 + "?a=b";
    private String var_ce = this.var_a8 + "&p=";
    private String var_12c = Class_2b1.var_7c1 + "?a=s&s=";
    private int[] var_188 = null;
    private String[] var_241 = null;

    public final String[] sub_47() {
        String[] stringArray = this.sub_89(this.var_a8);
        return stringArray;
    }

    public final String[] sub_7c(int n) {
        String[] stringArray = this.sub_89(this.var_ce + this.var_188[n]);
        return stringArray;
    }

    private String[] sub_89(String object) {
        byte n = 1;
        byte[] byArray = Class_1977.sub_107((String)object, n != 0, null);
        object = byArray;
        if (byArray == null) {
            return null;
        }
        try {
            object = new ByteArrayInputStream((byte[])object);
            object = new DataInputStream((InputStream)object);
            if (Class_2b1.sub_dbb((DataInputStream)object).compareTo("OK") != 0) {
                return null;
            }
            n = ((DataInputStream)object).readByte();
            this.var_188 = new int[n];
            this.var_241 = new String[n];
            for (byte i = 0; i < n; ++i) {
                this.var_188[i] = ((DataInputStream)object).readByte();
                this.var_241[i] = Class_2b1.sub_dbb((DataInputStream)object);
            }
        }
        catch (IOException iOException) {}
        return this.var_241;
    }

    public final String sub_a8(int n) {
        return this.var_241[n];
    }

    public static byte[] sub_107(String string, boolean bl, byte[] byArray) {
        return null;
    }

    public final boolean sub_127(int n) {
        byte by = 1;
        Object object = this.var_12c + this.var_188[n];
        byte[] byArray = Class_1977.sub_107((String)object, by != 0, null);
        object = byArray;
        if (byArray == null) {
            return false;
        }
        try {
            object = new ByteArrayInputStream((byte[])object);
            object = new DataInputStream((InputStream)object);
            if (Class_2b1.sub_dbb((DataInputStream)object).compareTo("OK") != 0) {
                return false;
            }
            Class_2b1.sub_58d(((DataInputStream)object).readByte());
            Class_2b1.sub_5cb(((DataInputStream)object).readByte());
            Class_2b1.sub_61c(((DataInputStream)object).readByte());
            Class_2b1.sub_6d8(2 - ((DataInputStream)object).readByte());
            Class_2b1.sub_68e(((DataInputStream)object).readByte());
            Class_2b1.sub_738(((DataInputStream)object).readByte() != 0);
            Class_2b1.sub_7cc(((DataInputStream)object).readByte() != 0);
            Class_2b1.sub_859(((DataInputStream)object).readByte() != 0);
            Class_2b1.var_610 = ((DataInputStream)object).readByte() != 0;
            Class_2b1.sub_8b7(((DataInputStream)object).readByte());
            Class_2b1.sub_900(((DataInputStream)object).readByte());
            Class_2b1.sub_242(((DataInputStream)object).readByte());
            by = ((DataInputStream)object).readByte();
            if (Class_2b1.sub_2d5() == 1) {
                Class_2b1.sub_984(by);
            }
            Class_2b1.sub_1d7(((DataInputStream)object).readByte() != 0);
            Class_2b1.var_697 = ((DataInputStream)object).readByte() != 0;
            Class_2b1.sub_f7a(((DataInputStream)object).readByte());
            Class_2b1.sub_a75(((DataInputStream)object).readByte());
            Class_2b1.var_baa = ((DataInputStream)object).readByte() != 0;
            Class_2b1.sub_279();
            Class_1164.sub_52d(32);
            return true;
        }
        catch (IOException iOException) {
            return false;
        }
    }
}

