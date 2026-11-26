import javax.microedition.media.Player;

public final class Class_1900 extends Class_aff {
    public final boolean sub_a6(String var1, int var2) {
        long var3;
        if ((var3 = Math.abs(System.currentTimeMillis() - this.var_25c)) >= 500L && (var3 >= 1500L || sub_102() != 4) && var1.compareTo(this.var_2c9) != 0) {
            Player var6 = var_29b;
            if (var_29b != null) {
                this.var_40 = var1;
                var_83 = var2;
                return false;
            } else if ((var_29b = this.sub_45(var1)) == null) {
                return false;
            } else {
                try {
                    var_29b.realize();
                    var_29b.prefetch();
                    var_29b.setMediaTime(0L);
                    this.sub_55();
                    this.var_25c = System.currentTimeMillis();
                    var_29b.start();
                    var_334 = var2;
                    this.var_b6 = false;
                } catch (Exception var5) {
                }

                this.var_2c9 = var1;
                return true;
            }
        } else {
            return false;
        }
    }
}
