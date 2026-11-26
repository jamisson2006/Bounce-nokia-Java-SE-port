/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;
import java.util.Vector;
import javax.microedition.lcdui.Image;

public final class Class_a04 {
    private int var_31 = 0;
    private int var_d9 = 0;
    private Class_8a1[][] var_114 = null;
    private static float var_180 = Class_46d.var_cc * (float)Math.sqrt(2.0) / 1.5f;
    private int var_1d5 = 0;
    private int var_1ea = 0;
    private int var_2ea = 0;
    private int var_324 = 0;
    private int var_382 = 0;
    private float var_3de = 0.0f;
    private int var_429 = -1;
    private int var_471 = 0;
    private int var_4a7 = 0;
    private byte[] var_510 = null;

    public Class_a04(Class_d5e class_d5e, InputStream inputStream) {
        this.sub_d0(inputStream, false);
    }

    public Class_a04(Class_d5e class_d5e, InputStream inputStream, boolean bl) {
        this.sub_d0(inputStream, bl);
    }

    public final int sub_5e() {
        return this.var_510.length;
    }

    public final int sub_8a(float f, float f2, float f3, float f4) {
        int n = (int)(f / Class_46d.var_cc + 0.5f);
        int n2 = (int)(f2 / Class_46d.var_cc + 0.5f);
        int n3 = (int)(f3 / Class_46d.var_cc + 0.5f);
        int n4 = (int)(f4 / Class_46d.var_cc + 0.5f);
        if (n == n3 && n2 == n4) {
            return -1;
        }
        if ((n = this.sub_231(n, n2).sub_42b()) > (n2 = this.sub_231(n3, n4).sub_42b())) {
            return -1;
        }
        for (n = 0; n < this.var_510.length / 2; ++n) {
            if (n3 != this.var_510[n * 2] || n4 != this.var_510[n * 2 + 1]) continue;
            return n;
        }
        return -1;
    }

    private void sub_d0(InputStream object, boolean bl) {
        try {
            int n;
            int n2;
            this.var_31 = Class_6fa.sub_8a((InputStream)object);
            this.var_d9 = Class_6fa.sub_8a((InputStream)object);
            this.var_114 = new Class_8a1[this.var_31][this.var_d9];
            try {
                for (n2 = 0; n2 < this.var_d9; ++n2) {
                    for (n = 0; n < this.var_31; ++n) {
                        byte by = (byte)Class_6fa.sub_8a((InputStream)object);
                        if ((by & Class_14d3.sub_3fc(0)) != 0) {
                            this.var_114[n][n2] = new Class_8a1(Class_670.var_58, Class_6fa.sub_8a((InputStream)object), Class_6fa.sub_8a((InputStream)object), n, n2);
                        }
                        if ((by & Class_14d3.sub_3fc(1)) != 0 && this.var_114[n][n2] != null) {
                            this.var_114[n][n2].sub_41(Class_670.var_99, Class_6fa.sub_8a((InputStream)object), Class_6fa.sub_8a((InputStream)object));
                        }
                        if ((by & Class_14d3.sub_3fc(2)) != 0 && this.var_114[n][n2] != null) {
                            this.var_114[n][n2].sub_4d(Class_670.var_99, Class_6fa.sub_8a((InputStream)object), Class_6fa.sub_8a((InputStream)object));
                        }
                        if ((by & Class_14d3.sub_3fc(3)) != 0 && this.var_114[n][n2] != null) {
                            this.var_114[n][n2].sub_77(Class_670.var_99, Class_6fa.sub_8a((InputStream)object), Class_6fa.sub_8a((InputStream)object));
                        }
                        if ((by & Class_14d3.sub_3fc(4)) != 0 && this.var_114[n][n2] != null) {
                            this.var_114[n][n2].sub_b4(Class_670.var_13e, Class_6fa.sub_8a((InputStream)object), Class_6fa.sub_8a((InputStream)object));
                        }
                        if ((by & Class_14d3.sub_3fc(5)) != 0 && this.var_114[n][n2] != null) {
                            this.var_114[n][n2].sub_c3(Class_670.var_13e, Class_6fa.sub_8a((InputStream)object), Class_6fa.sub_8a((InputStream)object));
                        }
                        if ((by & Class_14d3.sub_3fc(6)) == 0 || this.var_114[n][n2] == null) continue;
                        this.var_114[n][n2].sub_ed(Class_670.var_13e, Class_6fa.sub_8a((InputStream)object), Class_6fa.sub_8a((InputStream)object));
                    }
                }
            }
            catch (Exception exception) {}
            this.var_324 = Class_6fa.sub_8a((InputStream)object);
            this.var_382 = Class_6fa.sub_8a((InputStream)object);
            if (bl) {
                Class_8a1 class_8a1 = this.var_114[this.var_324][this.var_382];
                this.var_114[this.var_324][this.var_382].var_161 = (class_8a1.var_161 + 2) % 4;
            }
            this.var_471 = Class_6fa.sub_8a((InputStream)object);
            this.var_4a7 = Class_6fa.sub_8a((InputStream)object);
            n2 = Class_6fa.sub_8a((InputStream)object);
            this.var_510 = new byte[n2 * 2];
            for (n = 0; n < n2; ++n) {
                this.var_510[n * 2] = (byte)Class_6fa.sub_8a((InputStream)object);
                this.var_510[n * 2 + 1] = (byte)Class_6fa.sub_8a((InputStream)object);
            }
            this.var_1d5 = this.var_324;
            this.var_1ea = this.var_382;
            this.var_114[this.var_1d5][this.var_1ea].sub_361(0);
            ((InputStream)object).close();
            Class_a04 class_a04 = this;
            new Vector(20);
            Class_a04 class_a042 = class_a04;
            Object object2 = class_a042;
            object2 = class_a04;
            object2 = object = class_a04.sub_231(class_a042.var_324, ((Class_a04)object2).var_382);
            int n3 = -((Class_8a1)object).var_161;
            ((Class_8a1)object).sub_2d2((n3 + 3) % 4, true);
            return;
        }
        catch (Exception exception) {
            System.err.println(exception.getMessage());
            return;
        }
    }

