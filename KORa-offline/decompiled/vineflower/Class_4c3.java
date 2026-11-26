import java.io.IOException;
import java.io.InputStream;
import javax.microedition.m3g.Appearance;
import javax.microedition.m3g.CompositingMode;
import javax.microedition.m3g.Mesh;
import javax.microedition.m3g.PolygonMode;
import javax.microedition.m3g.Texture2D;
import javax.microedition.m3g.TriangleStripArray;
import javax.microedition.m3g.VertexArray;
import javax.microedition.m3g.VertexBuffer;

public class Class_4c3 extends Class_2e4 {
    private float var_1b;
    private float var_3e;
    public static boolean var_8f = false;
    private Texture2D var_cd = null;
    private Texture2D var_e7 = null;
    private boolean var_12f = false;

    public Class_4c3(Class_d5e var1, String var2, String var3) {
        this(var2, sub_4f(var1, var3, Class_2b1.var_147, false, true), false);
    }

    public Class_4c3(Class_d5e var1, String var2, String var3, int var4, boolean var5) {
        this(var2, sub_34(var1, var3, var4, var5), false);
    }

    public Class_4c3(Class_d5e var1, String var2, String var3, int var4, boolean var5, boolean var6) {
        this(
            var2,
            var2.indexOf("za") < 0 && var2.indexOf("zc") < 0 && var2.indexOf("zc") < 0 && var2.compareTo("/models/ps") != 0 && var2.compareTo("/models/z") != 0
                ? sub_34(var1, var3, var4, var5)
                : sub_73(var1, var3, var5, Class_2b1.var_1e9, 162),
            var6
        );
    }

    public Class_4c3(Class_d5e var1, String var2, String var3, int var4, boolean var5, boolean var6, String var7) {
        boolean var8 = Class_2b1.var_1e9;
        Appearance var9 = new Appearance();
        PolygonMode var10;
        (var10 = new PolygonMode()).setLocalCameraLightingEnable(false);
        var10.setShading(165);
        var10.setTwoSidedLightingEnable(false);
        var10.setCulling(160);
        var10.setPerspectiveCorrectionEnable(Class_2b1.var_189);
        var9.setPolygonMode(var10);
        var9.setTexture(0, var1.sub_1b5(var3, var5, var7, this));
        CompositingMode var11 = new CompositingMode();
        if (Class_2b1.sub_883() && var5) {
            var11.setBlending(64);
        }

        if (!var8) {
            var11.setDepthWriteEnable(false);
            var11.setDepthTestEnable(false);
        } else {
            var11.setDepthWriteEnable(true);
            var11.setDepthTestEnable(true);
        }

        var9.setCompositingMode(var11);
        this.sub_162(var2, var9, var6);
    }

    public final void sub_29(Texture2D var1) {
        this.var_cd = var1;
    }

    public final void sub_4f(Texture2D var1) {
        this.var_e7 = var1;
    }

    public final void sub_c3() {
        if (this.var_cd != null && !this.var_12f) {
            this.var_ef.getAppearance(0).setTexture(0, this.var_cd);
            this.var_12f = true;
        }
    }

    public final void sub_eb() {
        if (this.var_e7 != null && this.var_12f) {
            this.var_ef.getAppearance(0).setTexture(0, this.var_e7);
            this.var_12f = false;
        }
    }

    private Class_4c3(String var1, Appearance var2, boolean var3) {
        this.sub_162(var1, var2, var3);
    }

    private byte[] sub_14e(String var1, byte[] var2) {
        try {
            InputStream var8;
            Class_6fa.sub_5e(var8 = Class_869.sub_2a(var1));
            Class_6fa.sub_5e(var8);
            Class_6fa.sub_5e(var8);
            Float.valueOf(Class_6fa.sub_5e(var8));
            Class_6fa.sub_5e(var8);
            Float.valueOf(Class_6fa.sub_5e(var8));
            Class_6fa.sub_5e(var8);
            this.var_1b = Float.valueOf(Class_6fa.sub_5e(var8));
            Class_6fa.sub_5e(var8);
            this.var_3e = Float.valueOf(Class_6fa.sub_5e(var8));
            short var3 = (short)Class_6fa.sub_8a(var8);

            for (int var6 = 0; var6 < var3; var6++) {
                Class_6fa.sub_8a(var8);
                Class_6fa.sub_8a(var8);
                Class_6fa.sub_8a(var8);
                byte var4 = (byte)Class_6fa.sub_8a(var8);
                byte var5 = (byte)Class_6fa.sub_8a(var8);
                var2[var6 << 1] = var4;
                var2[(var6 << 1) + 1] = var5;
            }

            var8.close();
            return var2;
        } catch (IOException var7) {
            System.out.println(var7.getMessage());
            return null;
        }
    }

