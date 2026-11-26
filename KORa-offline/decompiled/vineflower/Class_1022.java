import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.m3g.Transform;

public class Class_1022 extends Class_bac {
    protected int var_54 = 11141120;
    protected int var_66 = 16711680;
    protected Class_1964 var_75 = null;
    protected Class_16cd var_102 = null;
    private float var_144 = 0.0F;
    private float var_17c = 0.0F;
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
    private float var_5cf = 0.0F;
    private float var_67e = 0.0F;
    private float var_688 = 0.0F;
    private float var_6c3 = 0.5F;
    private Class_1773 var_6f6 = null;
    private Class_1773 var_73e = null;
    private int var_7a2 = 0;
    private int var_7d0 = 0;
    protected int var_831 = 0;
    private int var_872 = 0;
    private int var_890 = 0;
    protected float var_8cd = 0.0F;
    private float var_8e2 = 0.0F;
    private int var_90d = 0;
    protected float var_95c = 0.0F;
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
    protected float var_1247 = 0.0F;
    private boolean var_1294 = true;
    protected boolean var_12e8 = false;
    protected static Class_1253 var_132f = null;
    private float var_133e = 0.0F;
    private Transform var_137c = null;
    private boolean var_1398 = false;
    public static boolean var_13af = false;
    public boolean var_13cf = false;

    public Class_1022(Class_d5e var1, InputStream var2, int var3, Class_a04 var4, int var5) {
        this.var_97a = var4;
        this.var_90d = var3;
        this.var_fc7 = var5;
        this.var_75 = new Class_1964();
        this.var_75.sub_188(0.0F, 0.0F, 0.0F);
        new Class_1773(0.0F, 0.0F);
        new Class_1773(0.0F, 0.0F);
        this.var_6f6 = new Class_1773(0.0F, 0.0F);
        this.var_b6f = new Class_1773(0.0F, 0.0F);
        this.var_bb6 = new Class_1773(0.0F, 0.0F);
        this.var_73e = new Class_1773(0.0F, 0.0F);
        this.sub_9c();
        InputStream var8 = var2;
        Class_1022 var7 = this;

        try {
            var7.var_a1b = Class_6fa.sub_5e(var8);
            var7.var_a31 = Class_6fa.sub_5e(var8);
            var7.var_a88 = Class_6fa.sub_5e(var8);
            Class_6fa.sub_5e(var8);
            var7.var_102.sub_22(var8);
            var8.close();
        } catch (Exception var6) {
        }

        this.sub_163(var1);
        this.var_ae9 = new Class_1773(0.0F, 0.0F);
        this.var_c4a = new Class_1773(0.0F, 0.0F);
        new Class_1773(0.0F, 0.0F);
        new Class_1773(0.0F, 0.0F);
        this.var_37b = new Class_b7e(0.0F, 0.0F, 0.0F);
        this.var_4a5 = new Class_b7e(0.0F, 0.0F, 0.0F);
        this.var_4b2 = new Class_b7e(0.0F, 0.0F, 0.0F);
        this.var_531 = new Class_b7e(0.0F, 0.0F, 0.0F);
        var_cb1 = new Class_b7e(0.0F, 0.0F, 0.0F);
        var_c84 = new Class_b7e(0.0F, 0.0F, 0.0F);
        var_cfa = new Class_b7e(0.0F, 0.0F, 0.0F);
        var_de7 = new Class_b7e(0.0F, 0.0F, 0.0F);
        var_d84 = new Class_b7e(0.0F, 0.0F, 0.0F);
        this.var_454 = new Class_b7e(0.0F, 0.0F, 0.0F);
        this.var_432 = new Class_b7e(0.0F, 0.0F, 0.0F);
        this.var_ea9 = new Class_b7e(0.0F, 0.0F, 0.0F);
        this.var_ed3 = new Class_b7e(0.0F, 0.0F, 0.0F);
        this.var_f58 = new Class_b7e(0.0F, 0.0F, 0.0F);
        var_e3c = new Class_b7e(0.0F, 0.0F, 0.0F);
        this.var_f6e = new Class_141f(0.0F, 0.0F, 0.0F, 0.0F);
        new Class_141f(0.0F, 0.0F, 0.0F, 0.0F);
        this.var_137c = new Transform();
        this.var_e4a = new Transform();
    }

    protected void sub_9c() {
        this.var_102 = new Class_1399();
    }

    protected final void sub_115() {
        this.var_1192 = this.var_1192 + KORa.var_38f.nextInt(10);
    }

    protected final void sub_13a() {
        if (this.var_1192 > 0) {
            this.var_1192 = this.var_1192 - KORa.var_38f.nextInt(2);
        }
    }

    public void sub_163(Class_d5e var1) {
        if (this.var_9c5 != Class_2b1.sub_5b3()) {
            this.sub_229(var1, true);
        }
    }

    public void sub_195(Class_994 var1) {
        if (this.var_9f8 && Class_2b1.sub_5b3() > 0) {
            this.sub_1da(var1);
        }
    }

    public final void sub_1da(Class_994 var1) {
        this.var_137c.setIdentity();
        this.var_137c.postTranslate(this.var_75.sub_89(), this.var_75.sub_a2(), this.var_133e);
        this.var_137c.postTranslate(-0.1F, 0.1F, 0.9F);
        this.var_137c.postRotate(-this.var_75.sub_74f() / (float) Math.PI * 180.0F, 0.0F, 0.0F, 1.0F);
        this.var_137c.postRotate(this.var_75.sub_528() / (float) Math.PI * 180.0F, 1.0F, 0.0F, 0.0F);
        this.var_137c.postRotate(-this.var_75.sub_615() / (float) Math.PI * 180.0F + this.var_75.var_8a2, 0.0F, 1.0F, 0.0F);
        float var2;
        if ((var2 = 1.0F + (this.var_133e - this.var_75.sub_136()) * 0.3F) > 2.5F) {
            var2 = 2.5F;
        }

        this.var_137c.postScale(0.25F * var2, 0.55F * var2, 0.5F);
        var_132f.sub_183(var1, this.var_137c);
        this.var_9f8 = false;
    }

