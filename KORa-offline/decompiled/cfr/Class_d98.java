/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class Class_d98
extends Class_bcd {
    public Class_d98(Class_8d4 class_8d4, int n) {
        super(null, -1);
    }

    public final void sub_109(Graphics graphics, int n, int n2) {
        graphics.setColor(0);
        graphics.fillRect(0, n2 - 1, graphics.getClipWidth(), 3);
        graphics.setColor(0xFFFFFF);
        graphics.fillRect(0, n2, graphics.getClipWidth() * this.var_134 / this.var_181, 1);
    }
}