    public final void sub_116(Class_1964 class_1964) {
        this.var_1d5 = (int)(class_1964.sub_89() / Class_46d.var_cc + 0.5f);
        this.var_1ea = (int)(class_1964.sub_a2() / Class_46d.var_cc + 0.5f);
    }

    private void sub_15d(Class_994 class_994, Class_10df class_10df, Class_1022[] class_1022Array, int n, int n2, int n3) {
        if (n < 0 || n2 < 0 || n2 >= this.var_d9 || n >= this.var_31) {
            return;
        }
        if (n3 < 0 || this.sub_231(n, n2) == null || this.var_114[n][n2].sub_1bf() == this.var_2ea) {
            return;
        }
        if (!class_10df.sub_54().sub_cd((float)n * Class_46d.var_cc, (float)n2 * Class_46d.var_cc, var_180)) {
            return;
        }
        this.var_114[n][n2].sub_1b5(this.var_2ea);
        if (Class_2b1.var_1e9 && Class_2b1.var_522 <= 0) {
            this.var_114[n][n2].sub_10a(class_994);
        }
        if (this.var_114[n][n2].sub_268(0)) {
            this.sub_15d(class_994, class_10df, class_1022Array, n + 1, n2, n3 - 1);
        }
        if (this.var_114[n][n2].sub_268(1)) {
            this.sub_15d(class_994, class_10df, class_1022Array, n, n2 - 1, n3 - 1);
        }
        if (this.var_114[n][n2].sub_268(2)) {
            this.sub_15d(class_994, class_10df, class_1022Array, n - 1, n2, n3 - 1);
        }
        if (this.var_114[n][n2].sub_268(3)) {
            this.sub_15d(class_994, class_10df, class_1022Array, n, n2 + 1, n3 - 1);
        }
        if (!(n3 != 0 || Class_2b1.var_1e9 && Class_2b1.var_522 <= 0)) {
            this.var_114[n][n2].sub_10a(class_994);
        }
    }

