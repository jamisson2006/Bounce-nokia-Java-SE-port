/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;

public final class Class_695 {
    private Class_4c3 var_23 = null;
    private String var_13f = "";
    private String var_176 = "";
    private String var_1aa = "";
    private boolean var_1d2 = false;

    public Class_695(String string) {
        this.var_1aa = string;
        this.var_1d2 = false;
    }

    public final void sub_31(Class_d5e object) {
        try {
            object = Class_869.sub_2a(this.var_1aa);
            this.var_13f = Class_6fa.sub_5e((InputStream)object);
            this.var_176 = Class_6fa.sub_5e((InputStream)object);
            if (Class_2b1.var_3fa == 2) {
                if (this.var_176.indexOf("texpack") < 0) {
                    if (this.var_176.indexOf("t.png") == 0) {
                        this.var_176 = "ts2.png";
                    }
                } else {
                    this.var_176 = "ts.png";
                }
            } else if (Class_2b1.var_3fa == 3) {
                if (this.var_176.indexOf("texpack") < 0) {
                    if (this.var_176.indexOf("t.png") == 0) {
                        this.var_176 = "td2.png";
                    }
                } else {
                    this.var_176 = "td.png";
                }
            } else if (Class_2b1.var_3fa == 4) {
                if (this.var_176.indexOf("texpack") < 0) {
                    if (this.var_176.indexOf("t.png") == 0) {
                        this.var_176 = "tf2.png";
                    }
                } else {
                    this.var_176 = "tf.png";
                }
            }
            ((InputStream)object).close();
        }
        catch (Exception exception) {}
        this.sub_4f(false);
        this.var_1d2 = true;
    }

    public final void sub_4f(boolean bl) {
        boolean bl2 = Class_2b1.var_189;
        this.var_23 = !bl ? Class_670.var_1bd.sub_30("/models/" + this.var_13f, "/tex/" + this.var_176, true) : Class_670.var_1bd.sub_111("/models/" + this.var_13f, "/tex/" + this.var_176, true);
        this.var_23.sub_140(Class_46d.var_1e + 0.01f, Class_46d.var_1e + 0.01f, Class_46d.var_1e + 0.01f);
        Class_2b1.var_189 = bl2;
    }

    public final boolean sub_63() {
        return this.var_1d2;
    }

    public final void sub_c1(Class_994 class_994, int n, float f, float f2, float f3) {
        this.var_23.sub_d7(90.0f * (float)n, 0.0f, 0.0f, 1.0f);
        this.var_23.sub_b5(f, f2, 0.0f);
        class_994.sub_1e3(this.var_23);
    }

    public final void sub_fd() {
        this.var_23 = null;
    }
}

