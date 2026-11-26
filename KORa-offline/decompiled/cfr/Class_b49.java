/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.m3g.Transform;

public final class Class_b49
extends Class_4c3 {
    public Class_b49(Class_d5e class_d5e, String string, String string2, int n, boolean bl) {
        super(class_d5e, string, string2, n, true);
    }

    public final Transform sub_1ba(Class_10df class_10df) {
        Transform transform = this.sub_18f();
        transform.postRotate(180.0f - class_10df.sub_9f(), 0.0f, 0.0f, 1.0f);
        return transform;
    }
}

