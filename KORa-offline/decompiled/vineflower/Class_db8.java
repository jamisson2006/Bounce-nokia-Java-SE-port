import javax.microedition.lcdui.Graphics;

public class Class_db8 extends Class_8d4 {
    protected byte var_47 = 0;
    protected byte var_b2 = 0;
    private int var_e8 = 150;
    public int var_130 = 5;
    public int var_165 = 4;
    private int var_207 = 0;
    private long var_21c = 0L;
    private long var_29d = 0L;
    protected Class_1545 var_2fd = null;
    protected int var_31a = 0;
    protected Class_13d4 var_3ac = null;
    private int var_3ec = 0;
    private int var_3f9 = 0;
    private int var_492 = -1;
    protected int var_4c0 = 3;

    public Class_db8(Class_8d4 var1, int var2, int var3, int var4, int var5) {
        this(var1, var2, var3, var4, var5, Class_410.var_f7);
    }

    public Class_db8(Class_8d4 var1, int var2, int var3, int var4, int var5, Class_13d4 var6) {
        super(var1, var2, var3, var4, var5);
        this.var_3ac = var6;
        this.sub_20f(true);
        this.sub_100();
    }

    public final int sub_25() {
        return this.var_2d0;
    }

    public final void sub_47(int var1, int var2) {
        this.sub_ed(var1);
        this.sub_11a(var2);
        this.sub_100();
    }

    public int sub_8f() {
        return super.sub_8f() - 50;
    }

    public final void sub_82(int var1) {
        this.var_3ec = 1;
    }

    public void sub_100() {
        this.var_b2 = (byte)(this.var_3ac.sub_54e() + 1 + this.var_4c0);
        this.var_47 = (byte)(1 + (this.var_2d0 - (this.var_165 << 1)) / this.var_b2 - 2);
    }

    public void sub_134() {
        if (this.sub_106() != Class_410.var_a97) {
            this.sub_47(Class_410.var_a97, super.sub_8f());
            this.var_31a = 0;
            this.var_3f9 = 0;
            this.var_2fd.sub_d5();
        }
    }

    public void sub_109(Graphics var1, int var2, int var3) {
        this.sub_134();
        var2 += this.sub_130();
        var3 += this.sub_147();
        this.sub_1a3(var1, var2, var3);
        this.sub_179(var1, var2, var3);
    }

    public final int sub_15e() {
        return this.var_2fd == null ? 0 : this.var_2fd.sub_1a1();
    }

    protected void sub_179(Graphics var1, int var2, int var3) {
        if (this.sub_15e() > this.var_47 + 1) {
            var1.setColor(16777215);
            int var4;
            int var5;
            if ((var5 = (var4 = this.var_2d0 - 30 - 5) * this.var_31a / (this.sub_15e() - this.var_47 + 1)) < 0) {
                var5 = 0;
            }

            if (var5 - 2 > 0) {
                var1.drawLine(var2 + this.var_293 - 5, var3 + 5, var2 + this.var_293 - 5, var3 + 5 + var5 - 2);
            }

            if (var5 + 2 < var4) {
                var1.drawLine(var2 + this.var_293 - 5, var3 + 5 + var5 + 2, var2 + this.var_293 - 5, var3 + 5 + var4);
            }

            var1.drawRect(var2 + this.var_293 - 5 - 2, var3 + 5 + var5 - 2, 4, 4);
        }
    }

