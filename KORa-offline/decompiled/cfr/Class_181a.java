/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class Class_181a
extends Class_db8 {
    private boolean var_81 = false;

    public Class_181a(Class_8d4 class_8d4, int n, int n2, int n3, int n4) {
        super(class_8d4, 0, 0, n3, n4);
    }

    public final void sub_2db(Class_1545 class_1545) {
        this.sub_5a(class_1545, false);
    }

    public final void sub_5a(Class_1545 class_1545, boolean bl) {
        super.sub_2db(class_1545);
        this.var_81 = bl;
    }

    protected final void sub_1a3(Graphics graphics, int n, int n2) {
        int n3;
        if (!this.var_81) {
            super.sub_1a3(graphics, n, n2);
            return;
        }
        if (this.var_2fd == null) {
            return;
        }
        int n4 = graphics.getClipX();
        int n5 = graphics.getClipY();
        int n6 = graphics.getClipWidth();
        int n7 = graphics.getClipHeight();
        Class_181a class_181a = this;
        Class_181a class_181a2 = class_181a;
        class_181a2 = this;
        graphics.setClip(n + class_181a.var_130, n2 + class_181a2.var_165, this.sub_222(), this.sub_280());
        for (int i = 0; i < this.var_47 && (n3 = this.var_31a + i) < this.sub_15e(); ++i) {
            ((Class_75)this.var_2fd).sub_c2(graphics, n3, n + this.var_130, n2 + this.var_165 + i * this.var_b2 + 2);
        }
        graphics.setClip(n4, n5, n6, n7);
    }
}

