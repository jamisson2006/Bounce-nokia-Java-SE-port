import java.io.IOException;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.game.GameCanvas;

public abstract class Class_410 {
    public static Class_7b5 var_a6 = new Class_7b5(0.0F, 0.0F, 0.0F, 0.0F);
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
    public static String[][] var_b1c = new String[][]{
        {
                "Pokud chces ziskat plnou verzi hry, posli SMS ve tvaru HRAJ KORA na telefonni cislo 9079950. Sluzbu technicky zajistuje Axima spol. s r.o., cena SMS je 50,- Kc vc. DPH, infolinka prsms@axima-brno.cz.",
                "9079909",
                "HRAJ 92629"
        },
        {
                "Ak chces plnu verziu, odosli sms v tvare EPAY KORA na tel. cislo 7604, cena sms je ¼1.593 (48 SKK) s DPH. Sluzbu zabezpecuju sms-platby.eu. Reklamacie uplatni na e-mailovej adrese KORA@KORAGAME.COM.",
                "7604",
                "EPAY KORA"
        },
        {
                "Jesli chcialbys pelna wersje gry, wyslij SMS o tresci EPAY KORA na numer telefonu 7955. Koszt SMSa wynosi 9 zl (10,98 zl z VAT). Dostawca uslugi SMS jest firma sms-platby.eu. Reklamacje: kora@koragame.com, poniedzialek-piatek, od 9:00-17:00.",
                "7955",
                "EPAY KORA"
        }
    };

    public static void sub_63(Canvas var0) {
        try {
            var_a2e = var0;
            Class_f22 var1 = new Class_f22(var_574);
            (var_d0 = new Class_13d4(var_5ac, var1, -2, 15)).sub_b9();
            var_84a = new Class_13d4(var_7fd, var1, -2);
            if (var_a97 <= 400) {
                var_f7 = var_d0;
            } else {
                var_f7 = new Class_13d4(var_5ac + "2", var1, -2, 25);
                new Class_13d4(var_5ac + "3", var1, -2, 25);
            }

            var_37c = new Class_13d4("/fonts/sm", var1, 1, 15);
            var_39e = new Class_13d4("/fonts/sml", var1, 1, 15);
            var_3b9 = new Class_13d4("/fonts/sm2", var1, -2, 15);
            var_415 = new Class_13d4("/fonts/sml2", var1, -2, 15);
            var_472 = new Class_13d4("/fonts/smg", var1, -2, 15);
            var_35b = new Class_13d4(var_7d5, var1, -1);
            var_154 = new Class_1a35(var_69b, 7, 7, 7);
            (var_1ad = new Class_1a35((Class_1a35)var_154)).sub_5cd(-24416, true);
            new Class_1a35(var_78b, 14, 13, 9);
            var_20c = new Class_1a35(var_6b6, 6, 11, 8);
            var1 = new Class_f22(var_631);
            (var_29a = new Class_13d4(var_725, var1, 0)).sub_e4(2);
            var_2f9 = new Class_13d4(var_29a);
            var_2dc = new Class_13d4(var_29a);
            var_2f9.sub_5cd(-65536, true);
            var_2dc.sub_5cd(-16711936, true);
            var_348 = new Class_1c5(var_6d2, 12, 11, 8);
            var1 = new Class_f22(var_5da);
            var_138 = new Class_13d4(var_625, var1, 0);
            var1 = new Class_f22(var_63d);
            var_2a6 = new Class_13d4(var_75f, var1, 0);
            var_1f0 = new Class_13d4(var_777, var1, 0);
            var1 = new Class_f22(var_50e + ".tab");
            if (var0.getWidth() > 200) {
                new Class_13d4(var_50e, var1, -12);
            } else {
                new Class_13d4(var_50e + "s", var1, -6);
            }

            var1 = new Class_f22(var_527 + ".tab");
            if (var0.getWidth() > 200) {
                var_4b9 = new Class_13d4(var_527, var1, -12);
                var_4fa = new Class_13d4(var_527 + "s", var1, -6);
            } else {
                var_4fa = var_4b9 = new Class_13d4(var_527 + "s", var1, -6);
            }

            var_aee[0] = var_d0.sub_365("0");
            var_aee[1] = var_d0.sub_365("1");
            var_aee[2] = var_d0.sub_365("2");
            var_aee[3] = var_d0.sub_365("3");
            var_aee[4] = var_d0.sub_365("4");
            var_aee[5] = var_d0.sub_365("5");
            var_aee[6] = var_d0.sub_365("6");
            var_aee[7] = var_d0.sub_365("7");
            var_aee[8] = var_d0.sub_365("8");
            var_aee[9] = var_d0.sub_365("9");
            var_aee[10] = var_d0.sub_365("#");
            var_aee[11] = var_d0.sub_365("*");
            var0 = var0;
            var_987 = -1;

            try {
                if (var0.getGameAction(-5) == 8
                    && var0.getGameAction(-1) == 1
                    && var0.getGameAction(-2) == 6
                    && var0.getGameAction(-3) == 2
                    && var0.getGameAction(-4) == 5) {
                    var_987 = 0;
                }
            } catch (IllegalArgumentException var4) {
            }

            try {
                if (var0.getGameAction(-20) == 8
                    && var0.getGameAction(-1) == 1
                    && var0.getGameAction(-6) == 6
                    && var0.getGameAction(-2) == 2
                    && var0.getGameAction(-5) == 5) {
                    var_987 = 2;
                }
            } catch (IllegalArgumentException var3) {
            }

            try {
                if (var0.getGameAction(-26) == 8
                    && var0.getGameAction(-59) == 1
                    && var0.getGameAction(-60) == 6
                    && var0.getGameAction(-61) == 2
                    && var0.getGameAction(-62) == 5) {
                    var_987 = 1;
                }
            } catch (IllegalArgumentException var2) {
            }

            Class_2b1.sub_496(Class_2b1.sub_55e());
            if (var_93d == null) {
                String var10002 = var_a7e[Class_2b1.sub_55e()];
                var_a2e.getWidth();
                var_93d = new Class_e8d(var10002, var_d0);
            } else {
                var_93d.sub_63(var_a7e[Class_2b1.sub_55e()], var_d0);
            }

            Class_2b1.sub_3d3();
        } catch (IOException var5) {
            var5.printStackTrace();
        }
    }

