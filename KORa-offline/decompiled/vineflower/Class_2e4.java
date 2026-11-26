import javax.microedition.m3g.Appearance;
import javax.microedition.m3g.CompositingMode;
import javax.microedition.m3g.Mesh;
import javax.microedition.m3g.PolygonMode;
import javax.microedition.m3g.Texture2D;
import javax.microedition.m3g.Transform;

public class Class_2e4 {
    private Transform var_8c = null;
    private Transform var_be = null;
    private Transform var_c8 = null;
    protected Mesh var_ef = null;
    public Texture2D var_12e = null;
    private Transform var_15c = new Transform();

    public Class_2e4() {
        this.var_8c = new Transform();
        this.var_8c.setIdentity();
        this.var_be = new Transform();
        this.var_be.setIdentity();
        this.var_c8 = new Transform();
        this.var_c8.setIdentity();
    }

    public static Appearance sub_34(Class_d5e var0, String var1, int var2, boolean var3) {
        return sub_4f(var0, var1, var2, var3, Class_2b1.var_1e9);
    }

    public static Appearance sub_4f(Class_d5e var0, String var1, int var2, boolean var3, boolean var4) {
        return sub_73(var0, var1, var3, var4, 160);
    }

    public static Appearance sub_73(Class_d5e var0, String var1, boolean var2, boolean var3, int var4) {
        Appearance var5 = new Appearance();
        PolygonMode var6;
        (var6 = new PolygonMode()).setLocalCameraLightingEnable(false);
        var6.setShading(165);
        var6.setTwoSidedLightingEnable(false);
        var6.setCulling(var4);
        var6.setPerspectiveCorrectionEnable(Class_2b1.var_189);
        var5.setPolygonMode(var6);
        var5.setTexture(0, var0.sub_18d(var1, var2));
        CompositingMode var7 = new CompositingMode();
        if (Class_2b1.sub_883() && var2) {
            var7.setBlending(64);
        }

        if (!var3) {
            var7.setDepthWriteEnable(false);
            var7.setDepthTestEnable(false);
        }

        var5.setCompositingMode(var7);
        return var5;
    }

    public final void sub_b5(float var1, float var2, float var3) {
        this.var_8c.setIdentity();
        this.var_8c.postTranslate(var1, var2, var3);
    }

    public final void sub_d7(float var1, float var2, float var3, float var4) {
        this.var_be.setIdentity();
        this.sub_f7(var1, var2, 0.0F, var4);
    }

    public final void sub_f7(float var1, float var2, float var3, float var4) {
        this.var_be.postRotate(var1, var2, var3, var4);
    }

    public final void sub_140(float var1, float var2, float var3) {
        this.var_c8.setIdentity();
        this.var_c8.postScale(var1, var2, var3);
    }

    public final Mesh sub_16c() {
        return this.var_ef;
    }

    public final Transform sub_18f() {
        this.var_15c.setIdentity();
        this.var_15c.postMultiply(this.var_8c);
        this.var_15c.postMultiply(this.var_be);
        this.var_15c.postMultiply(this.var_c8);
        return this.var_15c;
    }

    public Transform sub_1ba(Class_10df var1) {
        return this.sub_18f();
    }

    public final void sub_1f2() {
        this.var_8c = null;
        this.var_be = null;
        this.var_c8 = null;
        this.var_ef = null;
        this.var_15c = null;
    }
}
