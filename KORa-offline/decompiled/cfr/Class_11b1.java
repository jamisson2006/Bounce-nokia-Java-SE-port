/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;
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
    protected Random var_1ee = new Random();
    public static int var_239 = 200;
    public static int var_296 = 100;
    private float var_2d5 = 0.0f;
    private float var_2f6 = 0.0f;
    private int var_32b = 0;

    public Class_11b1(int n, int n2, int n3) {
        this.var_12a = n2 * n3 * n / 30000;
        this.var_8e = new int[this.var_12a][];
        this.var_dc = new float[this.var_12a][];
        this.var_156 = n2;
        this.var_1c3 = n3;
        this.sub_12();
    }

    public Class_11b1(String string, int n, int n2, int n3) {
        this(20, n2, n3);
        if (var_82 == null) {
            var_82 = new Image[3];
            for (n = 0; n < 3; ++n) {
                Class_11b1.var_82[n] = Image.createImage((InputStream)Class_869.sub_2a(string + n + ".png"));
            }
        }
    }

    public void sub_12() {
        for (int i = 0; i < this.var_12a; ++i) {
            this.var_8e[i] = new int[4];
            this.var_dc[i] = new float[2];
            this.sub_3f(i);
        }
    }

    private void sub_3f(int n) {
        this.var_dc[n][0] = this.var_1ee.nextInt(this.var_156);
        this.var_dc[n][1] = this.var_1ee.nextInt(this.var_1c3 / 2);
        this.var_8e[n][0] = this.var_1ee.nextInt(var_239);
        this.var_8e[n][1] = this.var_1ee.nextInt(var_296);
        this.var_8e[n][2] = 100 - this.var_1ee.nextInt(200);
        this.var_8e[n][3] = Class_410.var_aa9 / 2 + this.var_1ee.nextInt(Class_410.var_aa9 / 2) - 30;
    }

    protected final void sub_97() {
        if (Class_2b1.sub_9db() != this.var_32b) {
            if (Class_2b1.sub_9db() % 2 != this.var_32b % 2) {
                int n = this.var_156;
                this.var_156 = this.var_1c3;
                this.var_1c3 = n;
            }
            this.var_32b = Class_2b1.sub_9db();
        }
    }

    public void sub_af(float f, float f2, float f3) {
        this.sub_97();
        int n = (int)(f * 60.0f);
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        this.var_2d5 = (this.var_2d5 + f2 / 3.0f) / 2.0f;
        float f4 = f3 - this.var_2f6;
        this.var_2f6 = f3;
        for (int i = 0; i < this.var_12a; ++i) {
            f3 = this.var_dc[i][0] - (float)this.var_156 / 2.0f;
            float f5 = this.var_dc[i][1] - (float)(2 * this.var_1c3) / 5.0f;
            int[] nArray = this.var_8e[i];
            nArray[1] = (int)((float)nArray[1] + f2 * 10.0f);
            if (this.var_8e[i][1] > 100) {
                this.var_8e[i][1] = 100;
            }
            int[] nArray2 = this.var_8e[i];
            nArray2[0] = nArray2[0] + n;
            float[] fArray = this.var_dc[i];
            fArray[0] = fArray[0] + (f * (f2 * f3 * 2.0f * (float)this.var_156 + (float)(this.var_8e[i][2] * 10)) / 250.0f + (float)((int)(5.0f * this.var_2d5 * f4)));
            float[] fArray2 = this.var_dc[i];
            fArray2[1] = fArray2[1] + f * ((float)this.var_8e[i][1] / 6.0f + 50.0f + f2 * f5 * 3.0f);
            if (!(this.var_dc[i][1] > (float)this.var_1c3 || this.var_dc[i][0] > (float)this.var_156 || this.var_dc[i][1] < 0.0f || this.var_dc[i][0] < 0.0f) && !(this.var_dc[i][1] > (float)this.var_8e[i][3])) continue;
            this.sub_3f(i);
        }
    }

    private static int sub_e7(int n) {
        return n / (var_296 / 3 + 1);
    }

    public void sub_c1(Graphics graphics) {
        for (int i = 0; i < this.var_12a; ++i) {
            if (Class_2b1.sub_9db() == 0) {
                graphics.drawImage(var_82[Class_11b1.sub_e7(this.var_8e[i][1])], (int)this.var_dc[i][0], (int)this.var_dc[i][1], 20);
                continue;
            }
            if (Class_2b1.sub_9db() == 1) {
                graphics.drawImage(var_82[Class_11b1.sub_e7(this.var_8e[i][1])], graphics.getClipWidth() - (int)this.var_dc[i][1], (int)this.var_dc[i][0], 20);
                continue;
            }
            if (Class_2b1.sub_9db() != 3) continue;
            graphics.drawImage(var_82[Class_11b1.sub_e7(this.var_8e[i][1])], (int)this.var_dc[i][1], graphics.getClipHeight() - (int)this.var_dc[i][0], 20);
        }
    }
}

