import javax.microedition.lcdui.Graphics;

public final class Class_5f3 extends Class_11b1 {
    private float var_94 = 0.0F;
    private float var_ee = 0.0F;
    private float var_123 = 0.0F;

    public Class_5f3(int var1, int var2, int var3) {
        super(20, var2, var3);
    }

    public final void sub_12() {
        for (int var1 = 0; var1 < this.var_12a; var1++) {
            this.var_8e[var1] = new int[4];
            this.var_dc[var1] = new float[2];
            this.sub_5f(var1);
        }
    }

    private void sub_5f(int var1) {
        var_239 = 50;
        this.var_dc[var1][0] = (float)this.var_1ee.nextInt(this.var_156);
        this.var_dc[var1][1] = (float)this.var_1ee.nextInt(this.var_1c3);
        this.var_8e[var1][0] = this.var_1ee.nextInt(var_239);
        this.var_8e[var1][1] = this.var_1ee.nextInt(var_296);
        this.var_8e[var1][2] = 100 - this.var_1ee.nextInt(200);
        this.var_8e[var1][3] = 4 + this.var_1ee.nextInt(4);
    }

    public final void sub_af(float var1, float var2, float var3) {
        this.sub_97();
        int var4 = (int)(var1 * 60.0F);
        if (var2 > 1.0F) {
            var2 = 1.0F;
        }

        this.var_94 = (this.var_94 + var2 / 3.0F) / 2.0F;
        this.var_123 = -(this.var_ee - var3) / var1;
        this.var_ee = var3;

        for (int var6 = 0; var6 < this.var_12a; var6++) {
            var3 = 180.0F * (this.var_dc[var6][0] - (float)this.var_156 / 2.0F) / (float)this.var_156;
            float var5 = this.var_dc[var6][1] - (float)(2 * this.var_1c3) / 5.0F;
            this.var_8e[var6][1] = (int)((float)this.var_8e[var6][1] + var2 * 10.0F);
            if (this.var_8e[var6][1] > 100) {
                this.var_8e[var6][1] = 100;
            }

            this.var_8e[var6][0] = this.var_8e[var6][0] + var4;
            this.var_dc[var6][0] = this.var_dc[var6][0] + var1 * (var2 * var3 * 2.0F * (float)this.var_156 + (float)(this.var_8e[var6][2] * 10)) / 250.0F;
            this.var_dc[var6][1] = this.var_dc[var6][1] + var1 * ((float)this.var_8e[var6][1] / 6.0F + 100.0F + var2 * var5 * 4.0F);
            if (this.var_dc[var6][1] > (float)this.var_1c3
                || this.var_dc[var6][0] > (float)this.var_156
                || this.var_dc[var6][1] < 0.0F
                || this.var_dc[var6][0] < 0.0F
                || this.var_8e[var6][0] > var_239) {
                this.sub_5f(var6);
            }
        }
    }

    public final void sub_c1(Graphics var1) {
        int var2 = var1.getColor();

        for (int var4 = 0; var4 < this.var_12a; var4++) {
            var1.setColor(9735575);
            float var3 = 180.0F * (this.var_dc[var4][0] - (float)this.var_156 / 2.0F) / (float)this.var_156;
            if (Class_2b1.sub_9db() == 0) {
                var1.drawLine(
                    (int)this.var_dc[var4][0],
                    (int)this.var_dc[var4][1],
                    (int)this.var_dc[var4][0]
                        + (int)((70.0F * this.var_123 + this.var_94 * 2.0F * var3 * (float)this.var_156 + (float)(this.var_8e[var4][2] * 20)) / 1000.0F),
                    (int)this.var_dc[var4][1] + this.var_8e[var4][3]
                );
                var1.setColor(8090979);
                var1.drawLine(
                    (int)this.var_dc[var4][0],
                    (int)this.var_dc[var4][1],
                    (int)this.var_dc[var4][0]
                        + (int)((70.0F * this.var_123 + this.var_94 * 2.0F * var3 * (float)this.var_156 + (float)(this.var_8e[var4][2] * 20)) / 1000.0F)
                        + 1,
                    (int)this.var_dc[var4][1] + this.var_8e[var4][3]
                );
            } else if (Class_2b1.sub_9db() == 1) {
                var1.drawLine(
                    var1.getClipWidth() - (int)this.var_dc[var4][1],
                    (int)this.var_dc[var4][0],
                    var1.getClipWidth() - ((int)this.var_dc[var4][1] + this.var_8e[var4][3]),
                    (int)this.var_dc[var4][0]
                        + (int)((70.0F * this.var_123 + this.var_94 * 2.0F * var3 * (float)this.var_156 + (float)(this.var_8e[var4][2] * 20)) / 1000.0F)
                );
                var1.setColor(8090979);
                var1.drawLine(
                    var1.getClipWidth() - (int)this.var_dc[var4][1],
                    (int)this.var_dc[var4][0],
                    var1.getClipWidth() - ((int)this.var_dc[var4][1] + this.var_8e[var4][3]),
                    (int)this.var_dc[var4][0]
                        + (int)((70.0F * this.var_123 + this.var_94 * 2.0F * var3 * (float)this.var_156 + (float)(this.var_8e[var4][2] * 20)) / 1000.0F)
                        + 1
                );
            } else {
                var1.drawLine(
                    (int)this.var_dc[var4][1],
                    var1.getClipHeight() - (int)this.var_dc[var4][0],
                    (int)this.var_dc[var4][1] + this.var_8e[var4][3],
                    var1.getClipHeight()
                        - (
                            (int)this.var_dc[var4][0]
                                + (int)((70.0F * this.var_123 + this.var_94 * 2.0F * var3 * (float)this.var_156 + (float)(this.var_8e[var4][2] * 20)) / 1000.0F)
                        )
                );
                var1.setColor(8090979);
                var1.drawLine(
                    (int)this.var_dc[var4][1],
                    var1.getClipHeight() - (int)this.var_dc[var4][0],
                    (int)this.var_dc[var4][1] + this.var_8e[var4][3],
                    var1.getClipHeight()
                        - (
                            (int)this.var_dc[var4][0]
                                + (int)((70.0F * this.var_123 + this.var_94 * 2.0F * var3 * (float)this.var_156 + (float)(this.var_8e[var4][2] * 20)) / 1000.0F)
                                + 1
                        )
                );
            }
        }

        var1.setColor(var2);
    }
}
