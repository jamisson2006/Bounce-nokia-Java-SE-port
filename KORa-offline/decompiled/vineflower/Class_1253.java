import java.io.InputStream;
import javax.microedition.lcdui.Image;
import javax.microedition.m3g.Appearance;
import javax.microedition.m3g.CompositingMode;
import javax.microedition.m3g.Image2D;
import javax.microedition.m3g.Mesh;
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

    public Class_1253(String var1) {
        InputStream var2 = Class_869.sub_2a(var1);
        this.sub_3c(Image.createImage(var2));
    }

    public Class_1253(Image var1) {
        this.sub_3c(var1);
    }

    public Class_1253(Image var1, boolean var2, boolean var3, boolean var4) {
        this.sub_99(this.sub_ec(new Image2D(99, var1)), false, false, var4);
    }

    public Class_1253(Texture2D var1, boolean var2, boolean var3) {
        this.sub_99(var1, true, true, true);
    }

    private void sub_3c(Image var1) {
        this.sub_99(this.sub_ec(new Image2D(99, var1)), true, false, true);
    }

    private void sub_99(Texture2D var1, boolean var2, boolean var3, boolean var4) {
        VertexArray var5;
        (var5 = new VertexArray(var_110.length / 3, 3, 2)).set(0, var_110.length / 3, var_110);
        VertexArray var6;
        (var6 = new VertexArray(var_177.length / 2, 2, 2)).set(0, var_177.length / 2, var_177);
        VertexBuffer var7;
        (var7 = new VertexBuffer()).setPositions(var5, 2.0F, null);
        var7.setTexCoords(0, var6, 0.01F, null);
        TriangleStripArray var9 = new TriangleStripArray(0, var_1fe);
        this.var_297 = new Mesh(var7, var9, null);
        PolygonMode var10;
        (var10 = new PolygonMode()).setShading(164);
        if (var3) {
            var10.setCulling(161);
        } else {
            var10.setCulling(160);
        }

        var10.setPerspectiveCorrectionEnable(var4);
        CompositingMode var8;
        (var8 = new CompositingMode()).setDepthTestEnable(var2);
        var8.setDepthWriteEnable(var2);
        if (var3 && Class_2b1.sub_883()) {
            var8.setBlending(64);
        }

        this.var_233 = new Appearance();
        this.var_233.setPolygonMode(var10);
        this.var_233.setCompositingMode(var8);
        this.var_233.setTexture(0, var1);
        this.var_297.setAppearance(0, this.var_233);
        this.var_297.setAppearance(0, this.var_233);
    }

    private Texture2D sub_ec(Image2D var1) {
        this.var_242 = new Texture2D(var1);
        this.var_242.setBlending(228);
        this.var_242.setWrapping(241, 241);
        this.var_242.setFiltering(208, 210);
        return this.var_242;
    }

    public final void sub_f9(float var1, float var2, float var3) {
        this.var_242.setTranslation(var1, -2.0F, 0.0F);
    }

    public final void sub_145(Class_994 var1, Transform var2) {
        var1.sub_26c();
        var1.sub_237().render(this.var_297, var2);
    }

    public final void sub_183(Class_994 var1, Transform var2) {
        var1.sub_237().render(this.var_297, var2);
    }
}
