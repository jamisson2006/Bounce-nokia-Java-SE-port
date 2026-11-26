/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.m3g.Appearance;
import javax.microedition.m3g.CompositingMode;
import javax.microedition.m3g.IndexBuffer;
import javax.microedition.m3g.Mesh;
import javax.microedition.m3g.PolygonMode;
import javax.microedition.m3g.Texture2D;
import javax.microedition.m3g.TriangleStripArray;
import javax.microedition.m3g.VertexArray;
import javax.microedition.m3g.VertexBuffer;

public class Class_4c3
extends Class_2e4 {
    private float var_1b;
    private float var_3e;
    public static boolean var_8f = false;
    private Texture2D var_cd = null;
    private Texture2D var_e7 = null;
    private boolean var_12f = false;

    public Class_4c3(Class_d5e class_d5e, String string, String string2) {
        this(string, Class_4c3.sub_4f(class_d5e, string2, Class_2b1.var_147, false, true), false);
    }

    public Class_4c3(Class_d5e class_d5e, String string, String string2, int n, boolean bl) {
        this(string, Class_4c3.sub_34(class_d5e, string2, n, bl), false);
    }

    public Class_4c3(Class_d5e class_d5e, String string, String string2, int n, boolean bl, boolean bl2) {
        this(string, string.indexOf("za") >= 0 || string.indexOf("zc") >= 0 || string.indexOf("zc") >= 0 || string.compareTo("/models/ps") == 0 || string.compareTo("/models/z") == 0 ? Class_4c3.sub_73(class_d5e, string2, bl, Class_2b1.var_1e9, 162) : Class_4c3.sub_34(class_d5e, string2, n, bl), bl2);
    }

    public Class_4c3(Class_d5e object, String string, String object2, int n, boolean bl, boolean bl2, String string2) {
        String string3 = object2;
        object2 = object;
        object = this;
        boolean bl3 = Class_2b1.var_1e9;
        Appearance appearance = new Appearance();
        PolygonMode polygonMode = new PolygonMode();
        polygonMode.setLocalCameraLightingEnable(false);
        polygonMode.setShading(165);
        polygonMode.setTwoSidedLightingEnable(false);
        polygonMode.setCulling(160);
        polygonMode.setPerspectiveCorrectionEnable(Class_2b1.var_189);
        appearance.setPolygonMode(polygonMode);
        appearance.setTexture(0, ((Class_d5e)object2).sub_1b5(string3, bl, string2, (Class_4c3)object));
        object = new CompositingMode();
        if (Class_2b1.sub_883() && bl) {
            object.setBlending(64);
        }
        if (!bl3) {
            object.setDepthWriteEnable(false);
            object.setDepthTestEnable(false);
        } else {
            object.setDepthWriteEnable(true);
            object.setDepthTestEnable(true);
        }
        appearance.setCompositingMode((CompositingMode)object);
        object = appearance;
        this.sub_162(string, (Appearance)object, bl2);
    }

    public final void sub_29(Texture2D texture2D) {
        this.var_cd = texture2D;
    }

    public final void sub_4f(Texture2D texture2D) {
        this.var_e7 = texture2D;
    }

    public final void sub_c3() {
        if (this.var_cd == null || this.var_12f) {
            return;
        }
        this.var_ef.getAppearance(0).setTexture(0, this.var_cd);
        this.var_12f = true;
    }

    public final void sub_eb() {
        if (this.var_e7 == null || !this.var_12f) {
            return;
        }
        this.var_ef.getAppearance(0).setTexture(0, this.var_e7);
        this.var_12f = false;
    }

    private Class_4c3(String string, Appearance appearance, boolean bl) {
        this.sub_162(string, appearance, bl);
    }

    private byte[] sub_14e(String object, byte[] byArray) {
        try {
            object = Class_869.sub_2a((String)object);
            Class_6fa.sub_5e((InputStream)object);
            Class_6fa.sub_5e((InputStream)object);
            Class_6fa.sub_5e((InputStream)object);
            Float.valueOf(Class_6fa.sub_5e((InputStream)object)).floatValue();
            Class_6fa.sub_5e((InputStream)object);
            Float.valueOf(Class_6fa.sub_5e((InputStream)object)).floatValue();
            Class_6fa.sub_5e((InputStream)object);
            this.var_1b = Float.valueOf(Class_6fa.sub_5e((InputStream)object)).floatValue();
            Class_6fa.sub_5e((InputStream)object);
            this.var_3e = Float.valueOf(Class_6fa.sub_5e((InputStream)object)).floatValue();
            int n = Class_6fa.sub_8a((InputStream)object);
            for (int i = 0; i < n; ++i) {
                Class_6fa.sub_8a((InputStream)object);
                Class_6fa.sub_8a((InputStream)object);
                Class_6fa.sub_8a((InputStream)object);
                byte by = (byte)Class_6fa.sub_8a((InputStream)object);
                byte by2 = (byte)Class_6fa.sub_8a((InputStream)object);
                byArray[i << 1] = by;
                byArray[(i << 1) + 1] = by2;
            }
            ((InputStream)object).close();
            return byArray;
        }
        catch (IOException iOException) {
            System.out.println(iOException.getMessage());
            return null;
        }
    }

    private void sub_162(String string, Appearance appearance, boolean bl) {
        try {
            int n;
            int n2;
            InputStream inputStream = Class_869.sub_2a(string);
            Class_6fa.sub_5e(inputStream);
            Class_6fa.sub_5e(inputStream);
            Class_6fa.sub_5e(inputStream);
            float f = Float.valueOf(Class_6fa.sub_5e(inputStream)).floatValue();
            Class_6fa.sub_5e(inputStream);
            float f2 = Float.valueOf(Class_6fa.sub_5e(inputStream)).floatValue();
            Class_6fa.sub_5e(inputStream);
            float f3 = Float.valueOf(Class_6fa.sub_5e(inputStream)).floatValue();
            Class_6fa.sub_5e(inputStream);
            float f4 = Float.valueOf(Class_6fa.sub_5e(inputStream)).floatValue();
            int n3 = Class_6fa.sub_8a(inputStream);
            byte[] byArray = new byte[n3 * 3];
            Object object = new byte[n3 << 1];
            for (n2 = 0; n2 < n3; ++n2) {
                byArray[n2 * 3] = (byte)Class_6fa.sub_8a(inputStream);
                byArray[n2 * 3 + 1] = (byte)Class_6fa.sub_8a(inputStream);
                byArray[n2 * 3 + 2] = (byte)Class_6fa.sub_8a(inputStream);
                object[n2 << 1] = (byte)Class_6fa.sub_8a(inputStream);
                object[(n2 << 1) + 1] = (byte)Class_6fa.sub_8a(inputStream);
            }
            n2 = Class_6fa.sub_8a(inputStream);
            int[] nArray = new int[n2];
            for (n = 0; n < n2; ++n) {
                nArray[n] = Class_6fa.sub_8a(inputStream);
            }
            n = Class_6fa.sub_8a(inputStream);
            n <<= 8;
            n = Class_6fa.sub_8a(inputStream) + n;
            int[] nArray2 = new int[n];
            for (int i = 0; i < n; ++i) {
                nArray2[i] = Class_6fa.sub_8a(inputStream);
            }
            inputStream.close();
            VertexArray vertexArray = new VertexArray(n3, 2, 1);
            vertexArray.set(0, n3, object);
            if (Class_410.var_ab4 <= 1 || Class_2b1.sub_5b3() < 2 && Class_2b1.sub_5d5() < 2) {
                var_8f = false;
            }
            inputStream = null;
            if (var_8f) {
                inputStream = new VertexArray(n3, 2, 1);
                inputStream.set(0, n3, this.sub_14e(string + "_r", (byte[])object));
            }
            object = new VertexBuffer();
            float[] fArray = new float[]{128.0f * f3 + f4, 128.0f * f3 + f4};
            float[] fArray2 = new float[]{128.0f * f + f2, 128.0f * f + f2, 128.0f * f + f2};
            object.setTexCoords(0, vertexArray, f3, fArray);
            byte by = (byte)(fArray2[2] / f);
            if (bl) {
                for (int i = 0; i < n3; ++i) {
                    float f5;
                    int n4 = i * 3 + 2;
                    byArray[n4] = (byte)(byArray[n4] + by);
                    float f6 = (float)byArray[i * 3 + 2] * f;
                    if (!(f5 > -0.05f) || !(f6 < 0.05f)) continue;
                    byArray[i * 3 + 2] = 0;
                }
                fArray2[2] = 0.0f;
            }
            VertexArray vertexArray2 = new VertexArray(n3, 3, 1);
            vertexArray2.set(0, n3, byArray);
            object.setPositions(vertexArray2, f, fArray2);
            Object object2 = new TriangleStripArray(nArray2, nArray);
            this.var_ef = new Mesh((VertexBuffer)object, (IndexBuffer)object2, null);
            appearance.setMaterial(null);
            if (var_8f) {
                object2 = new float[]{128.0f * this.var_1b + this.var_3e, 128.0f * this.var_1b + this.var_3e};
                object.setTexCoords(1, (VertexArray)inputStream, this.var_1b, (float[])object2);
                this.var_12e = Class_670.var_15b.sub_18d("/tex/r.png", false);
                appearance.setTexture(1, this.var_12e);
            }
            var_8f = false;
            this.var_ef.setAppearance(0, appearance);
            if (string.indexOf("rally") > 0) {
                this.sub_140(0.96f, 0.96f, 0.9f);
            } else if (string.indexOf("fashion") > 0) {
                this.sub_140(0.95f, 0.95f, 0.95f);
            } else if (string.indexOf("cool") > 0) {
                this.sub_140(0.86f, 0.86f, 0.86f);
            } else if (string.indexOf("suv") > 0) {
                this.sub_140(0.95f, 0.95f, 0.95f);
            }
            return;
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return;
        }
        finally {
            var_8f = false;
        }
    }
}

