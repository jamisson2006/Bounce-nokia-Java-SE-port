/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.game.GameCanvas;

public abstract class Class_410 {
    public static Class_7b5 var_a6 = new Class_7b5(0.0f, 0.0f, 0.0f, 0.0f);
    public static Class_13d4 var_d0 = null;
    public static Class_13d4 var_f7 = null;
    public static Class_13d4 var_138 = null;
    public static Class_13d4 var_154 = null;
    public static Class_13d4 var_1ad = null;
    public static Class_13d4 var_1f0 = null;
    public static Class_13d4 var_20c = null;
    public static int var_24a = 244;
    public static Class_13d4 var_29a = null;
    public static Class_13d4 var_2a6 = null;
    public static Class_13d4 var_2dc = null;
    public static Class_13d4 var_2f9 = null;
    public static Class_13d4 var_348 = null;
    public static Class_13d4 var_35b = null;
    public static Class_13d4 var_37c = null;
    public static Class_13d4 var_39e = null;
    public static Class_13d4 var_3b9 = null;
    public static Class_13d4 var_415 = null;
    public static Class_13d4 var_472 = null;
    private static Class_13d4 var_4b9 = null;
    public static Class_13d4 var_4fa = null;
    private static String var_50e = "/fonts/lg";
    private static String var_527 = "/fonts/lr";
    private static String var_574 = "/fonts/font.tab";
    private static String var_5ac = "/fonts/font";
    private static String var_5da = "/fonts/s.tab";
    private static String var_625 = "/fonts/s";
    private static String var_631 = "/fonts/in.tab";
    private static String var_63d = "/fonts/it.tab";
    private static String var_69b = "/fonts/n0";
    private static String var_6b6 = "/fonts/n2";
    private static String var_6d2 = "/fonts/ln";
    private static String var_725 = "/fonts/in";
    private static String var_75f = "/fonts/it";
    private static String var_777 = "/fonts/sn";
    private static String var_78b = "/fonts/n3";
    private static String var_7d5 = "/fonts/la";
    private static String var_7fd = "/fonts/black";
    public static Class_13d4 var_84a = null;
    public static int var_89f = 230;
    public static int var_8ff = 255;
    public static int var_90f = 3;
    private static Class_e8d var_93d = null;
    private static int var_987 = 0;
    public static final String[] var_9c0 = new String[]{"/images/be.png", "/images/bf.png"};
    public static String var_9cf = "/images/i.png";
    private static Canvas var_a2e = null;
    private static String[] var_a7e = new String[]{"/ui/ui.txt"};
    public static int var_a97 = 0;
    public static int var_aa9 = 0;
    public static int var_ab4 = 1;
    private static byte[][] var_aee = new byte[][]{{0}, {0}, {0}, {0}, {0}, {0}, {0}, {0}, {0}, {0}, {0}, {0}};
    public static String[][] var_b1c = new String[][]{{"Pokud chces ziskat plnou verzi hry, posli SMS ve tvaru HRAJ KORA na telefonni cislo 9079950. Sluzbu technicky zajistuje Axima spol. s r.o., cena SMS je 50,- Kc vc. DPH, infolinka prsms@axima-brno.cz.", "9079909", "HRAJ 92629"}, {"Ak chces plnu verziu, odosli sms v tvare EPAY KORA na tel. cislo 7604, cena sms je \u00bc1.593 (48 SKK) s DPH. Sluzbu zabezpecuju sms-platby.eu. Reklamacie uplatni na e-mailovej adrese KORA@KORAGAME.COM.", "7604", "EPAY KORA"}, {"Jesli chcialbys pelna wersje gry, wyslij SMS o tresci EPAY KORA na numer telefonu 7955. Koszt SMSa wynosi 9 zl (10,98 zl z VAT). Dostawca uslugi SMS jest firma sms-platby.eu. Reklamacje: kora@koragame.com, poniedzialek-piatek, od 9:00-17:00.", "7955", "EPAY KORA"}};

