import javax.microedition.lcdui.Graphics;

public abstract class Class_172d {
    public Class_14e6 var_61 = null;

    public Class_172d() {
    }

    public Class_172d(Class_14e6 var1) {
        this.var_61 = var1;
    }

    public void sub_42d() {
    }

    public void sub_40a() {
    }

    public void sub_3d7() {
    }

    public void sub_28b() {
    }

    public void sub_3b6() {
    }

    public abstract void sub_2f1(float var1);

    public abstract void sub_e8();

    public abstract void sub_1ab(Graphics var1);

    public void sub_17e(Graphics var1) {
    }

    protected abstract void sub_1ef(int var1);

    protected abstract void sub_314(int var1);

    public void sub_419() {
    }

    public void sub_72d(int var1, int var2) {
    }

    public boolean sub_6fa(int var1, int var2) {
        boolean var3 = false;
        if (var1 < 70 && var2 > Class_410.var_aa9 - 70) {
            if (Class_170.sub_20d().sub_80() != null) {
                KORa.sub_178();
            }

            var3 = true;
            this.sub_1ef(-202);
        }

        if (var1 > Class_410.var_a97 - 70 && var2 > Class_410.var_aa9 - 70) {
            if (Class_170.sub_20d().sub_c2() != null) {
                KORa.sub_178();
            }

            var3 = true;
            this.sub_1ef(-203);
        }

        return var3;
    }

    public void sub_2c2() {
    }

    public void sub_762(int var1, int var2) {
        this.sub_314(0);
    }
}
