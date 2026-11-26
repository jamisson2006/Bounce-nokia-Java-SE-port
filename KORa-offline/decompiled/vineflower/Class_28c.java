import javax.microedition.lcdui.Image;
import javax.microedition.m3g.Transform;

public final class Class_28c extends Class_237 {
    private Class_1253 var_2f = null;
    private Transform var_6a = null;

    public Class_28c() {
        this.var_6a = new Transform();
        this.var_25.setColor(Class_2b1.var_3a4);

        try {
            String var2 = Class_2b1.var_365;
            Image var4 = Image.createImage(Class_869.sub_2a(var2));
            this.var_2f = new Class_1253(var4, false, false, Class_2b1.var_189);
            System.gc();
        } catch (Exception var3) {
            System.err.println(var3.toString());
        }
    }

    public final void sub_23(Class_994 var1, Class_10df var2) {
        var1.sub_d1(this.var_25);
        this.var_6a.setIdentity();
        this.var_6a.postRotate((float)(-Class_2b1.sub_a33()), 0.0F, 0.0F, 1.0F);
        float var3 = 0.0F;
        if (0.0F != 0.0F) {
            this.var_6a.postRotate(-var3, 0.0F, 0.0F, 1.0F);
        }

        this.var_6a.postScale(6.0F, 2.0F, 2.0F);
        this.var_6a.postTranslate(0.0F, 0.75F - var2.sub_b4() / 40.0F, -0.1F);
        this.var_2f.sub_f9(-(var2.sub_9f() / 360.0F), -2.0F, 0.0F);
        this.var_2f.sub_145(var1, this.var_6a);
    }
}
