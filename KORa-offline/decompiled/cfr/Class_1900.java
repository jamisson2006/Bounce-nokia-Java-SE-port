/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.media.Player;

public final class Class_1900
extends Class_aff {
    public final boolean sub_a6(String string, int n) {
        long l = Math.abs(System.currentTimeMillis() - this.var_25c);
        if (l < 500L || l < 1500L && Class_1900.sub_102() == 4 || string.compareTo(this.var_2c9) == 0) {
            return false;
        }
        Player player = var_29b;
        if (player != null) {
            this.var_40 = string;
            var_83 = n;
            return false;
        }
        var_29b = this.sub_45(string);
        if (var_29b == null) {
            return false;
        }
        try {
            var_29b.realize();
            var_29b.prefetch();
            var_29b.setMediaTime(0L);
            this.sub_55();
            this.var_25c = System.currentTimeMillis();
            var_29b.start();
            var_334 = n;
            this.var_b6 = false;
        }
        catch (Exception exception) {}
        this.var_2c9 = string;
        return true;
    }
}

