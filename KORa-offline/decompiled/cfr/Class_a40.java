/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Graphics;

public final class Class_a40
extends Class_172d {
    private Class_237 var_52 = null;
    private Class_1022 var_ad = null;
    private Class_a04 var_128 = null;
    private static Class_10df var_16a = null;
    private static Class_10df var_197 = new Class_745();
    private static Class_10df var_1a6 = new Class_d3e();
    private static Class_12e6 var_1f2 = new Class_12e6();
    private static Class_51 var_24d = new Class_51();
    private Class_11b1 var_26c = null;
    private static Class_10df[] var_276 = new Class_10df[]{var_197, var_1a6, var_1f2};
    private static int var_2af = 0;
    private long var_313 = 0L;
    private int var_3e1 = 0;
    private int var_419 = 0;
    private boolean[] var_449 = new boolean[10];
    private Class_1022[] var_47d = null;
    private float var_4cd = 0.0f;
    private boolean var_50f = false;
    private boolean var_55b = false;
    private boolean var_58a = false;
    private int var_5d7 = 0;
    private int var_615 = 0;
    private boolean var_64d = false;
    private Class_14d3 var_66c = null;
    private float[] var_6da = new float[]{0.0f, 0.0f, 0.0f};
    private Class_1445 var_6ff = null;
    private boolean var_740 = false;
    private float var_74a = 0.0f;
    private float var_76c = 0.0f;

    public Class_a40(Class_14e6 class_14e6, Class_14d3 class_14d3) {
        this.var_61 = class_14e6;
        this.var_66c = class_14d3;
        this.sub_42d();
    }

    public Class_a40(Class_14e6 object, Class_14d3 object2, InputStream inputStream) {
        int n;
        this.var_61 = object;
        this.var_66c = object2;
        object2 = inputStream;
        object = this;
        Class_48a.sub_5a();
        ((Class_a40)object).var_6ff = new Class_1445();
        var_197.sub_59();
        var_1a6.sub_59();
        var_2af = 0;
        var_16a = var_276[var_2af];
        ((Class_a40)object).var_47d = new Class_1022[((Class_a40)object).var_66c.sub_7b()];
        if (!Class_2b1.var_610) {
            System.gc();
        }
        ((Class_a40)object).var_128 = ((Class_a40)object).var_66c.sub_137();
        ((Class_a40)object).var_128.sub_450();
        for (n = 0; n < ((Class_a40)object).var_66c.sub_7b(); ++n) {
            if (n != ((Class_a40)object).var_66c.sub_162()) continue;
            ((Class_a40)object).var_47d[n] = !((Class_a40)object).var_66c.var_ddc ? new Class_1022(Class_670.var_15b, (InputStream)object2, n, ((Class_a40)object).var_128, ((Class_a40)object).var_66c.sub_11f(n)) : new Class_92a(Class_670.var_15b, (InputStream)object2, n, ((Class_a40)object).var_128, ((Class_a40)object).var_66c.sub_11f(n));
        }
        ((Class_a40)object).var_ad = ((Class_a40)object).var_47d[((Class_a40)object).var_66c.sub_162()];
        for (n = 0; n < ((Class_a40)object).var_66c.sub_7b(); ++n) {
            object2 = !((Class_a40)object).var_66c.var_ddc ? ((Class_a40)object).var_128.sub_434(((Class_a40)object).var_128.sub_26b(), ((Class_a40)object).var_128.sub_28c()) : ((Class_a40)object).var_128.sub_434(((Class_a40)object).var_128.sub_3b9(((Class_a40)object).var_128.sub_26b(), ((Class_a40)object).var_128.sub_28c(), 1), ((Class_a40)object).var_128.sub_416(((Class_a40)object).var_128.sub_26b(), ((Class_a40)object).var_128.sub_28c(), 1));
            ((Class_a40)object).var_47d[n].sub_655(((Class_b7e)object2).sub_12b(), ((Class_b7e)object2).sub_135(), ((Class_b7e)object2).sub_19d(), ((Class_a40)object).var_66c);
            if (!((Class_a40)object).var_66c.var_ddc) continue;
            ((Class_a40)object).var_47d[n].sub_3f9();
        }
        for (n = 0; n < var_276.length; ++n) {
            Class_1964 class_1964 = ((Class_a40)object).var_ad.sub_63b();
            object2 = var_276[n];
            ((Class_10df)object2).sub_25(class_1964, 1.0f);
        }
        ((Class_a40)object).var_55b = Class_2b1.sub_783();
        ((Class_a40)object).var_58a = Class_2b1.sub_806();
        try {
            if (Class_2b1.var_3fa == 1) {
                ((Class_a40)object).var_26c = new Class_5f3(20, ((Class_a40)object).var_61.getWidth(), ((Class_a40)object).var_61.getHeight());
            } else if (Class_2b1.var_3fa == 2) {
                ((Class_a40)object).var_26c = new Class_11b1("/images/snow", 20, ((Class_a40)object).var_61.getWidth(), ((Class_a40)object).var_61.getHeight());
            }
        }
        catch (IOException iOException) {}
        Class_48a.sub_179();
    }

    public static Class_10df sub_5f() {
        return var_16a;
    }

    public final void sub_42d() {
        Object object;
        int n;
        Class_48a.sub_5a();
        this.var_6ff = new Class_1445();
        var_197.sub_59();
        var_1a6.sub_59();
        var_2af = 0;
        var_16a = var_276[var_2af];
        this.sub_95();
        this.var_47d = new Class_1022[this.var_66c.sub_7b()];
        if (!Class_2b1.var_610) {
            System.gc();
        }
        this.var_128 = this.var_66c.sub_137();
        this.var_128.sub_450();
        for (n = 0; n < this.var_66c.sub_7b(); ++n) {
            if (n == this.var_66c.sub_162()) {
                if (!this.var_66c.var_ddc) {
                    this.var_47d[n] = new Class_1022(Class_670.var_15b, Class_869.sub_2a("/cars/" + this.var_66c.sub_c1(n)), n, this.var_128, this.var_66c.sub_11f(n));
                    continue;
                }
                this.var_47d[n] = new Class_92a(Class_670.var_15b, Class_869.sub_2a("/cars/" + this.var_66c.sub_c1(n)), n, this.var_128, this.var_66c.sub_11f(n));
                continue;
            }
            if (n == this.var_66c.sub_16b()) {
                this.var_47d[n] = new Class_1344(Class_670.var_15b, Class_869.sub_2a("/cars/" + this.var_66c.sub_c1(n)), n, this.var_128, this.var_66c.sub_11f(n));
                continue;
            }
            this.var_47d[n] = new Class_15a3(Class_670.var_15b, Class_869.sub_2a("/cars/" + this.var_66c.sub_c1(n)), n, this.var_128, this.var_66c.sub_11f(n));
            this.var_47d[n].sub_ae8(Class_14d3.var_88f);
        }
        this.var_ad = this.var_47d[this.var_66c.sub_162()];
        for (n = 0; n < this.var_66c.sub_7b(); ++n) {
            object = !this.var_66c.var_ddc ? this.var_128.sub_434(this.var_128.sub_26b(), this.var_128.sub_28c()) : this.var_128.sub_434(this.var_128.sub_3b9(this.var_128.sub_26b(), this.var_128.sub_28c(), 1), this.var_128.sub_416(this.var_128.sub_26b(), this.var_128.sub_28c(), 1));
            this.var_47d[n].sub_655(((Class_b7e)object).sub_12b(), ((Class_b7e)object).sub_135(), ((Class_b7e)object).sub_19d(), this.var_66c);
            if (!this.var_66c.var_ddc) continue;
            this.var_47d[n].sub_3f9();
        }
        for (n = 0; n < var_276.length; ++n) {
            Class_1964 class_1964 = this.var_ad.sub_63b();
            object = var_276[n];
            ((Class_10df)object).sub_25(class_1964, 1.0f);
        }
        this.var_55b = Class_2b1.sub_783();
        this.var_58a = Class_2b1.sub_806();
        try {
            if (Class_2b1.var_3fa == 1) {
                this.var_26c = new Class_5f3(20, this.var_61.getWidth(), this.var_61.getHeight());
            } else if (Class_2b1.var_3fa == 2) {
                this.var_26c = new Class_11b1("/images/snow", 20, this.var_61.getWidth(), this.var_61.getHeight());
            }
        }
        catch (IOException iOException) {}
        Class_48a.sub_179();
    }

    public final void sub_419() {
        Class_48a.sub_2b0();
        this.var_26c = null;
        this.var_52 = null;
        this.var_128 = null;
        this.var_ad = null;
        for (int i = 0; i < this.var_66c.sub_7b(); ++i) {
            this.var_47d[i] = null;
        }
        this.var_47d = null;
    }

    private void sub_95() {
        this.var_5d7 = Class_2b1.var_235;
        if (Class_2b1.var_235 < 2) {
            this.var_52 = new Class_28c();
            return;
        }
        this.var_52 = new Class_1a20();
    }

    public final void sub_e8() {
        try {
            if (!this.var_64d || this.var_66c.sub_16b() >= 0) {
                for (int i = 0; i < this.var_66c.sub_7b(); ++i) {
                    this.var_47d[i].sub_84e(0, this.var_66c);
                }
            }
            Class_994 class_994 = this.var_61.sub_11();
            if (Class_14d3.var_3ab == 25) {
                this.sub_201(0.0f);
            }
            this.var_52.sub_23(class_994, var_16a);
            class_994.sub_112(var_16a.sub_c());
            this.var_128.sub_18b(class_994, var_16a, this.var_47d);
            if (var_16a.sub_6f()) {
                this.var_ad.sub_247(class_994);
            }
            for (int i = 0; i < this.var_47d.length; ++i) {
                this.var_47d[i].sub_195(class_994);
            }
            this.var_64d = false;
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public final void sub_1ab(Graphics graphics) {
        if (Class_2b1.var_697 && (Class_2b1.var_3fa == 1 || Class_2b1.var_3fa == 2)) {
            this.var_26c.sub_c1(graphics);
        }
        if (this.var_50f) {
            return;
        }
        long l = System.currentTimeMillis();
        int n = (int)(l / 1000L % 60L);
        ++this.var_3e1;
        if (n - this.var_419 > 0) {
            this.var_3e1 = 0;
        }
        this.var_419 = n;
    }

    public final boolean sub_f7() {
        return this.var_128.sub_1df(var_16a.sub_54());
    }

    public final void sub_124(float f) {
        if (f >= 3.0f || f < this.var_4cd) {
            this.var_4cd = f;
        }
    }

    public final boolean sub_133() {
        return this.var_4cd >= 3.0f;
    }

    public final float sub_164() {
        return this.var_4cd;
    }

    public final void sub_2f1(float f) {
        try {
            int n;
            int n2;
            float f2 = Class_2b1.var_610 || Class_2b1.sub_193() ? 0.2f : 0.5f;
            if (f > f2) {
                return;
            }
            float f3 = f;
            if (this.var_615 == 0) {
                this.var_615 = 1;
            }
            if (Class_2b1.var_697 && (Class_2b1.var_3fa == 1 || Class_2b1.var_3fa == 2)) {
                this.var_26c.sub_af(f, this.var_ad.sub_63b().sub_6a7(), var_16a.sub_9f());
            }
            this.var_740 = false;
            this.var_4cd += f;
            if (this.var_4cd < 6.1f) {
                this.var_66c.sub_21d().sub_3e3((byte)this.var_4cd);
            }
            if (this.var_4cd < 3.0f) {
                this.sub_201(f);
                f = 0.0f;
            } else {
                if (this.var_615 == 1 && this.var_66c.var_ddc) {
                    this.var_47d[0].sub_42f();
                }
                this.var_615 = 2;
            }
            if (this.var_ad.sub_9f5()) {
                this.var_615 = 3;
            }
            Class_48a.sub_438(this.var_615);
            if (this.var_66c.var_ddc && this.var_615 == 1) {
                Class_48a.sub_438(50);
            }
            this.var_128.sub_116(this.var_ad.sub_63b());
            for (n2 = 0; n2 < this.var_66c.sub_7b(); ++n2) {
                if (this.var_47d[n2].sub_93f() >= this.var_66c.sub_67()) continue;
                if (this.var_66c.var_ddc && n2 == 0) {
                    if (!(this.var_4cd < 3.0f)) continue;
                    this.var_47d[n2].sub_72(f3);
                    continue;
                }
                this.var_47d[n2].sub_72(f);
            }
            if (!this.var_ad.sub_9f5()) {
                if (this.var_449[4]) {
                    var_2af = (var_2af + 1) % var_276.length;
                    var_16a = var_276[var_2af];
                    this.var_449[4] = false;
                    Class_2b1.sub_900(var_2af);
                    Class_2b1.sub_279();
                }
                if (this.var_449[2]) {
                    this.var_ad.sub_dd(f);
                }
                if (this.var_449[3]) {
                    this.var_ad.sub_10e(f);
                }
                if (this.var_76c > 0.0f) {
                    this.var_ad.sub_10e(f * this.var_76c);
                } else if (this.var_76c < 0.0f) {
                    this.var_ad.sub_dd(-f * this.var_76c);
                }
                if (Class_2b1.sub_b2e() > 0 && (!this.var_66c.var_ddc || this.var_4cd >= 3.0f)) {
                    float f4;
                    float f5 = Math.abs(this.var_6da[1] / ((Class_2b1.sub_b2e() == 1 ? 10.0f : 6.0f) * (Class_2b1.var_c2f == 1 ? 10.1f : 100.0f)));
                    f5 -= 0.1f;
                    if (f4 < 0.0f) {
                        f5 = 0.0f;
                    }
                    if (f5 > 1.0f) {
                        f5 = 1.0f;
                    }
                    this.var_ad.sub_2f0((float)Class_c8c.sub_e4(this.var_6da[1]) * f5);
                }
                if (this.var_449[0] || !this.var_449[1] && Class_2b1.sub_aee(0) == Integer.MAX_VALUE && (this.var_74a >= 0.0f || this.var_ad.sub_63b().sub_6a7() > 0.1f && !this.var_ad.sub_63b().sub_ad8())) {
                    this.var_ad.sub_55(f);
                    Class_48a.sub_393(true);
                } else {
                    Class_48a.sub_393(false);
                }
                if (this.var_449[1] || this.var_74a < 0.0f) {
                    if (this.var_74a < 0.0f) {
                        this.var_ad.sub_7f(-this.var_74a * f);
                    } else {
                        this.var_ad.sub_7f(f);
                    }
                    Class_48a.sub_376(true);
                } else {
                    Class_48a.sub_376(false);
                }
            }
            for (n2 = 0; n2 < this.var_66c.sub_7b(); ++n2) {
                if (this.var_66c.var_ddc && this.var_4cd < 3.0f) {
                    this.var_47d[n2].sub_35e(f3);
                    this.var_47d[n2].sub_3df(f3);
                    continue;
                }
                this.var_47d[n2].sub_35e(f);
                this.var_47d[n2].sub_3df(f);
            }
            for (n2 = 0; n2 <= 0; ++n2) {
                this.var_47d[n2].sub_544(f);
            }
            for (n2 = this.var_66c.sub_7b() - 2; n2 >= 0; --n2) {
                for (n = n2 + 1; n < this.var_66c.sub_7b(); ++n) {
                    if (!this.var_47d[n2].sub_50a(this.var_47d[n], true)) continue;
                    if (n2 == this.var_66c.sub_162()) {
                        this.var_740 = true;
                        Class_48a.sub_308(50 * Class_2b1.sub_bf8());
                    }
                    this.var_47d[n2].sub_3df(f);
                    this.var_47d[n].sub_3df(f);
                }
            }
            for (n2 = 0; n2 < this.var_66c.sub_7b(); ++n2) {
                if (this.var_66c.var_ddc && this.var_4cd < 3.0f) {
                    this.var_47d[n2].sub_459(f);
                    continue;
                }
                this.var_47d[n2].sub_459(f);
            }
            if (this.var_47d[this.var_66c.sub_162()].sub_598()) {
                this.var_740 = true;
                Class_48a.sub_308(50 * Class_2b1.sub_bf8());
                this.var_47d[this.var_66c.sub_162()].sub_3df(f);
                this.var_47d[this.var_66c.sub_162()].sub_459(f);
            }
            for (n2 = 0; n2 < this.var_66c.sub_7b(); ++n2) {
                this.var_47d[n2].sub_544(f);
            }
            for (n2 = this.var_66c.sub_7b() - 2; n2 >= 0; --n2) {
                for (n = n2 + 1; n < this.var_66c.sub_7b(); ++n) {
                    this.var_47d[n2].sub_50a(this.var_47d[n], false);
                }
            }
            for (n2 = 0; n2 < this.var_66c.sub_7b(); ++n2) {
                if (!this.var_47d[n2].sub_598()) {
                    if (this.var_66c.var_ddc && this.var_4cd < 3.0f) {
                        this.var_47d[n2].sub_61a(f3);
                        continue;
                    }
                    this.var_47d[n2].sub_61a(f);
                    continue;
                }
                if (n2 == this.var_66c.sub_162()) {
                    this.var_740 = true;
                }
                this.var_47d[n2].sub_749(f);
            }
            Class_48a.sub_3e2(this.var_ad.sub_63b().sub_6a7() / this.var_ad.sub_b6().sub_b0() * 100.0f);
            Class_48a.sub_369(!this.var_ad.sub_9f5() && this.var_ad.sub_63b().sub_6a7() > 0.5f && Math.abs(this.var_ad.sub_63b().sub_40()) > 0.4f);
            for (n2 = 0; n2 < this.var_66c.sub_7b() - 1; ++n2) {
                for (n = n2 + 1; n < this.var_66c.sub_7b(); ++n) {
                    if (!this.var_47d[n2].sub_598() || !this.var_47d[n].sub_598() || this.var_47d[n2].sub_43()) continue;
                    this.var_47d[n].sub_33();
                }
            }
            n2 = (int)(f * 1000.0f);
            for (n = 0; n < this.var_66c.sub_7b(); ++n) {
                this.var_47d[n].sub_84e(n2, this.var_66c);
                if (this.var_47d[n].sub_93f() < this.var_66c.sub_67()) continue;
                if (!this.var_47d[n].sub_9f5()) {
                    this.var_66c.sub_2d6(n);
                }
                this.var_47d[n].sub_a0a();
            }
            if (!this.var_50f && this.var_47d[this.var_66c.sub_162()].sub_9f5()) {
                this.var_50f = true;
                this.var_66c.sub_296();
                if (var_16a != var_24d) {
                    var_24d.sub_a(var_16a);
                    var_16a = var_24d;
                }
                this.sub_201(f);
            }
            this.var_64d = true;
            if (this.var_ad.sub_9f5()) {
                Class_14d3.sub_267();
                this.sub_201(f);
                return;
            }
            if (this.var_ad.sub_93f() >= this.var_66c.sub_67()) {
                Class_14d3.sub_267();
                return;
            }
            this.sub_201(f);
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public final boolean sub_187() {
        return this.var_740;
    }

    public final Class_1022 sub_1df(int n) {
        return this.var_47d[n];
    }

    private void sub_201(float f) {
        if (var_16a == var_24d) {
            var_24d.sub_25(this.var_ad.sub_63b(), f);
            return;
        }
        var_276[0].sub_25(this.var_ad.sub_63b(), f);
        var_276[1].sub_25(this.var_ad.sub_63b(), f);
        if (var_16a == var_1f2) {
            var_276[2].sub_25(this.var_ad.sub_63b(), f);
        }
    }

    protected final void sub_1ef(int n) {
        if (this.var_61.getGameAction(n) == Class_2b1.sub_aee(0) || n == Class_2b1.sub_aee(0) || n == 113 || Class_2b1.sub_9b3() >= 2 && (this.var_61.getGameAction(n) == 9 && Class_2b1.sub_9db() == 3 || this.var_61.getGameAction(n) == 10 && Class_2b1.sub_9db() == 1)) {
            this.var_449[0] = true;
        }
        if (this.var_61.getGameAction(n) == Class_2b1.sub_aee(1) || n == Class_2b1.sub_aee(1) || n == 97 || Class_2b1.sub_9b3() >= 2 && (this.var_61.getGameAction(n) == 9 && Class_2b1.sub_9db() == 1 || this.var_61.getGameAction(n) == 10 && Class_2b1.sub_9db() == 3)) {
            this.var_449[1] = true;
        }
        if (this.var_61.getGameAction(n) == Class_2b1.sub_aee(2) || n == Class_2b1.sub_aee(2) || n == 110) {
            this.var_449[2] = true;
        }
        if (this.var_61.getGameAction(n) == Class_2b1.sub_aee(3) || n == Class_2b1.sub_aee(3) || n == 109) {
            this.var_449[3] = true;
        }
        if (this.var_61.getGameAction(n) == Class_2b1.sub_aee(4) || n == Class_2b1.sub_aee(4)) {
            this.var_449[4] = true;
        }
    }

    protected final void sub_314(int n) {
        if (this.var_61.getGameAction(n) == Class_2b1.sub_aee(0) || n == Class_2b1.sub_aee(0) || n == 113 || Class_2b1.sub_9b3() >= 2 && (this.var_61.getGameAction(n) == 9 && Class_2b1.sub_9db() == 3 || this.var_61.getGameAction(n) == 10 && Class_2b1.sub_9db() == 1)) {
            this.var_449[0] = false;
        }
        if (this.var_61.getGameAction(n) == Class_2b1.sub_aee(1) || n == Class_2b1.sub_aee(1) || n == 97 || Class_2b1.sub_9b3() >= 2 && (this.var_61.getGameAction(n) == 9 && Class_2b1.sub_9db() == 1 || this.var_61.getGameAction(n) == 10 && Class_2b1.sub_9db() == 3)) {
            this.var_449[1] = false;
        }
        if (this.var_61.getGameAction(n) == Class_2b1.sub_aee(2) || n == Class_2b1.sub_aee(2) || n == 110) {
            this.var_449[2] = false;
        }
        if (this.var_61.getGameAction(n) == Class_2b1.sub_aee(3) || n == Class_2b1.sub_aee(3) || n == 109) {
            this.var_449[3] = false;
        }
        if (this.var_61.getGameAction(n) == Class_2b1.sub_aee(4) || n == Class_2b1.sub_aee(4)) {
            this.var_449[4] = false;
        }
    }

    public final void sub_3b6() {
        this.sub_762(0, 0);
        this.sub_28b();
    }

    public final void sub_28b() {
        this.sub_762(0, 0);
        if (this.var_5d7 != Class_2b1.var_235) {
            this.sub_95();
        }
        var_2af = Class_2b1.sub_95d();
        var_16a = var_276[var_2af];
        try {
            int n;
            if (this.var_55b != Class_2b1.sub_783() || this.var_58a != Class_2b1.sub_806()) {
                this.var_128.sub_4d1(Class_670.var_15b);
                for (n = 0; n < this.var_66c.sub_7b(); ++n) {
                    this.var_47d[n].sub_229(Class_670.var_15b, true);
                }
                this.var_55b = Class_2b1.sub_783();
                this.var_58a = Class_2b1.sub_806();
            } else if (Class_2b1.var_56a != Class_46d.var_5af) {
                this.var_128.sub_505(Class_670.var_15b);
            }
            for (n = 0; n < this.var_66c.sub_7b(); ++n) {
                this.var_47d[n].sub_163(Class_670.var_15b);
            }
            Class_48a.sub_281();
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public final void sub_3d7() {
        this.sub_762(0, 0);
        for (int i = 0; i < this.var_449.length; ++i) {
            this.var_449[i] = false;
        }
        Class_48a.sub_240();
    }

    public final boolean sub_6fa(int n, int n2) {
        this.sub_72d(n, n2);
        return true;
    }

    public final void sub_72d(int n, int n2) {
        if (Class_2b1.sub_9db() == 0) {
            if (n > Class_410.var_a97 - 70 && n2 < 70) {
                this.var_66c.sub_21d().sub_2de(3);
                return;
            }
        } else if (n > Class_410.var_a97 - 70 && n2 > Class_410.var_aa9 - 70) {
            this.var_66c.sub_21d().sub_2de(3);
            return;
        }
        if (Class_2b1.sub_9db() == 0) {
            if (n2 > 3 * Class_410.var_aa9 / 4) {
                this.var_74a = -1.0f;
            } else {
                this.var_76c = 1.5f * (float)(n - Class_410.var_a97 / 2) / (float)Class_410.var_a97;
            }
        } else if (Class_2b1.sub_9db() == 1) {
            if (n < Class_410.var_a97 / 4) {
                this.var_74a = -1.0f;
            } else {
                this.var_76c = 1.5f * (float)(n2 - Class_410.var_aa9 / 2) / (float)Class_410.var_aa9;
            }
        } else if (Class_2b1.sub_9db() == 3) {
            if (n > 3 * Class_410.var_a97 / 4) {
                this.var_74a = -1.0f;
            } else {
                this.var_76c = 1.5f * (float)(Class_410.var_aa9 - n2 / 2) / (float)Class_410.var_aa9;
            }
        }
        if (this.var_76c > 0.0f) {
            this.var_76c = 1.1f;
            this.var_66c.sub_21d().sub_2de(1);
            return;
        }
        if (this.var_76c < 0.0f) {
            this.var_76c = -1.1f;
            this.var_66c.sub_21d().sub_2de(0);
            return;
        }
        if (this.var_74a < 0.0f) {
            this.var_66c.sub_21d().sub_2de(2);
        }
    }

    public final void sub_762(int n, int n2) {
        this.var_74a = 0.0f;
        this.var_76c = 0.0f;
        this.var_66c.sub_21d().sub_2de(-1);
    }
}