    private void sub_177(Class_994 class_994, Class_10df class_10df, Class_1022[] class_1022Array, int n, int n2, int n3) {
        if (n < 0 || n2 < 0 || n2 >= this.var_d9 || n >= this.var_31) {
            return;
        }
        if (n3 < 0 || this.sub_231(n, n2) == null || this.var_114[n][n2].sub_1bf() == this.var_2ea) {
            return;
        }
        if (!class_10df.sub_54().sub_cd((float)n * Class_46d.var_cc, (float)n2 * Class_46d.var_cc, var_180)) {
            return;
        }
        this.var_114[n][n2].sub_1b5(this.var_2ea);
        if (Class_2b1.var_1e9 && Class_2b1.var_522 <= 0) {
            this.var_114[n][n2].sub_15b(class_994, class_1022Array, class_10df);
        }
        if (this.var_114[n][n2].sub_268(0)) {
            this.sub_177(class_994, class_10df, class_1022Array, n + 1, n2, n3 - 1);
        }
        if (this.var_114[n][n2].sub_268(1)) {
            this.sub_177(class_994, class_10df, class_1022Array, n, n2 - 1, n3 - 1);
        }
        if (this.var_114[n][n2].sub_268(2)) {
            this.sub_177(class_994, class_10df, class_1022Array, n - 1, n2, n3 - 1);
        }
        if (this.var_114[n][n2].sub_268(3)) {
            this.sub_177(class_994, class_10df, class_1022Array, n, n2 + 1, n3 - 1);
        }
        if (!(n3 != 0 || Class_2b1.var_1e9 && Class_2b1.var_522 <= 0)) {
            this.var_114[n][n2].sub_15b(class_994, class_1022Array, class_10df);
        }
    }

    public final void sub_18b(Class_994 class_994, Class_10df class_10df, Class_1022[] class_1022Array) {
        int n = (int)(class_10df.sub_54().sub_123() / Class_46d.var_cc + 0.5f);
        int n2 = (int)(class_10df.sub_54().sub_14b() / Class_46d.var_cc + 0.5f);
        for (int i = Class_2b1.var_2b3; i >= 0; --i) {
            this.var_2ea = (this.var_2ea + 1) % 10000;
            this.sub_15d(class_994, class_10df, class_1022Array, n, n2, i);
            this.var_2ea = (this.var_2ea + 1) % 10000;
            this.sub_177(class_994, class_10df, class_1022Array, n, n2, i);
        }
    }

    public final boolean sub_1b8() {
        float f;
        int n;
        float f2 = Class_4d8.var_5f.sub_29d().sub_10b() / Class_46d.var_cc + 0.5f;
        int n2 = (int)f2;
        if (this.sub_231(n2, n = (int)(f = Class_4d8.var_5f.sub_29d().sub_188() / Class_46d.var_cc + 0.5f)) == null) {
            return false;
        }
        if (this.var_114[n2][n].sub_1fd()) {
            return true;
        }
        if (this.var_114[n2][n].sub_268(0) && this.var_114[n2 + 1][n].sub_1fd()) {
            return true;
        }
        if (this.var_114[n2][n].sub_268(1) && this.var_114[n2][n - 1].sub_1fd()) {
            return true;
        }
        if (this.var_114[n2][n].sub_268(2) && this.var_114[n2 - 1][n].sub_1fd()) {
            return true;
        }
        return this.var_114[n2][n].sub_268(3) && this.var_114[n2][n + 1].sub_1fd();
    }

    public final boolean sub_1df(Class_18c0 class_18c0) {
        if (this.var_1d5 < 0 || this.var_1ea < 0 || this.var_1d5 >= this.var_31 || this.var_1ea >= this.var_d9) {
            return false;
        }
        for (int i = 0; i < 4; ++i) {
            if (this.sub_231(this.var_1d5, this.var_1ea) == null || !this.var_114[this.var_1d5][this.var_1ea].sub_221(i) || !this.var_114[this.var_1d5][this.var_1ea].sub_27d(i) || !class_18c0.sub_e0((float)(this.var_1d5 + Class_c8c.sub_106(i)) * Class_46d.var_cc, (float)(this.var_1ea + Class_c8c.sub_15a(i)) * Class_46d.var_cc, var_180 / 5.0f)) continue;
            return true;
        }
        return false;
    }

    public final Class_8a1 sub_231(int n, int n2) {
        if (n2 < 0 || n < 0 || n2 >= this.var_d9 || n >= this.var_31) {
            return null;
        }
        return this.var_114[n][n2];
    }

