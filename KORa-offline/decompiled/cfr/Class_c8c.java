/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;

public class Class_c8c {
    private Class_1db[] var_22;
    private Class_d5e var_7f;
    private int var_a0;

    public Class_c8c(Class_d5e class_d5e) {
        this.var_22 = null;
        this.var_7f = null;
        this.var_a0 = 0;
        this.var_22 = new Class_1db[50];
        this.var_7f = class_d5e;
        this.sub_60();
    }

    private void sub_60() {
        this.var_22[0] = null;
        int n = 0;
        this.var_a0 = 0;
        try {
            char c;
            InputStream inputStream = this.getClass().getResourceAsStream("/lists/ol");
            String string = "";
            while ((c = inputStream.read()) > '\u0000') {
                Class_1db class_1db;
                char c2 = c;
                c = c2;
                if (c2 != '\n') {
                    string = string + c;
                    continue;
                }
                this.var_22[n] = class_1db = new Class_1db("/objects/" + string);
                string = "";
                ++n;
                ++this.var_a0;
            }
            inputStream.close();
            return;
        }
        catch (IOException iOException) {
            return;
        }
    }

    public final Class_1db sub_87(int n) {
        if (!this.var_22[n].sub_8a()) {
            this.var_22[n].sub_26(this.var_7f);
        }
        return this.var_22[n];
    }

    public final void sub_b3() {
        for (int i = 0; i < this.var_a0; ++i) {
            this.var_22[i].sub_142();
            this.var_22[i] = null;
        }
        this.var_22 = null;
        this.var_7f = null;
    }

    public Class_c8c() {
    }

    public static int sub_e4(float f) {
        if (f > 0.001f) {
            return 1;
        }
        if (f < -0.001f) {
            return -1;
        }
        return 0;
    }

    public static int sub_106(int n) {
        switch (n) {
            case 0: {
                return 1;
            }
            case 2: {
                return -1;
            }
        }
        return 0;
    }

    public static int sub_15a(int n) {
        switch (n) {
            case 1: {
                return -1;
            }
            case 3: {
                return 1;
            }
        }
        return 0;
    }

    private static double sub_17a(double d) {
        double d2 = d * d;
        double d3 = (((d2 * 16.15364129822302 + 268.42548195503974) * d2 + 1153.029351540485) * d2 + 1780.406316433197) * d2 + 896.7859740366387;
        return (d3 /= ((((d2 + 58.95697050844462) * d2 + 536.2653740312153) * d2 + 1666.7838148816338) * d2 + 2079.33497444541) * d2 + 896.7859740366387) * d;
    }

    private static double sub_18d(double d) {
        if (d < 0.41421356237309503) {
            return Class_c8c.sub_17a(d);
        }
        if (d > 2.414213562373095) {
            return 1.5707963267948966 - Class_c8c.sub_17a(1.0 / d);
        }
        return 0.7853981633974483 + Class_c8c.sub_17a((d - 1.0) / (d + 1.0));
    }

    public static double sub_1b5(double d) {
        if (d > 0.0) {
            return Class_c8c.sub_18d(d);
        }
        return -Class_c8c.sub_18d(-d);
    }

    public static double sub_204(double d, double d2) {
        if (d2 == 0.0) {
            return 0.0;
        }
        if (d + d2 == d) {
            if (d >= 0.0) {
                return 1.5707963267948966;
            }
            return -1.5707963267948966;
        }
        d = Class_c8c.sub_1b5(d / d2);
        if (d2 < 0.0) {
            if (d <= 0.0) {
                return d + Math.PI;
            }
            return d - Math.PI;
        }
        return d;
    }

    public static double sub_238(double d) {
        int n = 0;
        if (d < 0.0) {
            d = -d;
            ++n;
        }
        if (d > 1.0) {
            return -100000.0;
        }
        double d2 = Math.sqrt(1.0 - d * d);
        d2 = d > 0.7 ? 1.5707963267948966 - Class_c8c.sub_1b5(d2 / d) : Class_c8c.sub_1b5(d / d2);
        if (n > 0) {
            d2 = -d2;
        }
        return d2;
    }

    public static double sub_283(double d) {
        if (d > 1.0 || d < -1.0) {
            return -100000.0;
        }
        return 1.5707963267948966 - Class_c8c.sub_238(d);
    }
}

