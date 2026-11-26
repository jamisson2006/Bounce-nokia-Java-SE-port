import java.io.IOException;
import java.io.InputStream;
import javax.microedition.lcdui.Graphics;

public final class Class_a40 extends Class_172d {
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
    private float var_4cd = 0.0F;
    private boolean var_50f = false;
    private boolean var_55b = false;
    private boolean var_58a = false;
    private int var_5d7 = 0;
    private int var_615 = 0;
    private boolean var_64d = false;
    private Class_14d3 var_66c = null;
    private float[] var_6da = new float[]{0.0F, 0.0F, 0.0F};
    private Class_1445 var_6ff = null;
    private boolean var_740 = false;
    private float var_74a = 0.0F;
    private float var_76c = 0.0F;

    public Class_a40(Class_14e6 var1, Class_14d3 var2) {
        this.var_61 = var1;
        this.var_66c = var2;
        this.sub_42d();
    }

    public Class_a40(Class_14e6 var1, Class_14d3 var2, InputStream var3) {
        this.var_61 = var1;
        this.var_66c = var2;
        InputStream var7 = var3;
        Class_a40 var6 = this;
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

        for (int var9 = 0; var9 < var6.var_66c.sub_7b(); var9++) {
            if (var9 == var6.var_66c.sub_162()) {
                if (!var6.var_66c.var_ddc) {
                    var6.var_47d[var9] = new Class_1022(Class_670.var_15b, var7, var9, var6.var_128, var6.var_66c.sub_11f(var9));
                } else {
                    var6.var_47d[var9] = new Class_92a(Class_670.var_15b, var7, var9, var6.var_128, var6.var_66c.sub_11f(var9));
                }
            }
        }

        var6.var_ad = var6.var_47d[var6.var_66c.sub_162()];

        for (int var10 = 0; var10 < var6.var_66c.sub_7b(); var10++) {
            Class_b7e var8;
            if (!var6.var_66c.var_ddc) {
                var8 = var6.var_128.sub_434(var6.var_128.sub_26b(), var6.var_128.sub_28c());
            } else {
                var8 = var6.var_128
                    .sub_434(
                        var6.var_128.sub_3b9(var6.var_128.sub_26b(), var6.var_128.sub_28c(), 1),
                        var6.var_128.sub_416(var6.var_128.sub_26b(), var6.var_128.sub_28c(), 1)
                    );
            }

            var6.var_47d[var10].sub_655(var8.sub_12b(), var8.sub_135(), var8.sub_19d(), var6.var_66c);
            if (var6.var_66c.var_ddc) {
                var6.var_47d[var10].sub_3f9();
            }
        }

        for (int var11 = 0; var11 < var_276.length; var11++) {
            Class_10df var10000 = var_276[var11];
            Class_1964 var4 = var6.var_ad.sub_63b();
            var10000.sub_25(var4, 1.0F);
        }

        var6.var_55b = Class_2b1.sub_783();
        var6.var_58a = Class_2b1.sub_806();

        try {
            if (Class_2b1.var_3fa == 1) {
                var6.var_26c = new Class_5f3(20, var6.var_61.getWidth(), var6.var_61.getHeight());
            } else if (Class_2b1.var_3fa == 2) {
                var6.var_26c = new Class_11b1("/images/snow", 20, var6.var_61.getWidth(), var6.var_61.getHeight());
            }
        } catch (IOException var5) {
        }

        Class_48a.sub_179();
    }

    public static Class_10df sub_5f() {
        return var_16a;
    }