    public static boolean sub_96(String var0, String var1) {
        return false;
    }

    public static int sub_ca(byte[] var0, int var1) {
        var1 = (var0[0] + 256) % 256;
        var1 = (var0[1] + 256) % 256 + (var1 << 8);
        var1 = (var0[2] + 256) % 256 + (var1 << 8);
        return (var0[3] + 256) % 256 + (var1 << 8);
    }

    public static String sub_117(int var0) {
        if (var0 == -3000) {
            return "0";
        } else if (var0 == -3001) {
            return "1";
        } else if (var0 == -3002) {
            return "2";
        } else if (var0 == -3003) {
            return "3";
        } else if (var0 == -3004) {
            return "4";
        } else if (var0 == -3005) {
            return "5";
        } else if (var0 == -3006) {
            return "6";
        } else if (var0 == -3007) {
            return "7";
        } else if (var0 == -3008) {
            return "8";
        } else if (var0 == -3009) {
            return "9";
        } else if (var0 == -3010) {
            return "#";
        } else if (var0 == -3011) {
            return "*";
        } else if (var0 == 35) {
            return var_d0.sub_329(sub_129(35));
        } else if (var0 == 36) {
            return var_d0.sub_329(sub_129(36));
        } else if (var0 == 37) {
            return var_d0.sub_329(sub_129(37));
        } else if (var0 == 38) {
            String var2 = var_d0.sub_329(sub_129(38));
            if (Class_2b1.sub_9b3() == 2) {
                if (Class_2b1.sub_9fc() == 1) {
                    var2 = var2 + "/A";
                } else if (Class_2b1.sub_9fc() == 3) {
                    var2 = var2 + "/B";
                }
            }

            return var2;
        } else if (var0 == 39) {
            String var1 = var_d0.sub_329(sub_129(39));
            if (Class_2b1.sub_9b3() == 2) {
                if (Class_2b1.sub_9fc() == 1) {
                    var1 = var1 + "/B";
                } else if (Class_2b1.sub_9fc() == 3) {
                    var1 = var1 + "/A";
                }
            }

            return var1;
        } else {
            return var0 == 0 ? "" : ((GameCanvas)var_a2e).getKeyName(var0).toUpperCase();
        }
    }

    public static byte[] sub_129(int var0) {
        if (var0 == -3000) {
            return var_aee[0];
        } else if (var0 == -3001) {
            return var_aee[1];
        } else if (var0 == -3002) {
            return var_aee[2];
        } else if (var0 == -3003) {
            return var_aee[3];
        } else if (var0 == -3004) {
            return var_aee[4];
        } else if (var0 == -3005) {
            return var_aee[5];
        } else if (var0 == -3006) {
            return var_aee[6];
        } else if (var0 == -3007) {
            return var_aee[7];
        } else if (var0 == -3008) {
            return var_aee[8];
        } else if (var0 == -3009) {
            return var_aee[9];
        } else if (var0 == -3010) {
            return var_aee[10];
        } else if (var0 == -3011) {
            return var_aee[11];
        } else {
            return var0 == 10000 ? var_d0.sub_365("ACTIVATION KEY: " + Class_2b1.sub_342()) : var_93d.sub_a4(var0);
        }
    }

