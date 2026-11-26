/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;

public final class Class_da5
extends Class_19b4 {
    public Class_da5() {
    }

    public Class_da5(Class_14e6 class_14e6) {
        super(class_14e6);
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
        Class_1022 class_1022 = this.var_359.sub_1df(this.sub_162());
        return class_1022.sub_8a7();
    }

    public final void sub_36() {
        InputStream inputStream = Class_869.sub_2a(var_9bc);
        inputStream.skip(var_69c);
        var_7d6 = Class_6fa.sub_8a(inputStream);
        var_934 = Class_6fa.sub_8a(inputStream) > 0;
        var_814 = Class_6fa.sub_8a(inputStream);
        if (var_814 > 1) {
            this.var_ddc = true;
        }
        if (var_723 == -10) {
            var_723 = Class_6fa.sub_8a(inputStream);
        } else {
            Class_6fa.sub_8a(inputStream);
        }
        float f = 1.0f;
        if (var_723 >= 50) {
            if (Class_2b1.sub_2d5() == 0) {
                f = 0.9f;
            }
            if (Class_2b1.sub_2d5() == 2) {
                f = 0.85f;
            }
            this.var_ddc = false;
            this.var_11 = (int)((float)Class_6fa.sub_ec(inputStream) / f) + 5000;
        } else {
            if (Class_2b1.sub_2d5() == 0) {
                f = 0.85f;
            }
            if (Class_2b1.sub_2d5() == 2) {
                f = 0.6f;
            }
            this.var_11 = (int)((float)Class_6fa.sub_ec(inputStream) / f / 1000.0f) * 1000;
        }
        var_843 = 0;
        this.var_fd = 0;
        inputStream.close();
    }
}

