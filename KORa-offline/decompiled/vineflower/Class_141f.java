public final class Class_141f {
    private Class_1773 var_7b = null;
    private float var_121 = 0.0F;
    private Class_1773 var_251 = null;
    private Class_1773 var_2ae = null;
    private static Class_1773 var_2bd = new Class_1773(0.0F, 0.0F);
    private static Class_1773 var_336 = new Class_1773(0.0F, 0.0F);

    public Class_141f() {
        this.var_7b = new Class_1773(0.0F, 0.0F);
        this.var_251 = new Class_1773(0.0F, 0.0F);
        this.var_2ae = new Class_1773(0.0F, 0.0F);
    }

    public final void sub_26(Class_b7e var1, Class_b7e var2) {
        this.sub_e3(var1.sub_12b(), var1.sub_135(), var2.sub_12b(), var2.sub_135());
    }

    public Class_141f(float var1, float var2, float var3, float var4) {
        this();
        this.sub_e3(0.0F, 0.0F, 0.0F, 0.0F);
    }

    public final void sub_8a(Class_b7e var1, float var2, float var3) {
        this.var_251.sub_86(var1.sub_12b(), var1.sub_135());
        this.var_7b.sub_86(var2, var3);
        this.var_121 = -(var1.sub_12b() * this.var_7b.sub_10b() + var1.sub_135() * this.var_7b.sub_188());
    }

    public final void sub_e3(float var1, float var2, float var3, float var4) {
        this.var_7b.sub_86(var4 - var2, var1 - var3);
        this.var_7b.sub_294();
        this.var_121 = -(var1 * this.var_7b.sub_10b() + var2 * this.var_7b.sub_188());
        this.var_251.sub_86(var1, var2);
        this.var_2ae.sub_86(var3, var4);
    }

    public final float sub_189() {
        return this.var_7b.sub_10b();
    }

    public final float sub_21b() {
        return this.var_7b.sub_188();
    }

    public final Class_1773 sub_251() {
        return this.var_7b;
    }

    public final Class_1773 sub_29d() {
        return this.var_251;
    }

    public final Class_1773 sub_2b4() {
        return this.var_2ae;
    }

    public static boolean sub_30e() {
        Class_141f var0 = Class_4d8.var_93;
        var0 = Class_4d8.var_5f;
        float var10000 = Class_1773.sub_3f3(Class_4d8.var_93.var_7b, Class_4d8.var_5f.var_251);
        var0 = Class_4d8.var_93;
        if (var10000 + Class_4d8.var_93.var_121 > 0.6F) {
            var0 = Class_4d8.var_5f;
            if (Class_4d8.var_93.sub_39b(Class_4d8.var_5f.var_2ae) < 0.6F && Class_4d8.var_b7.sub_135() < Class_4d8.var_b7.sub_19d()) {
                return true;
            }
        }

        return false;
    }

    public static boolean sub_34c() {
        Class_141f var5 = Class_4d8.var_93;
        var5 = Class_4d8.var_5f;
        float var10000 = Class_1773.sub_3f3(Class_4d8.var_93.var_7b, Class_4d8.var_5f.var_251);
        var5 = Class_4d8.var_93;
        float var0;
        if ((var0 = var10000 + Class_4d8.var_93.var_121) > 0.3F) {
            var5 = Class_4d8.var_5f;
            if (Class_4d8.var_93.sub_39b(Class_4d8.var_5f.var_2ae) < 0.3F && Class_4d8.var_b7.sub_135() < Class_4d8.var_b7.sub_19d()) {
                return true;
            }
        }

        int var6 = Class_c8c.sub_e4(var0);
        var5 = Class_4d8.var_93;
        var5 = Class_4d8.var_5f;
        var10000 = Class_1773.sub_3f3(Class_4d8.var_93.var_7b, Class_4d8.var_5f.var_2ae);
        var5 = Class_4d8.var_93;
        int var1 = Class_c8c.sub_e4(var10000 + Class_4d8.var_93.var_121);
        var5 = Class_4d8.var_5f;
        var5 = Class_4d8.var_93;
        var10000 = Class_1773.sub_3f3(Class_4d8.var_5f.var_7b, Class_4d8.var_93.var_251);
        var5 = Class_4d8.var_5f;
        int var2 = Class_c8c.sub_e4(var10000 + Class_4d8.var_5f.var_121);
        var5 = Class_4d8.var_5f;
        var5 = Class_4d8.var_93;
        var10000 = Class_1773.sub_3f3(Class_4d8.var_5f.var_7b, Class_4d8.var_93.var_2ae);
        var5 = Class_4d8.var_5f;
        int var3 = Class_c8c.sub_e4(var10000 + Class_4d8.var_5f.var_121);
        if (var2 != var3 && var6 != var1 && !((float)var1 > 0.001F)) {
            var5 = Class_4d8.var_5f;
            var10000 = Class_4d8.var_5f.var_2ae.sub_10b();
            var5 = Class_4d8.var_5f;
            var0 = var10000 - Class_4d8.var_5f.var_251.sub_10b();
            var5 = Class_4d8.var_5f;
            var10000 = Class_4d8.var_5f.var_2ae.sub_188();
            var5 = Class_4d8.var_5f;
            float var9 = var10000 - Class_4d8.var_5f.var_251.sub_188();
            var5 = Class_4d8.var_93;
            var10000 = Class_4d8.var_93.var_2ae.sub_10b();
            var5 = Class_4d8.var_93;
            float var11 = var10000 - Class_4d8.var_93.var_251.sub_10b();
            var5 = Class_4d8.var_93;
            var10000 = Class_4d8.var_93.var_2ae.sub_188();
            var5 = Class_4d8.var_93;
            float var12 = var10000 - Class_4d8.var_93.var_251.sub_188();
            float var4;
            if ((var4 = var11 * var9 - var12 * var0) == 0.0F && Class_4d8.var_b7.sub_135() < Class_4d8.var_b7.sub_19d()) {
                return true;
            } else {
                var5 = Class_4d8.var_93;
                float var10001 = Class_4d8.var_93.var_251.sub_188();
                var5 = Class_4d8.var_5f;
                var10000 = var0 * (var10001 - Class_4d8.var_5f.var_251.sub_188());
                var5 = Class_4d8.var_5f;
                float var10002 = Class_4d8.var_5f.var_251.sub_10b();
                var5 = Class_4d8.var_93;
                var0 = (var10000 + var9 * (var10002 - Class_4d8.var_93.var_251.sub_10b())) / var4;
                var5 = Class_4d8.var_5f;
                var10001 = Class_4d8.var_5f.var_251.sub_188();
                var5 = Class_4d8.var_93;
                var10000 = var11 * (var10001 - Class_4d8.var_93.var_251.sub_188());
                var5 = Class_4d8.var_93;
                var10002 = Class_4d8.var_93.var_251.sub_10b();
                var5 = Class_4d8.var_5f;
                float var10 = (var10000 + var12 * (var10002 - Class_4d8.var_5f.var_251.sub_10b())) / -var4;
                return var0 >= -0.001F
                    && var0 <= 1.001F
                    && var10 >= -0.001F
                    && var10 <= 1.001F
                    && Class_4d8.var_b7.sub_12b() + var10 * (Class_4d8.var_b7.sub_135() - Class_4d8.var_b7.sub_12b()) < Class_4d8.var_b7.sub_19d();
            }
        } else {
            return false;
        }
    }

    public final float sub_39b(Class_1773 var1) {
        var_2bd.sub_333(this.var_2ae, this.var_251);
        var_336.sub_333(var1, this.var_251);
        float var2;
        if ((var2 = Class_1773.sub_3f3(var_336, var_2bd) / Class_1773.sub_3f3(var_2bd, var_2bd)) < 0.0F) {
            return var_336.sub_1fe();
        } else if (var2 > 1.0F) {
            var_336.sub_86(var1.sub_10b() - this.var_2ae.sub_10b(), var1.sub_188() - this.var_2ae.sub_188());
            return var_336.sub_1fe();
        } else {
            return Math.abs(Class_1773.sub_3f3(this.var_7b, var1) + this.var_121);
        }
    }

    public final float sub_3a7(Class_b7e var1) {
        return Class_1773.sub_4ba(this.var_7b, var1) + this.var_121;
    }
}
