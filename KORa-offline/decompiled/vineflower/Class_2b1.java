import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.rms.InvalidRecordIDException;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreNotOpenException;

public abstract class Class_2b1 {
    public static int var_5c = 0;
    public static int var_b0 = 209;
    public static int var_111 = 210;
    public static int var_147 = 210;
    public static boolean var_189 = false;
    public static int var_1da = 2;
    public static boolean var_1e9 = false;
    public static int var_235 = 0;
    private static int var_24e = 512;
    private static float var_262 = 45.0F;
    public static int var_2b3 = 2;
    public static boolean var_2d2 = false;
    private static int var_2f4 = 3;
    private static int[][][] var_32d = new int[][][]{
        {{51, 50, 55, 42, 35}, {35, 48, 49, 52, 51}, {5, 2, 1, 6, 35}, {Integer.MAX_VALUE, 2, 1, 6, 35}, {Integer.MAX_VALUE, 2, 1, 6, 35}},
        {{49, 52, 48, 35, 51}, {51, 54, 42, 48, 49}, {1, 6, 2, 5, 35}, {Integer.MAX_VALUE, 6, 2, 5, 35}, {Integer.MAX_VALUE, 6, 2, 5, 35}},
        {{42, 48, 54, 51, 49}, {49, 50, 35, 57, 42}, {2, 5, 6, 1, 35}, {Integer.MAX_VALUE, 5, 6, 1, 35}, {Integer.MAX_VALUE, 5, 6, 1, 35}}
    };
    private static String[] var_34f = new String[]{"/back/clear.bck", "/back/rain.bck", "/back/snow.bck", "/back/desert.bck", "/back/sunset.bck"};
    public static String var_365 = "/images/bc.png";
    public static int var_3a4 = 6450503;
    public static int var_3e3 = 8293731;
    public static int var_3fa = 0;
    public static float var_410 = 1.0F;
    public static float var_45d = 1.0F;
    private static byte var_49b = 0;
    private static int var_4bd = 2;
    private static int var_502 = 0;
    public static int var_522 = 2;
    public static boolean var_56a = false;
    private static int var_5bb = 1;
    private static String var_5e6 = "";
    public static boolean var_610 = false;
    private static boolean var_66b = false;
    public static boolean var_697 = false;
    private static int var_6a3 = 0;
    private static int var_743 = 0;
    private static int var_75e = 1;
    private static int var_794 = 0;
    public static String var_7c1 = "http://www.koragame.com/m.php";
    public static String var_807 = "http://www.koragame.com/o.php5";
    private static String var_85d = var_7c1 + "?a=a";
    private static String var_89c = var_7c1 + "?a=ca";
    private static int var_8b3 = 0;
    public static String var_8f9 = "";
    private static String var_954 = "";
    private static int var_9a2 = 0;
    private static boolean var_9fc = false;
    private static String var_a34 = "";
    private static String var_a91 = "";
    private static String var_ab1 = "";
    public static int var_ac3 = 0;
    private static boolean var_af9 = true;
    public static int var_b25 = 2;
    private static int var_b71 = 2;
    public static boolean var_baa = false;
    private static int var_bcf = -1;
    private static boolean var_bf7 = false;
    public static byte var_c2f = 1;
    public static String var_c82 = "EN";
    public static boolean var_cb6 = false;
    public static boolean var_ce2 = false;
    private static int var_d3a = 2;
    public static int[][] var_d74 = new int[][]{
        {1, 1, 0, 0, 0, 0, 2, 2, 0, 0, 0, var_111}, {1, 1, 0, 1, 0, 1, 2, 0, 0, 0, 0, var_111}, {2, 1, 0, 2, 0, 2, 3, 0, 0, 1, 0, var_111}
    };

    public static boolean sub_3b() {
        return var_ce2 && Class_410.var_a97 > Class_410.var_aa9;
    }

    public static int sub_71() {
        return var_d3a;
    }

    public static void sub_d5(int var0) {
        var_d3a = var0;
    }

    public static void sub_127(int var0, int var1) {
        if (var_2f4 < 4) {
            for (int var2 = 0; var2 < 5; var2++) {
                var_32d[0][4][var2] = sub_aee(var2);
                var_32d[1][4][var2] = sub_aee(var2);
                var_32d[2][4][var2] = sub_aee(var2);
            }

            byte var3 = 4;
            var_2f4 = 4;
        }

        var_32d[0][4][var0] = var1;
        var_32d[1][4][var0] = var1;
        var_32d[2][4][var0] = var1;
    }

