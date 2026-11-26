/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public class Class_7a8
extends Class_594 {
    private boolean var_17 = false;

    public Class_7a8(Class_8d4 class_8d4, int n, int n2, int n3, Class_13d4 class_13d4) {
        super(class_8d4, n, n2, n3, class_13d4);
        this.sub_20f(true);
    }

    public void sub_109(Graphics graphics, int n, int n2) {
        super.sub_109(graphics, n, n2);
    }

    public final void sub_88(Graphics graphics, int n, int n2, boolean bl) {
        super.sub_88(graphics, n, n2, bl);
    }

    public final boolean sub_139(int n) {
        if (!this.sub_1c9()) {
            return false;
        }
        if (Class_410.sub_18b(n) == -5 || Class_410.sub_18b(n) == -6 || Class_410.sub_1e4(n) == 5 || Class_410.sub_1e4(n) == 8) {
            Class_7a8 class_7a8 = this;
            this.var_17 = true;
            return true;
        }
        if (Class_410.sub_1e4(n) == 1 || Class_410.sub_1e4(n) == 6) {
            this.sub_34c(false);
            return true;
        }
        return false;
    }

    public final void sub_4a() {
        this.var_17 = false;
    }

    public final boolean sub_6c() {
        return this.var_17;
    }

    public final int sub_176() {
        return 0;
    }

    public boolean sub_28c(int n, int n2) {
        if (super.sub_15c(n, n2)) {
            if (this.var_343) {
                KORa.sub_178();
                Class_7a8 class_7a8 = this;
                this.var_17 = true;
            } else {
                this.sub_34c(true);
            }
            return true;
        }
        return false;
    }
}

