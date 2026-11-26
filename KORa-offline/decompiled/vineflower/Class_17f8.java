import javax.microedition.lcdui.Graphics;

public class Class_17f8 extends Class_8d4 {
    protected Class_594 var_21 = null;
    private Class_594[] var_89 = null;
    protected int var_fa = 0;
    protected int var_159 = 0;
    private boolean var_1fb = false;

    public Class_17f8(Class_8d4 var1, int var2, int var3) {
        super(var1, 0, 0, 0, 0);
        this.sub_20f(true);
        this.sub_34c(false);
        this.sub_2e(var3);
        this.var_89 = new Class_594[var2];
        if (this.var_21 != null) {
            this.sub_ed(this.var_21.sub_106());
        } else {
            this.sub_ed(this.var_3f3.sub_106());
        }

        byte var4 = 1;
        this.var_159 = var4;
    }

    public final void sub_2e(int var1) {
        if (var1 >= 0) {
            this.var_21 = new Class_594(this, 0, 0, var1, Class_410.var_f7);
        }
    }

    public final void sub_44(boolean var1) {
        this.var_1fb = true;
    }

    public final boolean sub_139(int var1) {
        if (!this.sub_1c9()) {
            return false;
        } else if (Class_410.sub_1e4(var1) == (!this.var_1fb ? 2 : 5) && this.var_159 < this.var_fa - 1) {
            this.var_159 = (this.var_159 + 1) % this.var_fa;
            return true;
        } else if (Class_410.sub_1e4(var1) == (!this.var_1fb ? 5 : 2) && this.var_159 > 0) {
            this.var_159 = (this.var_159 - 1 + this.var_fa) % this.var_fa;
            return true;
        } else if (Class_410.sub_1e4(var1) == 1) {
            this.sub_34c(false);
            return true;
        } else if (Class_410.sub_1e4(var1) == 6) {
            this.sub_34c(false);
            return true;
        } else {
            return false;
        }
    }

    protected void sub_5b(Graphics var1, int var2, int var3) {
        if (this.sub_1c9()) {
            this.var_89[this.var_159].var_343 = true;
        }

        this.var_89[this.var_159].sub_253();
        this.var_89[this.var_159].sub_a0(var1, var2 + this.sub_130(), var3 + this.sub_147(), this.var_3f3.sub_106());
    }

    public final void sub_109(Graphics var1, int var2, int var3) {
        if (this.var_21 != null) {
            this.var_21.sub_a0(var1, var2 + this.sub_130() + (this.sub_106() - this.var_21.sub_106()) / 2, var3 + this.sub_147(), this.var_3f3.sub_106());
        }

        int var4 = 0;
        if (this.var_21 != null) {
            var4 = this.var_21.sub_8f();
        }

        this.sub_5b(var1, var2, var3 + var4);
        if (this.sub_1c9()) {
            Class_410.var_f7.sub_14();
            if (Class_2b1.sub_9db() != 0) {
                if (Class_2b1.sub_9db() == 1) {
                    if (this.var_159 < this.var_fa - 1) {
                        Class_410.var_f7
                            .sub_46a(var1, "<", Class_410.var_a97 - (var3 + this.sub_147() + var4), var2 + this.sub_130() - Class_410.var_f7.sub_2b2('<') - 2);
                    }

                    if (this.var_159 > 0) {
                        Class_410.var_f7.sub_46a(var1, ">", Class_410.var_a97 - (var3 + this.sub_147() + var4), var2 + this.sub_130() + this.sub_106() + 2);
                    }
                } else if (Class_2b1.sub_9db() == 3) {
                    if (this.var_159 < this.var_fa - 1) {
                        Class_410.var_f7
                            .sub_46a(
                                var1, "<", var3 + this.sub_147() + var4, var1.getClipHeight() - (var2 + this.sub_130() - Class_410.var_f7.sub_2b2('<') - 2)
                            );
                    }

                    if (this.var_159 > 0) {
                        Class_410.var_f7.sub_46a(var1, ">", var3 + this.sub_147() + var4, var1.getClipHeight() - (var2 + this.sub_130() + this.sub_106() + 2));
                    }
                }
            } else {
                if (!this.var_1fb && this.var_159 < this.var_fa - 1 || this.var_1fb && this.var_159 > 0) {
                    Class_410.var_f7.sub_46a(var1, "<", var2 + this.sub_130() - Class_410.var_f7.sub_2b2('<') - 2, var3 + this.sub_147() + var4);
                }

                if (this.var_1fb && this.var_159 < this.var_fa - 1 || !this.var_1fb && this.var_159 > 0) {
                    Class_410.var_f7.sub_46a(var1, ">", var2 + this.sub_130() + this.sub_106() + 2, var3 + this.sub_147() + var4);
                }
            }

            Class_410.var_f7.sub_35();
        }

        if (this.var_89[this.var_159] != null) {
            this.var_89[this.var_159].var_343 = false;
        }
    }

