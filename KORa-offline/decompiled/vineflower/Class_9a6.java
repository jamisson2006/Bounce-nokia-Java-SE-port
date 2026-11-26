import java.io.IOException;
import javax.microedition.lcdui.Image;

public final class Class_9a6 extends Class_15e0 {
    public Class_9a6(Class_14e6 var1, String var2) {
        super(var1);
        this.var_969 = "KORa_deluxe";
        this.var_bb8 = new int[10];
        this.var_bc4 = 0;
        this.var_bea = new int[5];
        this.var_c50 = 0;
        this.var_92e = var2;
        this.sub_41();
    }

    protected final void sub_52() {
        Class_2b1.var_cb6 = true;
        Class_2b1.sub_279();
        this.sub_12c(7);
    }

    protected final void sub_70() {
        this.var_a75 = (int)((float)(100 * this.var_a75) / (float)this.var_6a0);
    }

    public final boolean sub_bb(int var1) {
        return var1 >= 7 ? this.var_7f1 >= 13 : true;
    }

    protected final byte[] sub_11d(int var1) {
        if (var1 == 2) {
            return Class_410.sub_129(162);
        } else if (var1 == 5) {
            return Class_410.sub_129(163);
        } else {
            return var1 == 6 ? Class_410.sub_129(161) : Class_410.sub_129(var1 + 202);
        }
    }

    public final void sub_151() {
        try {
            if (!Class_2b1.sub_193() || this.var_7c == null) {
                this.var_7c = Image.createImage(Class_869.sub_2a("/images/map2.jpg"));
                this.var_af = Image.createImage(Class_869.sub_2a("/images/st.png"));
                this.var_c0 = Image.createImage(Class_869.sub_2a("/images/qm2.png"));
                this.var_81c = Class_410.var_3b9;
                this.var_838 = Class_410.var_472;
                this.var_ebe = Image.createImage(Class_869.sub_2a("/images/a.png"));
            }

            this.var_9c1 = true;
        } catch (IOException var1) {
        }
    }

    public final void sub_1a5() {
        this.var_61.sub_462();
    }

    protected final boolean sub_24e() {
        return true;
    }

    protected final String sub_2a9(int var1) {
        return Class_6af.var_ee9.sub_d3(7);
    }
}
