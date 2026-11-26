import java.io.IOException;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class Class_1288 extends Class_db8 {
    private Image var_49 = null;
    private Image var_e3 = null;
    private boolean var_18e = false;

    public Class_1288(int var1, int var2) {
        this(var1, var2, Class_410.var_84a);
    }

    private Class_1288(int var1, int var2, Class_13d4 var3) {
        super(null, 0, 0, var1, var2, var3);
        this.var_4c0 = 0;

        try {
            this.var_49 = Image.createImage(Class_869.sub_2a("/images/c.png"));
            this.var_e3 = Image.createImage(Class_869.sub_2a("/images/r.png"));
        } catch (IOException var4) {
        }

        this.sub_82(1);
    }

    public final void sub_100() {
        this.var_130 = 0;
        super.sub_100();
    }

    public final int sub_8f() {
        int var1;
        if ((var1 = (this.var_47 - this.sub_15e()) * this.var_3ac.sub_54e()) < 0) {
            var1 = 0;
        }

        return this.var_2d0 - var1;
    }

    public final void sub_109(Graphics var1, int var2, int var3) {
        if (this.var_2d0 > 80) {
            var3 += (this.var_2d0 - this.sub_8f()) / 4;
        } else {
            var3 += this.var_2d0 - this.sub_8f();
        }

        var1.setColor(15921906);
        var1.fillRect(var2 + this.var_49.getWidth() / 2, var3, this.var_293 - this.var_49.getWidth(), this.sub_8f());
        var1.fillRect(var2, var3 + this.var_49.getHeight() / 2, this.var_293, this.sub_8f() - this.var_49.getHeight());
        var1.setColor(5000268);
        var1.fillRect(var2 + this.var_49.getWidth() / 2, var3, this.sub_106() - this.var_49.getWidth(), 1);
        var1.fillRect(var2 + this.var_49.getWidth() / 2, var3 + this.sub_8f() - 1, this.sub_106() - this.var_49.getWidth(), 1);
        var1.fillRect(var2, var3 + this.var_49.getHeight() / 2, 1, this.sub_8f() - this.var_49.getHeight());
        var1.fillRect(var2 + this.sub_106() - 1, var3 + this.var_49.getHeight() / 2, 1, this.sub_8f() - this.var_49.getHeight());
        var1.setClip(var2, var3, this.var_49.getWidth() / 2, this.var_49.getHeight() / 2);
        var1.drawImage(this.var_49, var2, var3, 20);
        var1.setClip(var2 + this.sub_106() - this.var_49.getWidth() / 2, var3, this.var_49.getWidth() / 2, this.var_49.getHeight() / 2);
        var1.drawImage(this.var_49, var2 + this.sub_106() - this.var_49.getWidth(), var3, 20);
        var1.setClip(var2, var3 + this.sub_8f() - this.var_49.getHeight() / 2, this.var_49.getWidth() / 2, this.var_49.getHeight() / 2);
        var1.drawImage(this.var_49, var2, var3 + this.sub_8f() - this.var_49.getHeight(), 20);
        var1.setClip(
            var2 + this.sub_106() - this.var_49.getWidth() / 2,
            var3 + this.sub_8f() - this.var_49.getHeight() / 2,
            this.var_49.getWidth() / 2,
            this.var_49.getHeight() / 2
        );
        var1.drawImage(this.var_49, var2 + this.sub_106() - this.var_49.getWidth(), var3 + this.sub_8f() - this.var_49.getHeight(), 20);
        var1.setClip(0, 0, Class_410.var_a97, Class_410.var_aa9);
        if (this.var_18e) {
            super.sub_109(var1, var2 + 6, var3 + 12);
        }

        var1.setColor(15921906);
        var1.fillRect(var2 + this.sub_106() - 6, var3 + this.var_49.getHeight() / 2, 5, this.sub_8f() - this.var_49.getHeight());
    }

    protected final void sub_179(Graphics var1, int var2, int var3) {
        if (this.var_31a > 0) {
            var1.setClip(var2 - 5, var3 - 3 + 2, this.sub_106(), 3);
            var1.drawImage(this.var_e3, var2 + (this.sub_106() - this.var_e3.getWidth()) / 2 - 5, var3 - 3 + 2, 20);
        }

        if (this.sub_15e() > 1 && this.var_31a + this.var_47 < this.sub_15e()) {
            var1.setClip(var2 - 5, var3 + this.sub_8f() - 3 - 7 - 2, this.sub_106(), 3);
            var1.drawImage(this.var_e3, var2 + (this.sub_106() - this.var_e3.getWidth()) / 2 - 5, var3 - 5 + this.sub_8f() - 7 - 2, 20);
        }

        var1.setClip(0, 0, Class_410.var_a97, Class_410.var_aa9);
    }

    public final void sub_2db(Class_1545 var1) {
        super.sub_2db(var1);
    }

    protected final void sub_376() {
        if (this.var_31a + this.var_47 < this.sub_15e()) {
            this.var_31a++;
        }
    }

    public final boolean sub_139(int var1) {
        return this.sub_15e() > this.var_47 && this.var_47 > 0 ? super.sub_139(var1) : false;
    }

    public final void sub_24(boolean var1) {
        this.var_18e = var1;
        this.sub_2f3();
    }

    public final boolean sub_28c(int var1, int var2) {
        return var1 >= 0 && var2 >= this.sub_147() && var1 < this.sub_106() && var2 < this.sub_147() + this.sub_8f();
    }

    public final void sub_134() {
    }
}
