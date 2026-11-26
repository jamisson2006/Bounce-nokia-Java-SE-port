import java.io.DataInputStream;
import java.io.InputStream;

public final class Class_1344 extends Class_1022 {
    private Class_b7e var_39 = null;
    private float var_ae = 0.0F;
    private float var_dd = 0.0F;
    private float var_f3 = 0.0F;
    private boolean var_1b3 = false;
    private boolean var_21b = false;
    private long var_333 = 0L;
    private Class_b7e var_384 = null;
    private float var_3bc = 0.0F;
    private float var_41f = 0.0F;
    private float var_45c = 0.0F;

    public Class_1344(Class_d5e var1, InputStream var2, int var3, Class_a04 var4, int var5) {
        super(var1, var2, var3, var4, var5);
        new Class_b7e(0.0F, 0.0F, 0.0F);
        this.var_39 = new Class_b7e(0.0F, 0.0F, 0.0F);
        this.var_384 = new Class_b7e(0.0F, 0.0F, 0.0F);
    }

    public final void sub_a9d(DataInputStream var1) {
        float var2 = this.var_3bc + 0.25F;
        long var3;
        if ((var3 = var1.readLong()) > this.var_333) {
            this.var_333 = var3;
            this.var_41f = var2 - this.var_3bc;
            this.var_45c = 0.0F;
            this.var_384
                .sub_7c(
                    (var1.readFloat() - this.sub_63b().sub_89()) / this.var_41f,
                    (var1.readFloat() - this.sub_63b().sub_a2()) / this.var_41f,
                    (var1.readFloat() - this.sub_63b().sub_136()) / this.var_41f
                );
            this.var_3bc = var2;
            this.var_39.sub_7c(var1.readFloat(), var1.readFloat(), var1.readFloat());
            this.var_ae = (var1.readFloat() - this.sub_63b().sub_74f()) / this.var_41f;
            this.var_dd = (var1.readFloat() - this.sub_63b().sub_528()) / this.var_41f;
            this.var_f3 = (var1.readFloat() - this.sub_63b().sub_615()) / this.var_41f;
            this.sub_63b().sub_2b2(var1.readFloat());
            this.sub_63b().sub_3c2(var1.readFloat());
            this.sub_63b().sub_8fb(var1.readFloat(), var1.readFloat());
            this.var_1b3 = true;
            this.var_21b = true;
            this.var_3bc = 0.0F;
        }
    }

    public final void sub_371(float var1) {
    }

    public final void sub_3cb(float var1) {
    }

    public final void sub_3df(float var1) {
        if (!this.var_1b3) {
            super.sub_3df(var1);
            this.var_21b = false;
        } else {
            this.var_99d = false;
            this.var_432.sub_32(this.var_384.sub_12b() * var1, this.var_384.sub_135() * var1, this.var_384.sub_19d() * var1);
            this.var_45c += var1;
            this.var_454.sub_7c(this.var_39.sub_12b(), this.var_39.sub_135(), this.var_39.sub_19d());
            if (this.var_45c > this.var_41f) {
                this.var_1b3 = false;
            }
        }
    }

    public final void sub_61a(float var1) {
        if (!this.var_21b) {
            super.sub_61a(var1);
        } else {
            this.var_95c = 0.0F;
            this.var_75.sub_7f6(this.var_454.sub_12b(), this.var_454.sub_135(), this.var_454.sub_19d());
            this.var_106c = false;
            int var2;
            if ((var2 = this.var_97a.sub_8a(this.var_75.sub_89(), this.var_75.sub_a2(), this.var_432.sub_12b(), this.var_432.sub_135())) >= 0) {
                this.var_10bb = this.var_831;
                this.var_1106 = var2;
                this.var_106c = true;
            }

            this.var_75.sub_1d7(this.var_432.sub_12b(), this.var_432.sub_135(), this.var_432.sub_19d(), true);
            this.var_75.sub_588(this.var_f3 * var1);
            this.var_75.sub_460((double)(this.var_dd * var1));
            this.var_75.sub_8a3(this.var_ae * var1);
            this.var_75.sub_356();
            this.var_95c = 0.0F;
            if (this.var_45c > this.var_41f) {
                this.var_21b = false;
            }
        }
    }

    public final void sub_5be() {
        super.sub_5be();
        this.var_1b3 = false;
        this.var_21b = false;
    }
}