    public static int sub_18b(int var0) {
        if (var0 == -201) {
            return -5;
        } else if (var0 == -202) {
            return -6;
        } else if (var0 == -203) {
            return -7;
        } else {
            switch (var0) {
                case 8:
                    return -8;
                case 10:
                case 13:
                    return -4;
                default:
                    if (var_987 == 0) {
                        switch (var0) {
                            case -204:
                            case -16:
                            case -8:
                                return -8;
                            case -203:
                            case -7:
                                return -7;
                            case -202:
                            case -6:
                                return -6;
                            case -15:
                            case -4:
                                return -4;
                            case -14:
                            case -5:
                                return -5;
                            case -11:
                                return -11;
                            case -3:
                                return -3;
                            case -2:
                                return -2;
                            case -1:
                                return -1;
                        }
                    } else if (var_987 == 1) {
                        switch (var0) {
                            case -62:
                                return -4;
                            case -61:
                                return -3;
                            case -60:
                                return -2;
                            case -59:
                                return -1;
                            case -26:
                                return -5;
                            case -4:
                                return -7;
                            case -1:
                                return -6;
                        }
                    } else if (var_987 == 2) {
                        switch (var0) {
                            case -22:
                            case 22:
                                return -7;
                            case -21:
                            case 21:
                                return -6;
                            case -20:
                                return -5;
                            case -6:
                                return -2;
                            case -5:
                                return -4;
                            case -2:
                                return -3;
                            case -1:
                                return -1;
                        }
                    } else {
                        if (var0 == -255) {
                            return -5;
                        }

                        if (var0 == -254) {
                            return -7;
                        }
                    }

                    return Integer.MAX_VALUE;
            }
        }
    }

    private static int sub_1bd(int var0) {
        if (Class_2b1.sub_9fc() == 1) {
            switch (var0) {
                case 1:
                    return 2;
                case 2:
                    return 6;
                case 3:
                case 4:
                default:
                    break;
                case 5:
                    return 1;
                case 6:
                    return 5;
            }
        } else if (Class_2b1.sub_9fc() == 3) {
            switch (var0) {
                case 1:
                    return 5;
                case 2:
                    return 1;
                case 3:
                case 4:
                default:
                    break;
                case 5:
                    return 6;
                case 6:
                    return 2;
            }
        }

        return var0;
    }

    public static boolean sub_1d9(int var0) {
        switch (var0) {
            case -15:
            case -14:
                if (var_987 == 0) {
                    return true;
                }
                break;
            case 10:
            case 13:
            case 1000:
            case 1001:
            case 1002:
                return true;
        }

        char var1;
        return (var1 = (char)var0) >= '0' && var1 <= '9' || var1 == '*' || var1 == '#';
    }

    public static int sub_1e4(int var0) {
        switch (var0) {
            case -14:
                if (var_987 == 0) {
                    return sub_1bd(5);
                }
            case -15:
                if (var_987 == 0) {
                    return sub_1bd(8);
                }
            default:
                if (var0 < -127) {
                    return -127;
                } else {
                    try {
                        return sub_1bd(((GameCanvas)var_a2e).getGameAction(var0));
                    } catch (Exception var1) {
                        return 127;
                    }
                }
            case 10:
            case 13:
            case 1001:
                return sub_1bd(8);
            case 1000:
                return sub_1bd(2);
            case 1002:
                return sub_1bd(5);
            case 1003:
                return sub_1bd(6);
            case 1004:
                return sub_1bd(1);
        }
    }

    public static void sub_234(int var0, int var1) {
        var_a97 = var0;
        var_aa9 = var1;
    }

    public static int sub_25d(int var0) {
        if (var0 == 48) {
            return -3000;
        } else if (var0 == 49) {
            return -3001;
        } else if (var0 == 50) {
            return -3002;
        } else if (var0 == 51) {
            return -3003;
        } else if (var0 == 52) {
            return -3004;
        } else if (var0 == 53) {
            return -3005;
        } else if (var0 == 54) {
            return -3006;
        } else if (var0 == 55) {
            return -3007;
        } else if (var0 == 56) {
            return -3008;
        } else if (var0 == 57) {
            return -3009;
        } else if (var0 == 35) {
            return -3010;
        } else if (var0 == 42) {
            return -3011;
        } else if (var0 == Integer.MAX_VALUE) {
            return 35;
        } else if (var0 == 1) {
            return 36;
        } else if (var0 == 6) {
            return 37;
        } else if (var0 == 2) {
            return 38;
        } else {
            return var0 == 5 ? 39 : var0;
        }
    }

