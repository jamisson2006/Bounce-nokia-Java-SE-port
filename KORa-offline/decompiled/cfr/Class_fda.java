/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class Class_fda
extends Class_148b {
    private boolean var_84 = false;

    public Class_fda(Class_14e6 class_14e6) {
        super(class_14e6);
        var_9e5 = false;
    }

    public final void sub_36() {
        var_869 = new int[var_843];
        for (int i = 0; i < var_843; ++i) {
            boolean bl;
            do {
                bl = true;
                Class_fda.var_869[i] = KORa.var_38f.nextInt(4);
                if (var_869[i] == var_723) {
                    bl = false;
                    continue;
                }
                for (int j = 0; j < i; ++j) {
                    if (var_869[i] != var_869[j]) continue;
                    bl = false;
                }
            } while (!bl);
        }
    }

    public final void sub_1ab(Graphics graphics) {
        if (!this.var_84 && var_3ab <= 21) {
            graphics.setColor(0);
            graphics.fillRect(0, Class_410.var_aa9 - 25, Class_410.var_a97, 25);
        }
        super.sub_1ab(graphics);
    }

    public final void sub_1ef(int n) {
        if (var_3ab == 22) {
            var_3ab = (byte)24;
            return;
        }
        super.sub_1ef(n);
    }

    public final void sub_88() {
        this.var_84 = true;
    }
}