    public final void sub_42d() {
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

        for (int var1 = 0; var1 < this.var_66c.sub_7b(); var1++) {
            if (var1 == this.var_66c.sub_162()) {
                if (!this.var_66c.var_ddc) {
                    this.var_47d[var1] = new Class_1022(
                        Class_670.var_15b, Class_869.sub_2a("/cars/" + this.var_66c.sub_c1(var1)), var1, this.var_128, this.var_66c.sub_11f(var1)
                    );
                } else {
                    this.var_47d[var1] = new Class_92a(
                        Class_670.var_15b, Class_869.sub_2a("/cars/" + this.var_66c.sub_c1(var1)), var1, this.var_128, this.var_66c.sub_11f(var1)
                    );
                }
            } else if (var1 == this.var_66c.sub_16b()) {
                this.var_47d[var1] = new Class_1344(
                    Class_670.var_15b, Class_869.sub_2a("/cars/" + this.var_66c.sub_c1(var1)), var1, this.var_128, this.var_66c.sub_11f(var1)
                );
            } else {
                this.var_47d[var1] = new Class_15a3(
                    Class_670.var_15b, Class_869.sub_2a("/cars/" + this.var_66c.sub_c1(var1)), var1, this.var_128, this.var_66c.sub_11f(var1)
                );
                this.var_47d[var1].sub_ae8(Class_14d3.var_88f);
            }
        }

        this.var_ad = this.var_47d[this.var_66c.sub_162()];

        for (int var5 = 0; var5 < this.var_66c.sub_7b(); var5++) {
            Class_b7e var2;
            if (!this.var_66c.var_ddc) {
                var2 = this.var_128.sub_434(this.var_128.sub_26b(), this.var_128.sub_28c());
            } else {
                var2 = this.var_128
                    .sub_434(
                        this.var_128.sub_3b9(this.var_128.sub_26b(), this.var_128.sub_28c(), 1),
                        this.var_128.sub_416(this.var_128.sub_26b(), this.var_128.sub_28c(), 1)
                    );
            }

            this.var_47d[var5].sub_655(var2.sub_12b(), var2.sub_135(), var2.sub_19d(), this.var_66c);
            if (this.var_66c.var_ddc) {
                this.var_47d[var5].sub_3f9();
            }
        }

        for (int var6 = 0; var6 < var_276.length; var6++) {
            Class_10df var10000 = var_276[var6];
            Class_1964 var3 = this.var_ad.sub_63b();
            var10000.sub_25(var3, 1.0F);
        }

        this.var_55b = Class_2b1.sub_783();
        this.var_58a = Class_2b1.sub_806();

        try {
            if (Class_2b1.var_3fa == 1) {
                this.var_26c = new Class_5f3(20, this.var_61.getWidth(), this.var_61.getHeight());
            } else if (Class_2b1.var_3fa == 2) {
                this.var_26c = new Class_11b1("/images/snow", 20, this.var_61.getWidth(), this.var_61.getHeight());
            }
        } catch (IOException var4) {
        }

        Class_48a.sub_179();
    }

    public final void sub_419() {
        Class_48a.sub_2b0();
        this.var_26c = null;
        this.var_52 = null;
        this.var_128 = null;
        this.var_ad = null;

        for (int var1 = 0; var1 < this.var_66c.sub_7b(); var1++) {
            this.var_47d[var1] = null;
        }

        this.var_47d = null;
    }

    private void sub_95() {
        this.var_5d7 = Class_2b1.var_235;
        if (Class_2b1.var_235 < 2) {
            this.var_52 = new Class_28c();
        } else {
            this.var_52 = new Class_1a20();
        }
    }

    public final void sub_e8() {
        try {
            if (!this.var_64d || this.var_66c.sub_16b() >= 0) {
                for (int var1 = 0; var1 < this.var_66c.sub_7b(); var1++) {
                    this.var_47d[var1].sub_84e(0, this.var_66c);
                }
            }

            Class_994 var4 = this.var_61.sub_11();
            if (Class_14d3.var_3ab == 25) {
                this.sub_201(0.0F);
            }

            this.var_52.sub_23(var4, var_16a);
            var4.sub_112(var_16a.sub_c());
            this.var_128.sub_18b(var4, var_16a, this.var_47d);
            if (var_16a.sub_6f()) {
                this.var_ad.sub_247(var4);
            }

            for (int var2 = 0; var2 < this.var_47d.length; var2++) {
                this.var_47d[var2].sub_195(var4);
            }

            this.var_64d = false;
        } catch (Exception var3) {
            var3.printStackTrace();
        }
    }

