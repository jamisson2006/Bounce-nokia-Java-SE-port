/*
 * Decompiled with CFR 0.152.
 */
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

    public static Appearance sub_34(Class_d5e class_d5e, String string, int n, boolean bl) {
        return Class_2e4.sub_4f(class_d5e, string, n, bl, Class_2b1.var_1e9);
    }

    public static Appearance sub_4f(Class_d5e class_d5e, String string, int n, boolean bl, boolean bl2) {
        return Class_2e4.sub_73(class_d5e, string, bl, bl2, 160);
    }

    public static Appearance sub_73(Class_d5e class_d5e, String string, boolean bl, boolean bl2, int n) {
        Appearance appearance = new Appearance();
        PolygonMode polygonMode = new PolygonMode();
        polygonMode.setLocalCameraLightingEnable(false);
        polygonMode.setShading(165);
        polygonMode.setTwoSidedLightingEnable(false);
        polygonMode.setCulling(n);
        polygonMode.setPerspectiveCorrectionEnable(Class_2b1.var_189);
        appearance.setPolygonMode(polygonMode);
        appearance.setTexture(0, class_d5e.sub_18d(string, bl));
        class_d5e = new CompositingMode();
        if (Class_2b1.sub_883() && bl) {
            class_d5e.setBlending(64);
        }
        if (!bl2) {
            class_d5e.setDepthWriteEnable(false);
            class_d5e.setDepthTestEnable(false);
        }
        appearance.setCompositingMode((CompositingMode)class_d5e);
        return appearance;
    }

    public final void sub_b5(float f, float f2, float f3) {
        this.var_8c.setIdentity();
        float f4 = f3;
        f3 = f2;
        f2 = f;
        Class_2e4 class_2e4 = this;
        class_2e4.var_8c.postTranslate(f2, f3, f4);
    }

    public final void sub_d7(float f, float f2, float f3, float f4) {
        this.var_be.setIdentity();
        this.sub_f7(f, f2, 0.0f, f4);
    }

    public final void sub_f7(float f, float f2, float f3, float f4) {
        this.var_be.postRotate(f, f2, f3, f4);
    }

    public final void sub_140(float f, float f2, float f3) {
        this.var_c8.setIdentity();
        this.var_c8.postScale(f, f2, f3);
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

    public Transform sub_1ba(Class_10df class_10df) {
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

