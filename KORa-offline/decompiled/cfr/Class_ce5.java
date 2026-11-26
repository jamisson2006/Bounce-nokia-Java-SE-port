/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class Class_ce5 {
    private int[] var_2b = null;
    private int[] var_a4 = null;
    private float[] var_b3 = null;
    private int[] var_f8 = null;
    private int[] var_13c = null;
    private float[] var_16c = null;
    private int[] var_1b5 = null;
    private float var_210 = 0.0f;

    public Class_ce5() {
        int n = (int)((float)(Class_410.var_a97 * Class_410.var_aa9) * 0.001f);
        this.var_2b = new int[n];
        this.var_a4 = new int[n];
        this.var_b3 = new float[n];
        this.var_f8 = new int[n];
        this.var_13c = new int[n];
        this.var_16c = new float[n];
        this.var_1b5 = new int[n];
        for (int i = 0; i < n; ++i) {
            this.var_2b[i] = KORa.var_38f.nextInt(Class_410.var_a97);
            this.var_a4[i] = KORa.var_38f.nextInt(Class_410.var_aa9);
            this.var_b3[i] = KORa.var_38f.nextFloat() * 255.0f;
            this.var_f8[i] = KORa.var_38f.nextInt(18) / 17;
            this.var_13c[i] = KORa.var_38f.nextInt(18 - this.var_f8[i]) / 17;
        }
    }

    public final void sub_49(Graphics graphics) {
        graphics.setColor(0);
        graphics.fillRect(graphics.getClipX(), graphics.getClipY(), graphics.getClipWidth(), graphics.getClipHeight());
        for (int i = 0; i < this.var_b3.length; ++i) {
            int n = (int)((float)this.var_2b[i] + this.var_210 * ((float)this.var_2b[i] - (float)Class_410.var_a97 / 2.0f));
            int n2 = (int)((float)this.var_a4[i] + this.var_210 * ((float)this.var_a4[i] - (float)Class_410.var_aa9 / 2.0f));
            graphics.setColor((int)this.var_b3[i], (int)this.var_b3[i], (int)this.var_b3[i] > 80 ? (int)this.var_b3[i] - 80 : 0);
            graphics.drawRect(n, n2, this.var_f8[i], this.var_13c[i]);
        }
    }

    public final void sub_6e(float f, float f2) {
        this.var_210 = f2 - 0.4f;
        int n = 0;
        while (n < this.var_b3.length) {
            if (this.var_16c[n] <= 0.0f) {
                int n2;
                this.var_1b5[n] = n2 = 10 - KORa.var_38f.nextInt(22);
                this.var_16c[n] = (0.2f + KORa.var_38f.nextFloat()) / 2.0f;
            }
            int n3 = n;
            this.var_b3[n3] = this.var_b3[n3] + 20.0f * f * (float)this.var_1b5[n];
            if (this.var_b3[n] > 255.0f) {
                this.var_b3[n] = 255.0f;
            }
            if (this.var_b3[n] < 0.0f) {
                this.var_b3[n] = 0.0f;
            }
            int n4 = n++;
            this.var_16c[n4] = this.var_16c[n4] - f;
        }
    }
}

