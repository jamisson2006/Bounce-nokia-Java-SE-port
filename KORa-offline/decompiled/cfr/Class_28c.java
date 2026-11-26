/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;
import javax.microedition.lcdui.Image;
import javax.microedition.m3g.Transform;

public final class Class_28c
extends Class_237 {
    private Class_1253 var_2f = null;
    private Transform var_6a = new Transform();

    public Class_28c() {
        this.var_25.setColor(Class_2b1.var_3a4);
        try {
            String string = Class_2b1.var_365;
            Class_28c class_28c = this;
            string = Image.createImage((InputStream)Class_869.sub_2a(string));
            class_28c.var_2f = new Class_1253((Image)string, false, false, Class_2b1.var_189);
            System.gc();
            return;
        }
        catch (Exception exception) {
            System.err.println(exception.toString());
            return;
        }
    }

    public final void sub_23(Class_994 class_994, Class_10df class_10df) {
        class_994.sub_d1(this.var_25);
        this.var_6a.setIdentity();
        this.var_6a.postRotate((float)(-Class_2b1.sub_a33()), 0.0f, 0.0f, 1.0f);
        Class_10df class_10df2 = class_10df;
        float f = 0.0f;
        if (0.0f != 0.0f) {
            this.var_6a.postRotate(-f, 0.0f, 0.0f, 1.0f);
        }
        this.var_6a.postScale(6.0f, 2.0f, 2.0f);
        this.var_6a.postTranslate(0.0f, 0.75f - class_10df.sub_b4() / 40.0f, -0.1f);
        Class_28c class_28c = this;
        class_28c.var_2f.sub_f9(-(class_10df.sub_9f() / 360.0f), -2.0f, 0.0f);
        class_28c.var_2f.sub_145(class_994, this.var_6a);
    }
}

