import java.io.IOException;
import java.io.InputStream;

public class Class_c8c {
    private Class_1db[] var_22;
    private Class_d5e var_7f;
    private int var_a0;

    public Class_c8c(Class_d5e var1) {
        this.var_22 = null;
        this.var_7f = null;
        this.var_a0 = 0;
        this.var_22 = new Class_1db[50];
        this.var_7f = var1;
        this.sub_60();
    }

    private void sub_60() {
        this.var_22[0] = null;
        int var2 = 0;
        this.var_a0 = 0;

        try {
            InputStream var3 = this.getClass().getResourceAsStream("/lists/ol");
            String var4 = "";

            int var1;
            while ((var1 = var3.read()) > 0) {
                char var6;
                if ((var6 = (char)var1) != '\n') {
                    var4 = var4 + var6;
                } else {
                    Class_1db var7 = new Class_1db("/objects/" + var4);
                    this.var_22[var2] = var7;
                    var4 = "";
                    var2++;
                    this.var_a0++;
                }
            }

            var3.close();
        } catch (IOException var5) {
        }
    }

    public final Class_1db sub_87(int var1) {
        if (!this.var_22[var1].sub_8a()) {
            this.var_22[var1].sub_26(this.var_7f);
        }

        return this.var_22[var1];
    }

    public final void sub_b3() {
        for (int var1 = 0; var1 < this.var_a0; var1++) {
            this.var_22[var1].sub_142();
            this.var_22[var1] = null;
        }

        this.var_22 = null;
        this.var_7f = null;
    }

    public Class_c8c() {
    }

    public static int sub_e4(float var0) {
        if (var0 > 0.001F) {
            return 1;
        } else {
            return var0 < -0.001F ? -1 : 0;
        }
    }

    public static int sub_106(int var0) {
        switch (var0) {
            case 0:
                return 1;
            case 2:
                return -1;
            default:
                return 0;
        }
    }

    public static int sub_15a(int var0) {
        switch (var0) {
            case 1:
                return -1;
            case 3:
                return 1;
            default:
                return 0;
        }
    }

    private static double sub_17a(double var0) {
        double var2 = var0 * var0;
        return ((((var2 * 16.15364129822302 + 268.42548195503974) * var2 + 1153.029351540485) * var2 + 1780.406316433197) * var2 + 896.7859740366387)
            / (((((var2 + 58.95697050844462) * var2 + 536.2653740312153) * var2 + 1666.7838148816338) * var2 + 2079.33497444541) * var2 + 896.7859740366387)
            * var0;
    }

    private static double sub_18d(double var0) {
        if (var0 < 0.41421356237309503) {
            return sub_17a(var0);
        } else {
            return var0 > 2.414213562373095 ? (Math.PI / 2) - sub_17a(1.0 / var0) : (Math.PI / 4) + sub_17a((var0 - 1.0) / (var0 + 1.0));
        }
    }

    public static double sub_1b5(double var0) {
        return var0 > 0.0 ? sub_18d(var0) : -sub_18d(-var0);
    }

    public static double sub_204(double var0, double var2) {
        if (var2 == 0.0) {
            return 0.0;
        } else if (var0 + var2 == var0) {
            return var0 >= 0.0 ? Math.PI / 2 : -Math.PI / 2;
        } else {
            var0 = sub_1b5(var0 / var2);
            if (var2 < 0.0) {
                return var0 <= 0.0 ? var0 + Math.PI : var0 - Math.PI;
            } else {
                return var0;
            }
        }
    }

    public static double sub_238(double var0) {
        int var4 = 0;
        if (var0 < 0.0) {
            var0 = -var0;
            var4++;
        }

        if (var0 > 1.0) {
            return -100000.0;
        } else {
            double var2 = Math.sqrt(1.0 - var0 * var0);
            if (var0 > 0.7) {
                var2 = (Math.PI / 2) - sub_1b5(var2 / var0);
            } else {
                var2 = sub_1b5(var0 / var2);
            }

            if (var4 > 0) {
                var2 = -var2;
            }

            return var2;
        }
    }

    public static double sub_283(double var0) {
        return !(var0 > 1.0) && !(var0 < -1.0) ? (Math.PI / 2) - sub_238(var0) : -100000.0;
    }
}
