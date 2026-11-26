/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class Class_12a
extends Class_17f8 {
    private String[] var_9b = null;

    public Class_12a(Class_8d4 class_8d4, int n, int n2, int n3) {
        super(class_8d4, n, n3);
        this.var_9b = new String[n];
        this.sub_143(0);
    }

    public final void sub_22(String string) {
        this.var_9b[this.var_fa] = string;
        ++this.var_fa;
    }

    protected final void sub_5b(Graphics graphics, int n, int n2) {
        Class_410.var_f7.sub_14();
        if (this.sub_1c9()) {
            graphics.setColor(0x999999);
            Class_410.sub_2cf(graphics, 0, n2 + this.sub_147() - 1, graphics.getClipWidth(), Class_410.var_f7.sub_54e() + 1, 0xAAAAAA, 0x888888, true);
        }
        Class_410.var_f7.sub_46a(graphics, this.var_9b[this.var_159], n + this.sub_130() + (this.sub_106() - Class_410.var_f7.sub_215(this.var_9b[this.var_159])) / 2, n2 + this.sub_147());
        Class_410.var_f7.sub_35();
    }

    public final int sub_8f() {
        if (this.var_21 == null) {
            return Class_410.var_f7.sub_57b(true) + 3;
        }
        return this.var_21.sub_8f() + Class_410.var_f7.sub_57b(true) + 3;
    }

    public final void sub_d2(byte by) {
        this.var_2ec = by;
    }

    public final void sub_de(int n) {
        if (this.var_21 != null) {
            this.var_21.sub_de(n);
        }
    }

    public final int sub_106() {
        return Class_410.var_f7.sub_215(this.var_9b[this.var_159]) + 10;
    }

    public final void sub_117() {
        for (int i = 0; i < this.var_fa; ++i) {
            this.var_9b[i] = null;
        }
        this.var_fa = 0;
    }

    public final String sub_12f(int n) {
        return this.var_9b[n];
    }
}

