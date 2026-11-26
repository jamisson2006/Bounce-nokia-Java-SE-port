import java.io.InputStream;

public final class Class_94a {
    private int[] var_67 = null;
    private float[] var_10b = null;
    private float[] var_129 = null;
    private float[] var_163 = null;
    private int var_1e6 = 0;
    private String var_215 = "";
    private boolean var_271 = false;
    private Class_c8c var_2c5 = null;

    public Class_94a(String var1) {
        this.var_215 = var1;
        this.var_271 = false;
    }

    public final void sub_5a(Class_c8c var1) {
        try {
            this.var_2c5 = var1;
            InputStream var2 = Class_869.sub_2a(this.var_215);
            this.var_1e6 = Class_6fa.sub_8a(var2);
            this.var_67 = new int[this.var_1e6];
            this.var_10b = new float[3 * this.var_1e6];
            this.var_129 = new float[3 * this.var_1e6];
            this.var_163 = new float[3 * this.var_1e6];

            for (int var3 = 0; var3 < this.var_1e6; var3++) {
                this.var_67[var3] = Class_6fa.sub_8a(var2);
                if (Class_14d3.var_7d6 == 3) {
                    if (this.var_67[var3] == 0 || this.var_67[var3] == 1) {
                        this.var_67[var3] = 5;
                    } else if (this.var_67[var3] == 2 || this.var_67[var3] == 3) {
                        this.var_67[var3] = 4;
                    }
                } else if (this.var_67[var3] == 5) {
                    this.var_67[var3] = 1;
                } else if (this.var_67[var3] == 4) {
                    this.var_67[var3] = 2;
                }

                this.var_10b[var3 * 3] = Class_46d.var_6b * ((float)Class_6fa.sub_8a(var2) / 100.0F - 1.0F);
                this.var_10b[var3 * 3 + 1] = Class_46d.var_6b * ((float)Class_6fa.sub_8a(var2) / 100.0F - 1.0F);
                this.var_10b[var3 * 3 + 2] = -Class_46d.var_6b * ((float)Class_6fa.sub_8a(var2) / 100.0F - 1.0F);
                this.var_129[var3 * 3] = (float)Class_6fa.sub_8a(var2) / 100.0F;
                this.var_129[var3 * 3 + 1] = (float)Class_6fa.sub_8a(var2) / 100.0F;
                this.var_129[var3 * 3 + 2] = (float)Class_6fa.sub_8a(var2) / 100.0F;
                this.var_163[var3 * 3] = (float)Class_6fa.sub_8a(var2) / 100.0F;
                this.var_163[var3 * 3 + 1] = (float)Class_6fa.sub_8a(var2) / 100.0F;
                this.var_163[var3 * 3 + 2] = (float)Class_6fa.sub_8a(var2) / 100.0F;
                var1.sub_87(this.var_67[var3]);
            }
        } catch (Exception var4) {
        }

        this.var_271 = true;
    }

    public final void sub_88(Class_d5e var1) {
        for (int var2 = 0; var2 < this.var_1e6; var2++) {
            this.var_2c5.sub_87(this.var_67[var2]).sub_76(true);
        }
    }

    public final boolean sub_bf() {
        return this.var_271;
    }

    public final void sub_e1(Class_994 var1, Class_10df var2, int var3, float var4, float var5, float var6) {
        for (int var7 = 0; var7 < this.var_1e6; var7++) {
            if (var3 == 0) {
                this.var_2c5
                    .sub_87(this.var_67[var7])
                    .sub_e1(var1, var2, var4 - this.var_10b[var7 * 3 + 1], var5 - this.var_10b[var7 * 3], 0.0F + this.var_10b[var7 * 3 + 2], 0.0F, 0.0F, 0.0F);
            } else if (var3 == 1) {
                this.var_2c5
                    .sub_87(this.var_67[var7])
                    .sub_e1(var1, var2, var4 - this.var_10b[var7 * 3], var5 - this.var_10b[var7 * 3 + 1], 0.0F + this.var_10b[var7 * 3 + 2], 0.0F, 0.0F, 90.0F);
            } else if (var3 == 2) {
                this.var_2c5
                    .sub_87(this.var_67[var7])
                    .sub_e1(var1, var2, var4 + this.var_10b[var7 * 3 + 1], var5 + this.var_10b[var7 * 3], 0.0F + this.var_10b[var7 * 3 + 2], 0.0F, 0.0F, 180.0F);
            } else if (var3 == 3) {
                this.var_2c5
                    .sub_87(this.var_67[var7])
                    .sub_e1(var1, var2, var4 + this.var_10b[var7 * 3], var5 + this.var_10b[var7 * 3 + 1], 0.0F + this.var_10b[var7 * 3 + 2], 0.0F, 0.0F, 270.0F);
            }
        }
    }

    public final void sub_119() {
        this.var_67 = null;
        this.var_10b = null;
        this.var_129 = null;
        this.var_163 = null;
        this.var_2c5 = null;
    }
}
