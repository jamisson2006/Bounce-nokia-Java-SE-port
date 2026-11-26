import javax.microedition.lcdui.Graphics;

public final class Class_ce5 {
    private int[] var_2b = null;
    private int[] var_a4 = null;
    private float[] var_b3 = null;
    private int[] var_f8 = null;
    private int[] var_13c = null;
    private float[] var_16c = null;
    private int[] var_1b5 = null;
    private float var_210 = 0.0F;

    public Class_ce5() {
        int var1 = (int)((float)(Class_410.var_a97 * Class_410.var_aa9) * 0.001F);
        this.var_2b = new int[var1];
        this.var_a4 = new int[var1];
        this.var_b3 = new float[var1];
        this.var_f8 = new int[var1];
        this.var_13c = new int[var1];
        this.var_16c = new float[var1];
        this.var_1b5 = new int[var1];

        for (int var2 = 0; var2 < var1; var2++) {
            this.var_2b[var2] = KORa.var_38f.nextInt(Class_410.var_a97);
            this.var_a4[var2] = KORa.var_38f.nextInt(Class_410.var_aa9);
            this.var_b3[var2] = KORa.var_38f.nextFloat() * 255.0F;
            this.var_f8[var2] = KORa.var_38f.nextInt(18) / 17;
            this.var_13c[var2] = KORa.var_38f.nextInt(18 - this.var_f8[var2]) / 17;
        }
    }

    public final void sub_49(Graphics var1) {
        var1.setColor(0);
        var1.fillRect(var1.getClipX(), var1.getClipY(), var1.getClipWidth(), var1.getClipHeight());

        for (int var4 = 0; var4 < this.var_b3.length; var4++) {
            int var2 = (int)((float)this.var_2b[var4] + this.var_210 * ((float)this.var_2b[var4] - (float)Class_410.var_a97 / 2.0F));
            int var3 = (int)((float)this.var_a4[var4] + this.var_210 * ((float)this.var_a4[var4] - (float)Class_410.var_aa9 / 2.0F));
            var1.setColor((int)this.var_b3[var4], (int)this.var_b3[var4], (int)this.var_b3[var4] > 80 ? (int)this.var_b3[var4] - 80 : 0);
            var1.drawRect(var2, var3, this.var_f8[var4], this.var_13c[var4]);
        }
    }

    public final void sub_6e(float var1, float var2) {
        this.var_210 = var2 - 0.4F;

        for (int var4 = 0; var4 < this.var_b3.length; var4++) {
            if (this.var_16c[var4] <= 0.0F) {
                int var3 = 10 - KORa.var_38f.nextInt(22);
                this.var_1b5[var4] = var3;
                this.var_16c[var4] = (0.2F + KORa.var_38f.nextFloat()) / 2.0F;
            }

            this.var_b3[var4] = this.var_b3[var4] + 20.0F * var1 * (float)this.var_1b5[var4];
            if (this.var_b3[var4] > 255.0F) {
                this.var_b3[var4] = 255.0F;
            }

            if (this.var_b3[var4] < 0.0F) {
                this.var_b3[var4] = 0.0F;
            }

            this.var_16c[var4] = this.var_16c[var4] - var1;
        }
    }
}
