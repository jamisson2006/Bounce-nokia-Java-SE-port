import javax.microedition.lcdui.Graphics;

public class Class_7a8 extends Class_594 {
    private boolean var_17 = false;

    public Class_7a8(Class_8d4 var1, int var2, int var3, int var4, Class_13d4 var5) {
        super(var1, var2, var3, var4, var5);
        this.sub_20f(true);
    }

    public void sub_109(Graphics var1, int var2, int var3) {
        super.sub_109(var1, var2, var3);
    }

    public final void sub_88(Graphics var1, int var2, int var3, boolean var4) {
        super.sub_88(var1, var2, var3, var4);
    }

    public final boolean sub_139(int var1) {
        if (!this.sub_1c9()) {
            return false;
        } else if (Class_410.sub_18b(var1) == -5 || Class_410.sub_18b(var1) == -6 || Class_410.sub_1e4(var1) == 5 || Class_410.sub_1e4(var1) == 8) {
            this.var_17 = true;
            return true;
        } else if (Class_410.sub_1e4(var1) != 1 && Class_410.sub_1e4(var1) != 6) {
            return false;
        } else {
            this.sub_34c(false);
            return true;
        }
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

    public boolean sub_28c(int var1, int var2) {
        if (super.sub_15c(var1, var2)) {
            if (this.var_343) {
                KORa.sub_178();
                this.var_17 = true;
            } else {
                this.sub_34c(true);
            }

            return true;
        } else {
            return false;
        }
    }
}