    private void sub_162(String var1, Appearance var2, boolean var3) {
        try {
            InputStream var4;
            Class_6fa.sub_5e(var4 = Class_869.sub_2a(var1));
            Class_6fa.sub_5e(var4);
            Class_6fa.sub_5e(var4);
            float var5 = Float.valueOf(Class_6fa.sub_5e(var4));
            Class_6fa.sub_5e(var4);
            float var6 = Float.valueOf(Class_6fa.sub_5e(var4));
            Class_6fa.sub_5e(var4);
            float var7 = Float.valueOf(Class_6fa.sub_5e(var4));
            Class_6fa.sub_5e(var4);
            float var8 = Float.valueOf(Class_6fa.sub_5e(var4));
            short var9;
            byte[] var10 = new byte[(var9 = (short)Class_6fa.sub_8a(var4)) * 3];
            byte[] var11 = new byte[var9 << 1];

            for (int var12 = 0; var12 < var9; var12++) {
                var10[var12 * 3] = (byte)Class_6fa.sub_8a(var4);
                var10[var12 * 3 + 1] = (byte)Class_6fa.sub_8a(var4);
                var10[var12 * 3 + 2] = (byte)Class_6fa.sub_8a(var4);
                var11[var12 << 1] = (byte)Class_6fa.sub_8a(var4);
                var11[(var12 << 1) + 1] = (byte)Class_6fa.sub_8a(var4);
            }

            short var30;
            int[] var13 = new int[var30 = (short)Class_6fa.sub_8a(var4)];

            for (int var14 = 0; var14 < var30; var14++) {
                var13[var14] = Class_6fa.sub_8a(var4);
            }

            int var32 = Class_6fa.sub_8a(var4) << 8;
            int var33;
            int[] var31 = new int[var33 = Class_6fa.sub_8a(var4) + var32];

            for (int var15 = 0; var15 < var33; var15++) {
                var31[var15] = Class_6fa.sub_8a(var4);
            }

            var4.close();
            VertexArray var34;
            (var34 = new VertexArray(var9, 2, 1)).set(0, var9, var11);
            if (Class_410.var_ab4 <= 1 || Class_2b1.sub_5b3() < 2 && Class_2b1.sub_5d5() < 2) {
                var_8f = false;
            }

            VertexArray var23 = null;
            if (var_8f) {
                (var23 = new VertexArray(var9, 2, 1)).set(0, var9, this.sub_14e(var1 + "_r", var11));
            }

            VertexBuffer var29 = new VertexBuffer();
            float[] var26 = new float[]{128.0F * var7 + var8, 128.0F * var7 + var8};
            float[] var24 = new float[]{128.0F * var5 + var6, 128.0F * var5 + var6, 128.0F * var5 + var6};
            var29.setTexCoords(0, var34, var7, var26);
            byte var25 = (byte)((int)(var24[2] / var5));
            if (var3) {
                for (int var27 = 0; var27 < var9; var27++) {
                    var10[var27 * 3 + 2] = (byte)(var10[var27 * 3 + 2] + var25);
                    float var20;
                    if ((var20 = (float)var10[var27 * 3 + 2] * var5) > -0.05F && var20 < 0.05F) {
                        var10[var27 * 3 + 2] = 0;
                    }
                }

                var24[2] = 0.0F;
            }

            VertexArray var28;
            (var28 = new VertexArray(var9, 3, 1)).set(0, var9, var10);
            var29.setPositions(var28, var5, var24);
            TriangleStripArray var21 = new TriangleStripArray(var31, var13);
            this.var_ef = new Mesh(var29, var21, null);
            var2.setMaterial(null);
            if (var_8f) {
                float[] var22 = new float[]{128.0F * this.var_1b + this.var_3e, 128.0F * this.var_1b + this.var_3e};
                var29.setTexCoords(1, var23, this.var_1b, var22);
                this.var_12e = Class_670.var_15b.sub_18d("/tex/r.png", false);
                var2.setTexture(1, this.var_12e);
            }

            var_8f = false;
            this.var_ef.setAppearance(0, var2);
            if (var1.indexOf("rally") > 0) {
                this.sub_140(0.96F, 0.96F, 0.9F);
                return;
            } else if (var1.indexOf("fashion") > 0) {
                this.sub_140(0.95F, 0.95F, 0.95F);
                return;
            } else {
                if (var1.indexOf("cool") > 0) {
                    this.sub_140(0.86F, 0.86F, 0.86F);
                } else if (var1.indexOf("suv") > 0) {
                    this.sub_140(0.95F, 0.95F, 0.95F);
                    return;
                }

                return;
            }
        } catch (IOException var18) {
            var18.printStackTrace();
        } finally {
            var_8f = false;
        }
    }
}
