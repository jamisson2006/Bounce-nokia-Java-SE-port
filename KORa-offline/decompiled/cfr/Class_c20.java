/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;

public class Class_c20 {
    private Class_1049[] var_28;

    public Class_c20(InputStream inputStream) {
        int n;
        this.var_28 = null;
        int n2 = Class_6fa.sub_8a(inputStream);
        if (n2 <= 0) {
            return;
        }
        float[] fArray = new float[n2 * 3];
        for (int i = 0; i < fArray.length / 3; ++i) {
            for (n = 0; n < 3; ++n) {
                fArray[i * 3 + n] = (float)Class_6fa.sub_8a(inputStream) / 100.0f;
                if (!(fArray[i * 3 + n] > 2.0f)) continue;
                int n3 = i * 3 + n;
                fArray[n3] = fArray[n3] - 2.56f;
            }
        }
        this.var_28 = new Class_1049[Class_6fa.sub_8a(inputStream)];
        int[] nArray = new int[3];
        for (n = 0; n < this.var_28.length; ++n) {
            for (int i = 0; i < 3; ++i) {
                nArray[i] = Class_6fa.sub_8a(inputStream);
            }
            this.var_28[n] = new Class_1049(fArray[nArray[0] * 3], fArray[nArray[0] * 3 + 1], -fArray[nArray[0] * 3 + 2], fArray[nArray[1] * 3], fArray[nArray[1] * 3 + 1], -fArray[nArray[1] * 3 + 2], fArray[nArray[2] * 3], fArray[nArray[2] * 3 + 1], -fArray[nArray[2] * 3 + 2]);
        }
    }

    public final float sub_42(float f, float f2) {
        if (this.var_28 == null) {
            return 0.0f;
        }
        return this.sub_95(f, f2).sub_73(f, f2);
    }

    public final Class_7b5 sub_95(float f, float f2) {
        if (this.var_28 == null) {
            return Class_410.var_a6.sub_1f(0.0f, 0.0f, -1.0f, 0.0f);
        }
        for (int i = 0; i < this.var_28.length; ++i) {
            if (!this.var_28[i].sub_3c(f, f2)) continue;
            return this.var_28[i].sub_c4();
        }
        return Class_410.var_a6.sub_1f(0.0f, 0.0f, -1.0f, 0.0f);
    }

    public Class_c20() {
    }
}