    public final void sub_1ab(Graphics var1) {
        if (Class_2b1.var_697 && (Class_2b1.var_3fa == 1 || Class_2b1.var_3fa == 2)) {
            this.var_26c.sub_c1(var1);
        }

        if (!this.var_50f) {
            int var4 = (int)(System.currentTimeMillis() / 1000L % 60L);
            this.var_3e1++;
            if (var4 - this.var_419 > 0) {
                this.var_3e1 = 0;
            }

            this.var_419 = var4;
        }
    }

    public final boolean sub_f7() {
        return this.var_128.sub_1df(var_16a.sub_54());
    }

    public final void sub_124(float var1) {
        if (var1 >= 3.0F || var1 < this.var_4cd) {
            this.var_4cd = var1;
        }
    }

    public final boolean sub_133() {
        return this.var_4cd >= 3.0F;
    }

    public final float sub_164() {
        return this.var_4cd;
    }

    public final void sub_2f1(float var1) {
        try {
            if (!(var1 > (!Class_2b1.var_610 && !Class_2b1.sub_193() ? 0.5F : 0.2F))) {
                float var2 = var1;
                if (this.var_615 == 0) {
                    this.var_615 = 1;
                }

                if (Class_2b1.var_697 && (Class_2b1.var_3fa == 1 || Class_2b1.var_3fa == 2)) {
                    this.var_26c.sub_af(var1, this.var_ad.sub_63b().sub_6a7(), var_16a.sub_9f());
                }

                this.var_740 = false;
                this.var_4cd += var1;
                if (this.var_4cd < 6.1F) {
                    this.var_66c.sub_21d().sub_3e3((byte)((int)this.var_4cd));
                }

                if (this.var_4cd < 3.0F) {
                    this.sub_201(var1);
                    var1 = 0.0F;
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

                for (int var3 = 0; var3 < this.var_66c.sub_7b(); var3++) {
                    if (this.var_47d[var3].sub_93f() < this.var_66c.sub_67()) {
                        if (!this.var_66c.var_ddc || var3 != 0) {
                            this.var_47d[var3].sub_72(var1);
                        } else if (this.var_4cd < 3.0F) {
                            this.var_47d[var3].sub_72(var2);
                        }
                    }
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
                        this.var_ad.sub_dd(var1);
                    }

                    if (this.var_449[3]) {
                        this.var_ad.sub_10e(var1);
                    }

                    if (this.var_76c > 0.0F) {
                        this.var_ad.sub_10e(var1 * this.var_76c);
                    } else if (this.var_76c < 0.0F) {
                        this.var_ad.sub_dd(-var1 * this.var_76c);
                    }

                    if (Class_2b1.sub_b2e() > 0 && (!this.var_66c.var_ddc || this.var_4cd >= 3.0F)) {
                        float var6;
                        if ((var6 = Math.abs(this.var_6da[1] / ((Class_2b1.sub_b2e() == 1 ? 10.0F : 6.0F) * (Class_2b1.var_c2f == 1 ? 10.1F : 100.0F))) - 0.1F)
                            < 0.0F) {
                            var6 = 0.0F;
                        }

                        if (var6 > 1.0F) {
                            var6 = 1.0F;
                        }

                        this.var_ad.sub_2f0((float)Class_c8c.sub_e4(this.var_6da[1]) * var6);
                    }

                    if (!this.var_449[0]
                        && (
                            this.var_449[1]
                                || Class_2b1.sub_aee(0) != Integer.MAX_VALUE
                                || !(this.var_74a >= 0.0F) && (!(this.var_ad.sub_63b().sub_6a7() > 0.1F) || this.var_ad.sub_63b().sub_ad8())
                        )) {
                        Class_48a.sub_393(false);
                    } else {
                        this.var_ad.sub_55(var1);
                        Class_48a.sub_393(true);
                    }

                    if (!this.var_449[1] && !(this.var_74a < 0.0F)) {
                        Class_48a.sub_376(false);
                    } else {
                        if (this.var_74a < 0.0F) {
                            this.var_ad.sub_7f(-this.var_74a * var1);
                        } else {
                            this.var_ad.sub_7f(var1);
                        }

                        Class_48a.sub_376(true);
                    }
                }

                for (int var7 = 0; var7 < this.var_66c.sub_7b(); var7++) {
                    if (this.var_66c.var_ddc && this.var_4cd < 3.0F) {
                        this.var_47d[var7].sub_35e(var2);
                        this.var_47d[var7].sub_3df(var2);
                    } else {
                        this.var_47d[var7].sub_35e(var1);
                        this.var_47d[var7].sub_3df(var1);
                    }
                }

                for (int var8 = 0; var8 <= 0; var8++) {
                    this.var_47d[var8].sub_544(var1);
                }

                for (int var9 = this.var_66c.sub_7b() - 2; var9 >= 0; var9--) {
                    for (int var4 = var9 + 1; var4 < this.var_66c.sub_7b(); var4++) {
                        if (this.var_47d[var9].sub_50a(this.var_47d[var4], true)) {
                            if (var9 == this.var_66c.sub_162()) {
                                this.var_740 = true;
                                Class_48a.sub_308(50 * Class_2b1.sub_bf8());
                            }

                            this.var_47d[var9].sub_3df(var1);
                            this.var_47d[var4].sub_3df(var1);
                        }
                    }
                }

                for (int var10 = 0; var10 < this.var_66c.sub_7b(); var10++) {
                    if (this.var_66c.var_ddc && this.var_4cd < 3.0F) {
                        this.var_47d[var10].sub_459(var1);
                    } else {
                        this.var_47d[var10].sub_459(var1);
                    }
                }

                if (this.var_47d[this.var_66c.sub_162()].sub_598()) {
                    this.var_740 = true;
                    Class_48a.sub_308(50 * Class_2b1.sub_bf8());
                    this.var_47d[this.var_66c.sub_162()].sub_3df(var1);
                    this.var_47d[this.var_66c.sub_162()].sub_459(var1);
                }

                for (int var11 = 0; var11 < this.var_66c.sub_7b(); var11++) {
                    this.var_47d[var11].sub_544(var1);
                }

                for (int var12 = this.var_66c.sub_7b() - 2; var12 >= 0; var12--) {
                    for (int var16 = var12 + 1; var16 < this.var_66c.sub_7b(); var16++) {
                        this.var_47d[var12].sub_50a(this.var_47d[var16], false);
                    }
                }

                for (int var13 = 0; var13 < this.var_66c.sub_7b(); var13++) {
                    if (!this.var_47d[var13].sub_598()) {
                        if (this.var_66c.var_ddc && this.var_4cd < 3.0F) {
                            this.var_47d[var13].sub_61a(var2);
                        } else {
                            this.var_47d[var13].sub_61a(var1);
                        }
                    } else {
                        if (var13 == this.var_66c.sub_162()) {
                            this.var_740 = true;
                        }

                        this.var_47d[var13].sub_749(var1);
                    }
                }

                Class_48a.sub_3e2(this.var_ad.sub_63b().sub_6a7() / this.var_ad.sub_b6().sub_b0() * 100.0F);
                Class_48a.sub_369(!this.var_ad.sub_9f5() && this.var_ad.sub_63b().sub_6a7() > 0.5F && Math.abs(this.var_ad.sub_63b().sub_40()) > 0.4F);

                for (int var14 = 0; var14 < this.var_66c.sub_7b() - 1; var14++) {
                    for (int var17 = var14 + 1; var17 < this.var_66c.sub_7b(); var17++) {
                        if (this.var_47d[var14].sub_598() && this.var_47d[var17].sub_598() && !this.var_47d[var14].sub_43()) {
                            this.var_47d[var17].sub_33();
                        }
                    }
                }

                int var15 = (int)(var1 * 1000.0F);

                for (int var18 = 0; var18 < this.var_66c.sub_7b(); var18++) {
                    this.var_47d[var18].sub_84e(var15, this.var_66c);
                    if (this.var_47d[var18].sub_93f() >= this.var_66c.sub_67()) {
                        if (!this.var_47d[var18].sub_9f5()) {
                            this.var_66c.sub_2d6(var18);
                        }

                        this.var_47d[var18].sub_a0a();
                    }
                }

                if (!this.var_50f && this.var_47d[this.var_66c.sub_162()].sub_9f5()) {
                    this.var_50f = true;
                    this.var_66c.sub_296();
                    if (var_16a != var_24d) {
                        var_24d.sub_a(var_16a);
                        var_16a = var_24d;
                    }

                    this.sub_201(var1);
                }

                this.var_64d = true;
                if (this.var_ad.sub_9f5()) {
                    Class_14d3.sub_267();
                    this.sub_201(var1);
                } else if (this.var_ad.sub_93f() >= this.var_66c.sub_67()) {
                    Class_14d3.sub_267();
                } else {
                    this.sub_201(var1);
                }
            }
        } catch (Exception var5) {
            var5.printStackTrace();
        }
    }

