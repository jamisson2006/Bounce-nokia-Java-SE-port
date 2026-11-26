import javax.microedition.lcdui.Image;

public class Class_1a35 extends Class_13d4 {
    private byte var_16e = 0;
    private byte var_261 = 0;

    public Class_1a35(String var1, int var2, int var3, int var4) {
        this.var_2b2 = Image.createImage(Class_869.sub_2a(var1 + ".png"));
        this.var_16e = (byte)var4;
        this.var_224 = (byte)var3;
        this.var_261 = (byte)var2;
        this.var_316 = 0;
        this.sub_5b();
    }

    public Class_1a35(Class_1a35 var1) {
        super(var1);
        this.var_16e = var1.var_16e;
        this.var_224 = var1.sub_54e();
        this.var_261 = var1.var_261;
        this.var_316 = 0;
        this.var_78f = var1.var_78f;
        this.sub_5b();
    }

    public final int sub_10f(byte var1) {
        return this.var_261;
    }

    public final int sub_149(byte var1) {
        return this.var_16e;
    }

    protected final int sub_1a8(byte var1) {
        return this.var_261 * var1;
    }

    protected final int sub_1ff(byte var1) {
        return 0;
    }

    public byte sub_50(char var1) {
        if (var1 >= '0' && var1 <= '9') {
            return (byte)(var1 - '0');
        } else if (var1 == ':') {
            return 10;
        } else if (var1 == '.') {
            return 11;
        } else if (var1 == '+') {
            return 12;
        } else {
            return (byte)(var1 == '-' ? 13 : 0);
        }
    }
}
