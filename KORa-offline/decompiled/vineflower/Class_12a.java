import javax.microedition.lcdui.Graphics;

public final class Class_12a extends Class_17f8 {
    private String[] var_9b = null;

    public Class_12a(Class_8d4 var1, int var2, int var3, int var4) {
        super(var1, var2, var4);
        this.var_9b = new String[var2];
        this.sub_143(0);
    }

    public final void sub_22(String var1) {
        this.var_9b[this.var_fa] = var1;
        this.var_fa++;
    }

    protected final void sub_5b(Graphics var1, int var2, int var3) {
        Class_410.var_f7.sub_14();
        if (this.sub_1c9()) {
            var1.setColor(10066329);
            Class_410.sub_2cf(var1, 0, var3 + this.sub_147() - 1, var1.getClipWidth(), Class_410.var_f7.sub_54e() + 1, 11184810, 8947848, true);
        }

        Class_410.var_f7
            .sub_46a(
                var1,
                this.var_9b[this.var_159],
                var2 + this.sub_130() + (this.sub_106() - Class_410.var_f7.sub_215(this.var_9b[this.var_159])) / 2,
                var3 + this.sub_147()
            );
        Class_410.var_f7.sub_35();
    }

    public final int sub_8f() {
        return this.var_21 == null ? Class_410.var_f7.sub_57b(true) + 3 : this.var_21.sub_8f() + Class_410.var_f7.sub_57b(true) + 3;
    }

    public final void sub_d2(byte var1) {
        this.var_2ec = var1;
    }

    public final void sub_de(int var1) {
        if (this.var_21 != null) {
            this.var_21.sub_de(var1);
        }
    }

    public final int sub_106() {
        return Class_410.var_f7.sub_215(this.var_9b[this.var_159]) + 10;
    }

    public final void sub_117() {
        for (int var1 = 0; var1 < this.var_fa; var1++) {
            this.var_9b[var1] = null;
        }

        this.var_fa = 0;
    }

    public final String sub_12f(int var1) {
        return this.var_9b[var1];
    }
}
