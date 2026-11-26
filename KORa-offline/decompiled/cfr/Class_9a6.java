/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Image;

public final class Class_9a6
extends Class_15e0 {
    public Class_9a6(Class_14e6 class_14e6, String string) {
        super(class_14e6);
        this.var_969 = "KORa_deluxe";
        this.var_bb8 = new int[10];
        this.var_bc4 = 0;
        this.var_bea = new int[5];
        this.var_c50 = 0;
        this.var_92e = string;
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

    public final boolean sub_bb(int n) {
        if (n >= 7) {
            return this.var_7f1 >= 13;
        }
        return true;
    }

    protected final byte[] sub_11d(int n) {
        if (n == 2) {
            return Class_410.sub_129(162);
        }
        if (n == 5) {
            return Class_410.sub_129(163);
        }
        if (n == 6) {
            return Class_410.sub_129(161);
        }
        return Class_410.sub_129(n + 202);
    }

    public final void sub_151() {
        try {
            if (!Class_2b1.sub_193() || this.var_7c == null) {
                this.var_7c = Image.createImage((InputStream)Class_869.sub_2a("/images/map2.jpg"));
                this.var_af = Image.createImage((InputStream)Class_869.sub_2a("/images/st.png"));
                this.var_c0 = Image.createImage((InputStream)Class_869.sub_2a("/images/qm2.png"));
                this.var_81c = Class_410.var_3b9;
                this.var_838 = Class_410.var_472;
                this.var_ebe = Image.createImage((InputStream)Class_869.sub_2a("/images/a.png"));
            }
            this.var_9c1 = true;
            return;
        }
        catch (IOException iOException) {
            return;
        }
    }

    public final void sub_1a5() {
        this.var_61.sub_462();
    }

    protected final boolean sub_24e() {
        return true;
    }

    protected final String sub_2a9(int n) {
        return Class_6af.var_ee9.sub_d3(7);
    }
}