    public final boolean sub_187() {
        return this.var_740;
    }

    public final Class_1022 sub_1df(int var1) {
        return this.var_47d[var1];
    }

    private void sub_201(float var1) {
        if (var_16a == var_24d) {
            var_24d.sub_25(this.var_ad.sub_63b(), var1);
        } else {
            var_276[0].sub_25(this.var_ad.sub_63b(), var1);
            var_276[1].sub_25(this.var_ad.sub_63b(), var1);
            if (var_16a == var_1f2) {
                var_276[2].sub_25(this.var_ad.sub_63b(), var1);
            }
        }
    }

    protected final void sub_1ef(int var1) {
        if (this.var_61.getGameAction(var1) == Class_2b1.sub_aee(0)
            || var1 == Class_2b1.sub_aee(0)
            || var1 == 113
            || Class_2b1.sub_9b3() >= 2
                && (this.var_61.getGameAction(var1) == 9 && Class_2b1.sub_9db() == 3 || this.var_61.getGameAction(var1) == 10 && Class_2b1.sub_9db() == 1)) {
            this.var_449[0] = true;
        }

        if (this.var_61.getGameAction(var1) == Class_2b1.sub_aee(1)
            || var1 == Class_2b1.sub_aee(1)
            || var1 == 97
            || Class_2b1.sub_9b3() >= 2
                && (this.var_61.getGameAction(var1) == 9 && Class_2b1.sub_9db() == 1 || this.var_61.getGameAction(var1) == 10 && Class_2b1.sub_9db() == 3)) {
            this.var_449[1] = true;
        }

        if (this.var_61.getGameAction(var1) == Class_2b1.sub_aee(2) || var1 == Class_2b1.sub_aee(2) || var1 == 110) {
            this.var_449[2] = true;
        }

        if (this.var_61.getGameAction(var1) == Class_2b1.sub_aee(3) || var1 == Class_2b1.sub_aee(3) || var1 == 109) {
            this.var_449[3] = true;
        }

        if (this.var_61.getGameAction(var1) == Class_2b1.sub_aee(4) || var1 == Class_2b1.sub_aee(4)) {
            this.var_449[4] = true;
        }
    }