    public static Image sub_282(Image var0, int var1) {
        if (var1 == 0) {
            return var0;
        } else if (var1 != 180 && var1 != 90 && var1 != 270) {
            return var0;
        } else {
            int var2 = var0.getWidth();
            int var3 = var0.getHeight();
            int[] var4 = new int[var2];
            int[] var5 = new int[var2 * var3];

            for (int var7 = 0; var7 < var3; var7++) {
                var0.getRGB(var4, 0, var2, 0, var7, var2, 1);

                for (int var8 = 0; var8 < var2; var8++) {
                    int var6 = var1 == 90
                        ? var3 - var7 - 1 + var8 * var3
                        : (var1 == 270 ? var7 + var3 * (var2 - var8 - 1) : var2 * var3 - (var7 * var2 + var8) - 1);
                    var5[var6] = var4[var8];
                }
            }

            Image var9;
            if (var1 != 90 && var1 != 270) {
                var9 = Image.createRGBImage(var5, var2, var3, true);
            } else {
                var9 = Image.createRGBImage(var5, var3, var2, true);
            }

            if (!Class_2b1.var_610) {
                System.gc();
            }

            return var9;
        }
    }

    public static Image sub_2be(Image var0) {
        int var1 = var0.getWidth();
        int var2 = var0.getHeight();
        int[] var3 = new int[var1];
        int[] var4 = new int[var1 * var2];

        for (int var5 = 0; var5 < var2; var5++) {
            var0.getRGB(var3, 0, var1, 0, var5, var1, 1);

            for (int var6 = 0; var6 < var1; var6++) {
                if (var3[var6] != -16777216) {
                    var4[var5 * var1 + var1 - var6 - 1] = var3[var6];
                } else {
                    var4[var5 * var1 + var1 - var6 - 1] = 0;
                }
            }
        }

        Image var7 = Image.createRGBImage(var4, var1, var2, true);
        if (!Class_2b1.var_610) {
            System.gc();
        }

        return var7;
    }

    public static void sub_2cf(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
        int var8 = var5 % 256;
        int var9 = var5 / 256 % 256;
        var5 = var5 / 256 / 256 % 256;
        int var10 = var6 % 256;
        int var11 = var6 / 256 % 256;
        var6 = var6 / 256 / 256 % 256;

        for (int var12 = 0; var12 < (var7 ? var4 : var3); var12++) {
            float var13 = (float)var12 / (float)(!var7 ? var3 : var4);
            var0.setColor(var5 + (int)(var13 * (float)(var6 - var5)), var9 + (int)(var13 * (float)(var11 - var9)), var8 + (int)(var13 * (float)(var10 - var8)));
            if (var7) {
                var0.drawLine(var1, var2 + var12, var1 + var3, var2 + var12);
            } else {
                var0.drawLine(var1 + var12, var2, var1 + var12, var2 + var4);
            }
        }
    }

    public static float sub_2f2(float var0, float var1, float var2) {
        if ((var0 = (var0 + 4.0F) % 4.0F) == 1.0F) {
            var1 = var2;
        } else if (var0 == 2.0F) {
            var1 = -var1;
        } else if (var0 == 3.0F) {
            var1 = -var2;
        }

        return var1;
    }

    public static float sub_313(float var0, float var1, float var2) {
        if (var0 == 1.0F) {
            var2 = -var1;
        } else if (var0 == 2.0F) {
            var2 = -var2;
        } else if (var0 == 3.0F) {
            var2 = var1;
        }

        return var2;
    }

    public static int sub_352() {
        if (Class_2b1.sub_9fc() == 1) {
            return 1004;
        } else {
            return Class_2b1.sub_9fc() == 3 ? 1003 : 1000;
        }
    }

    public static int sub_39a() {
        if (Class_2b1.sub_9fc() == 1) {
            return 1003;
        } else {
            return Class_2b1.sub_9fc() == 3 ? 1004 : 1002;
        }
    }

    public static int sub_3a8() {
        if (Class_2b1.sub_9fc() == 1) {
            return 1002;
        } else {
            return Class_2b1.sub_9fc() == 3 ? 1000 : 1004;
        }
    }

    public static void sub_3ec(int var0, String var1) {
        var_93d.sub_106(var0 + var_24a, var1);
    }

    public static int sub_436() {
        if (Class_2b1.sub_9fc() == 1) {
            return 1000;
        } else {
            return Class_2b1.sub_9fc() == 3 ? 1002 : 1003;
        }
    }
}