    protected void sub_1a3(Graphics var1, int var2, int var3) {
        if (this.var_2fd != null) {
            int var4 = var1.getClipX();
            int var5 = var1.getClipY();
            int var6 = var1.getClipWidth();
            int var7 = var1.getClipHeight();
            var1.setClip(var2 + this.var_130, var3 + this.var_165, this.sub_222(), this.sub_280());

            int var8;
            for (int var9 = 0; var9 < this.var_47 && (var8 = this.var_31a + var9) < this.sub_15e(); var9++) {
                if (this.var_2fd.sub_155(var8) != null) {
                    if (this.var_3ec == 0) {
                        this.var_3ac.sub_47f(var1, this.var_2fd.sub_155(var8), var2 + this.var_130, var3 + this.var_165 + var9 * this.var_b2);
                    } else if (this.var_3ec == 1) {
                        this.var_3ac
                            .sub_47f(
                                var1,
                                this.var_2fd.sub_155(var8),
                                var2 + this.var_130 + (this.sub_106() - 14 - 2 * this.var_130 - this.var_3ac.sub_277(this.var_2fd.sub_155(var8))) / 2,
                                var3 + this.var_165 + var9 * this.var_b2
                            );
                    } else if (this.var_3ec == 2) {
                        this.var_3ac
                            .sub_47f(
                                var1,
                                this.var_2fd.sub_155(var8),
                                var2 + this.var_130 + (this.sub_106() - 14 - 2 * this.var_130 - this.var_3ac.sub_277(this.var_2fd.sub_155(var8))),
                                var3 + this.var_165 + var9 * this.var_b2
                            );
                    }
                }
            }

            var1.setClip(var4, var5, var6, var7);
        }
    }

    public boolean sub_139(int var1) {
        boolean var2 = false;
        boolean var3 = false;
        if (var1 != this.var_207) {
            this.var_29d = System.currentTimeMillis();
            this.var_207 = var1;
            this.var_21c = System.currentTimeMillis();
            var3 = true;
        }

        if (var1 == Integer.MAX_VALUE) {
            return false;
        } else {
            if (var1 < 0 || var1 >= 1000) {
                if (Class_410.sub_1e4(var1) == 6) {
                    var2 = true;
                } else if (Class_410.sub_1e4(var1) == 1) {
                    var2 = true;
                }
            }

            int var4;
            if ((var4 = (int)((System.currentTimeMillis() - this.var_29d) / 100L) + 1) > 4) {
                var4 = 4;
            }

            if ((var3 || System.currentTimeMillis() - this.var_21c > (long)(this.var_e8 / var4)) && var1 != Integer.MAX_VALUE) {
                if (var1 < 0 || var1 >= 1000) {
                    if (Class_410.sub_1e4(var1) == 6) {
                        this.sub_376();
                        var2 = true;
                    } else if (Class_410.sub_1e4(var1) == 1) {
                        this.sub_349();
                        var2 = true;
                    }
                }

                this.var_21c = System.currentTimeMillis();
            }

            return var2;
        }
    }

    protected final int sub_222() {
        return this.var_293 - 2 * this.var_130;
    }

    protected final int sub_280() {
        return this.var_2d0 - 2 * this.var_165 - 10;
    }

    public void sub_2db(Class_1545 var1) {
        this.var_31a = 0;
        this.var_2fd = var1;
    }

    public final void sub_2f3() {
        this.var_31a = 0;
    }

    private void sub_349() {
        if (this.var_31a > 0) {
            this.var_31a--;
        }
    }

    protected void sub_376() {
        if (this.var_31a + this.var_47 < this.sub_15e() + 1) {
            this.var_31a++;
        }
    }

    public final int sub_176() {
        return 0;
    }

    public final void sub_2f0(int var1, int var2) {
        this.var_492 = -1;
    }

    public final boolean sub_31d(int var1, int var2) {
        var1 = this.var_3f9;
        if (this.var_492 >= 0) {
            this.var_3f9 = this.var_3f9 - (var2 - this.var_492);

            while (this.var_3f9 > this.var_b2) {
                this.var_3f9 = this.var_3f9 - this.var_b2;
                this.sub_376();
            }

            while (this.var_3f9 < -this.var_b2) {
                this.var_3f9 = this.var_3f9 + this.var_b2;
                this.sub_349();
            }
        }

        this.var_492 = var2;
        return var1 != this.var_3f9;
    }

    public final void sub_39d() {
        if (this.var_2fd != null) {
            this.var_2fd.sub_1bb();
        }

        this.var_2fd = null;
    }
}
