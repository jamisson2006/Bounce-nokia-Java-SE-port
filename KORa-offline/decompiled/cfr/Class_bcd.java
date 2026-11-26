/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public class Class_bcd
extends Class_8d4 {
    private Class_594 var_70 = null;
    protected int var_134 = 0;
    protected int var_181 = 0;

    public Class_bcd(Class_8d4 class_8d4, int n) {
        super(class_8d4, 0, 0, 0, 0);
        this.sub_20f(false);
        this.sub_34c(false);
        if (n >= 0) {
            this.var_70 = new Class_594((Class_8d4)this, 0, 0, n, Class_410.var_d0);
            this.sub_ed(this.var_70.sub_106());
        } else {
            this.sub_ed(-n);
        }
        int n2 = 5;
        Class_bcd class_bcd = this;
        this.var_181 = 5;
    }

    public final boolean sub_139(int n) {
        return false;
    }

    public void sub_109(Graphics graphics, int n, int n2) {
        if (this.var_70 != null) {
            this.var_70.sub_c3(graphics, graphics.getClipWidth() / 2 + 10 - this.var_70.sub_106(), n2 + this.sub_147(), this.var_3f3.sub_106(), false);
        }
        for (n = 1; n <= this.var_134; ++n) {
            graphics.setColor(255, (6 - n << 8) / 6, 0);
            graphics.fillRect(10 + graphics.getClipWidth() / 2 + (n << 3), n2 + this.sub_147() + 1, 5, 5);
            graphics.setColor(127, (6 - n << 7) / 6, 0);
            graphics.drawRect(10 + graphics.getClipWidth() / 2 + (n << 3), n2 + this.sub_147() + 1, 5, 5);
        }
    }

    public final void sub_29(int n) {
        this.var_134 = n;
    }

    public final int sub_106() {
        return 200;
    }

    public final void sub_de(int n) {
        this.var_70.sub_de(n);
    }

    public final int sub_8f() {
        return Class_410.var_d0.sub_54e();
    }

    public final int sub_176() {
        return -1;
    }
}

