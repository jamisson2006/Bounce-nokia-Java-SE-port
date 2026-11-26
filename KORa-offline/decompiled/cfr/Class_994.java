/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.m3g.Background;
import javax.microedition.m3g.Camera;
import javax.microedition.m3g.Graphics3D;
import javax.microedition.m3g.Node;
import javax.microedition.m3g.Transform;
import javax.microedition.m3g.World;

public final class Class_994 {
    private Graphics3D var_64 = null;
    private Camera var_a3 = null;
    private Transform var_b1 = null;
    private Transform var_e0 = null;
    private Transform var_ed = null;
    private Transform var_1cf = null;

    public Class_994() {
        Class_994 class_994 = this;
        this.var_64 = Graphics3D.getInstance();
        new World();
        class_994.var_a3 = new Camera();
        class_994.var_b1 = new Transform();
        class_994.var_1cf = new Transform();
        class_994.var_e0 = new Transform();
        class_994.var_ed = new Transform();
        class_994.var_e0.setIdentity();
        class_994.var_ed.setIdentity();
    }

    public final void sub_49(int n, int n2) {
        this.sub_5a(n, n2, 90.0f);
    }

    public final void sub_5a(int n, int n2, float f) {
        this.var_a3.setPerspective(90.0f, (float)n / (float)n2, 0.1f, Class_2b1.sub_ec8() * (0.7f + (float)(Class_2b1.sub_6c4() - 1) * 0.3f));
    }

    public final void sub_74(Graphics graphics) {
        this.var_64.bindTarget((Object)graphics, true, 0);
        this.var_b1.setIdentity();
        this.var_b1.postMultiply(this.var_e0);
        this.var_b1.postMultiply(this.var_ed);
        this.sub_112(this.var_b1);
    }

    public final void sub_d1(Background background) {
        this.var_64.clear(background);
    }

    public final void sub_112(Transform transform) {
        this.var_64.setCamera(this.var_a3, transform);
    }

    public final void sub_153() {
        this.var_64.releaseTarget();
    }

    public final void sub_198(Node node, Transform transform) {
        this.var_64.render(node, transform);
    }

    public final void sub_1e3(Class_2e4 class_2e4) {
        this.sub_198((Node)class_2e4.sub_16c(), class_2e4.sub_18f());
    }

    public final Graphics3D sub_237() {
        return this.var_64;
    }

    public final void sub_26c() {
        this.var_1cf.setIdentity();
        this.sub_112(this.var_1cf);
    }
}