    public final void sub_85(int var1) {
        this.var_89[this.var_fa] = new Class_594(this, 0, 0, var1, Class_410.var_f7);
        this.var_89[this.var_fa].sub_d2(this.sub_235());
        this.var_fa++;
    }

    public void sub_d2(byte var1) {
        this.var_2ec = var1;

        for (int var2 = 0; var2 < this.var_fa; var2++) {
            this.var_89[var2].sub_d2(this.sub_235());
        }
    }

    public final int sub_9e() {
        return this.var_159;
    }

    public final Class_594 sub_111(int var1) {
        return this.var_89[var1];
    }

    public final void sub_143(int var1) {
        this.var_159 = var1;
    }

    public int sub_106() {
        int var1;
        if (this.var_21 != null) {
            var1 = this.var_21.sub_dd(this.var_3f3.sub_106());
        } else {
            var1 = this.var_3f3.sub_106();
        }

        return var1;
    }

    public void sub_de(int var1) {
        if (this.var_21 != null) {
            this.var_21.sub_de(var1);
        }

        for (int var2 = 0; var2 < this.var_fa; var2++) {
            this.var_89[var2].sub_de(var1);
        }
    }

    public int sub_8f() {
        if (this.var_21 == null && this.var_89[this.var_159] != null) {
            return this.var_89[this.var_159].sub_8f() + 3;
        } else {
            return this.var_89[this.var_159] == null ? this.var_21.sub_8f() + 3 : this.var_21.sub_8f() + this.var_89[this.var_159].sub_8f() + 3;
        }
    }

    public final int sub_176() {
        if (this.var_159 < this.var_fa - 1 && this.var_159 > 0) {
            return 2;
        } else if (this.var_159 < this.var_fa - 1) {
            return 3;
        } else {
            return this.var_159 > 0 ? 4 : -1;
        }
    }

    public final int sub_172() {
        return this.var_fa;
    }

    public void sub_117() {
        this.var_fa = 0;
    }

    public final boolean sub_28c(int var1, int var2) {
        if (!this.sub_1c9()) {
            return super.sub_28c(var1, var2);
        } else {
            if (!this.var_1fb && this.var_159 < this.var_fa - 1 || this.var_1fb && this.var_159 > 0) {
                int var3 = this.sub_130() - Class_410.var_f7.sub_2b2('<') - 2 - 20;
                if (var2 >= this.sub_147() && var2 < this.sub_147() + this.sub_8f() && var1 > var3 && var1 < var3 + 50) {
                    KORa.sub_178();
                    this.sub_139(Class_410.sub_352());
                    return true;
                }
            }

            if (this.var_1fb && this.var_159 < this.var_fa - 1 || !this.var_1fb && this.var_159 > 0) {
                int var4 = this.sub_130() + this.sub_106() + 2 - 20;
                if (var2 >= this.sub_147() && var2 < this.sub_147() + this.sub_8f() && var1 > var4 && var1 < var4 + 50) {
                    KORa.sub_178();
                    this.sub_139(Class_410.sub_39a());
                    return true;
                }
            }

            return false;
        }
    }
}