    public final int sub_26b() {
        return this.var_324;
    }

    public final int sub_28c() {
        return this.var_382;
    }

    public final float sub_2ce(float f, float f2) {
        int n = (int)(f = f / Class_46d.var_cc + 0.5f);
        int n2 = (int)(f2 = f2 / Class_46d.var_cc + 0.5f);
        Class_8a1 class_8a1 = this.sub_231(n, n2);
        if (class_8a1 != null) {
            return class_8a1.sub_301(f - (float)n, f2 - (float)n2);
        }
        return 0.0f;
    }

    public final Class_7b5 sub_2de(float f, float f2) {
        int n = (int)(f = f / Class_46d.var_cc + 0.5f);
        int n2 = (int)(f2 = f2 / Class_46d.var_cc + 0.5f);
        Class_8a1 class_8a1 = this.sub_231(n, n2);
        if (class_8a1 != null) {
            return class_8a1.sub_321(f - (float)n, f2 - (float)n2);
        }
        return Class_410.var_a6.sub_1f(0.0f, 0.0f, -1.0f, 0.0f);
    }

    public final void sub_32a(int n, int n2, Class_1773 class_1773) {
        Class_8a1 class_8a1 = this.sub_231(n, n2);
        if (class_8a1 == null) {
            return;
        }
        for (int i = 0; i < 4; ++i) {
            if (!class_8a1.sub_221(i) || class_8a1.sub_27d(i)) continue;
            if (this.sub_231(n += Class_c8c.sub_106(i), n2 += Class_c8c.sub_15a(i)) != null && !this.sub_231(n, n2).sub_221((i + 2) % 4)) {
                n += Class_c8c.sub_106(i);
                n2 += Class_c8c.sub_15a(i);
            }
            class_1773.sub_1b3(((float)n - (float)Class_c8c.sub_106(i) / 2.01f / 1.1f) * Class_46d.var_cc);
            class_1773.sub_1c8(((float)n2 - (float)Class_c8c.sub_15a(i) / 2.01f / 1.1f) * Class_46d.var_cc);
            return;
        }
    }

    public final Image sub_381() {
        try {
            int n;
            int[] nArray = new int[this.var_31 * 3 * (this.var_d9 * 3)];
            for (n = 0; n < this.var_31 * 3 * (this.var_d9 * 3); ++n) {
                nArray[n] = -11645362;
            }
            for (n = 0; n < this.var_31; ++n) {
                for (int i = 0; i < this.var_d9; ++i) {
                    if (this.sub_231(n, i) == null) continue;
                    for (int j = 0; j < 4; ++j) {
                        if (this.var_114[n][i].sub_268(j)) {
                            nArray[n * 3 + Class_c8c.sub_106((int)j) + 1 + (i * 3 + Class_c8c.sub_15a((int)j) + 1) * (this.var_31 * 3)] = this.var_114[n][i].sub_1d1() == 3 ? -5592406 : -1;
                            nArray[n * 3 + Class_c8c.sub_106((int)j) + 1 - Math.abs((int)Class_c8c.sub_15a((int)j)) + (i * 3 + Class_c8c.sub_15a((int)j) + 1 - Math.abs((int)Class_c8c.sub_106((int)j))) * (this.var_31 * 3)] = -16777216;
                            nArray[n * 3 + Class_c8c.sub_106((int)j) + 1 + Math.abs((int)Class_c8c.sub_15a((int)j)) + (i * 3 + Class_c8c.sub_15a((int)j) + 1 + Math.abs((int)Class_c8c.sub_106((int)j))) * (this.var_31 * 3)] = -16777216;
                            continue;
                        }
                        nArray[n * 3 + Class_c8c.sub_106((int)j) + 1 + (i * 3 + Class_c8c.sub_15a((int)j) + 1) * (this.var_31 * 3)] = -16777216;
                    }
                    nArray[n * 3 + 1 + (i * 3 + 1) * (this.var_31 * 3)] = (this.var_114[n][i].sub_268(0) && this.var_114[n][i].sub_268(2) || this.var_114[n][i].sub_268(1) && this.var_114[n][i].sub_268(3)) && this.var_114[n][i].sub_1d1() != 3 ? -1 : -16777216;
                }
            }
            Image image = Image.createRGBImage((int[])nArray, (int)(this.var_31 * 3), (int)(this.var_d9 * 3), (boolean)false);
            return image;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return null;
        }
    }

