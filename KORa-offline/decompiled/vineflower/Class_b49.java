import javax.microedition.m3g.Transform;

public final class Class_b49 extends Class_4c3 {
    public Class_b49(Class_d5e var1, String var2, String var3, int var4, boolean var5) {
        super(var1, var2, var3, var4, true);
    }

    public final Transform sub_1ba(Class_10df var1) {
        Transform var2;
        (var2 = this.sub_18f()).postRotate(180.0F - var1.sub_9f(), 0.0F, 0.0F, 1.0F);
        return var2;
    }
}