    protected final void sub_314(int var1) {
        if (this.var_61.getGameAction(var1) == Class_2b1.sub_aee(0)
            || var1 == Class_2b1.sub_aee(0)
            || var1 == 113
            || Class_2b1.sub_9b3() >= 2
                && (this.var_61.getGameAction(var1) == 9 && Class_2b1.sub_9db() == 3 || this.var_61.getGameAction(var1) == 10 && Class_2b1.sub_9db() == 1)) {
            this.var_449[0] = false;
        }

        if (this.var_61.getGameAction(var1) == Class_2b1.sub_aee(1)
            || var1 == Class_2b1.sub_aee(1)
            || var1 == 97
            || Class_2b1.sub_9b3() >= 2
                && (this.var_61.getGameAction(var1) == 9 && Class_2b1.sub_9db() == 1 || this.var_61.getGameAction(var1) == 10 && Class_2b1.sub_9db() == 3)) {
            this.var_449[1] = false;
        }

        if (this.var_61.getGameAction(var1) == Class_2b1.sub_aee(2) || var1 == Class_2b1.sub_aee(2) || var1 == 110) {
            this.var_449[2] = false;
        }

        if (this.var_61.getGameAction(var1) == Class_2b1.sub_aee(3) || var1 == Class_2b1.sub_aee(3) || var1 == 109) {
            this.var_449[3] = false;
        }

        if (this.var_61.getGameAction(var1) == Class_2b1.sub_aee(4) || var1 == Class_2b1.sub_aee(4)) {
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
            if (this.var_55b != Class_2b1.sub_783() || this.var_58a != Class_2b1.sub_806()) {
                this.var_128.sub_4d1(Class_670.var_15b);

                for (int var1 = 0; var1 < this.var_66c.sub_7b(); var1++) {
                    this.var_47d[var1].sub_229(Class_670.var_15b, true);
                }

                this.var_55b = Class_2b1.sub_783();
                this.var_58a = Class_2b1.sub_806();
            } else if (Class_2b1.var_56a != Class_46d.var_5af) {
                this.var_128.sub_505(Class_670.var_15b);
            }

            for (int var3 = 0; var3 < this.var_66c.sub_7b(); var3++) {
                this.var_47d[var3].sub_163(Class_670.var_15b);
            }

            Class_48a.sub_281();
        } catch (Exception var2) {
            var2.printStackTrace();
        }
    }