    public void sub_229(Class_d5e var1, boolean var2) {
        if (Class_2b1.sub_5b3() > 1) {
            Class_4c3.var_8f = true;
        }

        if (this.var_9c5 != Class_2b1.sub_5b3()) {
            this.var_9c5 = Class_2b1.sub_5b3();
        }

        if (Class_2b1.sub_5b3() > 0) {
            this.var_1cb = Class_670.var_1bd.sub_1a1("/models/" + this.var_a1b, "/tex/" + this.var_a88, false, "/tex/" + this.var_a88 + "_l");
        } else {
            this.var_1cb = Class_670.var_1bd.sub_111("/models/" + this.var_a31, "/tex/" + this.var_a88, false);
        }

        if (Class_2b1.sub_5b3() > 0 && Class_2b1.sub_883() && var_132f == null) {
            try {
                var_132f = new Class_1253(var1.sub_18d("/tex/shadow.png", true), true, true);
            } catch (IOException var3) {
            }
        }

        this.var_1cb.sub_b5(this.var_75.sub_89(), this.var_75.sub_a2(), this.var_75.sub_136());
        this.sub_96f();
    }

    public final void sub_247(Class_994 var1) {
        if (this.var_1cb.var_12e != null) {
            float var2 = Class_a40.sub_5f().sub_9f() / 360.0F;
            float var3 = -this.var_75.sub_528();
            this.var_e4a.setIdentity();
            this.var_e4a.postTranslate(var2, var3, 0.0F);
            this.var_1cb.var_12e.setTransform(this.var_e4a);
        }

        this.var_1cb.sub_b5(this.var_75.sub_89(), this.var_75.sub_a2(), this.var_75.sub_136());
        this.sub_96f();
        if (var_132f != null) {
            this.var_9f8 = true;
            if (!Class_2b1.sub_783()) {
                this.sub_195(var1);
            }
        }

        var1.sub_1e3(this.var_1cb);
        if (!this.var_1398) {
            this.var_1cb.sub_eb();
        }

        this.var_1398 = false;
    }

    public final void sub_55(float var1) {
        if (!this.var_1019) {
            this.var_2f7 = false;
            if (this.var_75.sub_261() < 0.0F) {
                this.var_75.sub_34b();
            } else {
                this.var_75.sub_2e1(this.sub_b6().sub_4b() * var1);
                if (this.var_75.sub_261() > this.sub_b6().sub_f()) {
                    this.var_75.sub_2b2(this.sub_b6().sub_f());
                }
            }
        }
    }

    public final void sub_7f(float var1) {
        if (!this.var_1019) {
            this.var_2f7 = false;
            if (!this.var_75.sub_ad8() && this.var_75.sub_6a7() > 0.1F) {
                this.var_75.sub_34b();
                this.var_1cb.sub_c3();
                this.var_1398 = true;
            } else {
                this.var_75.sub_2e1(-this.sub_b6().sub_4b() * var1);
                if (this.var_75.sub_261() < this.sub_b6().sub_34e()) {
                    this.var_75.sub_2b2(this.sub_b6().sub_34e());
                }
            }
        }
    }

    private void sub_28c(float var1) {
        if (!this.var_1019) {
            if (this.var_75.sub_6a7() < 0.01F) {
                this.var_75.sub_3c2(0.0F);
            } else {
                var1 = this.sub_b6().sub_313() * var1;
                float var2 = Math.abs(this.var_75.sub_797());
                if (!this.var_13cf && var2 < 1.0F && this.var_102.sub_5b0() && (Class_2b1.var_b25 != 1 || var_13af) && Class_2b1.sub_b2e() == 0) {
                    if (Class_2b1.var_b25 == 2) {
                        ;
                    }

                    var1 *= 1.4F - 0.4F * var2;
                }

                this.var_13cf = false;
                this.var_75.sub_3e9(var1);
                if (!(this.var_75.sub_6a7() > 0.0F) || (var1 = this.sub_b6().sub_3bc() / this.var_75.sub_6a7()) > this.sub_b6().sub_3de()) {
                    var1 = this.sub_b6().sub_3de();
                }

                if (this.var_75.sub_797() > var1) {
                    this.var_75.sub_3c2(var1);
                }
            }
        }
    }

    public final void sub_2f0(float var1) {
        if (!this.var_1019) {
            this.var_2bc = false;
            if (this.var_75.sub_6a7() < 0.01F) {
                this.var_75.sub_3c2(0.0F);
            } else {
                this.var_75.sub_3c2(this.var_75.sub_ad8() ? this.sub_b6().sub_3de() * var1 : -this.sub_b6().sub_3de() * var1);
            }
        }
    }

    private void sub_2fb(float var1) {
        if (!this.var_1019) {
            if (this.var_75.sub_6a7() < 0.01F) {
                this.var_75.sub_3c2(0.0F);
            } else {
                var1 = -this.sub_b6().sub_313() * var1;
                float var2 = Math.abs(this.var_75.sub_797());
                if (!this.var_13cf && var2 < 1.0F && this.var_102.sub_5b0() && (Class_2b1.var_b25 != 1 || var_13af) && Class_2b1.sub_b2e() == 0) {
                    if (Class_2b1.var_b25 == 2) {
                        ;
                    }

                    var1 *= 1.4F - 0.4F * var2;
                }

                this.var_13cf = false;
                this.var_75.sub_3e9(var1);
                if (!(this.var_75.sub_6a7() > 0.0F) || (var1 = this.sub_b6().sub_3bc() / this.var_75.sub_6a7()) > this.sub_b6().sub_3de()) {
                    var1 = this.sub_b6().sub_3de();
                }

                if (this.var_75.sub_797() < -var1) {
                    this.var_75.sub_3c2(-var1);
                }
            }
        }
    }

