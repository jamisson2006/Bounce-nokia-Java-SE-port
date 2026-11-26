import javax.microedition.lcdui.Graphics;

public final class Class_d98 extends Class_bcd {
    public Class_d98(Class_8d4 var1, int var2) {
        super(null, -1);
    }

    public final void sub_109(Graphics var1, int var2, int var3) {
        var1.setColor(0);
        var1.fillRect(0, var3 - 1, var1.getClipWidth(), 3);
        var1.setColor(16777215);
        var1.fillRect(0, var3, var1.getClipWidth() * this.var_134 / this.var_181, 1);
    }
}
