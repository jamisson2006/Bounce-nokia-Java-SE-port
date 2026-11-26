/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.m3g.Transform;

public class Class_1022
extends Class_bac {
    protected int var_54 = 0xAA0000;
    protected int var_66 = 0xFF0000;
    protected Class_1964 var_75 = null;
    protected Class_16cd var_102 = null;
    private float var_144 = 0.0f;
    private float var_17c = 0.0f;
    protected Class_4c3 var_1cb = null;
    private boolean var_273 = true;
    protected boolean var_2bc = true;
    private boolean var_2f7 = true;
    private Class_b7e var_37b = null;
    protected Class_b7e var_432 = null;
    protected Class_b7e var_454 = null;
    private Class_b7e var_4a5 = null;
    private Class_b7e var_4b2 = null;
    private Class_b7e var_531 = null;
    private Class_7b5 var_577 = null;
    private boolean var_5a8 = true;
    private float var_5cf = 0.0f;
    private float var_67e = 0.0f;
    private float var_688 = 0.0f;
    private float var_6c3 = 0.5f;
    private Class_1773 var_6f6 = null;
    private Class_1773 var_73e = null;
    private int var_7a2 = 0;
    private int var_7d0 = 0;
    protected int var_831 = 0;
    private int var_872 = 0;
    private int var_890 = 0;
    protected float var_8cd = 0.0f;
    private float var_8e2 = 0.0f;
    private int var_90d = 0;
    protected float var_95c = 0.0f;
    protected Class_a04 var_97a = null;
    protected boolean var_99d = false;
    protected int var_9c5 = -1;
    protected boolean var_9f8 = false;
    protected String var_a1b = "";
    protected String var_a31 = "";
    protected String var_a88 = "";
    private Class_1773 var_ae9 = null;
    private boolean var_b15 = false;
    private Class_1773 var_b6f = null;
    private Class_1773 var_bb6 = null;
    private Class_1773 var_c4a = null;
    private static Class_b7e var_c84 = null;
    private static Class_b7e var_cb1 = null;
    private static Class_b7e var_cfa = null;
    private static Class_b7e var_d84 = null;
    private static Class_b7e var_de7 = null;
    private static Class_b7e var_e3c = null;
    private Transform var_e4a = null;
    protected Class_b7e var_ea9 = null;
    protected Class_b7e var_ed3 = null;
    private Class_b7e var_f58 = null;
    protected Class_141f var_f6e = null;
    private int var_fc7 = 0;
    private boolean var_1019 = false;
    protected boolean var_106c = false;
    protected int var_10bb = 0;
    protected int var_1106 = 0;
    private boolean var_1157 = false;
    private int var_1192 = 0;
    private long var_11e6 = 0L;
    protected float var_1247 = 0.0f;
    private boolean var_1294 = true;
    protected boolean var_12e8 = false;
    protected static Class_1253 var_132f = null;
    private float var_133e = 0.0f;
    private Transform var_137c = null;
    private boolean var_1398 = false;
    public static boolean var_13af = false;
    public boolean var_13cf = false;

    public Class_1022(Class_d5e class_d5e, InputStream object, int n, Class_a04 class_a04, int n2) {
        this.var_97a = class_a04;
        this.var_90d = n;
        this.var_fc7 = n2;
        this.var_75 = new Class_1964();
        this.var_75.sub_188(0.0f, 0.0f, 0.0f);
        new Class_1773(0.0f, 0.0f);
        new Class_1773(0.0f, 0.0f);
        this.var_6f6 = new Class_1773(0.0f, 0.0f);
        this.var_b6f = new Class_1773(0.0f, 0.0f);
        this.var_bb6 = new Class_1773(0.0f, 0.0f);
        this.var_73e = new Class_1773(0.0f, 0.0f);
        this.sub_9c();
        InputStream inputStream = object;
        object = this;
        try {
            ((Class_1022)object).var_a1b = Class_6fa.sub_5e(inputStream);
            ((Class_1022)object).var_a31 = Class_6fa.sub_5e(inputStream);
            ((Class_1022)object).var_a88 = Class_6fa.sub_5e(inputStream);
            Class_6fa.sub_5e(inputStream);
            ((Class_1022)object).var_102.sub_22(inputStream);
            inputStream.close();
        }
        catch (Exception exception) {}
        this.sub_163(class_d5e);
        this.var_ae9 = new Class_1773(0.0f, 0.0f);
        this.var_c4a = new Class_1773(0.0f, 0.0f);
        new Class_1773(0.0f, 0.0f);
        new Class_1773(0.0f, 0.0f);
        this.var_37b = new Class_b7e(0.0f, 0.0f, 0.0f);
        this.var_4a5 = new Class_b7e(0.0f, 0.0f, 0.0f);
        this.var_4b2 = new Class_b7e(0.0f, 0.0f, 0.0f);
        this.var_531 = new Class_b7e(0.0f, 0.0f, 0.0f);
        var_cb1 = new Class_b7e(0.0f, 0.0f, 0.0f);
        var_c84 = new Class_b7e(0.0f, 0.0f, 0.0f);
        var_cfa = new Class_b7e(0.0f, 0.0f, 0.0f);
        var_de7 = new Class_b7e(0.0f, 0.0f, 0.0f);
        var_d84 = new Class_b7e(0.0f, 0.0f, 0.0f);
        this.var_454 = new Class_b7e(0.0f, 0.0f, 0.0f);
        this.var_432 = new Class_b7e(0.0f, 0.0f, 0.0f);
        this.var_ea9 = new Class_b7e(0.0f, 0.0f, 0.0f);
        this.var_ed3 = new Class_b7e(0.0f, 0.0f, 0.0f);
        this.var_f58 = new Class_b7e(0.0f, 0.0f, 0.0f);
        var_e3c = new Class_b7e(0.0f, 0.0f, 0.0f);
        this.var_f6e = new Class_141f(0.0f, 0.0f, 0.0f, 0.0f);
        new Class_141f(0.0f, 0.0f, 0.0f, 0.0f);
        this.var_137c = new Transform();
        this.var_e4a = new Transform();
    }

    protected void sub_9c() {
        this.var_102 = new Class_1399();
    }

    protected final void sub_115() {
        this.var_1192 += KORa.var_38f.nextInt(10);
    }

    protected final void sub_13a() {
        if (this.var_1192 > 0) {
            this.var_1192 -= KORa.var_38f.nextInt(2);
        }
    }

    public void sub_163(Class_d5e class_d5e) {
        if (this.var_9c5 == Class_2b1.sub_5b3()) {
            return;
        }
        this.sub_229(class_d5e, true);
    }

    public void sub_195(Class_994 class_994) {
        if (!this.var_9f8 || Class_2b1.sub_5b3() <= 0) {
            return;
        }
        this.sub_1da(class_994);
    }

    public final void sub_1da(Class_994 class_994) {
        float f;
        this.var_137c.setIdentity();
        this.var_137c.postTranslate(this.var_75.sub_89(), this.var_75.sub_a2(), this.var_133e);
        this.var_137c.postTranslate(-0.1f, 0.1f, 0.9f);
        this.var_137c.postRotate(-this.var_75.sub_74f() / (float)Math.PI * 180.0f, 0.0f, 0.0f, 1.0f);
        this.var_137c.postRotate(this.var_75.sub_528() / (float)Math.PI * 180.0f, 1.0f, 0.0f, 0.0f);
        Class_1022 class_1022 = this;
        this.var_137c.postRotate(-this.var_75.sub_615() / (float)Math.PI * 180.0f + class_1022.var_75.var_8a2, 0.0f, 1.0f, 0.0f);
        float f2 = 1.0f + (this.var_133e - this.var_75.sub_136()) * 0.3f;
        if (f > 2.5f) {
            f2 = 2.5f;
        }
        this.var_137c.postScale(0.25f * f2, 0.55f * f2, 0.5f);
        var_132f.sub_183(class_994, this.var_137c);
        this.var_9f8 = false;
    }

    public void sub_229(Class_d5e class_d5e, boolean bl) {
        if (Class_2b1.sub_5b3() > 1) {
            Class_4c3.var_8f = true;
        }
        if (this.var_9c5 != Class_2b1.sub_5b3()) {
            this.var_9c5 = Class_2b1.sub_5b3();
        }
        this.var_1cb = Class_2b1.sub_5b3() > 0 ? Class_670.var_1bd.sub_1a1("/models/" + this.var_a1b, "/tex/" + this.var_a88, false, "/tex/" + this.var_a88 + "_l") : Class_670.var_1bd.sub_111("/models/" + this.var_a31, "/tex/" + this.var_a88, false);
        if (Class_2b1.sub_5b3() > 0 && Class_2b1.sub_883() && var_132f == null) {
            try {
                var_132f = new Class_1253(class_d5e.sub_18d("/tex/shadow.png", true), true, true);
            }
            catch (IOException iOException) {}
        }
        this.var_1cb.sub_b5(this.var_75.sub_89(), this.var_75.sub_a2(), this.var_75.sub_136());
        this.sub_96f();
    }

    public final void sub_247(Class_994 class_994) {
        if (this.var_1cb.var_12e != null) {
            float f = Class_a40.sub_5f().sub_9f() / 360.0f;
            Class_1022 class_1022 = this;
            float f2 = -class_1022.var_75.sub_528();
            this.var_e4a.setIdentity();
            this.var_e4a.postTranslate(f, f2, 0.0f);
            this.var_1cb.var_12e.setTransform(this.var_e4a);
        }
        Class_1022 class_1022 = this;
        class_1022.var_1cb.sub_b5(class_1022.var_75.sub_89(), class_1022.var_75.sub_a2(), class_1022.var_75.sub_136());
        class_1022.sub_96f();
        if (var_132f != null) {
            this.var_9f8 = true;
            if (!Class_2b1.sub_783()) {
                this.sub_195(class_994);
            }
        }
        class_994.sub_1e3(this.var_1cb);
        if (!this.var_1398) {
            this.var_1cb.sub_eb();
        }
        this.var_1398 = false;
    }

    public final void sub_55(float f) {
        Class_1022 class_1022 = this;
        if (class_1022.var_1019) {
            return;
        }
        this.var_2f7 = false;
        if (this.var_75.sub_261() < 0.0f) {
            this.var_75.sub_34b();
            return;
        }
        this.var_75.sub_2e1(this.sub_b6().sub_4b() * f);
        if (this.var_75.sub_261() > this.sub_b6().sub_f()) {
            this.var_75.sub_2b2(this.sub_b6().sub_f());
        }
    }

    public final void sub_7f(float f) {
        Class_1022 class_1022 = this;
        if (class_1022.var_1019) {
            return;
        }
        this.var_2f7 = false;
        if (!this.var_75.sub_ad8() && this.var_75.sub_6a7() > 0.1f) {
            this.var_75.sub_34b();
            this.var_1cb.sub_c3();
            this.var_1398 = true;
            return;
        }
        this.var_75.sub_2e1(-this.sub_b6().sub_4b() * f);
        if (this.var_75.sub_261() < this.sub_b6().sub_34e()) {
            this.var_75.sub_2b2(this.sub_b6().sub_34e());
        }
    }

    private void sub_28c(float f) {
        block9: {
            block8: {
                float f2;
                Class_1022 class_1022 = this;
                if (class_1022.var_1019) {
                    return;
                }
                if (this.var_75.sub_6a7() < 0.01f) {
                    this.var_75.sub_3c2(0.0f);
                    return;
                }
                f = this.sub_b6().sub_313() * f;
                class_1022 = this;
                float f3 = Math.abs(class_1022.var_75.sub_797());
                if (!this.var_13cf && f3 < 1.0f && this.var_102.sub_5b0() && (Class_2b1.var_b25 != 1 || var_13af) && Class_2b1.sub_b2e() == 0) {
                    if (Class_2b1.var_b25 == 2) {
                    }
                    f *= 1.4f - 0.4f * f3;
                }
                this.var_13cf = false;
                this.var_75.sub_3e9(f);
                if (!(this.var_75.sub_6a7() > 0.0f)) break block8;
                f = this.sub_b6().sub_3bc() / this.var_75.sub_6a7();
                if (!(f2 > this.sub_b6().sub_3de())) break block9;
            }
            f = this.sub_b6().sub_3de();
        }
        if (this.var_75.sub_797() > f) {
            this.var_75.sub_3c2(f);
        }
    }

    public final void sub_2f0(float f) {
        Class_1022 class_1022 = this;
        if (class_1022.var_1019) {
            return;
        }
        this.var_2bc = false;
        if (this.var_75.sub_6a7() < 0.01f) {
            this.var_75.sub_3c2(0.0f);
            return;
        }
        this.var_75.sub_3c2(this.var_75.sub_ad8() ? this.sub_b6().sub_3de() * f : -this.sub_b6().sub_3de() * f);
    }

    private void sub_2fb(float f) {
        block9: {
            block8: {
                float f2;
                Class_1022 class_1022 = this;
                if (class_1022.var_1019) {
                    return;
                }
                if (this.var_75.sub_6a7() < 0.01f) {
                    this.var_75.sub_3c2(0.0f);
                    return;
                }
                f = -this.sub_b6().sub_313() * f;
                class_1022 = this;
                float f3 = Math.abs(class_1022.var_75.sub_797());
                if (!this.var_13cf && f3 < 1.0f && this.var_102.sub_5b0() && (Class_2b1.var_b25 != 1 || var_13af) && Class_2b1.sub_b2e() == 0) {
                    if (Class_2b1.var_b25 == 2) {
                    }
                    f *= 1.4f - 0.4f * f3;
                }
                this.var_13cf = false;
                this.var_75.sub_3e9(f);
                if (!(this.var_75.sub_6a7() > 0.0f)) break block8;
                f = this.sub_b6().sub_3bc() / this.var_75.sub_6a7();
                if (!(f2 > this.sub_b6().sub_3de())) break block9;
            }
            f = this.sub_b6().sub_3de();
        }
        if (this.var_75.sub_797() < -f) {
            this.var_75.sub_3c2(-f);
        }
    }

    public final void sub_dd(float f) {
        Class_1022 class_1022 = this;
        if (class_1022.var_1019) {
            return;
        }
        this.var_2bc = false;
        if (!this.var_75.sub_ad8()) {
            this.sub_28c(f);
            return;
        }
        this.sub_2fb(f);
    }

    public final void sub_10e(float f) {
        Class_1022 class_1022 = this;
        if (class_1022.var_1019) {
            return;
        }
        this.var_2bc = false;
        if (!this.var_75.sub_ad8()) {
            this.sub_2fb(f);
            return;
        }
        this.sub_28c(f);
    }

    public final void sub_35e(float f) {
        Class_1022 class_1022;
        float f2;
        block7: {
            Class_1022 class_10222;
            Class_1022 class_10223;
            block6: {
                f2 = f;
                class_1022 = this;
                if (class_1022.var_2f7) break block6;
                class_10223 = class_1022;
                if (class_10223.var_75.sub_a61()) break block7;
            }
            class_10223 = class_1022;
            if (class_10222.var_75.sub_7b7().sub_232() > 10.0f) {
                class_10223 = class_1022;
                if (class_10223.var_75.sub_a61()) {
                    Class_1022 class_10224 = class_1022;
                    class_10223 = class_10224;
                    class_10223 = class_1022;
                    class_10224.var_75.sub_7b7().sub_2fc(1.0f - f2 * (class_10223.var_75.sub_7b7().sub_232() - 10.0f) / 13.0f / 1.7f);
                } else {
                    Class_1022 class_10225 = class_1022;
                    class_10223 = class_10225;
                    class_10223 = class_1022;
                    class_10225.var_75.sub_7b7().sub_2fc(1.0f - f2 * (class_10223.var_75.sub_7b7().sub_232() - 10.0f) / 13.0f / 2.0f);
                }
            }
        }
        this.sub_371(f);
        this.sub_3cb(f);
        f2 = f;
        class_1022 = this;
        class_1022.var_75.sub_968(f2 * class_1022.sub_b6().sub_527());
    }

    public void sub_371(float f) {
        if (!this.var_2f7) {
            this.var_2f7 = true;
            return;
        }
        if (this.var_75.sub_261() > 0.0f) {
            this.var_75.sub_2e1(-this.sub_b6().sub_40e() * f);
            if (this.var_75.sub_261() < 0.0f) {
                this.var_75.sub_2b2(0.0f);
                return;
            }
        } else {
            this.var_75.sub_2e1(this.sub_b6().sub_40e() * f);
            if (this.var_75.sub_261() > 0.0f) {
                this.var_75.sub_2b2(0.0f);
            }
        }
    }

    public void sub_3cb(float f) {
        if (!this.var_2bc) {
            this.var_2bc = true;
            return;
        }
        if (this.var_75.sub_797() > 0.0f) {
            if (Class_2b1.var_b25 == 2 && !var_13af) {
                this.var_75.sub_3e9(-this.sub_b6().sub_42e() * f * 2.0f);
            } else {
                this.var_75.sub_3e9(-this.sub_b6().sub_42e() * f);
            }
            if (this.var_75.sub_797() < 0.0f) {
                this.var_75.sub_3c2(0.0f);
                return;
            }
        } else {
            if (Class_2b1.var_b25 == 2 && !var_13af) {
                this.var_75.sub_3e9(this.sub_b6().sub_42e() * f * 2.0f);
            } else {
                this.var_75.sub_3e9(this.sub_b6().sub_42e() * f);
            }
            if (this.var_75.sub_797() > 0.0f) {
                this.var_75.sub_3c2(0.0f);
            }
        }
    }

    public void sub_3df(float f) {
        float f2;
        this.var_99d = false;
        this.var_67e = (float)Math.sin(this.var_75.sub_74f());
        float f3 = this.var_688 = (float)Math.cos(this.var_75.sub_74f());
        float f4 = this.var_67e;
        Class_1022 class_1022 = this;
        class_1022.var_6f6.sub_86(f4, f3);
        class_1022.var_6f6.sub_294();
        this.var_4a5.sub_7c(this.var_688 * this.var_75.sub_7b7().sub_135() + this.var_67e * this.var_75.sub_7b7().sub_12b(), -this.var_67e * this.var_75.sub_7b7().sub_135() + this.var_688 * this.var_75.sub_7b7().sub_12b(), this.var_75.sub_7b7().sub_19d());
        this.var_75.sub_ac4(this.var_4a5.sub_12b() < 0.0f);
        if (Math.abs(this.var_4a5.sub_12b()) < 0.001f) {
            this.var_4a5.sub_259(0.0f);
        }
        if (Math.abs(this.var_4a5.sub_135()) < 0.001f) {
            this.var_4a5.sub_2b9(0.0f);
        }
        if (Math.abs(this.var_4a5.sub_19d()) < 0.001f) {
            this.var_4a5.sub_2dd(0.0f);
        }
        float f5 = this.sub_b6().sub_114() * 0.5f * this.var_75.sub_7e9();
        if (this.var_4a5.sub_12b() < 0.0f) {
            f5 = (float)Class_c8c.sub_204(f5, -this.var_4a5.sub_12b());
            f4 = (float)Class_c8c.sub_204(this.var_4a5.sub_135(), -this.var_4a5.sub_12b());
        } else if (this.var_4a5.sub_12b() > 0.0f) {
            f5 = (float)Class_c8c.sub_204(f5, this.var_4a5.sub_12b());
            f4 = (float)Class_c8c.sub_204(this.var_4a5.sub_135(), this.var_4a5.sub_12b());
        } else {
            f5 = 0.0f;
            f4 = 0.0f;
        }
        if (Math.abs(f5) < 0.01f) {
            f5 = 0.0f;
        }
        if (Math.abs(f4) < 0.01f) {
            f4 = 0.0f;
        }
        f3 = f4 + f5 - this.var_75.sub_797();
        f5 = f4 - f5;
        Class_1022 class_10222 = this;
        class_10222.var_75.sub_10(f5);
        if (!this.var_75.sub_a61()) {
            f3 = 0.0f;
            f5 = 0.0f;
        }
        this.var_b6f.sub_86(0.0f, this.sub_b6().sub_2ba() * Math.max(-this.sub_b6().sub_f4(), Math.min(this.sub_b6().sub_f4(), this.sub_b6().sub_12d() * f3)));
        if (this.var_75.sub_394() > 0.0f) {
            this.var_bb6.sub_86(0.0f, this.sub_b6().sub_2ba() * this.var_6c3 * Math.max(-this.sub_b6().sub_f4(), Math.min(this.sub_b6().sub_f4(), this.sub_b6().sub_11a() * f5)));
        } else {
            this.var_bb6.sub_86(0.0f, this.sub_b6().sub_2ba() * Math.max(-this.sub_b6().sub_f4(), Math.min(this.sub_b6().sub_f4(), this.sub_b6().sub_11a() * f5)));
        }
        if (Math.abs(this.var_b6f.sub_188()) > 0.0f && Math.abs(this.var_144) > 0.0f && this.var_75.sub_6a7() < 0.4f) {
            this.var_b6f.sub_1c8((this.var_b6f.sub_188() + this.var_144) / 2.0f);
        }
        if (Math.abs(this.var_bb6.sub_188()) > 0.0f && Math.abs(this.var_17c) > 0.0f && this.var_75.sub_6a7() < 0.4f) {
            this.var_bb6.sub_1c8((this.var_bb6.sub_188() + this.var_17c) / 2.0f);
        }
        this.var_17c = this.var_bb6.sub_188();
        this.var_144 = this.var_b6f.sub_188();
        this.var_577 = null;
        if (this.var_75.sub_a61()) {
            this.var_577 = this.var_97a.sub_2de(this.var_75.sub_89(), this.var_75.sub_a2());
            f5 = (this.var_577.sub_92() * this.var_67e + this.var_577.sub_b1() * this.var_688) / this.var_577.sub_f6();
            var_c84.sub_7c(100.0f * (this.var_75.sub_261() - this.sub_b6().sub_8b() * this.var_75.sub_394() * (float)Class_c8c.sub_e4(this.var_4a5.sub_12b())), 0.0f, 0.0f);
            var_cb1.sub_7c(-Class_c8c.sub_e4(f5), 0.0f, 0.0f);
            var_cb1.sub_2dd(Math.abs(var_cb1.sub_12b() * f5));
            var_c84.sub_2dd(Math.abs(var_c84.sub_12b() * f5));
            f5 *= f5;
            var_cb1.sub_2fc(19.6f * this.sub_b6().sub_21f() * f5 / (float)Math.sqrt(f5 + 1.0f));
        } else {
            var_c84.sub_7c(0.0f, 0.0f, 0.0f);
            if (Class_2b1.var_b25 == 2 && !var_13af) {
                float f6;
                Class_1022 class_10223 = this;
                class_10222 = class_10223;
                Class_1022 class_10224 = this;
                class_10222 = class_10224;
                class_10222 = this;
                f5 = class_10223.var_75.sub_136() - this.var_97a.sub_2ce(class_10224.var_75.sub_89() - 0.3f * this.var_67e, class_10222.var_75.sub_a2() - 0.3f * this.var_67e);
                if (f6 < -5.0f) {
                    var_cb1.sub_7c(0.0f, 0.0f, 9.8f * this.sub_b6().sub_21f() / 2.4f);
                } else {
                    var_cb1.sub_7c(0.0f, 0.0f, 9.8f * this.sub_b6().sub_21f());
                }
            } else {
                var_cb1.sub_7c(0.0f, 0.0f, 9.8f * this.sub_b6().sub_21f());
            }
        }
        var_cfa.sub_7c(-(this.sub_b6().sub_4de() * this.var_4a5.sub_12b()) + this.sub_b6().sub_47e() * this.var_4a5.sub_12b() * Math.abs(this.var_4a5.sub_12b()), -(this.sub_b6().sub_4de() * this.var_4a5.sub_135()) + this.sub_b6().sub_47e() * this.var_4a5.sub_135() * Math.abs(this.var_4a5.sub_135()), -(this.sub_b6().sub_4de() * this.var_4a5.sub_19d()));
        this.var_c4a.sub_86((float)Math.sin(this.var_75.sub_797()) * this.var_b6f.sub_10b() + this.var_bb6.sub_10b(), (float)Math.cos(this.var_75.sub_797()) * this.var_b6f.sub_188() + this.var_bb6.sub_188());
        var_d84.sub_7c(var_c84.sub_12b() + this.var_c4a.sub_10b() + var_cfa.sub_12b() + var_cb1.sub_12b(), var_c84.sub_135() + this.var_c4a.sub_188() + var_cfa.sub_135() + var_cb1.sub_135(), var_c84.sub_19d() + var_cb1.sub_19d() + var_cfa.sub_19d());
        if (this.var_75.sub_6a7() < 0.2f && Math.abs(var_d84.sub_12b()) < Math.abs(var_d84.sub_135()) && this.var_75.sub_9d3() <= 0.0f) {
            this.var_4a5.sub_2b9(0.0f);
            var_d84.sub_2b9(0.0f);
        }
        f5 = this.sub_b6().sub_18e() * this.var_b6f.sub_188() - this.sub_b6().sub_1c2() * this.var_bb6.sub_188();
        var_de7.sub_7c(var_d84.sub_12b() / this.sub_b6().sub_21f(), var_d84.sub_135() / this.sub_b6().sub_21f(), var_d84.sub_19d() / this.sub_b6().sub_21f());
        this.var_5cf = f5 / this.sub_b6().sub_27c();
        this.var_4b2.sub_7c(this.var_4a5.sub_12b(), this.var_4a5.sub_135(), this.var_4a5.sub_19d());
        this.var_531.sub_7c(this.var_75.sub_89(), this.var_75.sub_a2(), this.var_75.sub_136());
        while (!this.var_5a8 && f > 0.01f) {
            f -= 0.01f;
            this.var_454.sub_7c(0.01f * var_de7.sub_12b(), 0.01f * var_de7.sub_135(), 0.01f * var_de7.sub_19d());
            this.var_454.sub_32(this.var_4b2.sub_12b(), this.var_4b2.sub_135(), this.var_4b2.sub_19d());
            this.var_454.sub_7c(this.var_688 * this.var_454.sub_135() + this.var_67e * this.var_454.sub_12b(), -this.var_67e * this.var_454.sub_135() + this.var_688 * this.var_454.sub_12b(), this.var_454.sub_19d());
            if (this.var_454.sub_373() > this.sub_b6().sub_b0()) {
                this.var_454.sub_324();
                this.var_454.sub_259(this.var_454.sub_12b() * this.sub_b6().sub_b0());
                this.var_454.sub_2b9(this.var_454.sub_135() * this.sub_b6().sub_b0());
            }
            this.var_4b2.sub_7c(this.var_688 * this.var_454.sub_135() + this.var_67e * this.var_454.sub_12b(), -this.var_67e * this.var_454.sub_135() + this.var_688 * this.var_454.sub_12b(), this.var_454.sub_19d());
            this.var_432.sub_7c(this.var_531.sub_12b() + 0.01f * this.var_454.sub_12b(), this.var_531.sub_135() + 0.01f * this.var_454.sub_135(), this.var_531.sub_19d() + 0.01f * this.var_454.sub_19d());
            this.var_531.sub_7c(this.var_432.sub_12b(), this.var_432.sub_135(), this.var_432.sub_19d());
        }
        this.var_454.sub_7c(f * var_de7.sub_12b(), f * var_de7.sub_135(), f * var_de7.sub_19d());
        this.var_454.sub_32(this.var_4b2.sub_12b(), this.var_4b2.sub_135(), this.var_4b2.sub_19d());
        this.sub_405();
        this.var_454.sub_7c(this.var_688 * this.var_454.sub_135() + this.var_67e * this.var_454.sub_12b(), -this.var_67e * this.var_454.sub_135() + this.var_688 * this.var_454.sub_12b(), this.var_454.sub_19d());
        if (this.var_454.sub_373() > this.sub_b6().sub_b0()) {
            this.var_454.sub_324();
            this.var_454.sub_259(this.var_454.sub_12b() * this.sub_b6().sub_b0());
            this.var_454.sub_2b9(this.var_454.sub_135() * this.sub_b6().sub_b0());
        }
        this.var_432.sub_7c(this.var_531.sub_12b() + f * this.var_454.sub_12b(), this.var_531.sub_135() + f * this.var_454.sub_135(), this.var_531.sub_19d() + f * this.var_454.sub_19d());
        f = this.var_97a.sub_2ce(this.var_432.sub_12b() - 0.3f * this.var_67e, this.var_432.sub_135() - 0.3f * this.var_67e);
        this.var_5a8 = true;
        this.var_133e = f *= Class_46d.var_cc;
        f5 = f - this.var_432.sub_19d();
        if (f2 > 0.01f) {
            this.var_5a8 = false;
        } else if (Math.abs(f5) <= 2.5f) {
            this.var_432.sub_2dd(f);
            if (this.var_432.sub_12b() - this.var_75.sub_140().sub_12b() != 0.0f) {
                this.var_454.sub_2dd(this.var_454.sub_12b() * (this.var_432.sub_19d() - this.var_75.sub_140().sub_19d()) / (this.var_432.sub_12b() - this.var_75.sub_140().sub_12b()));
            } else if (this.var_432.sub_135() - this.var_75.sub_140().sub_135() != 0.0f) {
                this.var_454.sub_2dd(this.var_454.sub_135() * (this.var_432.sub_19d() - this.var_75.sub_140().sub_19d()) / (this.var_432.sub_135() - this.var_75.sub_140().sub_135()));
            } else {
                this.var_454.sub_2dd(0.0f);
            }
            if (!this.var_75.sub_a61() && this.var_454.sub_19d() < -0.3f) {
                this.var_454.sub_2dd(0.0f);
            }
        }
        f = this.var_97a.sub_2ce(this.var_432.sub_12b() + 0.6f * this.var_67e, this.var_432.sub_135() + 0.6f * this.var_688);
        f5 = this.var_97a.sub_2ce(this.var_432.sub_12b() - 0.6f * this.var_67e, this.var_432.sub_135() - 0.6f * this.var_688);
        float f7 = this.var_97a.sub_2ce(this.var_432.sub_12b() - 0.3f * this.var_688, this.var_432.sub_135() + 0.3f * this.var_67e);
        f3 = this.var_97a.sub_2ce(this.var_432.sub_12b() + 0.3f * this.var_688, this.var_432.sub_135() - 0.3f * this.var_67e);
        this.var_b15 = false;
        if (this.var_5a8) {
            this.var_ea9.sub_7c(1.2f, 0.0f, Class_46d.var_cc * (f - f5));
            this.var_ed3.sub_7c(0.0f, 0.6f, Class_46d.var_cc * (f3 - f7));
            this.var_b15 = true;
            this.var_37b.sub_3ce(this.var_ed3, this.var_ea9);
        }
    }

    public final void sub_3f9() {
        this.var_67e = (float)Math.sin(this.var_75.sub_74f());
        this.var_688 = (float)Math.cos(this.var_75.sub_74f());
        this.var_454.sub_32(4.0f, 0.0f, 0.0f);
        this.var_75.sub_7f6(this.var_688 * this.var_454.sub_135() + this.var_67e * this.var_454.sub_12b(), -this.var_67e * this.var_454.sub_135() + this.var_688 * this.var_454.sub_12b(), this.var_454.sub_19d());
    }

    protected void sub_405() {
    }

    public final void sub_42f() {
        this.var_12e8 = true;
    }

    public final int sub_459(float f) {
        int n = 0;
        this.var_f6e.sub_26(this.var_75.sub_140(), this.var_432);
        this.var_f58.sub_7c(-this.var_75.sub_140().sub_19d(), -this.var_432.sub_19d(), 0.0f);
        Class_4d8.var_5f.sub_26(this.var_75.sub_140(), this.var_432);
        Class_4d8.var_b7.sub_7c(-this.var_75.sub_140().sub_19d(), -this.var_432.sub_19d(), 0.0f);
        this.sub_97c();
        if (this.var_97a.sub_1b8()) {
            float f2;
            float f3;
            float f4;
            Class_1022 class_1022;
            Class_1022 class_10222 = this;
            float f5 = 0.3f;
            float f6 = class_1022.var_75.sub_6a7() < 1.0f && Class_2b1.var_b25 == 2 && !var_13af ? 0.8f : 0.5f;
            Class_141f class_141f = Class_4d8.var_93;
            float f7 = f;
            Class_1022 class_10223 = this;
            float f8 = Class_1773.sub_475(class_10223.var_454, class_141f.sub_251());
            float f9 = class_10223.var_454.sub_232();
            f9 = 0.2f + (class_10223.sub_b6().sub_b0() - f9) / class_10223.sub_b6().sub_b0();
            if (f4 > 1.0f) {
                f9 = 1.0f;
            }
            class_10223.var_ae9.sub_86(class_10223.var_454.sub_12b() - f8 * 1.0f * class_141f.sub_189(), class_10223.var_454.sub_135() - f8 * 1.0f * class_141f.sub_21b());
            class_10223.var_ae9.sub_294();
            f8 = class_10223.var_ae9.sub_10b() * class_141f.sub_189() + class_10223.var_ae9.sub_188() * class_141f.sub_21b();
            f8 = 1.0f - Math.abs(f8);
            f8 += f9;
            class_10223.var_ae9.sub_31(class_141f.sub_189() * (f8 /= 2.0f) * 4.0f * f7, class_141f.sub_21b() * f8 * 4.0f * f7);
            f7 = f6 * class_10223.var_454.sub_232();
            if (f3 < 2.0f) {
                f7 = 2.0f;
            }
            class_10223.var_ae9.sub_294();
            class_10223.var_ae9.sub_3a6(f7);
            f7 = class_10223.var_454.sub_19d();
            if (class_10223.var_5a8 && class_10223.var_577 != null && class_10223.var_577.sub_f6() != 0.0f) {
                class_10223.sub_4ac();
                f7 = -(class_10223.var_577.sub_92() * class_10223.var_ae9.sub_10b() + class_10223.var_577.sub_b1() * class_10223.var_ae9.sub_188()) / class_10223.var_577.sub_f6();
            }
            class_10223.var_75.sub_7f6(class_10223.var_ae9.sub_10b(), class_10223.var_ae9.sub_188(), f7);
            class_10223.var_ae9.sub_86(class_10223.var_688 * class_10223.var_ae9.sub_188() + class_10223.var_67e * class_10223.var_ae9.sub_10b(), -class_10223.var_67e * class_10223.var_ae9.sub_188() + class_10223.var_688 * class_10223.var_ae9.sub_10b());
            class_10223.var_75.sub_952(class_10223.var_ae9.sub_10b(), class_10223.var_ae9.sub_188());
            f7 = 0.3f * class_10223.var_75.sub_a3b() * class_10223.var_75.sub_9d3();
            if (f2 < 1.5f && f7 > 0.0f) {
                f7 = 1.5f;
            }
            if (f7 > -1.5f && f7 < 0.0f) {
                f7 = -1.5f;
            }
            if (class_10223.var_4a5.sub_12b() >= 0.0f) {
                class_10223.var_75.sub_847(f7);
            } else {
                class_10223.var_75.sub_847(-f7);
            }
            class_10223.sub_5be();
            n = 1;
        }
        return n;
    }

    protected void sub_4ac() {
        this.var_577 = this.var_97a.sub_2de(this.var_75.sub_89(), this.var_75.sub_a2());
    }

    protected final void sub_4f9(Class_141f class_141f, Class_b7e class_b7e, float f, float f2, Class_b7e class_b7e2) {
        float f3;
        var_e3c.sub_24b(class_b7e, this.var_454);
        float f4 = -class_141f.sub_3a7(var_e3c);
        this.var_ae9.sub_ba(class_141f.sub_251());
        this.var_ae9.sub_3a6(f4 * 2.0f);
        this.var_ae9.sub_31(var_e3c.sub_12b(), var_e3c.sub_135());
        this.var_ae9.sub_397(this.var_ae9, class_b7e);
        this.var_ae9.sub_294();
        this.var_ae9.sub_3a6(this.var_454.sub_232() * f);
        this.var_ae9.sub_2d1(class_b7e2.sub_12b() * (0.75f - f), class_b7e2.sub_135() * (1.0f - f));
        float f5 = this.var_454.sub_19d();
        if (this.var_5a8 && this.var_577 != null && this.var_577.sub_f6() != 0.0f) {
            this.sub_4ac();
            f5 = -(this.var_577.sub_92() * this.var_ae9.sub_10b() + this.var_577.sub_b1() * this.var_ae9.sub_188()) / this.var_577.sub_f6();
        }
        this.var_75.sub_7f6(this.var_ae9.sub_10b(), this.var_ae9.sub_188(), f5);
        this.var_ae9.sub_86(this.var_688 * this.var_ae9.sub_188() + this.var_67e * this.var_ae9.sub_10b(), -this.var_67e * this.var_ae9.sub_188() + this.var_688 * this.var_ae9.sub_10b());
        this.var_75.sub_952(this.var_ae9.sub_10b(), this.var_ae9.sub_188());
        f5 = f2 * this.var_75.sub_a3b() * this.var_75.sub_9d3();
        if (f3 < 1.5f && f5 > 0.0f) {
            f5 = 1.5f;
        }
        if (f5 > -1.5f && f5 < 0.0f) {
            f5 = -1.5f;
        }
        if (this.var_4a5.sub_12b() >= 0.0f) {
            this.var_75.sub_847(f5);
            return;
        }
        this.var_75.sub_847(-f5);
    }

    /*
     * Unable to fully structure code
     */
    public boolean sub_50a(Class_1022 var1_1, boolean var2_4) {
        block9: {
            var4_6 = this;
            if (!var4_6.var_99d) {
                var4_6 = this;
                var3_7 = var4_6.var_432;
            } else {
                var4_6 = this;
                var3_7 = var4_6.var_75.sub_140();
            }
            var4_6 = var1_1;
            if (!var4_6.var_99d) {
                var4_6 = var1_1;
                var4_6 = var4_6.var_432;
            } else {
                var4_6 = var1_1;
                var4_6 = var4_6.var_75.sub_140();
            }
            var3_8 = Class_1773.sub_53c(var3_7, (Class_b7e)var4_6);
            if (!(v0 < 0.9f)) break block9;
            var1_1.sub_115();
            this.sub_5be();
            var1_1.sub_5be();
            if (!var2_4) {
                return true;
            }
            v1 = this;
            var4_6 = v1;
            var4_6 = var1_1;
            var2_5 = Class_b7e.sub_41f(v1.var_75.sub_140(), var4_6.var_75.sub_140());
            v2 = this;
            var4_6 = v2;
            var4_6 = this;
            this.var_ea9.sub_47e(v2.var_432, var4_6.var_75.sub_140(), 0.0f);
            v3 = var1_1;
            var4_6 = v3;
            var4_6 = var1_1;
            this.var_ed3.sub_47e(v3.var_432, var4_6.var_75.sub_140(), 0.0f);
            this.var_f6e.sub_26(this.var_ed3, this.var_ea9);
            if (!(var2_5 - var3_8 < 0.1f)) ** GOTO lbl-1000
            var4_6 = this;
            if (!(v4.var_75.sub_6a7() < 0.1f)) ** GOTO lbl-1000
            var4_6 = var1_1;
            if (v5.var_75.sub_6a7() < 0.1f) {
                var4_6 = var1_1;
                this.sub_4f9(this.var_f6e, this.var_ea9, 1.0f, 0.5f, var4_6.var_454);
                var4_6 = this;
                var1_1.sub_4f9(this.var_f6e, this.var_ed3, 1.0f, 0.5f, var4_6.var_454);
            } else lbl-1000:
            // 3 sources

            {
                var4_6 = var1_1;
                this.sub_4f9(this.var_f6e, this.var_ea9, 0.1f, 0.5f, var4_6.var_454);
                var4_6 = this;
                var1_1.sub_4f9(this.var_f6e, this.var_ed3, 0.1f, 0.5f, var4_6.var_454);
            }
            var4_6 = this;
            var4_6 = var1_1;
            if (v6.var_8e2 > v7.var_8e2) {
                var4_6 = this;
                var4_6 = var1_1;
                if ((double)(v8.var_75.sub_136() - v9.var_75.sub_136()) < 0.3) {
                    var1_2 = 0.25f;
                    var1_3 = var1_1;
                    var1_1.var_1247 = 0.25f;
                }
            }
            return true;
        }
        return false;
    }

    public final void sub_544(float f) {
        Class_1022 class_1022 = this;
        if (class_1022.var_99d) {
            return;
        }
        int n = Class_c8c.sub_e4(this.var_75.sub_7e9());
        float f2 = this.var_75.sub_7e9() + this.var_5cf * f;
        int n2 = Class_c8c.sub_e4(f2);
        if (this.var_75.sub_6a7() < this.sub_b6().sub_a() && n != 0 && n2 != 0 && n != n2) {
            f2 = 0.0f;
        }
        float f3 = (float)Math.sin(this.var_75.sub_74f() + f * f2);
        f = (float)Math.cos(this.var_75.sub_74f() + f * f2);
        this.var_73e.sub_86(f3, f);
    }

    public final boolean sub_598() {
        return this.var_99d;
    }

    public void sub_5be() {
        this.var_99d = true;
        Class_1022 class_1022 = this;
        Class_1022 class_10222 = class_1022;
        Class_1022 class_10223 = this;
        class_10222 = class_10223;
        class_10222 = this;
        this.var_432.sub_7c(class_1022.var_75.sub_89(), class_10223.var_75.sub_a2(), class_10222.var_75.sub_136());
    }

    public final int sub_5f0() {
        return this.var_7a2 * this.var_97a.sub_5e() + this.var_1106;
    }

    public final int sub_610() {
        return this.var_10bb;
    }

    public void sub_61a(float f) {
        this.var_95c = 0.0f;
        this.var_75.sub_7f6(this.var_454.sub_12b(), this.var_454.sub_135(), this.var_454.sub_19d());
        this.var_106c = false;
        int n = this.var_97a.sub_8a(this.var_75.sub_89(), this.var_75.sub_a2(), this.var_432.sub_12b(), this.var_432.sub_135());
        if (n >= 0) {
            this.var_10bb = this.var_831;
            this.var_1106 = n;
            this.var_106c = true;
        }
        this.var_75.sub_1d7(this.var_432.sub_12b(), this.var_432.sub_135(), this.var_432.sub_19d(), this.var_5a8);
        n = Class_c8c.sub_e4(this.var_75.sub_7e9());
        this.var_75.sub_885(this.var_5cf * f);
        int n2 = Class_c8c.sub_e4(this.var_75.sub_7e9());
        if (this.var_75.sub_6a7() < this.sub_b6().sub_a() && n != 0 && n2 != 0 && n != n2) {
            this.var_75.sub_847(0.0f);
        }
        if (this.var_b15) {
            this.var_273 = true;
            this.var_75.sub_553(Class_c8c.sub_238(this.var_37b.sub_135()));
            this.var_75.sub_409(Class_c8c.sub_238(this.var_37b.sub_12b()));
        } else if (this.var_273) {
            this.var_273 = false;
        } else {
            this.var_75.sub_409(0.3f);
        }
        this.var_75.sub_49c(f);
        this.var_75.sub_8a3(f * (this.var_75.sub_7e9() + this.var_102.sub_56a()));
        this.var_75.sub_356();
        this.var_95c = 0.0f;
    }

    public final Class_1964 sub_63b() {
        return this.var_75;
    }

    public final void sub_655(float f, float f2, float f3, Class_14d3 object) {
        float f4 = 0.0f;
        float f5 = 0.0f;
        if (Class_14d3.var_843 > 0) {
            if (this.var_fc7 == 0) {
                f4 = 0.0f + 0.3f * Class_46d.var_cc;
                f5 = 0.0f + -0.1f * Class_46d.var_cc;
            } else if (this.var_fc7 == 1) {
                f4 = 0.0f + 0.3f * Class_46d.var_cc;
                f5 = 0.0f + 0.1f * Class_46d.var_cc;
            } else if (this.var_fc7 == 2) {
                f5 = 0.0f + -0.1f * Class_46d.var_cc;
            } else if (this.var_fc7 == 3) {
                f5 = 0.0f + 0.1f * Class_46d.var_cc;
            } else if (this.var_fc7 == 4) {
                f4 = 0.0f - 0.3f * Class_46d.var_cc;
                f5 = 0.0f + -0.1f * Class_46d.var_cc;
            } else if (this.var_fc7 == 5) {
                f4 = 0.0f - 0.3f * Class_46d.var_cc;
                f5 = 0.0f + 0.1f * Class_46d.var_cc;
            }
        } else if (!((Class_14d3)object).var_ddc) {
            f4 = 0.0f + 0.3f * Class_46d.var_cc;
        }
        object = this.var_97a.sub_231(this.var_97a.sub_26b(), this.var_97a.sub_28c());
        int n = 2 - ((Class_8a1)object).var_161;
        float f6 = Class_410.sub_2f2(2 - n, f4, f5);
        f5 = Class_410.sub_313(2 - n, f4, f5);
        f4 = f6;
        this.var_75.sub_188(f + f5, f2 + f4, 0.0f);
        this.var_75.sub_709(f3);
        this.var_1cb.sub_b5(this.var_75.sub_89(), this.var_75.sub_a2(), this.var_75.sub_136());
        this.sub_96f();
    }

    public Class_16cd sub_b6() {
        return this.var_102;
    }

    public void sub_72(float f) {
    }

    public final Class_b7e sub_6b4() {
        return this.var_432;
    }

    public final Class_b7e sub_6f3() {
        return this.var_454;
    }

    public void sub_749(float f) {
        this.var_95c += f;
        if (this.var_95c > 0.1f) {
            Class_1022 class_1022 = this;
            class_1022.var_75.sub_847(0.0f);
            class_1022 = this;
            class_1022.var_75.sub_7f6(0.0f, 0.0f, 0.0f);
            class_1022 = this;
            class_1022.var_75.sub_2b2(0.0f);
        }
    }

    public final Class_1773 sub_785() {
        return this.var_6f6;
    }

    public final boolean sub_7e6() {
        return this.var_106c;
    }

    public final int sub_7fe() {
        if (this.var_1157) {
            return this.var_7a2 - 1;
        }
        return -1;
    }

    public final void sub_84e(int n, Class_14d3 class_14d3) {
        float f;
        float f2;
        if (!class_14d3.var_ddc) {
            this.var_1294 = false;
        }
        if (!this.var_1019 && !this.var_1294) {
            this.var_831 += n;
            this.var_890 += n;
        }
        this.var_1157 = false;
        Class_1022 class_1022 = this;
        float f3 = this.var_97a.sub_45b(class_1022.var_75, this.var_90d);
        if (f2 < 0.0f) {
            return;
        }
        float f4 = f3 - this.var_8cd;
        if (f > 0.8f) {
            --this.var_7a2;
        } else if (f4 < -0.9f || f3 > 1.0f) {
            if (this.var_7a2 == this.var_7d0) {
                if (this.var_872 == 0 || this.var_872 > this.var_890) {
                    this.var_872 = this.var_890;
                }
                this.var_890 = 0;
                ++this.var_7d0;
                this.var_1157 = true;
            }
            ++this.var_7a2;
        }
        this.var_8cd = f3;
        this.var_8e2 = (float)this.var_7a2 + this.var_8cd;
        if (this.var_7a2 >= 0) {
            this.var_1294 = false;
        }
    }

    public final int sub_870() {
        return this.var_890;
    }

    public final int sub_8a7() {
        return this.var_831;
    }

    public final int sub_8fe() {
        return this.var_872;
    }

    public final float sub_914() {
        return this.var_8e2;
    }

    public final int sub_93f() {
        return this.var_7d0;
    }

    protected void sub_96f() {
        this.var_1cb.sub_d7(-this.var_75.sub_74f() / (float)Math.PI * 180.0f, 0.0f, 0.0f, 1.0f);
        this.var_1cb.sub_f7(this.var_75.sub_528() / (float)Math.PI * 180.0f, 1.0f, 0.0f, 0.0f);
        Class_1022 class_1022 = this;
        this.var_1cb.sub_f7(-this.var_75.sub_615() / (float)Math.PI * 180.0f + class_1022.var_75.var_8a2, 0.0f, 1.0f, 0.0f);
    }

    protected void sub_97c() {
        Class_4d8.var_1a4 = true;
    }

    public void sub_33() {
    }

    public boolean sub_43() {
        return false;
    }

    public final int sub_9dc() {
        return this.var_54;
    }

    public final int sub_9e9() {
        return this.var_66;
    }

    public final boolean sub_9f5() {
        return this.var_1019;
    }

    public final void sub_a0a() {
        this.var_1019 = true;
    }

    public final int sub_a46() {
        return this.var_7a2;
    }

    public final void sub_a69(DataOutputStream dataOutputStream) {
        dataOutputStream.writeLong(this.var_11e6);
        ++this.var_11e6;
        Class_1022 class_1022 = this;
        dataOutputStream.writeFloat(class_1022.var_75.sub_140().sub_12b());
        class_1022 = this;
        dataOutputStream.writeFloat(class_1022.var_75.sub_140().sub_135());
        class_1022 = this;
        dataOutputStream.writeFloat(class_1022.var_75.sub_140().sub_19d());
        class_1022 = this;
        dataOutputStream.writeFloat(class_1022.var_75.sub_7b7().sub_12b());
        class_1022 = this;
        dataOutputStream.writeFloat(class_1022.var_75.sub_7b7().sub_135());
        class_1022 = this;
        dataOutputStream.writeFloat(class_1022.var_75.sub_7b7().sub_19d());
        class_1022 = this;
        dataOutputStream.writeFloat(class_1022.var_75.sub_74f());
        class_1022 = this;
        dataOutputStream.writeFloat(class_1022.var_75.sub_528());
        class_1022 = this;
        dataOutputStream.writeFloat(class_1022.var_75.sub_615());
        class_1022 = this;
        dataOutputStream.writeFloat(class_1022.var_75.sub_261());
        class_1022 = this;
        dataOutputStream.writeFloat(class_1022.var_75.sub_797());
        class_1022 = this;
        dataOutputStream.writeFloat(class_1022.var_75.sub_99f().sub_10b());
        class_1022 = this;
        dataOutputStream.writeFloat(class_1022.var_75.sub_99f().sub_188());
    }

    public void sub_a9d(DataInputStream dataInputStream) {
    }

    public final void sub_aca(int n) {
        this.var_831 = n;
    }

    public final void sub_ae8(int n) {
        this.sub_b6().sub_5fa(n);
    }
}