    public final void sub_dd(float var1) {
        if (!this.var_1019) {
            this.var_2bc = false;
            if (!this.var_75.sub_ad8()) {
                this.sub_28c(var1);
            } else {
                this.sub_2fb(var1);
            }
        }
    }

    public final void sub_10e(float var1) {
        if (!this.var_1019) {
            this.var_2bc = false;
            if (!this.var_75.sub_ad8()) {
                this.sub_2fb(var1);
            } else {
                this.sub_28c(var1);
            }
        }
    }

    public final void sub_35e(float var1) {
        if ((this.var_2f7 || !this.var_75.sub_a61()) && this.var_75.sub_7b7().sub_232() > 10.0F) {
            if (this.var_75.sub_a61()) {
                this.var_75.sub_7b7().sub_2fc(1.0F - var1 * (this.var_75.sub_7b7().sub_232() - 10.0F) / 13.0F / 1.7F);
            } else {
                this.var_75.sub_7b7().sub_2fc(1.0F - var1 * (this.var_75.sub_7b7().sub_232() - 10.0F) / 13.0F / 2.0F);
            }
        }

        this.sub_371(var1);
        this.sub_3cb(var1);
        this.var_75.sub_968(var1 * this.sub_b6().sub_527());
    }

    public void sub_371(float var1) {
        if (!this.var_2f7) {
            this.var_2f7 = true;
        } else {
            if (this.var_75.sub_261() > 0.0F) {
                this.var_75.sub_2e1(-this.sub_b6().sub_40e() * var1);
                if (this.var_75.sub_261() < 0.0F) {
                    this.var_75.sub_2b2(0.0F);
                    return;
                }
            } else {
                this.var_75.sub_2e1(this.sub_b6().sub_40e() * var1);
                if (this.var_75.sub_261() > 0.0F) {
                    this.var_75.sub_2b2(0.0F);
                }
            }
        }
    }

    public void sub_3cb(float var1) {
        if (!this.var_2bc) {
            this.var_2bc = true;
        } else {
            if (this.var_75.sub_797() > 0.0F) {
                if (Class_2b1.var_b25 == 2 && !var_13af) {
                    this.var_75.sub_3e9(-this.sub_b6().sub_42e() * var1 * 2.0F);
                } else {
                    this.var_75.sub_3e9(-this.sub_b6().sub_42e() * var1);
                }

                if (this.var_75.sub_797() < 0.0F) {
                    this.var_75.sub_3c2(0.0F);
                    return;
                }
            } else {
                if (Class_2b1.var_b25 == 2 && !var_13af) {
                    this.var_75.sub_3e9(this.sub_b6().sub_42e() * var1 * 2.0F);
                } else {
                    this.var_75.sub_3e9(this.sub_b6().sub_42e() * var1);
                }

                if (this.var_75.sub_797() > 0.0F) {
                    this.var_75.sub_3c2(0.0F);
                }
            }
        }
    }

