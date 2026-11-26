import java.util.Random;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class Class_11b1 {
    private static Image[] var_82 = null;
    protected int[][] var_8e = null;
    protected float[][] var_dc = null;
    protected int var_12a = 0;
    protected int var_156 = 0;
    protected int var_1c3 = 0;
    protected Random var_1ee = null;
    public static int var_239 = 200;
    public static int var_296 = 100;
    private float var_2d5 = 0.0F;
    private float var_2f6 = 0.0F;
    private int var_32b = 0;

    public Class_11b1(int var1, int var2, int var3) {
        this.var_1ee = new Random();
        this.var_12a = var2 * var3 * var1 / 30000;
        this.var_8e = new int[this.var_12a][];
        this.var_dc = new float[this.var_12a][];
        this.var_156 = var2;
        this.var_1c3 = var3;
        this.sub_12();
    }

    public Class_11b1(String var1, int var2, int var3, int var4) {
        this(20, var3, var4);
        if (var_82 == null) {
            var_82 = new Image[3];

            for (int var5 = 0; var5 < 3; var5++) {
                var_82[var5] = Image.createImage(Class_869.sub_2a(var1 + var5 + ".png"));
            }
        }
    }

    public void sub_12() {
        for (int var1 = 0; var1 < this.var_12a; var1++) {
            this.var_8e[var1] = new int[4];
            this.var_dc[var1] = new float[2];
            this.sub_3f(var1);
        }
    }

    private void sub_3f(int var1) {
        this.var_dc[var1][0] = (float)this.var_1ee.nextInt(this.var_156);
        this.var_dc[var1][1] = (float)this.var_1ee.nextInt(this.var_1c3 / 2);
        this.var_8e[var1][0] = this.var_1ee.nextInt(var_239);
        this.var_8e[var1][1] = this.var_1ee.nextInt(var_296);
        this.var_8e[var1][2] = 100 - this.var_1ee.nextInt(200);
        this.var_8e[var1][3] = Class_410.var_aa9 / 2 + this.var_1ee.nextInt(Class_410.var_aa9 / 2) - 30;
    }

    protected final void sub_97() {
        if (Class_2b1.sub_9db() != this.var_32b) {
            if (Class_2b1.sub_9db() % 2 != this.var_32b % 2) {
                int var1 = this.var_156;
                this.var_156 = this.var_1c3;
                this.var_1c3 = var1;
            }

            this.var_32b = Class_2b1.sub_9db();
        }
    }

    public void sub_af(float var1, float var2, float var3) {
        this.sub_97();
        int var4 = (int)(var1 * 60.0F);
        if (var2 > 1.0F) {
            var2 = 1.0F;
        }

        this.var_2d5 = (this.var_2d5 + var2 / 3.0F) / 2.0F;
        float var5 = var3 - this.var_2f6;
        this.var_2f6 = var3;

        for (int var7 = 0; var7 < this.var_12a; var7++) {
            var3 = this.var_dc[var7][0] - (float)this.var_156 / 2.0F;
            float var6 = this.var_dc[var7][1] - (float)(2 * this.var_1c3) / 5.0F;
            this.var_8e[var7][1] = (int)((float)this.var_8e[var7][1] + var2 * 10.0F);
            if (this.var_8e[var7][1] > 100) {
                this.var_8e[var7][1] = 100;
            }

            this.var_8e[var7][0] = this.var_8e[var7][0] + var4;
            this.var_dc[var7][0] = this.var_dc[var7][0]
                + var1 * (var2 * var3 * 2.0F * (float)this.var_156 + (float)(this.var_8e[var7][2] * 10)) / 250.0F
                + (float)((int)(5.0F * this.var_2d5 * var5));
            this.var_dc[var7][1] = this.var_dc[var7][1] + var1 * ((float)this.var_8e[var7][1] / 6.0F + 50.0F + var2 * var6 * 3.0F);
            if (this.var_dc[var7][1] > (float)this.var_1c3
                || this.var_dc[var7][0] > (float)this.var_156
                || this.var_dc[var7][1] < 0.0F
                || this.var_dc[var7][0] < 0.0F
                || this.var_dc[var7][1] > (float)this.var_8e[var7][3]) {
                this.sub_3f(var7);
            }
        }
    }

    private static int sub_e7(int var0) {
        return var0 / (var_296 / 3 + 1);
    }

    public void sub_c1(Graphics var1) {
        for (int var2 = 0; var2 < this.var_12a; var2++) {
            if (Class_2b1.sub_9db() == 0) {
                var1.drawImage(var_82[sub_e7(this.var_8e[var2][1])], (int)this.var_dc[var2][0], (int)this.var_dc[var2][1], 20);
            } else if (Class_2b1.sub_9db() == 1) {
                var1.drawImage(var_82[sub_e7(this.var_8e[var2][1])], var1.getClipWidth() - (int)this.var_dc[var2][1], (int)this.var_dc[var2][0], 20);
            } else if (Class_2b1.sub_9db() == 3) {
                var1.drawImage(var_82[sub_e7(this.var_8e[var2][1])], (int)this.var_dc[var2][1], var1.getClipHeight() - (int)this.var_dc[var2][0], 20);
            }
        }
    }
}
