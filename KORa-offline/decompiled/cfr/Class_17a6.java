/*
 * Decompiled with CFR 0.152.
 */
final class Class_17a6 {
    private byte[] var_13;
    private int var_96 = 0;
    private int var_a2 = 0;
    private byte var_e4 = 0;

    Class_17a6(byte[] byArray) {
        this.var_13 = byArray;
        this.var_e4 = byArray[0];
    }

    final int sub_e2() {
        int n = this.var_e4 >> 7 & 1;
        this.var_e4 = (byte)(this.var_e4 << 1);
        if (this.var_a2++ == 7) {
            ++this.var_96;
            if (this.var_96 > this.var_13.length - 1) {
                this.var_e4 = 0;
            } else {
                this.var_e4 = this.var_13[this.var_96];
                this.var_a2 = 0;
            }
        }
        return n;
    }
}