    public void sub_3df(float var1) {
        this.var_99d = false;
        this.var_67e = (float)Math.sin((double)this.var_75.sub_74f());
        this.var_688 = (float)Math.cos((double)this.var_75.sub_74f());
        float var4 = this.var_688;
        float var3 = this.var_67e;
        this.var_6f6.sub_86(var3, var4);
        this.var_6f6.sub_294();
        this.var_4a5
            .sub_7c(
                this.var_688 * this.var_75.sub_7b7().sub_135() + this.var_67e * this.var_75.sub_7b7().sub_12b(),
                -this.var_67e * this.var_75.sub_7b7().sub_135() + this.var_688 * this.var_75.sub_7b7().sub_12b(),
                this.var_75.sub_7b7().sub_19d()
            );
        this.var_75.sub_ac4(this.var_4a5.sub_12b() < 0.0F);
        if (Math.abs(this.var_4a5.sub_12b()) < 0.001F) {
            this.var_4a5.sub_259(0.0F);
        }

        if (Math.abs(this.var_4a5.sub_135()) < 0.001F) {
            this.var_4a5.sub_2b9(0.0F);
        }

        if (Math.abs(this.var_4a5.sub_19d()) < 0.001F) {
            this.var_4a5.sub_2dd(0.0F);
        }

        float var2 = this.sub_b6().sub_114() * 0.5F * this.var_75.sub_7e9();
        if (this.var_4a5.sub_12b() < 0.0F) {
            var2 = (float)Class_c8c.sub_204((double)var2, (double)(-this.var_4a5.sub_12b()));
            var3 = (float)Class_c8c.sub_204((double)this.var_4a5.sub_135(), (double)(-this.var_4a5.sub_12b()));
        } else if (this.var_4a5.sub_12b() > 0.0F) {
            var2 = (float)Class_c8c.sub_204((double)var2, (double)this.var_4a5.sub_12b());
            var3 = (float)Class_c8c.sub_204((double)this.var_4a5.sub_135(), (double)this.var_4a5.sub_12b());
        } else {
            var2 = 0.0F;
            var3 = 0.0F;
        }

        if (Math.abs(var2) < 0.01F) {
            var2 = 0.0F;
        }

        if (Math.abs(var3) < 0.01F) {
            var3 = 0.0F;
        }

        var4 = var3 + var2 - this.var_75.sub_797();
        var2 = var3 - var2;
        this.var_75.sub_10(var2);
        if (!this.var_75.sub_a61()) {
            var4 = 0.0F;
            var2 = 0.0F;
        }

        this.var_b6f
            .sub_86(0.0F, this.sub_b6().sub_2ba() * Math.max(-this.sub_b6().sub_f4(), Math.min(this.sub_b6().sub_f4(), this.sub_b6().sub_12d() * var4)));
        if (this.var_75.sub_394() > 0.0F) {
            this.var_bb6
                .sub_86(
                    0.0F,
                    this.sub_b6().sub_2ba()
                        * this.var_6c3
                        * Math.max(-this.sub_b6().sub_f4(), Math.min(this.sub_b6().sub_f4(), this.sub_b6().sub_11a() * var2))
                );
        } else {
            this.var_bb6
                .sub_86(0.0F, this.sub_b6().sub_2ba() * Math.max(-this.sub_b6().sub_f4(), Math.min(this.sub_b6().sub_f4(), this.sub_b6().sub_11a() * var2)));
        }

        if (Math.abs(this.var_b6f.sub_188()) > 0.0F && Math.abs(this.var_144) > 0.0F && this.var_75.sub_6a7() < 0.4F) {
            this.var_b6f.sub_1c8((this.var_b6f.sub_188() + this.var_144) / 2.0F);
        }

        if (Math.abs(this.var_bb6.sub_188()) > 0.0F && Math.abs(this.var_17c) > 0.0F && this.var_75.sub_6a7() < 0.4F) {
            this.var_bb6.sub_1c8((this.var_bb6.sub_188() + this.var_17c) / 2.0F);
        }

        this.var_17c = this.var_bb6.sub_188();
        this.var_144 = this.var_b6f.sub_188();
        this.var_577 = null;
        if (this.var_75.sub_a61()) {
            this.var_577 = this.var_97a.sub_2de(this.var_75.sub_89(), this.var_75.sub_a2());
            var2 = (this.var_577.sub_92() * this.var_67e + this.var_577.sub_b1() * this.var_688) / this.var_577.sub_f6();
            var_c84.sub_7c(
                100.0F * (this.var_75.sub_261() - this.sub_b6().sub_8b() * this.var_75.sub_394() * (float)Class_c8c.sub_e4(this.var_4a5.sub_12b())), 0.0F, 0.0F
            );
            var_cb1.sub_7c((float)(-Class_c8c.sub_e4(var2)), 0.0F, 0.0F);
            var_cb1.sub_2dd(Math.abs(var_cb1.sub_12b() * var2));
            var_c84.sub_2dd(Math.abs(var_c84.sub_12b() * var2));
            var2 *= var2;
            var_cb1.sub_2fc(19.6F * this.sub_b6().sub_21f() * var2 / (float)Math.sqrt((double)(var2 + 1.0F)));
        } else {
            var_c84.sub_7c(0.0F, 0.0F, 0.0F);
            if (Class_2b1.var_b25 == 2 && !var_13af) {
                if (this.var_75.sub_136() - this.var_97a.sub_2ce(this.var_75.sub_89() - 0.3F * this.var_67e, this.var_75.sub_a2() - 0.3F * this.var_67e)
                    < -5.0F) {
                    var_cb1.sub_7c(0.0F, 0.0F, 9.8F * this.sub_b6().sub_21f() / 2.4F);
                } else {
                    var_cb1.sub_7c(0.0F, 0.0F, 9.8F * this.sub_b6().sub_21f());
                }
            } else {
                var_cb1.sub_7c(0.0F, 0.0F, 9.8F * this.sub_b6().sub_21f());
            }
        }

        var_cfa.sub_7c(
            -(this.sub_b6().sub_4de() * this.var_4a5.sub_12b()) + this.sub_b6().sub_47e() * this.var_4a5.sub_12b() * Math.abs(this.var_4a5.sub_12b()),
            -(this.sub_b6().sub_4de() * this.var_4a5.sub_135()) + this.sub_b6().sub_47e() * this.var_4a5.sub_135() * Math.abs(this.var_4a5.sub_135()),
            -(this.sub_b6().sub_4de() * this.var_4a5.sub_19d())
        );
        this.var_c4a
            .sub_86(
                (float)Math.sin((double)this.var_75.sub_797()) * this.var_b6f.sub_10b() + this.var_bb6.sub_10b(),
                (float)Math.cos((double)this.var_75.sub_797()) * this.var_b6f.sub_188() + this.var_bb6.sub_188()
            );
        var_d84.sub_7c(
            var_c84.sub_12b() + this.var_c4a.sub_10b() + var_cfa.sub_12b() + var_cb1.sub_12b(),
            var_c84.sub_135() + this.var_c4a.sub_188() + var_cfa.sub_135() + var_cb1.sub_135(),
            var_c84.sub_19d() + var_cb1.sub_19d() + var_cfa.sub_19d()
        );
        if (this.var_75.sub_6a7() < 0.2F && Math.abs(var_d84.sub_12b()) < Math.abs(var_d84.sub_135()) && this.var_75.sub_9d3() <= 0.0F) {
            this.var_4a5.sub_2b9(0.0F);
            var_d84.sub_2b9(0.0F);
        }

        var2 = this.sub_b6().sub_18e() * this.var_b6f.sub_188() - this.sub_b6().sub_1c2() * this.var_bb6.sub_188();
        var_de7.sub_7c(var_d84.sub_12b() / this.sub_b6().sub_21f(), var_d84.sub_135() / this.sub_b6().sub_21f(), var_d84.sub_19d() / this.sub_b6().sub_21f());
        this.var_5cf = var2 / this.sub_b6().sub_27c();
        this.var_4b2.sub_7c(this.var_4a5.sub_12b(), this.var_4a5.sub_135(), this.var_4a5.sub_19d());
        this.var_531.sub_7c(this.var_75.sub_89(), this.var_75.sub_a2(), this.var_75.sub_136());

        while (!this.var_5a8 && var1 > 0.01F) {
            var1 -= 0.01F;
            this.var_454.sub_7c(0.01F * var_de7.sub_12b(), 0.01F * var_de7.sub_135(), 0.01F * var_de7.sub_19d());
            this.var_454.sub_32(this.var_4b2.sub_12b(), this.var_4b2.sub_135(), this.var_4b2.sub_19d());
            this.var_454
                .sub_7c(
                    this.var_688 * this.var_454.sub_135() + this.var_67e * this.var_454.sub_12b(),
                    -this.var_67e * this.var_454.sub_135() + this.var_688 * this.var_454.sub_12b(),
                    this.var_454.sub_19d()
                );
            if (this.var_454.sub_373() > this.sub_b6().sub_b0()) {
                this.var_454.sub_324();
                this.var_454.sub_259(this.var_454.sub_12b() * this.sub_b6().sub_b0());
                this.var_454.sub_2b9(this.var_454.sub_135() * this.sub_b6().sub_b0());
            }

            this.var_4b2
                .sub_7c(
                    this.var_688 * this.var_454.sub_135() + this.var_67e * this.var_454.sub_12b(),
                    -this.var_67e * this.var_454.sub_135() + this.var_688 * this.var_454.sub_12b(),
                    this.var_454.sub_19d()
                );
            this.var_432
                .sub_7c(
                    this.var_531.sub_12b() + 0.01F * this.var_454.sub_12b(),
                    this.var_531.sub_135() + 0.01F * this.var_454.sub_135(),
                    this.var_531.sub_19d() + 0.01F * this.var_454.sub_19d()
                );
            this.var_531.sub_7c(this.var_432.sub_12b(), this.var_432.sub_135(), this.var_432.sub_19d());
        }

        this.var_454.sub_7c(var1 * var_de7.sub_12b(), var1 * var_de7.sub_135(), var1 * var_de7.sub_19d());
        this.var_454.sub_32(this.var_4b2.sub_12b(), this.var_4b2.sub_135(), this.var_4b2.sub_19d());
        this.sub_405();
        this.var_454
            .sub_7c(
                this.var_688 * this.var_454.sub_135() + this.var_67e * this.var_454.sub_12b(),
                -this.var_67e * this.var_454.sub_135() + this.var_688 * this.var_454.sub_12b(),
                this.var_454.sub_19d()
            );
        if (this.var_454.sub_373() > this.sub_b6().sub_b0()) {
            this.var_454.sub_324();
            this.var_454.sub_259(this.var_454.sub_12b() * this.sub_b6().sub_b0());
            this.var_454.sub_2b9(this.var_454.sub_135() * this.sub_b6().sub_b0());
        }

        this.var_432
            .sub_7c(
                this.var_531.sub_12b() + var1 * this.var_454.sub_12b(),
                this.var_531.sub_135() + var1 * this.var_454.sub_135(),
                this.var_531.sub_19d() + var1 * this.var_454.sub_19d()
            );
        var1 = this.var_97a.sub_2ce(this.var_432.sub_12b() - 0.3F * this.var_67e, this.var_432.sub_135() - 0.3F * this.var_67e) * Class_46d.var_cc;
        this.var_5a8 = true;
        this.var_133e = var1;
        if ((var2 = var1 - this.var_432.sub_19d()) > 0.01F) {
            this.var_5a8 = false;
        } else if (Math.abs(var2) <= 2.5F) {
            this.var_432.sub_2dd(var1);
            if (this.var_432.sub_12b() - this.var_75.sub_140().sub_12b() != 0.0F) {
                this.var_454
                    .sub_2dd(
                        this.var_454.sub_12b()
                            * (this.var_432.sub_19d() - this.var_75.sub_140().sub_19d())
                            / (this.var_432.sub_12b() - this.var_75.sub_140().sub_12b())
                    );
            } else if (this.var_432.sub_135() - this.var_75.sub_140().sub_135() != 0.0F) {
                this.var_454
                    .sub_2dd(
                        this.var_454.sub_135()
                            * (this.var_432.sub_19d() - this.var_75.sub_140().sub_19d())
                            / (this.var_432.sub_135() - this.var_75.sub_140().sub_135())
                    );
            } else {
                this.var_454.sub_2dd(0.0F);
            }

            if (!this.var_75.sub_a61() && this.var_454.sub_19d() < -0.3F) {
                this.var_454.sub_2dd(0.0F);
            }
        }

        var1 = this.var_97a.sub_2ce(this.var_432.sub_12b() + 0.6F * this.var_67e, this.var_432.sub_135() + 0.6F * this.var_688);
        var2 = this.var_97a.sub_2ce(this.var_432.sub_12b() - 0.6F * this.var_67e, this.var_432.sub_135() - 0.6F * this.var_688);
        var3 = this.var_97a.sub_2ce(this.var_432.sub_12b() - 0.3F * this.var_688, this.var_432.sub_135() + 0.3F * this.var_67e);
        var4 = this.var_97a.sub_2ce(this.var_432.sub_12b() + 0.3F * this.var_688, this.var_432.sub_135() - 0.3F * this.var_67e);
        this.var_b15 = false;
        if (this.var_5a8) {
            this.var_ea9.sub_7c(1.2F, 0.0F, Class_46d.var_cc * (var1 - var2));
            this.var_ed3.sub_7c(0.0F, 0.6F, Class_46d.var_cc * (var4 - var3));
            this.var_b15 = true;
            this.var_37b.sub_3ce(this.var_ed3, this.var_ea9);
        }
    }

