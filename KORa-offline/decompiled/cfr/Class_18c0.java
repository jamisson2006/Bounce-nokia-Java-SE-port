/*
 * Decompiled with CFR 0.152.
 */
public final class Class_18c0 {
    private static float[] var_14f = new float[]{1.0f, 0.0f};
    private float[] var_1cc = new float[]{0.0f, 0.0f, 0.0f};
    private float[] var_247 = new float[]{0.0f, 0.0f, 0.0f};
    private float[] var_295 = new float[]{0.0f, 0.0f, 0.0f};
    private float[] var_346 = new float[]{0.0f, 0.0f, 0.0f};
    private float var_3db = 0.0f;
    private float[] var_420 = new float[2];

    private void sub_2d(float[] fArray, float f) {
        f = (float)Math.toRadians(f);
        float f2 = (float)Math.sin(f);
        f = (float)Math.cos(f);
        this.var_420[0] = fArray[0] * f - fArray[1] * f2;
        this.var_420[1] = fArray[0] * f2 + fArray[1] * f;
    }

    public final void sub_82(float[] fArray, float f, float f2) {
        this.var_346 = fArray;
        this.var_3db = f;
        this.sub_2d(var_14f, this.var_3db + 90.0f);
        this.var_1cc[0] = this.var_420[0];
        this.var_1cc[1] = this.var_420[1];
        this.sub_2d(var_14f, this.var_3db + 45.0f);
        this.var_295[0] = this.var_420[0];
        this.var_295[1] = this.var_420[1];
        this.sub_2d(var_14f, this.var_3db - 45.0f);
        this.var_247[0] = this.var_420[0];
        this.var_247[1] = this.var_420[1];
        this.var_1cc[2] = -(this.var_1cc[0] * this.var_346[0] + this.var_1cc[1] * this.var_346[1]);
        this.var_247[2] = -(this.var_247[0] * this.var_346[0] + this.var_247[1] * this.var_346[1]);
        this.var_295[2] = -(this.var_295[0] * this.var_346[0] + this.var_295[1] * this.var_346[1]);
    }

    public final boolean sub_cd(float f, float f2, float f3) {
        boolean bl = this.var_1cc[0] * f + this.var_1cc[1] * f2 + this.var_1cc[2] > -f3;
        return bl;
    }

    public final boolean sub_e0(float f, float f2, float f3) {
        boolean bl;
        boolean bl2 = this.var_295[0] * f + this.var_295[1] * f2 + this.var_295[2] > -f3;
        boolean bl3 = bl = this.var_247[0] * f + this.var_247[1] * f2 + this.var_247[2] < f3;
        return bl2 && bl;
    }

    public final float sub_123() {
        return this.var_346[0];
    }

    public final float sub_14b() {
        return this.var_346[1];
    }
}

