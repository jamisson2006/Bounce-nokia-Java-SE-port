/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;
import javax.microedition.m3g.Node;

public final class Class_1db {
    private Class_4c3 var_2c = null;
    private String var_46 = "";
    private String var_74 = "";
    private String var_ca = "";
    private boolean var_115 = false;
    private boolean var_120 = true;

    public Class_1db(String string) {
        this.var_ca = string;
        this.var_115 = false;
    }

    public final void sub_26(Class_d5e object) {
        try {
            object = Class_869.sub_2a(this.var_ca);
            this.var_46 = Class_6fa.sub_5e((InputStream)object);
            this.var_74 = Class_6fa.sub_5e((InputStream)object);
            if (this.var_74.indexOf("t.png") == 0) {
                if (Class_2b1.var_3fa == 2) {
                    this.var_74 = "ts2.png";
                } else if (Class_2b1.var_3fa == 3) {
                    this.var_74 = "td2.png";
                } else if (Class_2b1.var_3fa == 4) {
                    this.var_74 = "tf2.png";
                }
            }
            this.var_120 = Class_6fa.sub_8a((InputStream)object) != 0;
        }
        catch (Exception exception) {}
        this.sub_76(false);
        this.var_115 = true;
    }

    public final void sub_76(boolean bl) {
        this.var_2c = !bl ? (!this.var_120 ? Class_670.var_1bd.sub_30("/models/" + this.var_46, "/tex/" + this.var_74, true) : Class_670.var_1bd.sub_66("/models/" + this.var_46, "/tex/" + this.var_74)) : (!this.var_120 ? Class_670.var_1bd.sub_111("/models/" + this.var_46, "/tex/" + this.var_74, true) : Class_670.var_1bd.sub_ee("/models/" + this.var_46, "/tex/" + this.var_74));
        this.var_2c.sub_140(Class_46d.var_1e + 0.01f, Class_46d.var_1e + 0.01f, Class_46d.var_1e + 0.01f);
    }

    public final boolean sub_8a() {
        return this.var_115;
    }

    public final void sub_e1(Class_994 class_994, Class_10df object, float f, float f2, float f3, float f4, float f5, float f6) {
        if (!this.var_120) {
            this.var_2c.sub_b5(f, f2, f3);
            this.var_2c.sub_d7(0.0f, 1.0f, 0.0f, 0.0f);
            this.var_2c.sub_f7(0.0f, 0.0f, 1.0f, 0.0f);
            this.var_2c.sub_f7(f6, 0.0f, 0.0f, 1.0f);
            class_994.sub_1e3(this.var_2c);
            return;
        }
        this.var_2c.sub_b5(f, f2, f3);
        Class_10df class_10df = object;
        object = (Class_b49)this.var_2c;
        class_994.sub_198((Node)((Class_2e4)object).sub_16c(), ((Class_2e4)object).sub_1ba(class_10df));
    }

    public final void sub_142() {
        this.var_2c = null;
    }
}