    public final void sub_3f9() {
        this.var_67e = (float)Math.sin((double)this.var_75.sub_74f());
        this.var_688 = (float)Math.cos((double)this.var_75.sub_74f());
        this.var_454.sub_32(4.0F, 0.0F, 0.0F);
        this.var_75
            .sub_7f6(
                this.var_688 * this.var_454.sub_135() + this.var_67e * this.var_454.sub_12b(),
                -this.var_67e * this.var_454.sub_135() + this.var_688 * this.var_454.sub_12b(),
                this.var_454.sub_19d()
            );
    }

    protected void sub_405() {
    }

    public final void sub_42f() {
        this.var_12e8 = true;
    }

    public final int sub_459(float var1) {
        byte var2 = 0;
        this.var_f6e.sub_26(this.var_75.sub_140(), this.var_432);
        this.var_f58.sub_7c(-this.var_75.sub_140().sub_19d(), -this.var_432.sub_19d(), 0.0F);
        Class_4d8.var_5f.sub_26(this.var_75.sub_140(), this.var_432);
        Class_4d8.var_b7.sub_7c(-this.var_75.sub_140().sub_19d(), -this.var_432.sub_19d(), 0.0F);
        this.sub_97c();
        if (this.var_97a.sub_1b8()) {
            Class_141f var10002 = Class_4d8.var_93;
            float var10003 = this.var_75.sub_6a7() < 1.0F && Class_2b1.var_b25 == 2 && !var_13af ? 0.8F : 0.5F;
            var1 = 0.3F;
            float var4 = var10003;
            Class_141f var3 = var10002;
            float var5 = Class_1773.sub_475(this.var_454, var3.sub_251());
            float var6 = this.var_454.sub_232();
            if ((var6 = 0.2F + (this.sub_b6().sub_b0() - var6) / this.sub_b6().sub_b0()) > 1.0F) {
                var6 = 1.0F;
            }

            this.var_ae9.sub_86(this.var_454.sub_12b() - var5 * 1.0F * var3.sub_189(), this.var_454.sub_135() - var5 * 1.0F * var3.sub_21b());
            this.var_ae9.sub_294();
            var5 = this.var_ae9.sub_10b() * var3.sub_189() + this.var_ae9.sub_188() * var3.sub_21b();
            var5 = (1.0F - Math.abs(var5) + var6) / 2.0F;
            this.var_ae9.sub_31(var3.sub_189() * var5 * 4.0F * var1, var3.sub_21b() * var5 * 4.0F * var1);
            float var9;
            if ((var9 = var4 * this.var_454.sub_232()) < 2.0F) {
                var9 = 2.0F;
            }

            this.var_ae9.sub_294();
            this.var_ae9.sub_3a6(var9);
            float var10 = this.var_454.sub_19d();
            if (this.var_5a8 && this.var_577 != null && this.var_577.sub_f6() != 0.0F) {
                this.sub_4ac();
                var10 = -(this.var_577.sub_92() * this.var_ae9.sub_10b() + this.var_577.sub_b1() * this.var_ae9.sub_188()) / this.var_577.sub_f6();
            }

            this.var_75.sub_7f6(this.var_ae9.sub_10b(), this.var_ae9.sub_188(), var10);
            this.var_ae9
                .sub_86(
                    this.var_688 * this.var_ae9.sub_188() + this.var_67e * this.var_ae9.sub_10b(),
                    -this.var_67e * this.var_ae9.sub_188() + this.var_688 * this.var_ae9.sub_10b()
                );
            this.var_75.sub_952(this.var_ae9.sub_10b(), this.var_ae9.sub_188());
            float var11;
            if ((var11 = 0.3F * this.var_75.sub_a3b() * this.var_75.sub_9d3()) < 1.5F && var11 > 0.0F) {
                var11 = 1.5F;
            }

            if (var11 > -1.5F && var11 < 0.0F) {
                var11 = -1.5F;
            }

            if (this.var_4a5.sub_12b() >= 0.0F) {
                this.var_75.sub_847(var11);
            } else {
                this.var_75.sub_847(-var11);
            }

            this.sub_5be();
            var2 = 1;
        }

        return var2;
    }

