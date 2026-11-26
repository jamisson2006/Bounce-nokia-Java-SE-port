import java.io.InputStream;

public final class Class_da5 extends Class_19b4 {
    public Class_da5() {
    }

    public Class_da5(Class_14e6 var1) {
        super(var1);
    }

    public final int sub_2e6() {
        return this.var_359.sub_1df(0).sub_8a7();
    }

    protected final void sub_a4() {
        if (this.var_359.sub_1df(0).sub_93f() > this.var_fd) {
            this.var_fd = this.var_359.sub_1df(0).sub_93f();
        }
    }

    protected final int sub_109() {
        return this.var_359.sub_1df(this.sub_162()).sub_8a7();
    }

    public final void sub_36() {
        InputStream var1;
        (var1 = Class_869.sub_2a(var_9bc)).skip((long)var_69c);
        var_7d6 = Class_6fa.sub_8a(var1);
        var_934 = Class_6fa.sub_8a(var1) > 0;
        if ((var_814 = Class_6fa.sub_8a(var1)) > 1) {
            this.var_ddc = true;
        }

        if (var_723 == -10) {
            var_723 = Class_6fa.sub_8a(var1);
        } else {
            Class_6fa.sub_8a(var1);
        }

        float var2 = 1.0F;
        if (var_723 >= 50) {
            if (Class_2b1.sub_2d5() == 0) {
                var2 = 0.9F;
            }

            if (Class_2b1.sub_2d5() == 2) {
                var2 = 0.85F;
            }

            this.var_ddc = false;
            this.var_11 = (int)((float)Class_6fa.sub_ec(var1) / var2) + 5000;
        } else {
            if (Class_2b1.sub_2d5() == 0) {
                var2 = 0.85F;
            }

            if (Class_2b1.sub_2d5() == 2) {
                var2 = 0.6F;
            }

            this.var_11 = (int)((float)Class_6fa.sub_ec(var1) / var2 / 1000.0F) * 1000;
        }

        var_843 = 0;
        this.var_fd = 0;
        var1.close();
    }
}