    public final int sub_3b9(int n, int n2, int n3) {
        Class_8a1 class_8a1 = this.sub_231(n, n2);
        int n4 = 0;
        do {
            for (int i = 0; i < 4; ++i) {
                if (!class_8a1.sub_221(i) || !class_8a1.sub_27d(i)) continue;
                class_8a1 = this.sub_231(n += Class_c8c.sub_106(i), n2 += Class_c8c.sub_15a(i));
            }
        } while (++n4 <= 1 || class_8a1.sub_1d1() == 2 || class_8a1.sub_1d1() == 13);
        return n;
    }

    public final int sub_416(int n, int n2, int n3) {
        Class_8a1 class_8a1 = this.sub_231(n, n2);
        int n4 = 0;
        do {
            for (int i = 0; i < 4; ++i) {
                if (!class_8a1.sub_221(i) || !class_8a1.sub_27d(i)) continue;
                class_8a1 = this.sub_231(n += Class_c8c.sub_106(i), n2 += Class_c8c.sub_15a(i));
            }
        } while (++n4 <= 1 || class_8a1.sub_1d1() == 2 || class_8a1.sub_1d1() == 13);
        return n2;
    }

    public final Class_b7e sub_434(int n, int n2) {
        int n3;
        Class_8a1 class_8a1 = this.sub_231(n, n2);
        Class_b7e class_b7e = null;
        int n4 = 0;
        for (n3 = 0; n3 < 4; ++n3) {
            if (!class_8a1.sub_221(n3) || !class_8a1.sub_27d(n3)) continue;
            n4 = n3;
            break;
        }
        for (n3 = 0; n3 < 4; ++n3) {
            int n5 = (n3 + 4 + n4) % 4;
            if (!class_8a1.sub_221(n5)) continue;
            if (class_b7e == null) {
                class_b7e = new Class_b7e(((float)n + (float)Class_c8c.sub_106(n5) / 2.0f) * Class_46d.var_cc, ((float)n2 + (float)Class_c8c.sub_15a(n5) / 2.0f) * Class_46d.var_cc, 0.0f);
                continue;
            }
            Class_b7e class_b7e2 = new Class_b7e(((float)n + (float)Class_c8c.sub_106(n5) / 2.0f) * Class_46d.var_cc, ((float)n2 + (float)Class_c8c.sub_15a(n5) / 2.0f) * Class_46d.var_cc, 0.0f);
            class_b7e2.sub_32(-class_b7e.sub_12b(), -class_b7e.sub_135(), 0.0f);
            float f = (float)((n4 + 3) % 4) * (float)Math.PI / 2.0f;
            if (Math.abs(class_b7e2.sub_12b()) >= 0.001f && Math.abs(class_b7e2.sub_135()) >= 0.001f) {
                f = n3 == 1 ? (f -= 0.7853982f) : (f += 0.7853982f);
            }
            class_b7e.sub_7c((((float)n + (float)Class_c8c.sub_106(n5) / 2.0f) * Class_46d.var_cc + class_b7e.sub_12b()) / 2.0f, (((float)n2 + (float)Class_c8c.sub_15a(n5) / 2.0f) * Class_46d.var_cc + class_b7e.sub_135()) / 2.0f, f);
        }
        return class_b7e;
    }

