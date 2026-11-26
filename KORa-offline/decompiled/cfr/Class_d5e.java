/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;
import javax.microedition.lcdui.Image;
import javax.microedition.m3g.Image2D;
import javax.microedition.m3g.Texture2D;

public final class Class_d5e {
    private Texture2D[] var_1d3 = new Texture2D[50];
    private String[] var_221 = new String[50];
    private int var_27f = 0;

    private int sub_1b(String string) {
        for (int i = 0; i < this.var_27f; ++i) {
            if (string.compareTo(this.var_221[i]) != 0) continue;
            return i;
        }
        return -1;
    }

    private Texture2D sub_25(String string, boolean bl) {
        Texture2D texture2D = null;
        try {
            texture2D = this.sub_101(string, Class_2b1.var_147, bl);
        }
        catch (Exception exception) {}
        this.var_1d3[this.var_27f] = texture2D;
        this.var_221[this.var_27f] = string;
        ++this.var_27f;
        return texture2D;
    }

    private Texture2D sub_5c(String string, boolean bl, String string2, Class_4c3 class_4c3) {
        Texture2D texture2D = null;
        try {
            texture2D = Class_d5e.sub_153(string, Class_2b1.var_147, string2, class_4c3);
        }
        catch (Exception exception) {}
        this.var_1d3[this.var_27f] = texture2D;
        this.var_221[this.var_27f] = string;
        ++this.var_27f;
        return texture2D;
    }

    private static Image sub_a4(Image image) {
        int[] nArray = new int[image.getWidth() * image.getHeight()];
        image.getRGB(nArray, 0, image.getWidth(), 0, 0, image.getWidth(), image.getHeight());
        for (int i = 0; i < nArray.length; ++i) {
            if ((nArray[i] & 0xFF000000) != 0) continue;
            nArray[i] = Class_2b1.var_3e3;
        }
        return Image.createRGBImage((int[])nArray, (int)image.getWidth(), (int)image.getHeight(), (boolean)false);
    }

    private Texture2D sub_101(String string, int n, boolean bl) {
        Texture2D texture2D;
        try {
            texture2D = bl ? new Texture2D(new Image2D(100, (Object)(Class_2b1.sub_883() ? Image.createImage((InputStream)Class_869.sub_2a(string)) : Class_d5e.sub_a4(Image.createImage((InputStream)Class_869.sub_2a(string)))))) : new Texture2D(new Image2D(99, (Object)Image.createImage((InputStream)Class_869.sub_2a(string))));
            texture2D.setBlending(228);
            texture2D.setWrapping(241, 241);
            texture2D.setFiltering(208, n);
            if (string.compareTo("/tex/r.png") == 0) {
                texture2D.setWrapping(241, 240);
                texture2D.setBlending(224);
            }
        }
        catch (Exception exception) {
            texture2D = null;
        }
        return texture2D;
    }

    private static Texture2D sub_153(String string, int n, String string2, Class_4c3 class_4c3) {
        try {
            Image image = Image.createImage((InputStream)Class_869.sub_2a(string));
            int n2 = image.getWidth();
            int n3 = image.getHeight();
            string = Image.createImage((int)n2, (int)n3);
            string.getGraphics().drawImage(image, 0, 0, 20);
            string.getGraphics().drawImage(Image.createImage((InputStream)Class_869.sub_2a(string2)), 0, 0, 20);
            string = new Texture2D(new Image2D(99, (Object)string));
            string.setBlending(228);
            string.setWrapping(241, 241);
            string.setFiltering(208, n);
            class_4c3.sub_29((Texture2D)string);
            string = new Texture2D(new Image2D(99, (Object)image));
            string.setBlending(228);
            string.setWrapping(241, 241);
            string.setFiltering(208, n);
            class_4c3.sub_4f((Texture2D)string);
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            string = null;
        }
        return string;
    }

    public final Texture2D sub_18d(String string, boolean bl) {
        int n = this.sub_1b(string);
        if (n != -1) {
            return this.var_1d3[n];
        }
        return this.sub_25(string, bl);
    }

    public final Texture2D sub_1b5(String string, boolean bl, String string2, Class_4c3 class_4c3) {
        int n = this.sub_1b(string);
        if (n != -1) {
            return this.var_1d3[n];
        }
        return this.sub_5c(string, bl, string2, class_4c3);
    }

    public final void sub_27d() {
        for (int i = 0; i < this.var_27f; ++i) {
            this.var_1d3[i] = null;
            this.var_221[i] = null;
        }
        this.var_1d3 = null;
        this.var_221 = null;
    }
}

