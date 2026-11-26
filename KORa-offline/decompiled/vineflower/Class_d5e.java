import javax.microedition.lcdui.Image;
import javax.microedition.m3g.Image2D;
import javax.microedition.m3g.Texture2D;

public final class Class_d5e {
    private Texture2D[] var_1d3 = null;
    private String[] var_221 = null;
    private int var_27f = 0;

    public Class_d5e() {
        this.var_1d3 = new Texture2D[50];
        this.var_221 = new String[50];
        this.var_27f = 0;
    }

    private int sub_1b(String var1) {
        for (int var2 = 0; var2 < this.var_27f; var2++) {
            if (var1.compareTo(this.var_221[var2]) == 0) {
                return var2;
            }
        }

        return -1;
    }

    private Texture2D sub_25(String var1, boolean var2) {
        Texture2D var3 = null;

        try {
            var3 = this.sub_101(var1, Class_2b1.var_147, var2);
        } catch (Exception var4) {
        }

        this.var_1d3[this.var_27f] = var3;
        this.var_221[this.var_27f] = var1;
        this.var_27f++;
        return var3;
    }

    private Texture2D sub_5c(String var1, boolean var2, String var3, Class_4c3 var4) {
        Texture2D var6 = null;

        try {
            var6 = sub_153(var1, Class_2b1.var_147, var3, var4);
        } catch (Exception var5) {
        }

        this.var_1d3[this.var_27f] = var6;
        this.var_221[this.var_27f] = var1;
        this.var_27f++;
        return var6;
    }

    private static Image sub_a4(Image var0) {
        int[] var1 = new int[var0.getWidth() * var0.getHeight()];
        var0.getRGB(var1, 0, var0.getWidth(), 0, 0, var0.getWidth(), var0.getHeight());

        for (int var2 = 0; var2 < var1.length; var2++) {
            if ((var1[var2] & 0xFF000000) == 0) {
                var1[var2] = Class_2b1.var_3e3;
            }
        }

        return Image.createRGBImage(var1, var0.getWidth(), var0.getHeight(), false);
    }

    private Texture2D sub_101(String var1, int var2, boolean var3) {
        try {
            if (var3) {
                var5 = new Texture2D(
                    new Image2D(100, Class_2b1.sub_883() ? Image.createImage(Class_869.sub_2a(var1)) : sub_a4(Image.createImage(Class_869.sub_2a(var1))))
                );
            } else {
                var5 = new Texture2D(new Image2D(99, Image.createImage(Class_869.sub_2a(var1))));
            }

            var5.setBlending(228);
            var5.setWrapping(241, 241);
            var5.setFiltering(208, var2);
            if (var1.compareTo("/tex/r.png") == 0) {
                var5.setWrapping(241, 240);
                var5.setBlending(224);
            }
        } catch (Exception var4) {
            var5 = null;
        }

        return var5;
    }

    private static Texture2D sub_153(String var0, int var1, String var2, Class_4c3 var3) {
        try {
            Image var4;
            int var8 = (var4 = Image.createImage(Class_869.sub_2a(var0))).getWidth();
            int var5 = var4.getHeight();
            Image var9;
            (var9 = Image.createImage(var8, var5)).getGraphics().drawImage(var4, 0, 0, 20);
            var9.getGraphics().drawImage(Image.createImage(Class_869.sub_2a(var2)), 0, 0, 20);
            Texture2D var10;
            (var10 = new Texture2D(new Image2D(99, var9))).setBlending(228);
            var10.setWrapping(241, 241);
            var10.setFiltering(208, var1);
            var3.sub_29(var10);
            (var7 = new Texture2D(new Image2D(99, var4))).setBlending(228);
            var7.setWrapping(241, 241);
            var7.setFiltering(208, var1);
            var3.sub_4f(var7);
        } catch (Exception var6) {
            var6.printStackTrace();
            var7 = null;
        }

        return var7;
    }

    public final Texture2D sub_18d(String var1, boolean var2) {
        int var3;
        return (var3 = this.sub_1b(var1)) != -1 ? this.var_1d3[var3] : this.sub_25(var1, var2);
    }

    public final Texture2D sub_1b5(String var1, boolean var2, String var3, Class_4c3 var4) {
        int var5;
        return (var5 = this.sub_1b(var1)) != -1 ? this.var_1d3[var5] : this.sub_5c(var1, var2, var3, var4);
    }

    public final void sub_27d() {
        for (int var1 = 0; var1 < this.var_27f; var1++) {
            this.var_1d3[var1] = null;
            this.var_221[var1] = null;
        }

        this.var_1d3 = null;
        this.var_221 = null;
    }
}