    public final void sub_450() {
        try {
            int n = this.var_324;
            int n2 = this.var_382;
            int n3 = 0;
            int n4 = 0;
            Class_8a1 class_8a1 = this.sub_231(n, n2);
            boolean bl = false;
            do {
                class_8a1.sub_3a6(n3);
                ++n3;
                if (!bl) {
                    ++n4;
                }
                for (int i = 0; i < 4; ++i) {
                    if (!class_8a1.sub_221(i) || class_8a1.sub_27d(i)) continue;
                    if (this.sub_231(n += Class_c8c.sub_106(i), n2 += Class_c8c.sub_15a(i)) == null) break;
                    if (!this.sub_231(n, n2).sub_221((i + 2) % 4)) {
                        class_8a1 = this.sub_231(n, n2);
                        class_8a1.sub_45d(n3);
                        ++n3;
                        if (!bl) {
                            ++n4;
                        }
                        n += Class_c8c.sub_106(i);
                        n2 += Class_c8c.sub_15a(i);
                    }
                    this.sub_231(n, n2).sub_2d2((i + 2) % 4, true);
                    break;
                }
                if (n == this.var_471 && n2 == this.var_4a7) {
                    bl = true;
                }
                this.var_429 = n3;
                class_8a1 = this.sub_231(n, n2);
            } while ((n != this.var_324 || n2 != this.var_382) && class_8a1 != null);
            this.var_3de = n4;
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public final float sub_45b(Class_1964 object, int n) {
        int n2;
        float f;
        float f2 = ((Class_1964)object).sub_89() / Class_46d.var_cc + 0.5f;
        float f3 = ((Class_1964)object).sub_a2() / Class_46d.var_cc + 0.5f;
        float f4 = f2;
        float f5 = f3;
        int n3 = n;
        f3 = ((Class_1964)object).sub_136();
        f2 = f5;
        float f6 = f4;
        object = this;
        int n4 = (int)f6;
        int n5 = (int)f2;
        f6 -= (float)n4;
        f2 -= (float)n5;
        Class_8a1 class_8a1 = ((Class_a04)object).sub_231(n4, n5);
        if (class_8a1 == null) {
            return 1000.0f;
        }
        if (n3 > 0) {
            class_8a1.sub_4bf(n3);
        } else {
            class_8a1.sub_4df();
        }
        if (class_8a1.sub_48b() >= 0 && f3 <= -0.5f) {
            f = class_8a1.sub_48b();
            for (n2 = 0; n2 < 4 && ((Class_a04)object).sub_231(n4 + Class_c8c.sub_106(n2), n5 + Class_c8c.sub_15a(n2)).sub_42b() <= class_8a1.sub_48b(); ++n2) {
            }
        } else {
            f = class_8a1.sub_42b();
            for (n2 = 0; n2 < 4 && (!class_8a1.sub_221(n2) || class_8a1.sub_27d(n2)); ++n2) {
            }
        }
        if (n2 == 0) {
            f += f6;
        } else if (n2 == 1) {
            f += 1.0f - f2;
        } else if (n2 == 2) {
            f += 1.0f - f6;
        } else if (n2 == 3) {
            f += f2;
        }
        return f / ((Class_a04)object).var_3de;
    }

    public final float sub_49a(float f, float f2, boolean bl) {
        f = f / Class_46d.var_cc + 0.5f;
        f2 = f2 / Class_46d.var_cc + 0.5f;
        int class_8a1 = (int)f;
        int n = (int)f2;
        f -= (float)class_8a1;
        f2 -= (float)n;
        Class_8a1 class_8a12 = this.sub_231(class_8a1, n);
        if (class_8a12 == null) {
            return 1000.0f;
        }
        float f3 = class_8a12.sub_42b();
        for (n = 0; n < 4 && (!class_8a12.sub_221(n) || class_8a12.sub_27d(n)); ++n) {
        }
        if (n == 0) {
            f3 += f;
        } else if (n == 1) {
            f3 += 1.0f - f2;
        } else if (n == 2) {
            f3 += 1.0f - f;
        } else if (n == 3) {
            f3 += f2;
        }
        return f3 / this.var_3de;
    }

    public final void sub_4d1(Class_d5e class_d5e) {
        for (int i = 0; i < this.var_31; ++i) {
            for (int j = 0; j < this.var_d9; ++j) {
                if (this.sub_231(i, j) == null) continue;
                this.sub_231(i, j).sub_508(class_d5e);
            }
        }
    }

    public final void sub_505(Class_d5e class_d5e) {
        for (int i = 0; i < this.var_31; ++i) {
            for (int j = 0; j < this.var_d9; ++j) {
                if (this.sub_231(i, j) == null) continue;
                this.sub_231(i, j).sub_565(class_d5e);
            }
        }
    }

    public final int sub_51b() {
        return this.var_429;
    }

    public final int sub_56f() {
        return this.var_31;
    }

    public final int sub_57a() {
        return this.var_d9;
    }
}

