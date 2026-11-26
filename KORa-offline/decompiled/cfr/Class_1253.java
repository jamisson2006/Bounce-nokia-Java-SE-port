/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;
import javax.microedition.lcdui.Image;
import javax.microedition.m3g.Appearance;
import javax.microedition.m3g.CompositingMode;
import javax.microedition.m3g.Image2D;
import javax.microedition.m3g.IndexBuffer;
import javax.microedition.m3g.Mesh;
import javax.microedition.m3g.Node;
import javax.microedition.m3g.PolygonMode;
import javax.microedition.m3g.Texture2D;
import javax.microedition.m3g.Transform;
import javax.microedition.m3g.TriangleStripArray;
import javax.microedition.m3g.VertexArray;
import javax.microedition.m3g.VertexBuffer;

public final class Class_1253 {
    private static final short[] var_110 = new short[]{1, 1, -1, -1, 1, -1, 1, -1, -1, -1, -1, -1};
    private static final short[] var_177 = new short[]{100, 0, 0, 0, 100, 100, 0, 100};
    private static final int[] var_1fe = new int[]{4};
    private Appearance var_233;
    private Texture2D var_242;
    private Mesh var_297 = null;

    public Class_1253(String object) {
        Object object2 = object;
        object = this;
        object2 = Class_869.sub_2a((String)object2);
        super.sub_3c(Image.createImage((InputStream)object2));
    }

    public Class_1253(Image image) {
        this.sub_3c(image);
    }

    public Class_1253(Image image, boolean bl, boolean bl2, boolean bl3) {
        this.sub_99(this.sub_ec(new Image2D(99, (Object)image)), false, false, bl3);
    }

    public Class_1253(Texture2D texture2D, boolean bl, boolean bl2) {
        this.sub_99(texture2D, true, true, true);
    }

    private void sub_3c(Image image) {
        this.sub_99(this.sub_ec(new Image2D(99, (Object)image)), true, false, true);
    }

    private void sub_99(Texture2D object, boolean bl, boolean bl2, boolean bl3) {
        VertexArray vertexArray = new VertexArray(var_110.length / 3, 3, 2);
        vertexArray.set(0, var_110.length / 3, var_110);
        VertexArray vertexArray2 = new VertexArray(var_177.length / 2, 2, 2);
        vertexArray2.set(0, var_177.length / 2, var_177);
        VertexBuffer vertexBuffer = new VertexBuffer();
        vertexBuffer.setPositions(vertexArray, 2.0f, null);
        vertexBuffer.setTexCoords(0, vertexArray2, 0.01f, null);
        vertexArray = new TriangleStripArray(0, var_1fe);
        this.var_297 = new Mesh(vertexBuffer, (IndexBuffer)vertexArray, null);
        vertexArray = new PolygonMode();
        vertexArray.setShading(164);
        if (bl2) {
            vertexArray.setCulling(161);
        } else {
            vertexArray.setCulling(160);
        }
        vertexArray.setPerspectiveCorrectionEnable(bl3);
        CompositingMode compositingMode = new CompositingMode();
        compositingMode.setDepthTestEnable(bl);
        compositingMode.setDepthWriteEnable(bl);
        if (bl2 = bl2 && Class_2b1.sub_883()) {
            compositingMode.setBlending(64);
        }
        this.var_233 = new Appearance();
        this.var_233.setPolygonMode((PolygonMode)vertexArray);
        this.var_233.setCompositingMode(compositingMode);
        Texture2D texture2D = object;
        object = this;
        object.var_233.setTexture(0, texture2D);
        object.var_297.setAppearance(0, object.var_233);
        this.var_297.setAppearance(0, this.var_233);
    }

    private Texture2D sub_ec(Image2D image2D) {
        this.var_242 = new Texture2D(image2D);
        this.var_242.setBlending(228);
        this.var_242.setWrapping(241, 241);
        this.var_242.setFiltering(208, 210);
        return this.var_242;
    }

    public final void sub_f9(float f, float f2, float f3) {
        this.var_242.setTranslation(f, -2.0f, 0.0f);
    }

    public final void sub_145(Class_994 class_994, Transform transform) {
        class_994.sub_26c();
        class_994.sub_237().render((Node)this.var_297, transform);
    }

    public final void sub_183(Class_994 class_994, Transform transform) {
        class_994.sub_237().render((Node)this.var_297, transform);
    }
}