    protected void sub_4ac() {
        this.var_577 = this.var_97a.sub_2de(this.var_75.sub_89(), this.var_75.sub_a2());
    }

    protected final void sub_4f9(Class_141f var1, Class_b7e var2, float var3, float var4, Class_b7e var5) {
        var_e3c.sub_24b(var2, this.var_454);
        float var6 = -var1.sub_3a7(var_e3c);
        this.var_ae9.sub_ba(var1.sub_251());
        this.var_ae9.sub_3a6(var6 * 2.0F);
        this.var_ae9.sub_31(var_e3c.sub_12b(), var_e3c.sub_135());
        this.var_ae9.sub_397(this.var_ae9, var2);
        this.var_ae9.sub_294();
        this.var_ae9.sub_3a6(this.var_454.sub_232() * var3);
        this.var_ae9.sub_2d1(var5.sub_12b() * (0.75F - var3), var5.sub_135() * (1.0F - var3));
        float var7 = this.var_454.sub_19d();
        if (this.var_5a8 && this.var_577 != null && this.var_577.sub_f6() != 0.0F) {
            this.sub_4ac();
            var7 = -(this.var_577.sub_92() * this.var_ae9.sub_10b() + this.var_577.sub_b1() * this.var_ae9.sub_188()) / this.var_577.sub_f6();
        }

        this.var_75.sub_7f6(this.var_ae9.sub_10b(), this.var_ae9.sub_188(), var7);
        this.var_ae9
            .sub_86(
                this.var_688 * this.var_ae9.sub_188() + this.var_67e * this.var_ae9.sub_10b(),
                -this.var_67e * this.var_ae9.sub_188() + this.var_688 * this.var_ae9.sub_10b()
            );
        this.var_75.sub_952(this.var_ae9.sub_10b(), this.var_ae9.sub_188());
        float var8;
        if ((var8 = var4 * this.var_75.sub_a3b() * this.var_75.sub_9d3()) < 1.5F && var8 > 0.0F) {
            var8 = 1.5F;
        }

        if (var8 > -1.5F && var8 < 0.0F) {
            var8 = -1.5F;
        }

        if (this.var_4a5.sub_12b() >= 0.0F) {
            this.var_75.sub_847(var8);
        } else {
            this.var_75.sub_847(-var8);
        }
    }

