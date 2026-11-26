import java.io.InputStream;

public class Class_c20 {
    private Class_1049[] var_28;

    public Class_c20(InputStream var1) {
        this.var_28 = null;
        int var2;
        if ((var2 = Class_6fa.sub_8a(var1)) > 0) {
            float[] var6 = new float[var2 * 3];

            for (int var3 = 0; var3 < var6.length / 3; var3++) {
                for (int var4 = 0; var4 < 3; var4++) {
                    var6[var3 * 3 + var4] = (float)Class_6fa.sub_8a(var1) / 100.0F;
                    if (var6[var3 * 3 + var4] > 2.0F) {
                        var6[var3 * 3 + var4] = var6[var3 * 3 + var4] - 2.56F;
                    }
                }
            }

            this.var_28 = new Class_1049[Class_6fa.sub_8a(var1)];
            int[] var7 = new int[3];

            for (int var8 = 0; var8 < this.var_28.length; var8++) {
                for (int var5 = 0; var5 < 3; var5++) {
                    var7[var5] = Class_6fa.sub_8a(var1);
                }

                this.var_28[var8] = new Class_1049(
                    var6[var7[0] * 3],
                    var6[var7[0] * 3 + 1],
                    -var6[var7[0] * 3 + 2],
                    var6[var7[1] * 3],
                    var6[var7[1] * 3 + 1],
                    -var6[var7[1] * 3 + 2],
                    var6[var7[2] * 3],
                    var6[var7[2] * 3 + 1],
                    -var6[var7[2] * 3 + 2]
                );
            }
        }
    }

    public final float sub_42(float var1, float var2) {
        return this.var_28 == null ? 0.0F : this.sub_95(var1, var2).sub_73(var1, var2);
    }

    public final Class_7b5 sub_95(float var1, float var2) {
        if (this.var_28 == null) {
            return Class_410.var_a6.sub_1f(0.0F, 0.0F, -1.0F, 0.0F);
        } else {
            for (int var3 = 0; var3 < this.var_28.length; var3++) {
                if (this.var_28[var3].sub_3c(var1, var2)) {
                    return this.var_28[var3].sub_c4();
                }
            }

            return Class_410.var_a6.sub_1f(0.0F, 0.0F, -1.0F, 0.0F);
        }
    }

    public Class_c20() {
    }
}