    public static boolean sub_161() {
        return var_af9;
    }

    public static boolean sub_193() {
        return var_66b;
    }

    public static void sub_1d7(boolean var0) {
        var_66b = var0;
    }

    public static void sub_201() {
        var_af9 = true;
        sub_279();
    }

    public static int sub_220() {
        return var_9a2;
    }

    public static void sub_242(int var0) {
        var_9a2 = var0;
    }

    public static void sub_279() {
        RecordStore var0 = null;
        ByteArrayOutputStream var1 = new ByteArrayOutputStream();
        DataOutputStream var2 = new DataOutputStream(var1);
        byte[] var3 = null;

        try {
            var0 = RecordStore.openRecordStore("KORa_1.1.1", true, 0, false);
            var2.writeInt(var_4bd);
            var2.writeInt(var_502);
            var2.writeInt(var_522);
            var2.writeInt(var_235);
            var2.writeInt(var_2b3);
            var2.writeBoolean(var_1e9);
            var2.writeBoolean(var_189);
            var2.writeInt(var_1da);
            var2.writeInt(var_5bb);
            var2.writeBoolean(var_2d2);
            var2.writeInt(var_2f4);
            var2.writeInt(var_6a3);
            var2.writeInt(var_743);
            var2.writeUTF(var_a34);
            var2.writeInt(var_794);
            var2.writeInt(var_75e);
            var2.writeInt(var_8b3);
            var2.writeUTF(var_8f9);
            var2.writeUTF(var_954);
            var2.writeByte(var_9a2);
            var2.writeBoolean(var_610);
            var2.writeBoolean(var_66b);
            var2.writeBoolean(true);
            var2.writeBoolean(var_9fc);
            var2.writeUTF(var_a91);
            var2.writeBoolean(!var_baa);
            var2.writeBoolean(true);
            var2.writeBoolean(var_af9);
            var2.writeByte(var_b25);
            var2.writeBoolean(var_697);
            var2.writeByte(var_6a3);
            var2.writeBoolean(var_baa);

            for (int var4 = 0; var4 < 5; var4++) {
                var2.writeInt(var_32d[0][4][var4]);
            }

            var2.writeBoolean(var_56a);
            if (var_bcf == -1) {
                var_bcf = KORa.var_38f.nextInt(Integer.MAX_VALUE);
            }

            var2.writeInt(var_bcf);
            var2.writeBoolean(var_bf7);
            var2.writeByte(var_c2f);
            var2.writeUTF(var_5e6);
            var2.writeBoolean(var_cb6);
            var2.writeInt(var_147);
            var2.writeInt(var_d3a);
            var3 = Class_e06.sub_606(var1.toByteArray());
            var0.setRecord(1, var3, 0, var3.length);
            return;
        } catch (InvalidRecordIDException var35) {
            try {
                var0.addRecord(var3, 0, var3.length);
            } catch (RecordStoreException var34) {
            }
        } catch (RecordStoreException var36) {
            return;
        } catch (IOException var37) {
            return;
        } finally {
            try {
                var0.closeRecordStore();
                var2.close();
            } catch (RecordStoreNotOpenException var30) {
                var30.printStackTrace();
            } catch (RecordStoreException var31) {
                var31.printStackTrace();
            } catch (IOException var32) {
                var32.printStackTrace();
            } catch (NullPointerException var33) {
                var33.printStackTrace();
            }
        }
    }

    public static int sub_2d5() {
        return var_b25;
    }

    public static void sub_331(int var0) {
        var_b25 = var0;
    }

    public static String sub_342() {
        return var_a34;
    }

    public static void sub_3a1(String var0) {
        var_a34 = var0;
    }

    // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    public static void sub_3d3() {
        RecordStore var0 = null;
        DataInputStream var2 = null;
        boolean var22 = false /* VF: Semaphore variable */;

