/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;
import javax.microedition.lcdui.Image;

public class Class_1a35
extends Class_13d4 {
    private byte var_16e = 0;
    private byte var_261 = 0;

    public Class_1a35(String string, int n, int n2, int n3) {
        this.var_2b2 = Image.createImage((InputStream)Class_869.sub_2a(string + ".png"));
        this.var_16e = (byte)n3;
        this.var_224 = (byte)n2;
        this.var_261 = (byte)n;
        this.var_316 = 0;
        this.sub_5b();
    }

    public Class_1a35(Class_1a35 class_1a35) {
        super(class_1a35);
        Class_1a35 class_1a352 = class_1a35;
        this.var_16e = class_1a352.var_16e;
        this.var_224 = class_1a35.sub_54e();
        class_1a352 = class_1a35;
        this.var_261 = class_1a352.var_261;
        this.var_316 = 0;
        this.var_78f = class_1a35.var_78f;
        this.sub_5b();
    }

    public final int sub_10f(byte by) {
        return this.var_261;
    }

    public final int sub_149(byte by) {
        return this.var_16e;
    }

    protected final int sub_1a8(byte by) {
        return this.var_261 * by;
    }

    protected final int sub_1ff(byte by) {
        return 0;
    }

    public byte sub_50(char c) {
        if (c >= '0' && c <= '9') {
            return (byte)(c - 48);
        }
        if (c == ':') {
            return 10;
        }
        if (c == '.') {
            return 11;
        }
        if (c == '+') {
            return 12;
        }
        if (c == '-') {
            return 13;
        }
        return 0;
    }
}

