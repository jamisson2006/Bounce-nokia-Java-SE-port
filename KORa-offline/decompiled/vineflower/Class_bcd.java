import javax.microedition.lcdui.Graphics;

public class Class_bcd extends Class_8d4 {
    private Class_594 var_70 = null;
    protected int var_134 = 0;
    protected int var_181 = 0;

    public Class_bcd(Class_8d4 var1, int var2) {
        super(var1, 0, 0, 0, 0);
        this.sub_20f(false);
        this.sub_34c(false);
        if (var2 >= 0) {
            this.var_70 = new Class_594(this, 0, 0, var2, Class_410.var_d0);
            this.sub_ed(this.var_70.sub_106());
        } else {
            this.sub_ed(-var2);
        }

        byte var3 = 5;
        this.var_181 = 5;
    }

    public final boolean sub_139(int var1) {
        return false;
    }

    public void sub_109(Graphics var1, int var2, int var3) {
        if (this.var_70 != null) {
            this.var_70.sub_c3(var1, var1.getClipWidth() / 2 + 10 - this.var_70.sub_106(), var3 + this.sub_147(), this.var_3f3.sub_106(), false);
        }

        for (int var4 = 1; var4 <= this.var_134; var4++) {
            var1.setColor(255, (6 - var4 << 8) / 6, 0);
            var1.fillRect(10 + var1.getClipWidth() / 2 + (var4 << 3), var3 + this.sub_147() + 1, 5, 5);
            var1.setColor(127, (6 - var4 << 7) / 6, 0);
            var1.drawRect(10 + var1.getClipWidth() / 2 + (var4 << 3), var3 + this.sub_147() + 1, 5, 5);
        }
    }

    public final void sub_29(int var1) {
        this.var_134 = var1;
    }

    public final int sub_106() {
        return 200;
    }

    public final void sub_de(int var1) {
        this.var_70.sub_de(var1);
    }

    public final int sub_8f() {
        return Class_410.var_d0.sub_54e();
    }

    public final int sub_176() {
        return -1;
    }
}