    public boolean sub_50a(Class_1022 var1, boolean var2) {
        Class_b7e var3;
        if (!this.var_99d) {
            var3 = this.var_432;
        } else {
            var3 = this.var_75.sub_140();
        }

        Class_b7e var4;
        if (!var1.var_99d) {
            var4 = var1.var_432;
        } else {
            var4 = var1.var_75.sub_140();
        }

        float var7;
        if ((var7 = Class_1773.sub_53c(var3, var4)) < 0.9F) {
            var1.sub_115();
            this.sub_5be();
            var1.sub_5be();
            if (!var2) {
                return true;
            } else {
                float var6 = Class_b7e.sub_41f(this.var_75.sub_140(), var1.var_75.sub_140());
                this.var_ea9.sub_47e(this.var_432, this.var_75.sub_140(), 0.0F);
                this.var_ed3.sub_47e(var1.var_432, var1.var_75.sub_140(), 0.0F);
                this.var_f6e.sub_26(this.var_ed3, this.var_ea9);
                if (var6 - var7 < 0.1F && this.var_75.sub_6a7() < 0.1F && var1.var_75.sub_6a7() < 0.1F) {
                    this.sub_4f9(this.var_f6e, this.var_ea9, 1.0F, 0.5F, var1.var_454);
                    var1.sub_4f9(this.var_f6e, this.var_ed3, 1.0F, 0.5F, this.var_454);
                } else {
                    this.sub_4f9(this.var_f6e, this.var_ea9, 0.1F, 0.5F, var1.var_454);
                    var1.sub_4f9(this.var_f6e, this.var_ed3, 0.1F, 0.5F, this.var_454);
                }

                if (this.var_8e2 > var1.var_8e2 && (double)(this.var_75.sub_136() - var1.var_75.sub_136()) < 0.3) {
                    float var5 = 0.25F;
                    var1.var_1247 = 0.25F;
                }

                return true;
            }
        } else {
            return false;
        }
    }

    public final void sub_544(float var1) {
        if (!this.var_99d) {
            int var2 = Class_c8c.sub_e4(this.var_75.sub_7e9());
            float var3;
            int var4 = Class_c8c.sub_e4(var3 = this.var_75.sub_7e9() + this.var_5cf * var1);
            if (this.var_75.sub_6a7() < this.sub_b6().sub_a() && var2 != 0 && var4 != 0 && var2 != var4) {
                var3 = 0.0F;
            }

            float var6 = (float)Math.sin((double)(this.var_75.sub_74f() + var1 * var3));
            var1 = (float)Math.cos((double)(this.var_75.sub_74f() + var1 * var3));
            this.var_73e.sub_86(var6, var1);
        }
    }

    public final boolean sub_598() {
        return this.var_99d;
    }

    public void sub_5be() {
        this.var_99d = true;
        this.var_432.sub_7c(this.var_75.sub_89(), this.var_75.sub_a2(), this.var_75.sub_136());
    }

    public final int sub_5f0() {
        return this.var_7a2 * this.var_97a.sub_5e() + this.var_1106;
    }

    public final int sub_610() {
        return this.var_10bb;
    }

    public void sub_61a(float var1) {
        this.var_95c = 0.0F;
        this.var_75.sub_7f6(this.var_454.sub_12b(), this.var_454.sub_135(), this.var_454.sub_19d());
        this.var_106c = false;
        int var2;
        if ((var2 = this.var_97a.sub_8a(this.var_75.sub_89(), this.var_75.sub_a2(), this.var_432.sub_12b(), this.var_432.sub_135())) >= 0) {
            this.var_10bb = this.var_831;
            this.var_1106 = var2;
            this.var_106c = true;
        }

        this.var_75.sub_1d7(this.var_432.sub_12b(), this.var_432.sub_135(), this.var_432.sub_19d(), this.var_5a8);
        var2 = Class_c8c.sub_e4(this.var_75.sub_7e9());
        this.var_75.sub_885(this.var_5cf * var1);
        int var3 = Class_c8c.sub_e4(this.var_75.sub_7e9());
        if (this.var_75.sub_6a7() < this.sub_b6().sub_a() && var2 != 0 && var3 != 0 && var2 != var3) {
            this.var_75.sub_847(0.0F);
        }

        if (this.var_b15) {
            this.var_273 = true;
            this.var_75.sub_553(Class_c8c.sub_238((double)this.var_37b.sub_135()));
            this.var_75.sub_409(Class_c8c.sub_238((double)this.var_37b.sub_12b()));
        } else if (this.var_273) {
            this.var_273 = false;
        } else {
            this.var_75.sub_409(0.3F);
        }

        this.var_75.sub_49c(var1);
        this.var_75.sub_8a3(var1 * (this.var_75.sub_7e9() + this.var_102.sub_56a()));
        this.var_75.sub_356();
        this.var_95c = 0.0F;
    }

