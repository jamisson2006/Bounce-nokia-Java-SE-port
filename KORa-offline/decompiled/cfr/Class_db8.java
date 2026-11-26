/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public class Class_db8
extends Class_8d4 {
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

    public Class_db8(Class_8d4 class_8d4, int n, int n2, int n3, int n4) {
        this(class_8d4, n, n2, n3, n4, Class_410.var_f7);
    }

    public Class_db8(Class_8d4 class_8d4, int n, int n2, int n3, int n4, Class_13d4 class_13d4) {
        super(class_8d4, n, n2, n3, n4);
        this.var_3ac = class_13d4;
        this.sub_20f(true);
        this.sub_100();
    }

    public final int sub_25() {
        return this.var_2d0;
    }

    public final void sub_47(int n, int n2) {
        this.sub_ed(n);
        this.sub_11a(n2);
        this.sub_100();
    }

    public int sub_8f() {
        return super.sub_8f() - 50;
    }

    public final void sub_82(int n) {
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

    public void sub_109(Graphics graphics, int n, int n2) {
        this.sub_134();
        this.sub_1a3(graphics, n += this.sub_130(), n2 += this.sub_147());
        this.sub_179(graphics, n, n2);
    }

    public final int sub_15e() {
        if (this.var_2fd == null) {
            return 0;
        }
        return this.var_2fd.sub_1a1();
    }

    protected void sub_179(Graphics graphics, int n, int n2) {
        if (this.sub_15e() <= this.var_47 + 1) {
            return;
        }
        graphics.setColor(0xFFFFFF);
        int n3 = this.var_2d0 - 30 - 5;
        int n4 = n3 * this.var_31a / (this.sub_15e() - this.var_47 + 1);
        if (n4 < 0) {
            n4 = 0;
        }
        if (n4 - 2 > 0) {
            graphics.drawLine(n + this.var_293 - 5, n2 + 5, n + this.var_293 - 5, n2 + 5 + n4 - 2);
        }
        if (n4 + 2 < n3) {
            graphics.drawLine(n + this.var_293 - 5, n2 + 5 + n4 + 2, n + this.var_293 - 5, n2 + 5 + n3);
        }
        graphics.drawRect(n + this.var_293 - 5 - 2, n2 + 5 + n4 - 2, 4, 4);
    }

    protected void sub_1a3(Graphics graphics, int n, int n2) {
        int n3;
        if (this.var_2fd == null) {
            return;
        }
        int n4 = graphics.getClipX();
        int n5 = graphics.getClipY();
        int n6 = graphics.getClipWidth();
        int n7 = graphics.getClipHeight();
        Class_db8 class_db8 = this;
        Class_db8 class_db82 = class_db8;
        class_db82 = this;
        graphics.setClip(n + class_db8.var_130, n2 + class_db82.var_165, this.sub_222(), this.sub_280());
        for (int i = 0; i < this.var_47 && (n3 = this.var_31a + i) < this.sub_15e(); ++i) {
            if (this.var_2fd.sub_155(n3) == null) continue;
            if (this.var_3ec == 0) {
                this.var_3ac.sub_47f(graphics, this.var_2fd.sub_155(n3), n + this.var_130, n2 + this.var_165 + i * this.var_b2);
                continue;
            }
            if (this.var_3ec == 1) {
                this.var_3ac.sub_47f(graphics, this.var_2fd.sub_155(n3), n + this.var_130 + (this.sub_106() - 14 - 2 * this.var_130 - this.var_3ac.sub_277(this.var_2fd.sub_155(n3))) / 2, n2 + this.var_165 + i * this.var_b2);
                continue;
            }
            if (this.var_3ec != 2) continue;
            this.var_3ac.sub_47f(graphics, this.var_2fd.sub_155(n3), n + this.var_130 + (this.sub_106() - 14 - 2 * this.var_130 - this.var_3ac.sub_277(this.var_2fd.sub_155(n3))), n2 + this.var_165 + i * this.var_b2);
        }
        graphics.setClip(n4, n5, n6, n7);
    }

    public boolean sub_139(int n) {
        int n2;
        boolean bl = false;
        boolean bl2 = false;
        if (n != this.var_207) {
            this.var_29d = System.currentTimeMillis();
            this.var_207 = n;
            this.var_21c = System.currentTimeMillis();
            bl2 = true;
        }
        if (n == Integer.MAX_VALUE) {
            return false;
        }
        if (n < 0 || n >= 1000) {
            if (Class_410.sub_1e4(n) == 6) {
                bl = true;
            } else if (Class_410.sub_1e4(n) == 1) {
                bl = true;
            }
        }
        if ((n2 = (int)((System.currentTimeMillis() - this.var_29d) / 100L) + 1) > 4) {
            n2 = 4;
        }
        if ((bl2 || System.currentTimeMillis() - this.var_21c > (long)(this.var_e8 / n2)) && n != Integer.MAX_VALUE) {
            if (n < 0 || n >= 1000) {
                if (Class_410.sub_1e4(n) == 6) {
                    this.sub_376();
                    bl = true;
                } else if (Class_410.sub_1e4(n) == 1) {
                    this.sub_349();
                    bl = true;
                }
            }
            this.var_21c = System.currentTimeMillis();
        }
        return bl;
    }

    protected final int sub_222() {
        return this.var_293 - 2 * this.var_130;
    }

    protected final int sub_280() {
        return this.var_2d0 - 2 * this.var_165 - 10;
    }

    public void sub_2db(Class_1545 class_1545) {
        Class_db8 class_db8 = this;
        this.var_31a = 0;
        this.var_2fd = class_1545;
    }

    public final void sub_2f3() {
        this.var_31a = 0;
    }

    private void sub_349() {
        if (this.var_31a > 0) {
            --this.var_31a;
        }
    }

    protected void sub_376() {
        if (this.var_31a + this.var_47 < this.sub_15e() + 1) {
            ++this.var_31a;
        }
    }

    public final int sub_176() {
        return 0;
    }

    public final void sub_2f0(int n, int n2) {
        this.var_492 = -1;
    }

    public final boolean sub_31d(int n, int n2) {
        n = this.var_3f9;
        if (this.var_492 >= 0) {
            this.var_3f9 -= n2 - this.var_492;
            while (this.var_3f9 > this.var_b2) {
                this.var_3f9 -= this.var_b2;
                this.sub_376();
            }
            while (this.var_3f9 < -this.var_b2) {
                this.var_3f9 += this.var_b2;
                this.sub_349();
            }
        }
        this.var_492 = n2;
        return n != this.var_3f9;
    }

    public final void sub_39d() {
        if (this.var_2fd != null) {
            this.var_2fd.sub_1bb();
        }
        this.var_2fd = null;
    }
}