    public static void sub_63(Canvas canvas) {
        try {
            var_a2e = canvas;
            Class_f22 class_f22 = new Class_f22(var_574);
            var_d0 = new Class_13d4(var_5ac, class_f22, -2, 15);
            var_d0.sub_b9();
            var_84a = new Class_13d4(var_7fd, class_f22, -2);
            if (var_a97 <= 400) {
                var_f7 = var_d0;
            } else {
                var_f7 = new Class_13d4(var_5ac + "2", class_f22, -2, 25);
                new Class_13d4(var_5ac + "3", class_f22, -2, 25);
            }
            var_37c = new Class_13d4("/fonts/sm", class_f22, 1, 15);
            var_39e = new Class_13d4("/fonts/sml", class_f22, 1, 15);
            var_3b9 = new Class_13d4("/fonts/sm2", class_f22, -2, 15);
            var_415 = new Class_13d4("/fonts/sml2", class_f22, -2, 15);
            var_472 = new Class_13d4("/fonts/smg", class_f22, -2, 15);
            var_35b = new Class_13d4(var_7d5, class_f22, -1);
            var_154 = new Class_1a35(var_69b, 7, 7, 7);
            var_1ad = new Class_1a35((Class_1a35)var_154);
            var_1ad.sub_5cd(-24416, true);
            new Class_1a35(var_78b, 14, 13, 9);
            var_20c = new Class_1a35(var_6b6, 6, 11, 8);
            class_f22 = new Class_f22(var_631);
            var_29a = new Class_13d4(var_725, class_f22, 0);
            var_29a.sub_e4(2);
            var_2f9 = new Class_13d4(var_29a);
            var_2dc = new Class_13d4(var_29a);
            var_2f9.sub_5cd(-65536, true);
            var_2dc.sub_5cd(-16711936, true);
            var_348 = new Class_1c5(var_6d2, 12, 11, 8);
            class_f22 = new Class_f22(var_5da);
            var_138 = new Class_13d4(var_625, class_f22, 0);
            class_f22 = new Class_f22(var_63d);
            var_2a6 = new Class_13d4(var_75f, class_f22, 0);
            var_1f0 = new Class_13d4(var_777, class_f22, 0);
            class_f22 = new Class_f22(var_50e + ".tab");
            if (canvas.getWidth() > 200) {
                new Class_13d4(var_50e, class_f22, -12);
            } else {
                new Class_13d4(var_50e + "s", class_f22, -6);
            }
            class_f22 = new Class_f22(var_527 + ".tab");
            if (canvas.getWidth() > 200) {
                var_4b9 = new Class_13d4(var_527, class_f22, -12);
                var_4fa = new Class_13d4(var_527 + "s", class_f22, -6);
            } else {
                var_4fa = var_4b9 = new Class_13d4(var_527 + "s", class_f22, -6);
            }
            Class_410.var_aee[0] = var_d0.sub_365("0");
            Class_410.var_aee[1] = var_d0.sub_365("1");
            Class_410.var_aee[2] = var_d0.sub_365("2");
            Class_410.var_aee[3] = var_d0.sub_365("3");
            Class_410.var_aee[4] = var_d0.sub_365("4");
            Class_410.var_aee[5] = var_d0.sub_365("5");
            Class_410.var_aee[6] = var_d0.sub_365("6");
            Class_410.var_aee[7] = var_d0.sub_365("7");
            Class_410.var_aee[8] = var_d0.sub_365("8");
            Class_410.var_aee[9] = var_d0.sub_365("9");
            Class_410.var_aee[10] = var_d0.sub_365("#");
            Class_410.var_aee[11] = var_d0.sub_365("*");
            var_987 = -1;
            try {
                if (canvas.getGameAction(-5) == 8 && canvas.getGameAction(-1) == 1 && canvas.getGameAction(-2) == 6 && canvas.getGameAction(-3) == 2 && canvas.getGameAction(-4) == 5) {
                    var_987 = 0;
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {}
            try {
                if (canvas.getGameAction(-20) == 8 && canvas.getGameAction(-1) == 1 && canvas.getGameAction(-6) == 6 && canvas.getGameAction(-2) == 2 && canvas.getGameAction(-5) == 5) {
                    var_987 = 2;
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {}
            try {
                if (canvas.getGameAction(-26) == 8 && canvas.getGameAction(-59) == 1 && canvas.getGameAction(-60) == 6 && canvas.getGameAction(-61) == 2 && canvas.getGameAction(-62) == 5) {
                    var_987 = 1;
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {}
            byte by = Class_2b1.sub_55e();
            Class_2b1.sub_496(by);
            if (var_93d == null) {
                String string = var_a7e[Class_2b1.sub_55e()];
                var_a2e.getWidth();
                var_93d = new Class_e8d(string, var_d0);
            } else {
                var_93d.sub_63(var_a7e[Class_2b1.sub_55e()], var_d0);
            }
            Class_2b1.sub_3d3();
            return;
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return;
        }
    }

    public static boolean sub_96(String string, String string2) {
        return false;
    }

    public static int sub_ca(byte[] byArray, int n) {
        n = (byArray[0] + 256) % 256;
        n = (byArray[1] + 256) % 256 + (n << 8);
        n = (byArray[2] + 256) % 256 + (n << 8);
        n = (byArray[3] + 256) % 256 + (n << 8);
        return n;
    }

    public static String sub_117(int n) {
        if (n == -3000) {
            return "0";
        }
        if (n == -3001) {
            return "1";
        }
        if (n == -3002) {
            return "2";
        }
        if (n == -3003) {
            return "3";
        }
        if (n == -3004) {
            return "4";
        }
        if (n == -3005) {
            return "5";
        }
        if (n == -3006) {
            return "6";
        }
        if (n == -3007) {
            return "7";
        }
        if (n == -3008) {
            return "8";
        }
        if (n == -3009) {
            return "9";
        }
        if (n == -3010) {
            return "#";
        }
        if (n == -3011) {
            return "*";
        }
        if (n == 35) {
            return var_d0.sub_329(Class_410.sub_129(35));
        }
        if (n == 36) {
            return var_d0.sub_329(Class_410.sub_129(36));
        }
        if (n == 37) {
            return var_d0.sub_329(Class_410.sub_129(37));
        }
        if (n == 38) {
            String string = var_d0.sub_329(Class_410.sub_129(38));
            if (Class_2b1.sub_9b3() == 2) {
                if (Class_2b1.sub_9fc() == 1) {
                    string = string + "/A";
                } else if (Class_2b1.sub_9fc() == 3) {
                    string = string + "/B";
                }
            }
            return string;
        }
        if (n == 39) {
            String string = var_d0.sub_329(Class_410.sub_129(39));
            if (Class_2b1.sub_9b3() == 2) {
                if (Class_2b1.sub_9fc() == 1) {
                    string = string + "/B";
                } else if (Class_2b1.sub_9fc() == 3) {
                    string = string + "/A";
                }
            }
            return string;
        }
        if (n == 0) {
            return "";
        }
        return ((GameCanvas)var_a2e).getKeyName(n).toUpperCase();
    }

    public static byte[] sub_129(int n) {
        if (n == -3000) {
            return var_aee[0];
        }
        if (n == -3001) {
            return var_aee[1];
        }
        if (n == -3002) {
            return var_aee[2];
        }
        if (n == -3003) {
            return var_aee[3];
        }
        if (n == -3004) {
            return var_aee[4];
        }
        if (n == -3005) {
            return var_aee[5];
        }
        if (n == -3006) {
            return var_aee[6];
        }
        if (n == -3007) {
            return var_aee[7];
        }
        if (n == -3008) {
            return var_aee[8];
        }
        if (n == -3009) {
            return var_aee[9];
        }
        if (n == -3010) {
            return var_aee[10];
        }
        if (n == -3011) {
            return var_aee[11];
        }
        if (n == 10000) {
            return var_d0.sub_365("ACTIVATION KEY: " + Class_2b1.sub_342());
        }
        return var_93d.sub_a4(n);
    }

    public static int sub_18b(int n) {
        if (n == -201) {
            return -5;
        }
        if (n == -202) {
            return -6;
        }
        if (n == -203) {
            return -7;
        }
        switch (n) {
            case 8: {
                return -8;
            }
            case 10: 
            case 13: {
                return -4;
            }
        }
        if (var_987 == 0) {
            switch (n) {
                case -1: {
                    return -1;
                }
                case -2: {
                    return -2;
                }
                case -3: {
                    return -3;
                }
                case -15: 
                case -4: {
                    return -4;
                }
                case -14: 
                case -5: {
                    return -5;
                }
                case -202: 
                case -6: {
                    return -6;
                }
                case -203: 
                case -7: {
                    return -7;
                }
                case -204: 
                case -16: 
                case -8: {
                    return -8;
                }
                case -11: {
                    return -11;
                }
            }
        } else if (var_987 == 1) {
            switch (n) {
                case -59: {
                    return -1;
                }
                case -60: {
                    return -2;
                }
                case -61: {
                    return -3;
                }
                case -62: {
                    return -4;
                }
                case -26: {
                    return -5;
                }
                case -1: {
                    return -6;
                }
                case -4: {
                    return -7;
                }
            }
        } else if (var_987 == 2) {
            switch (n) {
                case -1: {
                    return -1;
                }
                case -6: {
                    return -2;
                }
                case -2: {
                    return -3;
                }
                case -5: {
                    return -4;
                }
                case -20: {
                    return -5;
                }
                case -21: 
                case 21: {
                    return -6;
                }
                case -22: 
                case 22: {
                    return -7;
                }
            }
        } else {
            if (n == -255) {
                return -5;
            }
            if (n == -254) {
                return -7;
            }
        }
        return Integer.MAX_VALUE;
    }

    private static int sub_1bd(int n) {
        if (Class_2b1.sub_9fc() == 1) {
            switch (n) {
                case 1: {
                    return 2;
                }
                case 6: {
                    return 5;
                }
                case 5: {
                    return 1;
                }
                case 2: {
                    return 6;
                }
            }
        } else if (Class_2b1.sub_9fc() == 3) {
            switch (n) {
                case 1: {
                    return 5;
                }
                case 6: {
                    return 2;
                }
                case 5: {
                    return 6;
                }
                case 2: {
                    return 1;
                }
            }
        }
        return n;
    }

    public static boolean sub_1d9(int n) {
        switch (n) {
            case 10: 
            case 13: 
            case 1000: 
            case 1001: 
            case 1002: {
                return true;
            }
            case -15: 
            case -14: {
                if (var_987 != 0) break;
                return true;
            }
        }
        char c = (char)n;
        n = c;
        return c >= '0' && n <= 57 || n == 42 || n == 35;
    }

    public static int sub_1e4(int n) {
        switch (n) {
            case 1000: {
                return Class_410.sub_1bd(2);
            }
            case 10: 
            case 13: 
            case 1001: {
                return Class_410.sub_1bd(8);
            }
            case 1004: {
                return Class_410.sub_1bd(1);
            }
            case 1003: {
                return Class_410.sub_1bd(6);
            }
            case 1002: {
                return Class_410.sub_1bd(5);
            }
            case -14: {
                if (var_987 == 0) {
                    return Class_410.sub_1bd(5);
                }
            }
            case -15: {
                if (var_987 != 0) break;
                return Class_410.sub_1bd(8);
            }
        }
        if (n < -127) {
            return -127;
        }
        try {
            return Class_410.sub_1bd(((GameCanvas)var_a2e).getGameAction(n));
        }
        catch (Exception exception) {
            return 127;
        }
    }

    public static void sub_234(int n, int n2) {
        var_a97 = n;
        var_aa9 = n2;
    }

    public static int sub_25d(int n) {
        if (n == 48) {
            return -3000;
        }
        if (n == 49) {
            return -3001;
        }
        if (n == 50) {
            return -3002;
        }
        if (n == 51) {
            return -3003;
        }
        if (n == 52) {
            return -3004;
        }
        if (n == 53) {
            return -3005;
        }
        if (n == 54) {
            return -3006;
        }
        if (n == 55) {
            return -3007;
        }
        if (n == 56) {
            return -3008;
        }
        if (n == 57) {
            return -3009;
        }
        if (n == 35) {
            return -3010;
        }
        if (n == 42) {
            return -3011;
        }
        if (n == Integer.MAX_VALUE) {
            return 35;
        }
        if (n == 1) {
            return 36;
        }
        if (n == 6) {
            return 37;
        }
        if (n == 2) {
            return 38;
        }
        if (n == 5) {
            return 39;
        }
        return n;
    }

    public static Image sub_282(Image image, int n) {
        if (n == 0) {
            return image;
        }
        if (n != 180 && n != 90 && n != 270) {
            return image;
        }
        int n2 = image.getWidth();
        int n3 = image.getHeight();
        int[] nArray = new int[n2];
        int[] nArray2 = new int[n2 * n3];
        for (int i = 0; i < n3; ++i) {
            image.getRGB(nArray, 0, n2, 0, i, n2, 1);
            for (int j = 0; j < n2; ++j) {
                int n4 = n == 90 ? n3 - i - 1 + j * n3 : (n == 270 ? i + n3 * (n2 - j - 1) : n2 * n3 - (i * n2 + j) - 1);
                nArray2[n4] = nArray[j];
            }
        }
        Image image2 = n == 90 || n == 270 ? Image.createRGBImage((int[])nArray2, (int)n3, (int)n2, (boolean)true) : Image.createRGBImage((int[])nArray2, (int)n2, (int)n3, (boolean)true);
        if (!Class_2b1.var_610) {
            System.gc();
        }
        return image2;
    }

    public static Image sub_2be(Image image) {
        int n = image.getWidth();
        int n2 = image.getHeight();
        int[] nArray = new int[n];
        int[] nArray2 = new int[n * n2];
        for (int i = 0; i < n2; ++i) {
            image.getRGB(nArray, 0, n, 0, i, n, 1);
            for (int j = 0; j < n; ++j) {
                nArray2[i * n + n - j - 1] = nArray[j] != -16777216 ? nArray[j] : 0;
            }
        }
        Image image2 = Image.createRGBImage((int[])nArray2, (int)n, (int)n2, (boolean)true);
        if (!Class_2b1.var_610) {
            System.gc();
        }
        return image2;
    }

    public static void sub_2cf(Graphics graphics, int n, int n2, int n3, int n4, int n5, int n6, boolean bl) {
        int n7 = n5 % 256;
        int n8 = n5 / 256 % 256;
        n5 = n5 / 256 / 256 % 256;
        int n9 = n6 % 256;
        int n10 = n6 / 256 % 256;
        n6 = n6 / 256 / 256 % 256;
        for (int i = 0; i < (bl ? n4 : n3); ++i) {
            float f = (float)i / (float)(!bl ? n3 : n4);
            graphics.setColor(n5 + (int)(f * (float)(n6 - n5)), n8 + (int)(f * (float)(n10 - n8)), n7 + (int)(f * (float)(n9 - n7)));
            if (bl) {
                graphics.drawLine(n, n2 + i, n + n3, n2 + i);
                continue;
            }
            graphics.drawLine(n + i, n2, n + i, n2 + n4);
        }
    }

    public static float sub_2f2(float f, float f2, float f3) {
        if ((f = (f + 4.0f) % 4.0f) == 1.0f) {
            f2 = f3;
        } else if (f == 2.0f) {
            f2 = -f2;
        } else if (f == 3.0f) {
            f2 = -f3;
        }
        return f2;
    }

    public static float sub_313(float f, float f2, float f3) {
        if (f == 1.0f) {
            f = f2;
            f3 = -f;
        } else if (f == 2.0f) {
            f3 = -f3;
        } else if (f == 3.0f) {
            f3 = f = f2;
        }
        return f3;
    }

    public static int sub_352() {
        if (Class_2b1.sub_9fc() == 1) {
            return 1004;
        }
        if (Class_2b1.sub_9fc() == 3) {
            return 1003;
        }
        return 1000;
    }

    public static int sub_39a() {
        if (Class_2b1.sub_9fc() == 1) {
            return 1003;
        }
        if (Class_2b1.sub_9fc() == 3) {
            return 1004;
        }
        return 1002;
    }

    public static int sub_3a8() {
        if (Class_2b1.sub_9fc() == 1) {
            return 1002;
        }
        if (Class_2b1.sub_9fc() == 3) {
            return 1000;
        }
        return 1004;
    }

    public static void sub_3ec(int n, String string) {
        var_93d.sub_106(n + var_24a, string);
    }

    public static int sub_436() {
        if (Class_2b1.sub_9fc() == 1) {
            return 1000;
        }
        if (Class_2b1.sub_9fc() == 3) {
            return 1002;
        }
        return 1003;
    }
}

