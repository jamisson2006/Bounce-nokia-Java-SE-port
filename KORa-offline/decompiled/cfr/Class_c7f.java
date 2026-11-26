/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;
import javax.microedition.lcdui.Graphics;

public final class Class_c7f
extends Class_148b {
    private static int var_108 = 0;
    private static int[] var_160 = null;

    public Class_c7f() {
        this.var_d91 = 61;
        Class_1022.var_13af = false;
    }

    public Class_c7f(Class_14e6 class_14e6) {
        super(class_14e6);
        Class_1022.var_13af = false;
    }

    public final void sub_36() {
        int n;
        InputStream inputStream = Class_869.sub_2a(var_9bc);
        inputStream.skip(var_69c);
        var_7d6 = Class_6fa.sub_8a(inputStream);
        boolean bl = var_934 = Class_6fa.sub_8a(inputStream) > 0;
        if (var_723 == -10) {
            var_723 = Class_6fa.sub_8a(inputStream);
        } else {
            Class_6fa.sub_8a(inputStream);
        }
        var_88f = Class_6fa.sub_8a(inputStream);
        var_843 = Class_6fa.sub_8a(inputStream);
        var_869 = new int[var_843];
        for (n = 0; n < var_843; ++n) {
            boolean bl2;
            do {
                bl2 = true;
                int n2 = var_88f;
                if (n2 == 3) {
                    n2 = 4;
                }
                if ((n2 = KORa.var_38f.nextInt(4) + n2 - 1) == 3) {
                    n2 = 2;
                } else if (n2 == 4) {
                    n2 = 3;
                } else if (n2 == 5) {
                    n2 = 4;
                } else if (n2 == 2) {
                    n2 = 5;
                }
                Class_c7f.var_869[n] = n2;
                if (var_869[n] == var_723) {
                    bl2 = false;
                    continue;
                }
                for (n2 = 0; n2 < n; ++n2) {
                    if (var_869[n] != var_869[n2]) continue;
                    bl2 = false;
                }
            } while (!bl2);
        }
        var_814 = var_843;
        var_160 = new int[var_814];
        for (n = 0; n < var_814; ++n) {
            Class_c7f.var_160[n] = 0;
        }
        var_108 = var_843 + 1;
        inputStream.close();
    }

    public final void sub_83(float f) {
        super.sub_83(f);
        for (int i = 0; i < this.var_1e7; ++i) {
            if (this.var_359.sub_1df(i).sub_7fe() < 0) continue;
            int n = this.var_359.sub_1df(i).sub_7fe();
            var_160[n] = var_160[n] + 1;
            if (var_160[this.var_359.sub_1df(i).sub_7fe()] != var_843 - this.var_359.sub_1df(i).sub_7fe()) continue;
            for (int j = 0; j < this.var_1e7; ++j) {
                if (this.var_359.sub_1df(j).sub_9f5() || this.var_359.sub_1df(j).sub_a46() > this.var_359.sub_1df(i).sub_7fe()) continue;
                if (j != this.sub_162()) {
                    this.var_5f3.sub_5d8(this.var_526[j]);
                }
                this.var_359.sub_1df(j).sub_a0a();
                int n2 = var_843 - this.var_359.sub_1df(i).sub_7fe();
                int n3 = j;
                Class_c7f class_c7f = this;
                for (int k = 0; k < class_c7f.var_1e7; ++k) {
                    if (class_c7f.var_508[k] != n3) continue;
                    class_c7f.var_508[k] = class_c7f.var_508[n2];
                }
                class_c7f.var_508[n2] = n3;
                this.var_5f3.sub_69(--var_108);
            }
        }
    }

    protected final void sub_53(Graphics graphics, int n, int n2, int n3, int n4, int n5, int n6, int n7) {
        if (Class_2b1.sub_9db() == 0) {
            if (this.var_359.sub_1df(this.var_508[n]).sub_9f5() && n > 0) {
                n7 = n2 + graphics.getClipWidth() - n3 - (n4 - 7) / 2 - Class_410.var_f7.sub_277(Class_410.sub_129(97));
                Class_410.var_f7.sub_47f(graphics, Class_410.sub_129(97), n7, n * n5 + n6 + n4 + (n4 - 7) / 2 - 8);
                return;
            }
            n7 = 0;
            if (this.var_359.sub_1df(this.var_508[n]).sub_9f5()) {
                n7 = this.var_359.sub_1df(this.var_508[n]).sub_8a7() - this.var_359.sub_1df(this.var_508[0]).sub_8a7();
            }
            n2 = n2 + graphics.getClipWidth() - n3 - (n4 - 7) / 2 - Class_410.var_f7.sub_789(n7);
            Class_410.var_f7.sub_731(graphics, n7, n2, n * n5 + n6 + n4 + (n4 - 7) / 2 - 8);
            return;
        }
        if (Class_2b1.sub_9db() == 1) {
            if (this.var_359.sub_1df(this.var_508[n]).sub_9f5() && n > 0) {
                n7 = n2 - n3 - 4 - Class_410.var_d0.sub_277(Class_410.sub_129(97));
                Class_410.var_d0.sub_47f(graphics, Class_410.sub_129(97), graphics.getClipWidth() - (n * n5 + n6 + n4 + 4), n7);
                return;
            }
            n7 = this.var_359.sub_1df(this.var_508[n]).sub_8a7() - this.var_359.sub_1df(this.var_508[0]).sub_8a7();
            n2 = n2 - n3 - 4 - Class_410.var_d0.sub_789(n7);
            Class_410.var_d0.sub_731(graphics, n7, graphics.getClipWidth() - (n * n5 + n6 + n4 + 4), n2);
            return;
        }
        if (Class_2b1.sub_9db() == 3) {
            if (this.var_359.sub_1df(this.var_508[n]).sub_9f5() && n > 0) {
                n7 = n2 + n3 + 4 + Class_410.var_d0.sub_277(Class_410.sub_129(97));
                Class_410.var_d0.sub_47f(graphics, Class_410.sub_129(97), n * n5 + n6 + n4 + 4, n7);
                return;
            }
            n7 = this.var_359.sub_1df(this.var_508[n]).sub_8a7() - this.var_359.sub_1df(this.var_508[0]).sub_8a7();
            n2 = n2 + n3 + 4 + Class_410.var_d0.sub_789(n7);
            Class_410.var_d0.sub_731(graphics, n7, n * n5 + n6 + n4 + 4, n2);
        }
    }

    public final boolean sub_255() {
        return this.var_508[0] == 0;
    }

    public final int sub_32c(int n) {
        if (!this.sub_255()) {
            return n;
        }
        if (n <= 0 || this.sub_2a8() > 0 && this.sub_2a8() < n) {
            return this.sub_2a8();
        }
        return n;
    }

    public final int sub_380(int n) {
        if (n <= 0 || this.sub_2e6() > 0 && this.sub_2e6() < n) {
            return this.sub_2e6();
        }
        return n;
    }
}

