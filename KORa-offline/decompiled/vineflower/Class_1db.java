import java.io.InputStream;

public final class Class_1db {
    private Class_4c3 var_2c = null;
    private String var_46 = "";
    private String var_74 = "";
    private String var_ca = "";
    private boolean var_115 = false;
    private boolean var_120 = true;

    public Class_1db(String var1) {
        this.var_ca = var1;
        this.var_115 = false;
    }

    public final void sub_26(Class_d5e var1) {
        try {
            InputStream var3 = Class_869.sub_2a(this.var_ca);
            this.var_46 = Class_6fa.sub_5e(var3);
            this.var_74 = Class_6fa.sub_5e(var3);
            if (this.var_74.indexOf("t.png") == 0) {
                if (Class_2b1.var_3fa == 2) {
                    this.var_74 = "ts2.png";
                } else if (Class_2b1.var_3fa == 3) {
                    this.var_74 = "td2.png";
                } else if (Class_2b1.var_3fa == 4) {
                    this.var_74 = "tf2.png";
                }
            }

            this.var_120 = Class_6fa.sub_8a(var3) != 0;
        } catch (Exception var2) {
        }

        this.sub_76(false);
        this.var_115 = true;
    }

    public final void sub_76(boolean var1) {
        if (!var1) {
            if (!this.var_120) {
                this.var_2c = Class_670.var_1bd.sub_30("/models/" + this.var_46, "/tex/" + this.var_74, true);
            } else {
                this.var_2c = Class_670.var_1bd.sub_66("/models/" + this.var_46, "/tex/" + this.var_74);
            }
        } else if (!this.var_120) {
            this.var_2c = Class_670.var_1bd.sub_111("/models/" + this.var_46, "/tex/" + this.var_74, true);
        } else {
            this.var_2c = Class_670.var_1bd.sub_ee("/models/" + this.var_46, "/tex/" + this.var_74);
        }

        this.var_2c.sub_140(Class_46d.var_1e + 0.01F, Class_46d.var_1e + 0.01F, Class_46d.var_1e + 0.01F);
    }

    public final boolean sub_8a() {
        return this.var_115;
    }

    public final void sub_e1(Class_994 var1, Class_10df var2, float var3, float var4, float var5, float var6, float var7, float var8) {
        if (!this.var_120) {
            this.var_2c.sub_b5(var3, var4, var5);
            this.var_2c.sub_d7(0.0F, 1.0F, 0.0F, 0.0F);
            this.var_2c.sub_f7(0.0F, 0.0F, 1.0F, 0.0F);
            this.var_2c.sub_f7(var8, 0.0F, 0.0F, 1.0F);
            var1.sub_1e3(this.var_2c);
        } else {
            this.var_2c.sub_b5(var3, var4, var5);
            Class_b49 var9 = (Class_b49)this.var_2c;
            var1.sub_198(var9.sub_16c(), var9.sub_1ba(var2));
        }
    }

    public final void sub_142() {
        this.var_2c = null;
    }
}
