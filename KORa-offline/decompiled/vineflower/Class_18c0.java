public final class Class_18c0 {
    private static float[] var_14f = new float[]{1.0F, 0.0F};
    private float[] var_1cc = new float[]{0.0F, 0.0F, 0.0F};
    private float[] var_247 = new float[]{0.0F, 0.0F, 0.0F};
    private float[] var_295 = new float[]{0.0F, 0.0F, 0.0F};
    private float[] var_346 = new float[]{0.0F, 0.0F, 0.0F};
    private float var_3db = 0.0F;
    private float[] var_420 = new float[2];

    private void sub_2d(float[] var1, float var2) {
        float var4;
        float var3 = (float)Math.sin((double)(var4 = (float)Math.toRadians((double)var2)));
        var2 = (float)Math.cos((double)var4);
        this.var_420[0] = var1[0] * var2 - var1[1] * var3;
        this.var_420[1] = var1[0] * var3 + var1[1] * var2;
    }

    public final void sub_82(float[] var1, float var2, float var3) {
        this.var_346 = var1;
        this.var_3db = var2;
        this.sub_2d(var_14f, this.var_3db + 90.0F);
        this.var_1cc[0] = this.var_420[0];
        this.var_1cc[1] = this.var_420[1];
        this.sub_2d(var_14f, this.var_3db + 45.0F);
        this.var_295[0] = this.var_420[0];
        this.var_295[1] = this.var_420[1];
        this.sub_2d(var_14f, this.var_3db - 45.0F);
        this.var_247[0] = this.var_420[0];
        this.var_247[1] = this.var_420[1];
        this.var_1cc[2] = -(this.var_1cc[0] * this.var_346[0] + this.var_1cc[1] * this.var_346[1]);
        this.var_247[2] = -(this.var_247[0] * this.var_346[0] + this.var_247[1] * this.var_346[1]);
        this.var_295[2] = -(this.var_295[0] * this.var_346[0] + this.var_295[1] * this.var_346[1]);
    }

    public final boolean sub_cd(float var1, float var2, float var3) {
        return this.var_1cc[0] * var1 + this.var_1cc[1] * var2 + this.var_1cc[2] > -var3;
    }

    public final boolean sub_e0(float var1, float var2, float var3) {
        boolean var4 = this.var_295[0] * var1 + this.var_295[1] * var2 + this.var_295[2] > -var3;
        boolean var5 = this.var_247[0] * var1 + this.var_247[1] * var2 + this.var_247[2] < var3;
        return var4 && var5;
    }

    public final float sub_123() {
        return this.var_346[0];
    }

    public final float sub_14b() {
        return this.var_346[1];
    }
}
