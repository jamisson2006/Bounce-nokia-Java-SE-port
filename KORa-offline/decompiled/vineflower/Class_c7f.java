import java.io.InputStream;
import javax.microedition.lcdui.Graphics;

public final class Class_c7f extends Class_148b {
    private static int var_108 = 0;
    private static int[] var_160 = null;

    public Class_c7f() {
        this.var_d91 = 61;
        Class_1022.var_13af = false;
    }

    public Class_c7f(Class_14e6 var1) {
        super(var1);
        Class_1022.var_13af = false;
    }

    public final void sub_36() {
        InputStream var1;
        (var1 = Class_869.sub_2a(var_9bc)).skip((long)var_69c);
        var_7d6 = Class_6fa.sub_8a(var1);
        var_934 = Class_6fa.sub_8a(var1) > 0;
        if (var_723 == -10) {
            var_723 = Class_6fa.sub_8a(var1);
        } else {
            Class_6fa.sub_8a(var1);
        }

        var_88f = Class_6fa.sub_8a(var1);
        var_869 = new int[var_843 = Class_6fa.sub_8a(var1)];

        boolean var2;
        for (int var3 = 0; var3 < var_843; var3++) {
            do {
                var2 = true;
                int var4 = var_88f;
                if (var_88f == 3) {
                    var4 = 4;
                }

                if ((var4 = KORa.var_38f.nextInt(4) + var4 - 1) == 3) {
                    var4 = 2;
                } else if (var4 == 4) {
                    var4 = 3;
                } else if (var4 == 5) {
                    var4 = 4;
                } else if (var4 == 2) {
                    var4 = 5;
                }

                var_869[var3] = var4;
                if (var_869[var3] == var_723) {
                    var2 = false;
                } else {
                    for (int var7 = 0; var7 < var3; var7++) {
                        if (var_869[var3] == var_869[var7]) {
                            var2 = false;
                        }
                    }
                }
            } while (var2);
        }

        var_160 = new int[var_814 = var_843];

        for (int var5 = 0; var5 < var_814; var5++) {
            var_160[var5] = 0;
        }

        var_108 = var_843 + 1;
        var1.close();
    }

    public final void sub_83(float var1) {
        super.sub_83(var1);

        for (int var7 = 0; var7 < this.var_1e7; var7++) {
            if (this.var_359.sub_1df(var7).sub_7fe() >= 0) {
                var_160[this.var_359.sub_1df(var7).sub_7fe()]++;
                if (var_160[this.var_359.sub_1df(var7).sub_7fe()] == var_843 - this.var_359.sub_1df(var7).sub_7fe()) {
                    for (int var2 = 0; var2 < this.var_1e7; var2++) {
                        if (!this.var_359.sub_1df(var2).sub_9f5() && this.var_359.sub_1df(var2).sub_a46() <= this.var_359.sub_1df(var7).sub_7fe()) {
                            if (var2 != this.sub_162()) {
                                this.var_5f3.sub_5d8(this.var_526[var2]);
                            }

                            this.var_359.sub_1df(var2).sub_a0a();
                            int var5 = var_843 - this.var_359.sub_1df(var7).sub_7fe();
                            int var4 = var2;
                            Class_c7f var3 = this;

                            for (int var6 = 0; var6 < var3.var_1e7; var6++) {
                                if (var3.var_508[var6] == var4) {
                                    var3.var_508[var6] = var3.var_508[var5];
                                }
                            }

                            var3.var_508[var5] = var4;
                            var_108--;
                            this.var_5f3.sub_69(var_108);
                        }
                    }
                }
            }
        }
    }

    protected final void sub_53(Graphics var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        if (Class_2b1.sub_9db() == 0) {
            if (this.var_359.sub_1df(this.var_508[var2]).sub_9f5() && var2 > 0) {
                var8 = var3 + var1.getClipWidth() - var4 - (var5 - 7) / 2 - Class_410.var_f7.sub_277(Class_410.sub_129(97));
                Class_410.var_f7.sub_47f(var1, Class_410.sub_129(97), var8, var2 * var6 + var7 + var5 + (var5 - 7) / 2 - 8);
            } else {
                var8 = 0;
                if (this.var_359.sub_1df(this.var_508[var2]).sub_9f5()) {
                    var8 = this.var_359.sub_1df(this.var_508[var2]).sub_8a7() - this.var_359.sub_1df(this.var_508[0]).sub_8a7();
                }

                var3 = var3 + var1.getClipWidth() - var4 - (var5 - 7) / 2 - Class_410.var_f7.sub_789((long)var8);
                Class_410.var_f7.sub_731(var1, (long)var8, var3, var2 * var6 + var7 + var5 + (var5 - 7) / 2 - 8);
            }
        } else if (Class_2b1.sub_9db() == 1) {
            if (this.var_359.sub_1df(this.var_508[var2]).sub_9f5() && var2 > 0) {
                var8 = var3 - var4 - 4 - Class_410.var_d0.sub_277(Class_410.sub_129(97));
                Class_410.var_d0.sub_47f(var1, Class_410.sub_129(97), var1.getClipWidth() - (var2 * var6 + var7 + var5 + 4), var8);
            } else {
                var8 = this.var_359.sub_1df(this.var_508[var2]).sub_8a7() - this.var_359.sub_1df(this.var_508[0]).sub_8a7();
                var3 = var3 - var4 - 4 - Class_410.var_d0.sub_789((long)var8);
                Class_410.var_d0.sub_731(var1, (long)var8, var1.getClipWidth() - (var2 * var6 + var7 + var5 + 4), var3);
            }
        } else {
            if (Class_2b1.sub_9db() == 3) {
                if (this.var_359.sub_1df(this.var_508[var2]).sub_9f5() && var2 > 0) {
                    var8 = var3 + var4 + 4 + Class_410.var_d0.sub_277(Class_410.sub_129(97));
                    Class_410.var_d0.sub_47f(var1, Class_410.sub_129(97), var2 * var6 + var7 + var5 + 4, var8);
                    return;
                }

                var8 = this.var_359.sub_1df(this.var_508[var2]).sub_8a7() - this.var_359.sub_1df(this.var_508[0]).sub_8a7();
                var3 = var3 + var4 + 4 + Class_410.var_d0.sub_789((long)var8);
                Class_410.var_d0.sub_731(var1, (long)var8, var2 * var6 + var7 + var5 + 4, var3);
            }
        }
    }

    public final boolean sub_255() {
        return this.var_508[0] == 0;
    }

    public final int sub_32c(int var1) {
        if (!this.sub_255()) {
            return var1;
        } else {
            return var1 > 0 && (this.sub_2a8() <= 0 || this.sub_2a8() >= var1) ? var1 : this.sub_2a8();
        }
    }

    public final int sub_380(int var1) {
        return var1 > 0 && (this.sub_2e6() <= 0 || this.sub_2e6() >= var1) ? var1 : this.sub_2e6();
    }
}