        label168: {
            label167: {
                try {
                    var22 = true;
                    byte[] var1 = Class_e06.sub_621((var0 = RecordStore.openRecordStore("KORa_1.1.1", false, 0, false)).getRecord(1));
                    ByteArrayInputStream var42 = new ByteArrayInputStream(var1);
                    var_4bd = (var2 = new DataInputStream(var42)).readInt();
                    var_502 = var2.readInt();
                    var_522 = var2.readInt();
                    var_235 = var2.readInt();
                    var_2b3 = var2.readInt();
                    var_1e9 = var2.readBoolean();
                    var_189 = var2.readBoolean();
                    var_1da = var2.readInt();
                    var_5bb = var2.readInt();
                    var_2d2 = var2.readBoolean();
                    var_2f4 = var2.readInt();
                    var_6a3 = var2.readInt();
                    var_743 = var2.readInt();
                    var_a34 = var2.readUTF();
                    var_794 = var2.readInt();
                    var_75e = var2.readInt();
                    var_8b3 = var2.readInt();
                    var_8f9 = var2.readUTF();
                    var_954 = var2.readUTF();
                    var_9a2 = var2.readByte();
                    var_610 = var2.readBoolean();
                    var_66b = var2.readBoolean();
                    var2.readBoolean();
                    var_9fc = var2.readBoolean();
                    var_a91 = var2.readUTF();
                    var2.readBoolean();
                    var2.readBoolean();
                    var_af9 = var2.readBoolean();
                    var_b25 = var2.readByte();
                    var_697 = var2.readBoolean();
                    var_6a3 = var2.readByte();
                    var_baa = var2.readBoolean();

                    for (int var43 = 0; var43 < 5; var43++) {
                        var_32d[0][4][var43] = var2.readInt();
                        var_32d[1][4][var43] = var_32d[0][4][var43];
                        var_32d[2][4][var43] = var_32d[0][4][var43];
                    }

                    var_56a = var2.readBoolean();
                    var_bcf = var2.readInt();
                    var_bf7 = var2.readBoolean();
                    var_c2f = var2.readByte();
                    var_5e6 = var2.readUTF();
                    var_cb6 = var2.readBoolean();
                    var_147 = var2.readInt();
                    var_d3a = var2.readInt();
                    var22 = false;
                    break label168;
                } catch (RecordStoreException var39) {
                    var_1da = var_d74[var_d3a][0];
                    var_5bb = var_d74[var_d3a][1];
                    var_6a3 = var_d74[var_d3a][2];
                    var_4bd = var_d74[var_d3a][3];
                    var_502 = var_d74[var_d3a][4];
                    var_522 = var_d74[var_d3a][5];
                    var_2b3 = var_d74[var_d3a][6];
                    var_235 = var_d74[var_d3a][7];
                    var_1e9 = var_d74[var_d3a][8] != 0;
                    var_697 = var_d74[var_d3a][9] != 0;
                    var_2d2 = var_d74[var_d3a][10] != 0;
                    var_147 = var_d74[var_d3a][11];
                    sub_279();
                    var22 = false;
                } catch (IOException var40) {
                    var22 = false;
                    break label167;
                } finally {
                    if (var22) {
                        try {
                            if (var0 != null) {
                                var0.closeRecordStore();
                            }

                            if (var2 != null) {
                                var2.close();
                            }
                        } catch (RecordStoreNotOpenException var23) {
                            var23.printStackTrace();
                        } catch (RecordStoreException var24) {
                            var24.printStackTrace();
                        } catch (IOException var25) {
                            var25.printStackTrace();
                        } catch (NullPointerException var26) {
                            var26.printStackTrace();
                        }
                    }
                }

                try {
                    if (var0 != null) {
                        var0.closeRecordStore();
                    }

                    if (var2 != null) {
                        var2.close();
                    }

                    return;
                } catch (RecordStoreNotOpenException var31) {
                    var31.printStackTrace();
                    return;
                } catch (RecordStoreException var32) {
                    var32.printStackTrace();
                    return;
                } catch (IOException var33) {
                    var33.printStackTrace();
                    return;
                } catch (NullPointerException var34) {
                    var34.printStackTrace();
                    return;
                }
            }

            try {
                if (var0 != null) {
                    var0.closeRecordStore();
                }

                if (var2 != null) {
                    var2.close();
                }

                return;
            } catch (RecordStoreNotOpenException var27) {
                var27.printStackTrace();
                return;
            } catch (RecordStoreException var28) {
                var28.printStackTrace();
                return;
            } catch (IOException var29) {
                var29.printStackTrace();
                return;
            } catch (NullPointerException var30) {
                var30.printStackTrace();
                return;
            }
        }

