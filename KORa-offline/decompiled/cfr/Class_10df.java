/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.m3g.Transform;

public abstract class Class_10df {
    protected Transform var_6d = null;
    protected Class_18c0 var_15a = null;
    protected float var_208 = 0.0f;
    protected float var_22d = 0.0f;
    protected float var_27b = 0.0f;
    protected float[] var_2bf = new float[]{0.0f, 0.0f, 0.0f};
    protected float var_30e = 0.0f;
    protected float var_397 = 0.0f;
    private float var_3ca = 0.0f;

    public Class_10df() {
        this.var_6d = new Transform();
        this.var_6d.setIdentity();
        this.var_15a = new Class_18c0();
    }

    public void sub_59() {
        this.var_6d.setIdentity();
    }

    public final Transform sub_c() {
        return this.var_6d;
    }

    public abstract void sub_25(Class_1964 var1, float var2);

    public final Class_18c0 sub_54() {
        return this.var_15a;
    }

    public boolean sub_6f() {
        return true;
    }

    public void sub_a(Class_10df class_10df) {
        Class_10df class_10df2 = class_10df;
        this.var_208 = class_10df2.var_208;
        this.var_22d = class_10df.sub_b4();
        this.var_30e = class_10df.sub_c7();
    }

    public final float sub_9f() {
        return this.var_208;
    }

    public float sub_b4() {
        return this.var_22d;
    }

    public float sub_c7() {
        return this.var_30e;
    }
}