    public final void sub_3d7() {
        this.sub_762(0, 0);

        for (int var1 = 0; var1 < this.var_449.length; var1++) {
            this.var_449[var1] = false;
        }

        Class_48a.sub_240();
    }

    public final boolean sub_6fa(int var1, int var2) {
        this.sub_72d(var1, var2);
        return true;
    }

    public final void sub_72d(int var1, int var2) {
        if (Class_2b1.sub_9db() == 0) {
            if (var1 > Class_410.var_a97 - 70 && var2 < 70) {
                this.var_66c.sub_21d().sub_2de(3);
                return;
            }
        } else if (var1 > Class_410.var_a97 - 70 && var2 > Class_410.var_aa9 - 70) {
            this.var_66c.sub_21d().sub_2de(3);
            return;
        }

        if (Class_2b1.sub_9db() == 0) {
            if (var2 > 3 * Class_410.var_aa9 / 4) {
                this.var_74a = -1.0F;
            } else {
                this.var_76c = 1.5F * (float)(var1 - Class_410.var_a97 / 2) / (float)Class_410.var_a97;
            }
        } else if (Class_2b1.sub_9db() == 1) {
            if (var1 < Class_410.var_a97 / 4) {
                this.var_74a = -1.0F;
            } else {
                this.var_76c = 1.5F * (float)(var2 - Class_410.var_aa9 / 2) / (float)Class_410.var_aa9;
            }
        } else if (Class_2b1.sub_9db() == 3) {
            if (var1 > 3 * Class_410.var_a97 / 4) {
                this.var_74a = -1.0F;
            } else {
                this.var_76c = 1.5F * (float)(Class_410.var_aa9 - var2 / 2) / (float)Class_410.var_aa9;
            }
        }

        if (this.var_76c > 0.0F) {
            this.var_76c = 1.1F;
            this.var_66c.sub_21d().sub_2de(1);
        } else if (this.var_76c < 0.0F) {
            this.var_76c = -1.1F;
            this.var_66c.sub_21d().sub_2de(0);
        } else {
            if (this.var_74a < 0.0F) {
                this.var_66c.sub_21d().sub_2de(2);
            }
        }
    }

    public final void sub_762(int var1, int var2) {
        this.var_74a = 0.0F;
        this.var_76c = 0.0F;
        this.var_66c.sub_21d().sub_2de(-1);
    }
}