        try {
            if (var0 != null) {
                var0.closeRecordStore();
            }

            var2.close();
        } catch (RecordStoreNotOpenException var35) {
            var35.printStackTrace();
        } catch (RecordStoreException var36) {
            var36.printStackTrace();
        } catch (IOException var37) {
            var37.printStackTrace();
        } catch (NullPointerException var38) {
            var38.printStackTrace();
        }
    }

    public static void sub_420(String var0) {
        var_954 = var0;
    }

    public static String sub_474() {
        return var_8f9;
    }

    public static void sub_496(byte var0) {
        var_49b = var0;
    }

    public static void sub_4d6() {
        if (!var_bf7) {
            var_bf7 = true;
            sub_279();
        }
    }

    public static boolean sub_4fe() {
        return var_bf7;
    }

    public static byte sub_55e() {
        return var_49b;
    }

    public static void sub_58d(int var0) {
        var_4bd = var0;
    }

    public static int sub_5b3() {
        return var_4bd;
    }

    public static void sub_5cb(int var0) {
        var_502 = var0;
    }

    public static int sub_5d5() {
        return var_502;
    }

    public static void sub_61c(int var0) {
        var_522 = var0;
    }

    public static int sub_669() {
        return var_522;
    }

    public static void sub_68e(int var0) {
        var_2b3 = var0;
    }

    public static int sub_6c4() {
        return var_2b3;
    }

    public static void sub_6d8(int var0) {
        var_235 = var0;
    }

    public static int sub_71c() {
        return var_235;
    }

    public static void sub_738(boolean var0) {
        var_1e9 = var0;
    }

    public static boolean sub_783() {
        return var_1e9;
    }

    public static void sub_7cc(boolean var0) {
        var_189 = var0;
    }

    public static boolean sub_806() {
        return var_189;
    }

    public static void sub_859(boolean var0) {
        var_2d2 = var0;
    }

    public static boolean sub_883() {
        return var_2d2;
    }

    public static void sub_8b7(int var0) {
        var_1da = var0;
    }

    public static int sub_8cd() {
        return var_1da;
    }

    public static void sub_900(int var0) {
        var_5bb = var0;
    }

    public static int sub_95d() {
        return var_5bb;
    }

    public static void sub_984(int var0) {
        var_2f4 = var0;
    }

    public static int sub_9b3() {
        return var_2f4;
    }

    public static int sub_9db() {
        return Class_14d3.var_3ab == 24 ? var_6a3 : 0;
    }

    public static int sub_9fc() {
        return var_6a3;
    }

    public static int sub_a07() {
        return Class_14d3.var_3ab == 24 ? var_6a3 * 90 : 0;
    }

    public static int sub_a33() {
        return var_6a3 * 90;
    }

    public static int sub_a66() {
        return var_6a3 * 90;
    }

    public static void sub_a75(int var0) {
        var_6a3 = var0;
    }

    public static void sub_aa1(int var0) {
        if (var0 == 0) {
            var_6a3 = 1;
        } else {
            if (var0 == 1) {
                var_6a3 = 0;
            }
        }
    }

    public static int sub_ab1() {
        if (var_6a3 == 0) {
            return 1;
        } else {
            return var_6a3 == 1 ? 0 : 1;
        }
    }

    public static int sub_aee(int var0) {
        return var_32d[sub_ab1()][var_2f4][var0];
    }

    public static int sub_b2e() {
        return var_743;
    }

    public static void sub_b7a(int var0) {
        var_743 = var0;
    }

    public static int sub_bc9() {
        return var_794;
    }

    public static void sub_be3(int var0) {
        var_794 = var0;
    }

    public static int sub_bf8() {
        return var_75e;
    }

    public static void sub_c1e(int var0) {
        var_75e = var0;
    }

    public static void sub_c65(int var0) {
        try {
            InputStream var2 = Class_869.sub_2a(var_34f[var0]);
            var_365 = "/images/" + Class_6fa.sub_5e(var2);
            if (Class_869.sub_2a(var_365 = var_365.substring(0, var_365.length() - 3) + "jpg") == null) {
                var_365 = var_365.substring(0, var_365.length() - 3) + "png";
            }

            Class_6fa.sub_ec(var2);
            var_3a4 = Class_6fa.sub_ec(var2);
            var_3e3 = Class_6fa.sub_ec(var2);
            Class_6fa.sub_ec(var2);
            var_3fa = Class_6fa.sub_8a(var2);
            var_410 = (float)Class_6fa.sub_ec(var2) / 1000.0F;
            var_45d = (float)Class_6fa.sub_ec(var2) / 1000.0F;
            var2.close();
        } catch (Exception var1) {
        }
    }

    public static void sub_c9e(boolean var0) {
        var_9fc = var0;
    }

    public static boolean sub_cde() {
        return var_9fc;
    }

    private static byte[] sub_d30(String var0) {
        ByteArrayOutputStream var1 = new ByteArrayOutputStream();
        DataOutputStream var2 = new DataOutputStream(var1);
        byte[] var3 = null;

        try {
            var2.writeByte(111);
            var2.writeUTF(var0);
            if (var_bcf == -1) {
                var_bcf = KORa.var_38f.nextInt(Integer.MAX_VALUE);
            }

            var2.writeInt(var_bcf);
            var3 = Class_e06.sub_606(var1.toByteArray());
        } catch (IOException var4) {
        }

        return var3;
    }

    public static void sub_d7e(String var0) {
        var_5e6 = var0;
        sub_279();
    }

    public static String sub_dbb(DataInputStream var0) {
        byte[] var1 = new byte[(var0.readByte() + 256) % 256];
        var0.read(var1);
        return new String(var1);
    }

    public static String sub_e0e(DataInputStream var0) {
        byte[] var1 = new byte[var0.readInt()];
        var0.read(var1);
        return new String(var1);
    }

    public static boolean sub_e6d() {
        return var_5e6.length() > 2;
    }

    public static boolean sub_e8b() {
        byte[] var0;
        if ((var0 = Class_1977.sub_107(var_89c, false, sub_d30(var_5e6))) == null) {
            Class_1164.sub_52d(15);
            return false;
        } else if (var0.length == 0) {
            Class_1164.sub_52d(16);
            return false;
        } else {
            try {
                var0 = Class_e06.sub_621(var0);
                ByteArrayInputStream var4 = new ByteArrayInputStream(var0);
                DataInputStream var5;
                boolean var10000;
                if (sub_dbb(var5 = new DataInputStream(var4)).compareTo("OK") != 0) {
                    Class_1164.sub_52d(15);
                    var10000 = false;
                } else {
                    byte var1;
                    if ((var1 = var5.readByte()) == 22) {
                        var_ac3 = var5.readInt();
                        Class_1164.sub_52d(18);
                        var10000 = false;
                    } else if (var1 != 25) {
                        Class_1164.sub_52d(70);
                        Class_1164.sub_52d(71);
                        var10000 = false;
                    } else {
                        var5.readInt();
                        String var6;
                        var_a34 = var6 = sub_dbb(var5);
                        var_a91 = var6;
                        var10000 = true;
                    }
                }

                if (var10000) {
                    Class_1164.sub_e6(true);
                    Class_1164.sub_52d(17);
                    sub_279();
                    return true;
                }
            } catch (IOException var2) {
                var2.printStackTrace();
            }

            return false;
        }
    }

    public static boolean sub_e95(String var0) {
        byte[] var1;
        if ((var1 = Class_1977.sub_107(var_85d, false, sub_d30(var0))) == null) {
            Class_1164.sub_52d(15);
            return false;
        } else if (var1.length == 0) {
            Class_1164.sub_52d(16);
            return false;
        } else {
            try {
                var1 = Class_e06.sub_621(var1);
                ByteArrayInputStream var5 = new ByteArrayInputStream(var1);
                DataInputStream var6;
                boolean var10000;
                if (sub_dbb(var6 = new DataInputStream(var5)).compareTo("OK") != 0) {
                    Class_1164.sub_52d(15);
                    var10000 = false;
                } else {
                    byte var2;
                    if ((var2 = var6.readByte()) == 22) {
                        var_ac3 = var6.readInt();
                        Class_1164.sub_52d(18);
                        var10000 = false;
                    } else if (var2 != 25) {
                        Class_1164.sub_52d(14);
                        var10000 = false;
                    } else {
                        var6.readInt();
                        String var7;
                        var_a34 = var7 = sub_dbb(var6);
                        var_a91 = var7;
                        var10000 = true;
                    }
                }

                if (var10000) {
                    var_a34 = var0;
                    Class_1164.sub_e6(true);
                    Class_1164.sub_52d(17);
                    sub_279();
                    return true;
                }
            } catch (IOException var3) {
                var3.printStackTrace();
            }

            return false;
        }
    }

    public static float sub_ec8() {
        float var0 = var_262;
        if (var_2b3 == 1) {
            var0 *= 0.7F;
        }

        if (var_2b3 == 3) {
            var0 *= 1.3F;
        }

        return var0;
    }

    public static int sub_f1a() {
        return var_b71;
    }

    public static void sub_f7a(int var0) {
        var_b71 = var0;
    }

    public static boolean sub_f98() {
        return true;
    }
}
