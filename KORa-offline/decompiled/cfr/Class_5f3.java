/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class Class_5f3
extends Class_11b1 {
    private float var_94 = 0.0f;
    private float var_ee = 0.0f;
    private float var_123 = 0.0f;

    public Class_5f3(int n, int n2, int n3) {
        super(20, n2, n3);
    }

    public final void sub_12() {
        for (int i = 0; i < this.var_12a; ++i) {
            this.var_8e[i] = new int[4];
            this.var_dc[i] = new float[2];
            this.sub_5f(i);
        }
    }

    private void sub_5f(int n) {
        var_239 = 50;
        this.var_dc[n][0] = this.var_1ee.nextInt(this.var_156);
        this.var_dc[n][1] = this.var_1ee.nextInt(this.var_1c3);
        this.var_8e[n][0] = this.var_1ee.nextInt(var_239);
        this.var_8e[n][1] = this.var_1ee.nextInt(var_296);
        this.var_8e[n][2] = 100 - this.var_1ee.nextInt(200);
        this.var_8e[n][3] = 4 + this.var_1ee.nextInt(4);
    }

    public final void sub_af(float f, float f2, float f3) {
        this.sub_97();
        int n = (int)(f * 60.0f);
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        this.var_94 = (this.var_94 + f2 / 3.0f) / 2.0f;
        this.var_123 = -(this.var_ee - f3) / f;
        this.var_ee = f3;
        for (int i = 0; i < this.var_12a; ++i) {
            f3 = 180.0f * (this.var_dc[i][0] - (float)this.var_156 / 2.0f) / (float)this.var_156;
            float f4 = this.var_dc[i][1] - (float)(2 * this.var_1c3) / 5.0f;
            int[] nArray = this.var_8e[i];
            nArray[1] = (int)((float)nArray[1] + f2 * 10.0f);
            if (this.var_8e[i][1] > 100) {
                this.var_8e[i][1] = 100;
            }
            int[] nArray2 = this.var_8e[i];
            nArray2[0] = nArray2[0] + n;
            float[] fArray = this.var_dc[i];
            fArray[0] = fArray[0] + f * (f2 * f3 * 2.0f * (float)this.var_156 + (float)(this.var_8e[i][2] * 10)) / 250.0f;
            float[] fArray2 = this.var_dc[i];
            fArray2[1] = fArray2[1] + f * ((float)this.var_8e[i][1] / 6.0f + 100.0f + f2 * f4 * 4.0f);
            if (!(this.var_dc[i][1] > (float)this.var_1c3 || this.var_dc[i][0] > (float)this.var_156 || this.var_dc[i][1] < 0.0f || this.var_dc[i][0] < 0.0f) && this.var_8e[i][0] <= var_239) continue;
            this.sub_5f(i);
        }
    }

    public final void sub_c1(Graphics graphics) {
        int n = graphics.getColor();
        for (int i = 0; i < this.var_12a; ++i) {
            graphics.setColor(9735575);
            float f = 180.0f * (this.var_dc[i][0] - (float)this.var_156 / 2.0f) / (float)this.var_156;
            if (Class_2b1.sub_9db() == 0) {
                graphics.drawLine((int)this.var_dc[i][0], (int)this.var_dc[i][1], (int)this.var_dc[i][0] + (int)((70.0f * this.var_123 + this.var_94 * 2.0f * f * (float)this.var_156 + (float)(this.var_8e[i][2] * 20)) / 1000.0f), (int)this.var_dc[i][1] + this.var_8e[i][3]);
                graphics.setColor(8090979);
                graphics.drawLine((int)this.var_dc[i][0], (int)this.var_dc[i][1], (int)this.var_dc[i][0] + (int)((70.0f * this.var_123 + this.var_94 * 2.0f * f * (float)this.var_156 + (float)(this.var_8e[i][2] * 20)) / 1000.0f) + 1, (int)this.var_dc[i][1] + this.var_8e[i][3]);
                continue;
            }
            if (Class_2b1.sub_9db() == 1) {
                graphics.drawLine(graphics.getClipWidth() - (int)this.var_dc[i][1], (int)this.var_dc[i][0], graphics.getClipWidth() - ((int)this.var_dc[i][1] + this.var_8e[i][3]), (int)this.var_dc[i][0] + (int)((70.0f * this.var_123 + this.var_94 * 2.0f * f * (float)this.var_156 + (float)(this.var_8e[i][2] * 20)) / 1000.0f));
                graphics.setColor(8090979);
                graphics.drawLine(graphics.getClipWidth() - (int)this.var_dc[i][1], (int)this.var_dc[i][0], graphics.getClipWidth() - ((int)this.var_dc[i][1] + this.var_8e[i][3]), (int)this.var_dc[i][0] + (int)((70.0f * this.var_123 + this.var_94 * 2.0f * f * (float)this.var_156 + (float)(this.var_8e[i][2] * 20)) / 1000.0f) + 1);
                continue;
            }
            graphics.drawLine((int)this.var_dc[i][1], graphics.getClipHeight() - (int)this.var_dc[i][0], (int)this.var_dc[i][1] + this.var_8e[i][3], graphics.getClipHeight() - ((int)this.var_dc[i][0] + (int)((70.0f * this.var_123 + this.var_94 * 2.0f * f * (float)this.var_156 + (float)(this.var_8e[i][2] * 20)) / 1000.0f)));
            graphics.setColor(8090979);
            graphics.drawLine((int)this.var_dc[i][1], graphics.getClipHeight() - (int)this.var_dc[i][0], (int)this.var_dc[i][1] + this.var_8e[i][3], graphics.getClipHeight() - ((int)this.var_dc[i][0] + (int)((70.0f * this.var_123 + this.var_94 * 2.0f * f * (float)this.var_156 + (float)(this.var_8e[i][2] * 20)) / 1000.0f) + 1));
        }
        graphics.setColor(n);
    }
}

