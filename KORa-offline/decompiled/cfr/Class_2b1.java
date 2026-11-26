/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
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
    private static float var_262 = 45.0f;
    public static int var_2b3 = 2;
    public static boolean var_2d2 = false;
    private static int var_2f4 = 3;
    private static int[][][] var_32d = new int[][][]{new int[][]{{51, 50, 55, 42, 35}, {35, 48, 49, 52, 51}, {5, 2, 1, 6, 35}, {Integer.MAX_VALUE, 2, 1, 6, 35}, {Integer.MAX_VALUE, 2, 1, 6, 35}}, new int[][]{{49, 52, 48, 35, 51}, {51, 54, 42, 48, 49}, {1, 6, 2, 5, 35}, {Integer.MAX_VALUE, 6, 2, 5, 35}, {Integer.MAX_VALUE, 6, 2, 5, 35}}, new int[][]{{42, 48, 54, 51, 49}, {49, 50, 35, 57, 42}, {2, 5, 6, 1, 35}, {Integer.MAX_VALUE, 5, 6, 1, 35}, {Integer.MAX_VALUE, 5, 6, 1, 35}}};
    private static String[] var_34f = new String[]{"/back/clear.bck", "/back/rain.bck", "/back/snow.bck", "/back/desert.bck", "/back/sunset.bck"};
    public static String var_365 = "/images/bc.png";
    public static int var_3a4 = 6450503;
    public static int var_3e3 = 8293731;
    public static int var_3fa = 0;
    public static float var_410 = 1.0f;
    public static float var_45d = 1.0f;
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
    public static int[][] var_d74 = new int[][]{{1, 1, 0, 0, 0, 0, 2, 2, 0, 0, 0, var_111}, {1, 1, 0, 1, 0, 1, 2, 0, 0, 0, 0, var_111}, {2, 1, 0, 2, 0, 2, 3, 0, 0, 1, 0, var_111}};

    public static boolean sub_3b() {
        return var_ce2 && Class_410.var_a97 > Class_410.var_aa9;
    }

    public static int sub_71() {
        return var_d3a;
    }

    public static void sub_d5(int n) {
        var_d3a = n;
    }

    public static void sub_127(int n, int n2) {
        if (var_2f4 < 4) {
            int n3;
            for (n3 = 0; n3 < 5; ++n3) {
                Class_2b1.var_32d[0][4][n3] = Class_2b1.sub_aee(n3);
                Class_2b1.var_32d[1][4][n3] = Class_2b1.sub_aee(n3);
                Class_2b1.var_32d[2][4][n3] = Class_2b1.sub_aee(n3);
            }
            n3 = 4;
            var_2f4 = 4;
        }
        Class_2b1.var_32d[0][4][n] = n2;
        Class_2b1.var_32d[1][4][n] = n2;
        Class_2b1.var_32d[2][4][n] = n2;
    }

    public static boolean sub_161() {
        return var_af9;
    }

    public static boolean sub_193() {
        return var_66b;
    }

    public static void sub_1d7(boolean bl) {
        var_66b = bl;
    }

    public static void sub_201() {
        var_af9 = true;
        Class_2b1.sub_279();
    }

    public static int sub_220() {
        return var_9a2;
    }

    public static void sub_242(int n) {
        var_9a2 = n;
    }

    /*
     * Loose catch block
     */
    public static void sub_279() {
        Object object = null;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        byte[] byArray = null;
        object = RecordStore.openRecordStore((String)"KORa_1.1.1", (boolean)true, (int)0, (boolean)false);
        dataOutputStream.writeInt(var_4bd);
        dataOutputStream.writeInt(var_502);
        dataOutputStream.writeInt(var_522);
        dataOutputStream.writeInt(var_235);
        dataOutputStream.writeInt(var_2b3);
        dataOutputStream.writeBoolean(var_1e9);
        dataOutputStream.writeBoolean(var_189);
        dataOutputStream.writeInt(var_1da);
        dataOutputStream.writeInt(var_5bb);
        dataOutputStream.writeBoolean(var_2d2);
        dataOutputStream.writeInt(var_2f4);
        dataOutputStream.writeInt(var_6a3);
        dataOutputStream.writeInt(var_743);
        dataOutputStream.writeUTF(var_a34);
        dataOutputStream.writeInt(var_794);
        dataOutputStream.writeInt(var_75e);
        dataOutputStream.writeInt(var_8b3);
        dataOutputStream.writeUTF(var_8f9);
        dataOutputStream.writeUTF(var_954);
        dataOutputStream.writeByte(var_9a2);
        dataOutputStream.writeBoolean(var_610);
        dataOutputStream.writeBoolean(var_66b);
        dataOutputStream.writeBoolean(true);
        dataOutputStream.writeBoolean(var_9fc);
        dataOutputStream.writeUTF(var_a91);
        dataOutputStream.writeBoolean(!var_baa);
        dataOutputStream.writeBoolean(true);
        dataOutputStream.writeBoolean(var_af9);
        dataOutputStream.writeByte(var_b25);
        dataOutputStream.writeBoolean(var_697);
        dataOutputStream.writeByte(var_6a3);
        dataOutputStream.writeBoolean(var_baa);
        for (int i = 0; i < 5; ++i) {
            dataOutputStream.writeInt(var_32d[0][4][i]);
        }
        dataOutputStream.writeBoolean(var_56a);
        if (var_bcf == -1) {
            var_bcf = KORa.var_38f.nextInt(Integer.MAX_VALUE);
        }
        dataOutputStream.writeInt(var_bcf);
        dataOutputStream.writeBoolean(var_bf7);
        dataOutputStream.writeByte(var_c2f);
        dataOutputStream.writeUTF(var_5e6);
        dataOutputStream.writeBoolean(var_cb6);
        dataOutputStream.writeInt(var_147);
        dataOutputStream.writeInt(var_d3a);
        byArray = Class_e06.sub_606(byteArrayOutputStream.toByteArray());
        object.setRecord(1, byArray, 0, byArray.length);
        try {
            object.closeRecordStore();
            dataOutputStream.close();
            return;
        }
        catch (RecordStoreNotOpenException recordStoreNotOpenException) {
            RecordStoreNotOpenException recordStoreNotOpenException2 = recordStoreNotOpenException;
            recordStoreNotOpenException.printStackTrace();
            return;
        }
        catch (RecordStoreException recordStoreException) {
            RecordStoreException recordStoreException2 = recordStoreException;
            recordStoreException.printStackTrace();
            return;
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return;
        }
        catch (NullPointerException nullPointerException) {
            NullPointerException nullPointerException2 = nullPointerException;
            nullPointerException.printStackTrace();
            return;
        }
        catch (InvalidRecordIDException invalidRecordIDException) {
            try {
                object.addRecord(byArray, 0, byArray.length);
            }
            catch (RecordStoreException recordStoreException) {}
            try {
                object.closeRecordStore();
                dataOutputStream.close();
                return;
            }
            catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                RecordStoreNotOpenException recordStoreNotOpenException3 = recordStoreNotOpenException;
                recordStoreNotOpenException.printStackTrace();
                return;
            }
            catch (RecordStoreException recordStoreException) {
                RecordStoreException recordStoreException3 = recordStoreException;
                recordStoreException.printStackTrace();
                return;
            }
            catch (IOException iOException) {
                IOException iOException3 = iOException;
                iOException.printStackTrace();
                return;
            }
            catch (NullPointerException nullPointerException) {
                NullPointerException nullPointerException3 = nullPointerException;
                nullPointerException.printStackTrace();
                return;
            }
        }
        catch (RecordStoreException recordStoreException) {
            try {
                object.closeRecordStore();
                dataOutputStream.close();
                return;
            }
            catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                RecordStoreNotOpenException recordStoreNotOpenException4 = recordStoreNotOpenException;
                recordStoreNotOpenException.printStackTrace();
                return;
            }
            catch (RecordStoreException recordStoreException4) {
                RecordStoreException recordStoreException5 = recordStoreException4;
                recordStoreException4.printStackTrace();
                return;
            }
            catch (IOException iOException) {
                IOException iOException4 = iOException;
                iOException.printStackTrace();
                return;
            }
            catch (NullPointerException nullPointerException) {
                NullPointerException nullPointerException4 = nullPointerException;
                nullPointerException.printStackTrace();
                return;
            }
        }
        catch (IOException iOException) {
            try {
                object.closeRecordStore();
                dataOutputStream.close();
                return;
            }
            catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                RecordStoreNotOpenException recordStoreNotOpenException5 = recordStoreNotOpenException;
                recordStoreNotOpenException.printStackTrace();
                return;
            }
            catch (RecordStoreException recordStoreException) {
                RecordStoreException recordStoreException6 = recordStoreException;
                recordStoreException.printStackTrace();
                return;
            }
            catch (IOException iOException5) {
                IOException iOException6 = iOException5;
                iOException5.printStackTrace();
                return;
            }
            catch (NullPointerException nullPointerException) {
                NullPointerException nullPointerException5 = nullPointerException;
                nullPointerException.printStackTrace();
                return;
            }
        }
        {
            catch (Throwable throwable) {
                try {
                    object.closeRecordStore();
                    dataOutputStream.close();
                }
                catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                    object = recordStoreNotOpenException;
                    recordStoreNotOpenException.printStackTrace();
                }
                catch (RecordStoreException recordStoreException) {
                    object = recordStoreException;
                    recordStoreException.printStackTrace();
                }
                catch (IOException iOException) {
                    object = iOException;
                    iOException.printStackTrace();
                }
                catch (NullPointerException nullPointerException) {
                    object = nullPointerException;
                    nullPointerException.printStackTrace();
                }
                throw throwable;
            }
        }
    }

    public static int sub_2d5() {
        return var_b25;
    }

    public static void sub_331(int n) {
        var_b25 = n;
    }

    public static String sub_342() {
        return var_a34;
    }

    public static void sub_3a1(String string) {
        var_a34 = string;
    }

    /*
     * Loose catch block
     */
    public static void sub_3d3() {
        String string;
        int n;
        String string2;
        int n2;
        Throwable throwable = null;
        FilterInputStream filterInputStream = null;
        throwable = RecordStore.openRecordStore((String)"KORa_1.1.1", (boolean)false, (int)0, (boolean)false);
        Object object = throwable.getRecord(1);
        object = Class_e06.sub_621(object);
        object = new ByteArrayInputStream((byte[])object);
        filterInputStream = new DataInputStream((InputStream)object);
        var_4bd = n2 = ((DataInputStream)filterInputStream).readInt();
        var_502 = n2 = ((DataInputStream)filterInputStream).readInt();
        var_522 = n2 = ((DataInputStream)filterInputStream).readInt();
        var_235 = n2 = ((DataInputStream)filterInputStream).readInt();
        var_2b3 = n2 = ((DataInputStream)filterInputStream).readInt();
        boolean bl = ((DataInputStream)filterInputStream).readBoolean();
        n2 = bl ? 1 : 0;
        var_1e9 = bl;
        boolean bl2 = ((DataInputStream)filterInputStream).readBoolean();
        n2 = bl2 ? 1 : 0;
        var_189 = bl2;
        var_1da = n2 = ((DataInputStream)filterInputStream).readInt();
        var_5bb = n2 = ((DataInputStream)filterInputStream).readInt();
        boolean bl3 = ((DataInputStream)filterInputStream).readBoolean();
        n2 = bl3 ? 1 : 0;
        var_2d2 = bl3;
        var_2f4 = n2 = ((DataInputStream)filterInputStream).readInt();
        var_6a3 = n2 = ((DataInputStream)filterInputStream).readInt();
        var_743 = n2 = ((DataInputStream)filterInputStream).readInt();
        var_a34 = string2 = ((DataInputStream)filterInputStream).readUTF();
        var_794 = n = ((DataInputStream)filterInputStream).readInt();
        var_75e = n = ((DataInputStream)filterInputStream).readInt();
        var_8b3 = n = ((DataInputStream)filterInputStream).readInt();
        var_8f9 = string = ((DataInputStream)filterInputStream).readUTF();
        var_954 = string = ((DataInputStream)filterInputStream).readUTF();
        int n3 = ((DataInputStream)filterInputStream).readByte();
        var_9a2 = n3;
        var_610 = ((DataInputStream)filterInputStream).readBoolean();
        var_66b = ((DataInputStream)filterInputStream).readBoolean();
        ((DataInputStream)filterInputStream).readBoolean();
        boolean bl4 = ((DataInputStream)filterInputStream).readBoolean();
        n3 = bl4 ? 1 : 0;
        var_9fc = bl4;
        var_a91 = ((DataInputStream)filterInputStream).readUTF();
        ((DataInputStream)filterInputStream).readBoolean();
        ((DataInputStream)filterInputStream).readBoolean();
        var_af9 = ((DataInputStream)filterInputStream).readBoolean();
        n3 = ((DataInputStream)filterInputStream).readByte();
        var_b25 = n3;
        var_697 = ((DataInputStream)filterInputStream).readBoolean();
        var_6a3 = ((DataInputStream)filterInputStream).readByte();
        var_baa = ((DataInputStream)filterInputStream).readBoolean();
        for (n3 = 0; n3 < 5; ++n3) {
            Class_2b1.var_32d[0][4][n3] = ((DataInputStream)filterInputStream).readInt();
            Class_2b1.var_32d[1][4][n3] = var_32d[0][4][n3];
            Class_2b1.var_32d[2][4][n3] = var_32d[0][4][n3];
        }
        var_56a = ((DataInputStream)filterInputStream).readBoolean();
        var_bcf = ((DataInputStream)filterInputStream).readInt();
        var_bf7 = ((DataInputStream)filterInputStream).readBoolean();
        var_c2f = ((DataInputStream)filterInputStream).readByte();
        var_5e6 = ((DataInputStream)filterInputStream).readUTF();
        var_cb6 = ((DataInputStream)filterInputStream).readBoolean();
        var_147 = ((DataInputStream)filterInputStream).readInt();
        var_d3a = ((DataInputStream)filterInputStream).readInt();
        try {
            if (throwable != null) {
                throwable.closeRecordStore();
            }
            filterInputStream.close();
            return;
        }
        catch (RecordStoreNotOpenException recordStoreNotOpenException) {
            RecordStoreNotOpenException recordStoreNotOpenException2 = recordStoreNotOpenException;
            recordStoreNotOpenException.printStackTrace();
            return;
        }
        catch (RecordStoreException recordStoreException) {
            RecordStoreException recordStoreException2 = recordStoreException;
            recordStoreException.printStackTrace();
            return;
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return;
        }
        catch (NullPointerException nullPointerException) {
            NullPointerException nullPointerException2 = nullPointerException;
            nullPointerException.printStackTrace();
            return;
        }
        catch (RecordStoreException recordStoreException) {
            int n4;
            var_1da = n4 = var_d74[var_d3a][0];
            var_5bb = n4 = var_d74[var_d3a][1];
            var_6a3 = n4 = var_d74[var_d3a][2];
            var_4bd = n4 = var_d74[var_d3a][3];
            var_502 = n4 = var_d74[var_d3a][4];
            var_522 = n4 = var_d74[var_d3a][5];
            var_2b3 = n4 = var_d74[var_d3a][6];
            var_235 = n4 = var_d74[var_d3a][7];
            n4 = var_d74[var_d3a][8] != 0 ? 1 : 0;
            var_1e9 = n4;
            var_697 = var_d74[var_d3a][9] != 0;
            n4 = var_d74[var_d3a][10] != 0 ? 1 : 0;
            var_2d2 = n4;
            var_147 = var_d74[var_d3a][11];
            Class_2b1.sub_279();
            try {
                if (throwable != null) {
                    throwable.closeRecordStore();
                }
                if (filterInputStream != null) {
                    filterInputStream.close();
                }
                return;
            }
            catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                RecordStoreNotOpenException recordStoreNotOpenException3 = recordStoreNotOpenException;
                recordStoreNotOpenException.printStackTrace();
                return;
            }
            catch (RecordStoreException recordStoreException3) {
                RecordStoreException recordStoreException4 = recordStoreException3;
                recordStoreException3.printStackTrace();
                return;
            }
            catch (IOException iOException) {
                IOException iOException3 = iOException;
                iOException.printStackTrace();
                return;
            }
            catch (NullPointerException nullPointerException) {
                NullPointerException nullPointerException3 = nullPointerException;
                nullPointerException.printStackTrace();
                return;
            }
        }
        catch (IOException iOException) {
            try {
                if (throwable != null) {
                    throwable.closeRecordStore();
                }
                if (filterInputStream != null) {
                    filterInputStream.close();
                }
                return;
            }
            catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                RecordStoreNotOpenException recordStoreNotOpenException4 = recordStoreNotOpenException;
                recordStoreNotOpenException.printStackTrace();
                return;
            }
            catch (RecordStoreException recordStoreException) {
                RecordStoreException recordStoreException5 = recordStoreException;
                recordStoreException.printStackTrace();
                return;
            }
            catch (IOException iOException4) {
                IOException iOException5 = iOException4;
                iOException4.printStackTrace();
                return;
            }
            catch (NullPointerException nullPointerException) {
                NullPointerException nullPointerException4 = nullPointerException;
                nullPointerException.printStackTrace();
                return;
            }
        }
        {
            catch (Throwable throwable2) {
                try {
                    if (throwable != null) {
                        throwable.closeRecordStore();
                    }
                    if (filterInputStream != null) {
                        filterInputStream.close();
                    }
                }
                catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                    throwable = recordStoreNotOpenException;
                    recordStoreNotOpenException.printStackTrace();
                }
                catch (RecordStoreException recordStoreException) {
                    throwable = recordStoreException;
                    recordStoreException.printStackTrace();
                }
                catch (IOException iOException) {
                    throwable = iOException;
                    iOException.printStackTrace();
                }
                catch (NullPointerException nullPointerException) {
                    throwable = nullPointerException;
                    nullPointerException.printStackTrace();
                }
                throw throwable2;
            }
        }
    }

    public static void sub_420(String string) {
        var_954 = string;
    }

    public static String sub_474() {
        return var_8f9;
    }

    public static void sub_496(byte by) {
        var_49b = by;
    }

    public static void sub_4d6() {
        if (!var_bf7) {
            var_bf7 = true;
            Class_2b1.sub_279();
        }
    }

    public static boolean sub_4fe() {
        return var_bf7;
    }

    public static byte sub_55e() {
        return var_49b;
    }

    public static void sub_58d(int n) {
        var_4bd = n;
    }

    public static int sub_5b3() {
        return var_4bd;
    }

    public static void sub_5cb(int n) {
        var_502 = n;
    }

    public static int sub_5d5() {
        return var_502;
    }

    public static void sub_61c(int n) {
        var_522 = n;
    }

    public static int sub_669() {
        return var_522;
    }

    public static void sub_68e(int n) {
        var_2b3 = n;
    }

    public static int sub_6c4() {
        return var_2b3;
    }

    public static void sub_6d8(int n) {
        var_235 = n;
    }

    public static int sub_71c() {
        return var_235;
    }

    public static void sub_738(boolean bl) {
        var_1e9 = bl;
    }

    public static boolean sub_783() {
        return var_1e9;
    }

    public static void sub_7cc(boolean bl) {
        var_189 = bl;
    }

    public static boolean sub_806() {
        return var_189;
    }

    public static void sub_859(boolean bl) {
        var_2d2 = bl;
    }

    public static boolean sub_883() {
        return var_2d2;
    }

    public static void sub_8b7(int n) {
        var_1da = n;
    }

    public static int sub_8cd() {
        return var_1da;
    }

    public static void sub_900(int n) {
        var_5bb = n;
    }

    public static int sub_95d() {
        return var_5bb;
    }

    public static void sub_984(int n) {
        var_2f4 = n;
    }

    public static int sub_9b3() {
        return var_2f4;
    }

    public static int sub_9db() {
        if (Class_14d3.var_3ab == 24) {
            return var_6a3;
        }
        return 0;
    }

    public static int sub_9fc() {
        return var_6a3;
    }

    public static int sub_a07() {
        if (Class_14d3.var_3ab == 24) {
            return var_6a3 * 90;
        }
        return 0;
    }

    public static int sub_a33() {
        return var_6a3 * 90;
    }

    public static int sub_a66() {
        return var_6a3 * 90;
    }

    public static void sub_a75(int n) {
        var_6a3 = n;
    }

    public static void sub_aa1(int n) {
        if (n == 0) {
            var_6a3 = 1;
            return;
        }
        if (n == 1) {
            var_6a3 = 0;
        }
    }

    public static int sub_ab1() {
        if (var_6a3 == 0) {
            return 1;
        }
        if (var_6a3 == 1) {
            return 0;
        }
        return 1;
    }

    public static int sub_aee(int n) {
        return var_32d[Class_2b1.sub_ab1()][var_2f4][n];
    }

    public static int sub_b2e() {
        return var_743;
    }

    public static void sub_b7a(int n) {
        var_743 = n;
    }

    public static int sub_bc9() {
        return var_794;
    }

    public static void sub_be3(int n) {
        var_794 = n;
    }

    public static int sub_bf8() {
        return var_75e;
    }

    public static void sub_c1e(int n) {
        var_75e = n;
    }

    public static void sub_c65(int n) {
        try {
            InputStream inputStream = Class_869.sub_2a(var_34f[n]);
            var_365 = "/images/" + Class_6fa.sub_5e(inputStream);
            var_365 = var_365.substring(0, var_365.length() - 3) + "jpg";
            if (Class_869.sub_2a(var_365) == null) {
                var_365 = var_365.substring(0, var_365.length() - 3) + "png";
            }
            Class_6fa.sub_ec(inputStream);
            var_3a4 = Class_6fa.sub_ec(inputStream);
            var_3e3 = Class_6fa.sub_ec(inputStream);
            Class_6fa.sub_ec(inputStream);
            var_3fa = Class_6fa.sub_8a(inputStream);
            var_410 = (float)Class_6fa.sub_ec(inputStream) / 1000.0f;
            var_45d = (float)Class_6fa.sub_ec(inputStream) / 1000.0f;
            inputStream.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static void sub_c9e(boolean bl) {
        var_9fc = bl;
    }

    public static boolean sub_cde() {
        return var_9fc;
    }

    private static byte[] sub_d30(String string) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        byte[] byArray = null;
        try {
            dataOutputStream.writeByte(111);
            dataOutputStream.writeUTF(string);
            if (var_bcf == -1) {
                var_bcf = KORa.var_38f.nextInt(Integer.MAX_VALUE);
            }
            dataOutputStream.writeInt(var_bcf);
            byArray = Class_e06.sub_606(byteArrayOutputStream.toByteArray());
        }
        catch (IOException iOException) {}
        return byArray;
    }

    public static void sub_d7e(String string) {
        var_5e6 = string;
        Class_2b1.sub_279();
    }

    public static String sub_dbb(DataInputStream dataInputStream) {
        byte[] byArray = new byte[(dataInputStream.readByte() + 256) % 256];
        dataInputStream.read(byArray);
        return new String(byArray);
    }

    public static String sub_e0e(DataInputStream dataInputStream) {
        byte[] byArray = new byte[dataInputStream.readInt()];
        dataInputStream.read(byArray);
        return new String(byArray);
    }

    public static boolean sub_e6d() {
        return var_5e6.length() > 2;
    }

    public static boolean sub_e8b() {
        Object object = Class_1977.sub_107(var_89c, false, Class_2b1.sub_d30(var_5e6));
        if (object == null) {
            Class_1164.sub_52d(15);
            return false;
        }
        if (((byte[])object).length == 0) {
            Class_1164.sub_52d(16);
            return false;
        }
        try {
            boolean bl;
            object = Class_e06.sub_621(object);
            object = new ByteArrayInputStream((byte[])object);
            DataInputStream dataInputStream = new DataInputStream((InputStream)object);
            object = dataInputStream;
            if (Class_2b1.sub_dbb(dataInputStream).compareTo("OK") != 0) {
                Class_1164.sub_52d(15);
                bl = false;
            } else {
                byte by = object.readByte();
                if (by == 22) {
                    var_ac3 = object.readInt();
                    Class_1164.sub_52d(18);
                    bl = false;
                } else if (by != 25) {
                    Class_1164.sub_52d(70);
                    Class_1164.sub_52d(71);
                    bl = false;
                } else {
                    object.readInt();
                    Object object2 = object = Class_2b1.sub_dbb((DataInputStream)object);
                    var_a34 = object;
                    var_a91 = object2 = object;
                    bl = true;
                }
            }
            if (bl) {
                Class_1164.sub_e6(true);
                Class_1164.sub_52d(17);
                Class_2b1.sub_279();
                return true;
            }
        }
        catch (IOException iOException) {
            object = iOException;
            iOException.printStackTrace();
        }
        return false;
    }

    public static boolean sub_e95(String object) {
        Object object2 = Class_1977.sub_107(var_85d, false, Class_2b1.sub_d30((String)object));
        if (object2 == null) {
            Class_1164.sub_52d(15);
            return false;
        }
        if (((byte[])object2).length == 0) {
            Class_1164.sub_52d(16);
            return false;
        }
        try {
            boolean bl;
            object2 = Class_e06.sub_621(object2);
            object2 = new ByteArrayInputStream((byte[])object2);
            DataInputStream dataInputStream = new DataInputStream((InputStream)object2);
            object2 = dataInputStream;
            if (Class_2b1.sub_dbb(dataInputStream).compareTo("OK") != 0) {
                Class_1164.sub_52d(15);
                bl = false;
            } else {
                byte by = object2.readByte();
                if (by == 22) {
                    var_ac3 = object2.readInt();
                    Class_1164.sub_52d(18);
                    bl = false;
                } else if (by != 25) {
                    Class_1164.sub_52d(14);
                    bl = false;
                } else {
                    object2.readInt();
                    Object object3 = object2 = Class_2b1.sub_dbb((DataInputStream)object2);
                    var_a34 = object2;
                    var_a91 = object3 = object2;
                    bl = true;
                }
            }
            if (bl) {
                Object object4;
                var_a34 = object4 = object;
                Class_1164.sub_e6(true);
                Class_1164.sub_52d(17);
                Class_2b1.sub_279();
                return true;
            }
        }
        catch (IOException iOException) {
            object = iOException;
            iOException.printStackTrace();
        }
        return false;
    }

    public static float sub_ec8() {
        float f = var_262;
        if (var_2b3 == 1) {
            f *= 0.7f;
        }
        if (var_2b3 == 3) {
            f *= 1.3f;
        }
        return f;
    }

    public static int sub_f1a() {
        return var_b71;
    }

    public static void sub_f7a(int n) {
        var_b71 = n;
    }

    public static boolean sub_f98() {
        return true;
    }
}