    public final Class_1964 sub_63b() {
        return this.var_75;
    }

    public final void sub_655(float var1, float var2, float var3, Class_14d3 var4) {
        float var5 = 0.0F;
        float var6 = 0.0F;
        if (Class_14d3.var_843 > 0) {
            if (this.var_fc7 == 0) {
                var5 = 0.0F + 0.3F * Class_46d.var_cc;
                var6 = 0.0F + -0.1F * Class_46d.var_cc;
            } else if (this.var_fc7 == 1) {
                var5 = 0.0F + 0.3F * Class_46d.var_cc;
                var6 = 0.0F + 0.1F * Class_46d.var_cc;
            } else if (this.var_fc7 == 2) {
                var6 = 0.0F + -0.1F * Class_46d.var_cc;
            } else if (this.var_fc7 == 3) {
                var6 = 0.0F + 0.1F * Class_46d.var_cc;
            } else if (this.var_fc7 == 4) {
                var5 = 0.0F - 0.3F * Class_46d.var_cc;
                var6 = 0.0F + -0.1F * Class_46d.var_cc;
            } else if (this.var_fc7 == 5) {
                var5 = 0.0F - 0.3F * Class_46d.var_cc;
                var6 = 0.0F + 0.1F * Class_46d.var_cc;
            }
        } else if (!var4.var_ddc) {
            var5 = 0.0F + 0.3F * Class_46d.var_cc;
        }

        int var8 = 2 - this.var_97a.sub_231(this.var_97a.sub_26b(), this.var_97a.sub_28c()).var_161;
        float var7 = Class_410.sub_2f2((float)(2 - var8), var5, var6);
        var6 = Class_410.sub_313((float)(2 - var8), var5, var6);
        this.var_75.sub_188(var1 + var6, var2 + var7, 0.0F);
        this.var_75.sub_709(var3);
        this.var_1cb.sub_b5(this.var_75.sub_89(), this.var_75.sub_a2(), this.var_75.sub_136());
        this.sub_96f();
    }

    public Class_16cd sub_b6() {
        return this.var_102;
    }

    public void sub_72(float var1) {
    }

    public final Class_b7e sub_6b4() {
        return this.var_432;
    }

    public final Class_b7e sub_6f3() {
        return this.var_454;
    }

    public void sub_749(float var1) {
        this.var_95c += var1;
        if (this.var_95c > 0.1F) {
            this.var_75.sub_847(0.0F);
            this.var_75.sub_7f6(0.0F, 0.0F, 0.0F);
            this.var_75.sub_2b2(0.0F);
        }
    }

    public final Class_1773 sub_785() {
        return this.var_6f6;
    }

    public final boolean sub_7e6() {
        return this.var_106c;
    }

    public final int sub_7fe() {
        return this.var_1157 ? this.var_7a2 - 1 : -1;
    }

    public final void sub_84e(int var1, Class_14d3 var2) {
        if (!var2.var_ddc) {
            this.var_1294 = false;
        }

        if (!this.var_1019 && !this.var_1294) {
            this.var_831 += var1;
            this.var_890 += var1;
        }

        this.var_1157 = false;
        float var3;
        if (!((var3 = this.var_97a.sub_45b(this.var_75, this.var_90d)) < 0.0F)) {
            float var4;
            if ((var4 = var3 - this.var_8cd) > 0.8F) {
                this.var_7a2--;
            } else if (var4 < -0.9F || var3 > 1.0F) {
                if (this.var_7a2 == this.var_7d0) {
                    if (this.var_872 == 0 || this.var_872 > this.var_890) {
                        this.var_872 = this.var_890;
                    }

                    this.var_890 = 0;
                    this.var_7d0++;
                    this.var_1157 = true;
                }

                this.var_7a2++;
            }

            this.var_8cd = var3;
            this.var_8e2 = (float)this.var_7a2 + this.var_8cd;
            if (this.var_7a2 >= 0) {
                this.var_1294 = false;
            }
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
        this.var_1cb.sub_d7(-this.var_75.sub_74f() / (float) Math.PI * 180.0F, 0.0F, 0.0F, 1.0F);
        this.var_1cb.sub_f7(this.var_75.sub_528() / (float) Math.PI * 180.0F, 1.0F, 0.0F, 0.0F);
        this.var_1cb.sub_f7(-this.var_75.sub_615() / (float) Math.PI * 180.0F + this.var_75.var_8a2, 0.0F, 1.0F, 0.0F);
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

    public final void sub_a69(DataOutputStream var1) {
        var1.writeLong(this.var_11e6);
        this.var_11e6++;
        var1.writeFloat(this.var_75.sub_140().sub_12b());
        var1.writeFloat(this.var_75.sub_140().sub_135());
        var1.writeFloat(this.var_75.sub_140().sub_19d());
        var1.writeFloat(this.var_75.sub_7b7().sub_12b());
        var1.writeFloat(this.var_75.sub_7b7().sub_135());
        var1.writeFloat(this.var_75.sub_7b7().sub_19d());
        var1.writeFloat(this.var_75.sub_74f());
        var1.writeFloat(this.var_75.sub_528());
        var1.writeFloat(this.var_75.sub_615());
        var1.writeFloat(this.var_75.sub_261());
        var1.writeFloat(this.var_75.sub_797());
        var1.writeFloat(this.var_75.sub_99f().sub_10b());
        var1.writeFloat(this.var_75.sub_99f().sub_188());
    }

    public void sub_a9d(DataInputStream var1) {
    }

    public final void sub_aca(int var1) {
        this.var_831 = var1;
    }

    public final void sub_ae8(int var1) {
        this.sub_b6().sub_5fa(var1);
    }
}
