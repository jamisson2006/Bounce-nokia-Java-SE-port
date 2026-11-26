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
        this.var_64 = Graphics3D.getInstance();
        new World();
        this.var_a3 = new Camera();
        this.var_b1 = new Transform();
        this.var_1cf = new Transform();
        this.var_e0 = new Transform();
        this.var_ed = new Transform();
        this.var_e0.setIdentity();
        this.var_ed.setIdentity();
    }

    public final void sub_49(int var1, int var2) {
        this.sub_5a(var1, var2, 90.0F);
    }

    public final void sub_5a(int var1, int var2, float var3) {
        this.var_a3.setPerspective(90.0F, (float)var1 / (float)var2, 0.1F, Class_2b1.sub_ec8() * (0.7F + (float)(Class_2b1.sub_6c4() - 1) * 0.3F));
    }

    public final void sub_74(Graphics var1) {
        this.var_64.bindTarget(var1, true, 0);
        this.var_b1.setIdentity();
        this.var_b1.postMultiply(this.var_e0);
        this.var_b1.postMultiply(this.var_ed);
        this.sub_112(this.var_b1);
    }

    public final void sub_d1(Background var1) {
        this.var_64.clear(var1);
    }

    public final void sub_112(Transform var1) {
        this.var_64.setCamera(this.var_a3, var1);
    }

    public final void sub_153() {
        this.var_64.releaseTarget();
    }

    public final void sub_198(Node var1, Transform var2) {
        this.var_64.render(var1, var2);
    }

    public final void sub_1e3(Class_2e4 var1) {
        this.sub_198(var1.sub_16c(), var1.sub_18f());
    }

    public final Graphics3D sub_237() {
        return this.var_64;
    }

    public final void sub_26c() {
        this.var_1cf.setIdentity();
        this.sub_112(this.var_1cf);
    }
}
