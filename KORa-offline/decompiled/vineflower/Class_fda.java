import javax.microedition.lcdui.Graphics;

public final class Class_fda extends Class_148b {
    private boolean var_84 = false;

    public Class_fda(Class_14e6 var1) {
        super(var1);
        var_9e5 = false;
    }

    public final void sub_36() {
        var_869 = new int[var_843];

        boolean var1;
        for (int var2 = 0; var2 < var_843; var2++) {
            do {
                var1 = true;
                var_869[var2] = KORa.var_38f.nextInt(4);
                if (var_869[var2] == var_723) {
                    var1 = false;
                } else {
                    for (int var3 = 0; var3 < var2; var3++) {
                        if (var_869[var2] == var_869[var3]) {
                            var1 = false;
                        }
                    }
                }
            } while (var1);
        }
    }

    public final void sub_1ab(Graphics var1) {
        if (!this.var_84 && var_3ab <= 21) {
            var1.setColor(0);
            var1.fillRect(0, Class_410.var_aa9 - 25, Class_410.var_a97, 25);
        }

        super.sub_1ab(var1);
    }

    public final void sub_1ef(int var1) {
        if (var_3ab == 22) {
            var_3ab = 24;
        } else {
            super.sub_1ef(var1);
        }
    }

    public final void sub_88() {
        this.var_84 = true;
    }
}
