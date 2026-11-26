/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.InputStream;

public final class Class_1344
extends Class_1022 {
    private Class_b7e var_39 = null;
    private float var_ae = 0.0f;
    private float var_dd = 0.0f;
    private float var_f3 = 0.0f;
    private boolean var_1b3 = false;
    private boolean var_21b = false;
    private long var_333 = 0L;
    private Class_b7e var_384 = null;
    private float var_3bc = 0.0f;
    private float var_41f = 0.0f;
    private float var_45c = 0.0f;

    public Class_1344(Class_d5e class_d5e, InputStream inputStream, int n, Class_a04 class_a04, int n2) {
        super(class_d5e, inputStream, n, class_a04, n2);
        new Class_b7e(0.0f, 0.0f, 0.0f);
        this.var_39 = new Class_b7e(0.0f, 0.0f, 0.0f);
        this.var_384 = new Class_b7e(0.0f, 0.0f, 0.0f);
    }

    public final void sub_a9d(DataInputStream dataInputStream) {
        float f = this.var_3bc + 0.25f;
        long l = dataInputStream.readLong();
        if (l <= this.var_333) {
            return;
        }
        this.var_333 = l;
        this.var_41f = f - this.var_3bc;
        this.var_45c = 0.0f;
        this.var_384.sub_7c((dataInputStream.readFloat() - this.sub_63b().sub_89()) / this.var_41f, (dataInputStream.readFloat() - this.sub_63b().sub_a2()) / this.var_41f, (dataInputStream.readFloat() - this.sub_63b().sub_136()) / this.var_41f);
        this.var_3bc = f;
        this.var_39.sub_7c(dataInputStream.readFloat(), dataInputStream.readFloat(), dataInputStream.readFloat());
        this.var_ae = (dataInputStream.readFloat() - this.sub_63b().sub_74f()) / this.var_41f;
        this.var_dd = (dataInputStream.readFloat() - this.sub_63b().sub_528()) / this.var_41f;
        this.var_f3 = (dataInputStream.readFloat() - this.sub_63b().sub_615()) / this.var_41f;
        this.sub_63b().sub_2b2(dataInputStream.readFloat());
        this.sub_63b().sub_3c2(dataInputStream.readFloat());
        this.sub_63b().sub_8fb(dataInputStream.readFloat(), dataInputStream.readFloat());
        this.var_1b3 = true;
        this.var_21b = true;
        this.var_3bc = 0.0f;
    }

    public final void sub_371(float f) {
    }

    public final void sub_3cb(float f) {
    }

    public final void sub_3df(float f) {
        if (!this.var_1b3) {
            super.sub_3df(f);
            this.var_21b = false;
            return;
        }
        this.var_99d = false;
        this.var_432.sub_32(this.var_384.sub_12b() * f, this.var_384.sub_135() * f, this.var_384.sub_19d() * f);
        this.var_45c += f;
        this.var_454.sub_7c(this.var_39.sub_12b(), this.var_39.sub_135(), this.var_39.sub_19d());
        if (this.var_45c > this.var_41f) {
            this.var_1b3 = false;
        }
    }

    public final void sub_61a(float f) {
        if (!this.var_21b) {
            super.sub_61a(f);
            return;
        }
        this.var_95c = 0.0f;
        this.var_75.sub_7f6(this.var_454.sub_12b(), this.var_454.sub_135(), this.var_454.sub_19d());
        this.var_106c = false;
        int n = this.var_97a.sub_8a(this.var_75.sub_89(), this.var_75.sub_a2(), this.var_432.sub_12b(), this.var_432.sub_135());
        if (n >= 0) {
            this.var_10bb = this.var_831;
            this.var_1106 = n;
            this.var_106c = true;
        }
        this.var_75.sub_1d7(this.var_432.sub_12b(), this.var_432.sub_135(), this.var_432.sub_19d(), true);
        this.var_75.sub_588(this.var_f3 * f);
        this.var_75.sub_460(this.var_dd * f);
        this.var_75.sub_8a3(this.var_ae * f);
        this.var_75.sub_356();
        this.var_95c = 0.0f;
        if (this.var_45c > this.var_41f) {
            this.var_21b = false;
        }
    }

    public final void sub_5be() {
        super.sub_5be();
        this.var_1b3 = false;
        this.var_21b = false;
    }
}

