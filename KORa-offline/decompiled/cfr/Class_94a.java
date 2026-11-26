/*
 * Decompiled with CFR 0.152.
 */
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

    public Class_94a(String string) {
        this.var_215 = string;
        this.var_271 = false;
    }

    public final void sub_5a(Class_c8c class_c8c) {
        try {
            this.var_2c5 = class_c8c;
            InputStream inputStream = Class_869.sub_2a(this.var_215);
            this.var_1e6 = Class_6fa.sub_8a(inputStream);
            this.var_67 = new int[this.var_1e6];
            this.var_10b = new float[3 * this.var_1e6];
            this.var_129 = new float[3 * this.var_1e6];
            this.var_163 = new float[3 * this.var_1e6];
            for (int i = 0; i < this.var_1e6; ++i) {
                this.var_67[i] = Class_6fa.sub_8a(inputStream);
                if (Class_14d3.var_7d6 == 3) {
                    if (this.var_67[i] == 0 || this.var_67[i] == 1) {
                        this.var_67[i] = 5;
                    } else if (this.var_67[i] == 2 || this.var_67[i] == 3) {
                        this.var_67[i] = 4;
                    }
                } else if (this.var_67[i] == 5) {
                    this.var_67[i] = 1;
                } else if (this.var_67[i] == 4) {
                    this.var_67[i] = 2;
                }
                this.var_10b[i * 3] = Class_46d.var_6b * ((float)Class_6fa.sub_8a(inputStream) / 100.0f - 1.0f);
                this.var_10b[i * 3 + 1] = Class_46d.var_6b * ((float)Class_6fa.sub_8a(inputStream) / 100.0f - 1.0f);
                this.var_10b[i * 3 + 2] = -Class_46d.var_6b * ((float)Class_6fa.sub_8a(inputStream) / 100.0f - 1.0f);
                this.var_129[i * 3] = (float)Class_6fa.sub_8a(inputStream) / 100.0f;
                this.var_129[i * 3 + 1] = (float)Class_6fa.sub_8a(inputStream) / 100.0f;
                this.var_129[i * 3 + 2] = (float)Class_6fa.sub_8a(inputStream) / 100.0f;
                this.var_163[i * 3] = (float)Class_6fa.sub_8a(inputStream) / 100.0f;
                this.var_163[i * 3 + 1] = (float)Class_6fa.sub_8a(inputStream) / 100.0f;
                this.var_163[i * 3 + 2] = (float)Class_6fa.sub_8a(inputStream) / 100.0f;
                class_c8c.sub_87(this.var_67[i]);
            }
        }
        catch (Exception exception) {}
        this.var_271 = true;
    }

    public final void sub_88(Class_d5e class_d5e) {
        for (int i = 0; i < this.var_1e6; ++i) {
            this.var_2c5.sub_87(this.var_67[i]).sub_76(true);
        }
    }

    public final boolean sub_bf() {
        return this.var_271;
    }

    public final void sub_e1(Class_994 class_994, Class_10df class_10df, int n, float f, float f2, float f3) {
        for (int i = 0; i < this.var_1e6; ++i) {
            if (n == 0) {
                this.var_2c5.sub_87(this.var_67[i]).sub_e1(class_994, class_10df, f - this.var_10b[i * 3 + 1], f2 - this.var_10b[i * 3], 0.0f + this.var_10b[i * 3 + 2], 0.0f, 0.0f, 0.0f);
                continue;
            }
            if (n == 1) {
                this.var_2c5.sub_87(this.var_67[i]).sub_e1(class_994, class_10df, f - this.var_10b[i * 3], f2 - this.var_10b[i * 3 + 1], 0.0f + this.var_10b[i * 3 + 2], 0.0f, 0.0f, 90.0f);
                continue;
            }
            if (n == 2) {
                this.var_2c5.sub_87(this.var_67[i]).sub_e1(class_994, class_10df, f + this.var_10b[i * 3 + 1], f2 + this.var_10b[i * 3], 0.0f + this.var_10b[i * 3 + 2], 0.0f, 0.0f, 180.0f);
                continue;
            }
            if (n != 3) continue;
            this.var_2c5.sub_87(this.var_67[i]).sub_e1(class_994, class_10df, f + this.var_10b[i * 3], f2 + this.var_10b[i * 3 + 1], 0.0f + this.var_10b[i * 3 + 2], 0.0f, 0.0f, 270.0f);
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

