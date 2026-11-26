/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class Class_1288
extends Class_db8 {
    private Image var_49 = null;
    private Image var_e3 = null;
    private boolean var_18e = false;

    public Class_1288(int n, int n2) {
        this(n, n2, Class_410.var_84a);
    }

    private Class_1288(int n, int n2, Class_13d4 class_13d4) {
        super(null, 0, 0, n, n2, class_13d4);
        this.var_4c0 = 0;
        try {
            this.var_49 = Image.createImage((InputStream)Class_869.sub_2a("/images/c.png"));
            this.var_e3 = Image.createImage((InputStream)Class_869.sub_2a("/images/r.png"));
        }
        catch (IOException iOException) {}
        this.sub_82(1);
    }

    public final void sub_100() {
        this.var_130 = 0;
        super.sub_100();
    }

    public final int sub_8f() {
        int n = (this.var_47 - this.sub_15e()) * this.var_3ac.sub_54e();
        if (n < 0) {
            n = 0;
        }
        return this.var_2d0 - n;
    }

    public final void sub_109(Graphics graphics, int n, int n2) {
        n2 = this.var_2d0 > 80 ? (n2 += (this.var_2d0 - this.sub_8f()) / 4) : (n2 += this.var_2d0 - this.sub_8f());
        graphics.setColor(0xF2F2F2);
        graphics.fillRect(n + this.var_49.getWidth() / 2, n2, this.var_293 - this.var_49.getWidth(), this.sub_8f());
        graphics.fillRect(n, n2 + this.var_49.getHeight() / 2, this.var_293, this.sub_8f() - this.var_49.getHeight());
        graphics.setColor(0x4C4C4C);
        graphics.fillRect(n + this.var_49.getWidth() / 2, n2, this.sub_106() - this.var_49.getWidth(), 1);
        graphics.fillRect(n + this.var_49.getWidth() / 2, n2 + this.sub_8f() - 1, this.sub_106() - this.var_49.getWidth(), 1);
        graphics.fillRect(n, n2 + this.var_49.getHeight() / 2, 1, this.sub_8f() - this.var_49.getHeight());
        graphics.fillRect(n + this.sub_106() - 1, n2 + this.var_49.getHeight() / 2, 1, this.sub_8f() - this.var_49.getHeight());
        graphics.setClip(n, n2, this.var_49.getWidth() / 2, this.var_49.getHeight() / 2);
        graphics.drawImage(this.var_49, n, n2, 20);
        graphics.setClip(n + this.sub_106() - this.var_49.getWidth() / 2, n2, this.var_49.getWidth() / 2, this.var_49.getHeight() / 2);
        graphics.drawImage(this.var_49, n + this.sub_106() - this.var_49.getWidth(), n2, 20);
        graphics.setClip(n, n2 + this.sub_8f() - this.var_49.getHeight() / 2, this.var_49.getWidth() / 2, this.var_49.getHeight() / 2);
        graphics.drawImage(this.var_49, n, n2 + this.sub_8f() - this.var_49.getHeight(), 20);
        graphics.setClip(n + this.sub_106() - this.var_49.getWidth() / 2, n2 + this.sub_8f() - this.var_49.getHeight() / 2, this.var_49.getWidth() / 2, this.var_49.getHeight() / 2);
        graphics.drawImage(this.var_49, n + this.sub_106() - this.var_49.getWidth(), n2 + this.sub_8f() - this.var_49.getHeight(), 20);
        graphics.setClip(0, 0, Class_410.var_a97, Class_410.var_aa9);
        if (this.var_18e) {
            super.sub_109(graphics, n + 6, n2 + 12);
        }
        graphics.setColor(0xF2F2F2);
        graphics.fillRect(n + this.sub_106() - 6, n2 + this.var_49.getHeight() / 2, 5, this.sub_8f() - this.var_49.getHeight());
    }

    protected final void sub_179(Graphics graphics, int n, int n2) {
        if (this.var_31a > 0) {
            graphics.setClip(n - 5, n2 - 3 + 2, this.sub_106(), 3);
            graphics.drawImage(this.var_e3, n + (this.sub_106() - this.var_e3.getWidth()) / 2 - 5, n2 - 3 + 2, 20);
        }
        if (this.sub_15e() > 1 && this.var_31a + this.var_47 < this.sub_15e()) {
            graphics.setClip(n - 5, n2 + this.sub_8f() - 3 - 7 - 2, this.sub_106(), 3);
            graphics.drawImage(this.var_e3, n + (this.sub_106() - this.var_e3.getWidth()) / 2 - 5, n2 - 5 + this.sub_8f() - 7 - 2, 20);
        }
        graphics.setClip(0, 0, Class_410.var_a97, Class_410.var_aa9);
    }

    public final void sub_2db(Class_1545 class_1545) {
        super.sub_2db(class_1545);
    }

    protected final void sub_376() {
        if (this.var_31a + this.var_47 < this.sub_15e()) {
            ++this.var_31a;
        }
    }

    public final boolean sub_139(int n) {
        if (this.sub_15e() > this.var_47 && this.var_47 > 0) {
            return super.sub_139(n);
        }
        return false;
    }

    public final void sub_24(boolean bl) {
        this.var_18e = bl;
        this.sub_2f3();
    }

    public final boolean sub_28c(int n, int n2) {
        return n >= 0 && n2 >= this.sub_147() && n < this.sub_106() && n2 < this.sub_147() + this.sub_8f();
    }

    public final void sub_134() {
    }
}

