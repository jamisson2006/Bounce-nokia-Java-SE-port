import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;

public final class Class_1977 {
    private String var_a8 = Class_2b1.var_7c1 + "?a=b";
    private String var_ce = this.var_a8 + "&p=";
    private String var_12c = Class_2b1.var_7c1 + "?a=s&s=";
    private int[] var_188 = null;
    private String[] var_241 = null;

    public final String[] sub_47() {
        return this.sub_89(this.var_a8);
    }

    public final String[] sub_7c(int var1) {
        return this.sub_89(this.var_ce + this.var_188[var1]);
    }

    private String[] sub_89(String var1) {
        byte var2 = 1;
        byte[] var5;
        if ((var5 = sub_107(var1, (boolean)var2, null)) == null) {
            return null;
        } else {
            try {
                ByteArrayInputStream var6 = new ByteArrayInputStream(var5);
                DataInputStream var7;
                if (Class_2b1.sub_dbb(var7 = new DataInputStream(var6)).compareTo("OK") != 0) {
                    return null;
                }

                var2 = var7.readByte();
                this.var_188 = new int[var2];
                this.var_241 = new String[var2];

                for (int var3 = 0; var3 < var2; var3++) {
                    this.var_188[var3] = var7.readByte();
                    this.var_241[var3] = Class_2b1.sub_dbb(var7);
                }
            } catch (IOException var4) {
            }

            return this.var_241;
        }
    }

    public final String sub_a8(int var1) {
        return this.var_241[var1];
    }

    public static byte[] sub_107(String var0, boolean var1, byte[] var2) {
        return null;
    }

    public final boolean sub_127(int var1) {
        String var10000 = this.var_12c + this.var_188[var1];
        byte var2 = 1;
        byte[] var4;
        if ((var4 = sub_107(var10000, (boolean)var2, null)) == null) {
            return false;
        } else {
            try {
                ByteArrayInputStream var5 = new ByteArrayInputStream(var4);
                DataInputStream var6;
                if (Class_2b1.sub_dbb(var6 = new DataInputStream(var5)).compareTo("OK") != 0) {
                    return false;
                } else {
                    Class_2b1.sub_58d(var6.readByte());
                    Class_2b1.sub_5cb(var6.readByte());
                    Class_2b1.sub_61c(var6.readByte());
                    Class_2b1.sub_6d8(2 - var6.readByte());
                    Class_2b1.sub_68e(var6.readByte());
                    Class_2b1.sub_738(var6.readByte() != 0);
                    Class_2b1.sub_7cc(var6.readByte() != 0);
                    Class_2b1.sub_859(var6.readByte() != 0);
                    Class_2b1.var_610 = var6.readByte() != 0;
                    Class_2b1.sub_8b7(var6.readByte());
                    Class_2b1.sub_900(var6.readByte());
                    Class_2b1.sub_242(var6.readByte());
                    var2 = var6.readByte();
                    if (Class_2b1.sub_2d5() == 1) {
                        Class_2b1.sub_984(var2);
                    }

                    Class_2b1.sub_1d7(var6.readByte() != 0);
                    Class_2b1.var_697 = var6.readByte() != 0;
                    Class_2b1.sub_f7a(var6.readByte());
                    Class_2b1.sub_a75(var6.readByte());
                    Class_2b1.var_baa = var6.readByte() != 0;
                    Class_2b1.sub_279();
                    Class_1164.sub_52d(32);
                    return true;
                }
            } catch (IOException var3) {
                return false;
            }
        }
    }
}
