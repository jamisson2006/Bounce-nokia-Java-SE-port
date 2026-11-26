import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Date;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.rms.InvalidRecordIDException;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreNotOpenException;

public final class Class_1204 {
    private static int var_5a = 111;
    private String var_87 = Class_2b1.var_7c1 + "?a=i";
    private String var_136 = Class_2b1.var_7c1 + "?a=t";
    private String var_15f = Class_2b1.var_7c1 + "?a=u";
    private String var_1a0 = Class_2b1.var_7c1 + "?a=l";
    private String var_1f6 = Class_2b1.var_7c1 + "?a=j";
    private String var_22b = Class_2b1.var_7c1 + "?a=c";
    private String var_26a = Class_2b1.var_7c1 + "?a=n";
    private int var_28c = -1;
    private long var_369 = -1L;
    private int var_3c2 = -1;
    private int[] var_40b = null;
    private int[] var_458 = null;
    private byte[][] var_481 = null;
    private String[] var_4d2 = null;
    private int[] var_513 = null;
    private int[] var_54e = null;
    private byte[][] var_591 = null;
    private int[] var_5f1 = null;
    private int[] var_60f = null;
    private int[] var_634 = null;
    private int[][] var_63e = null;
    private String[][] var_666 = null;
    private int[] var_684 = null;
    private String[] var_6b8 = null;
    private int var_714 = 0;
    private int var_751 = 0;
    private int var_780 = 0;
    private Image var_7af = null;
    private Image var_803 = null;
    private Image var_865 = null;
    private Image var_8f2 = null;
    private Image var_95e = null;
    private float var_9bd = 0.0F;
    private int var_a12 = 1;
    private int var_a3f = -1;
    private int var_a68 = 0;
    private long var_a95 = 0L;
    private int var_af4 = 0;
    private String var_b00 = "";
    private float var_b4c = 50.0F;
    private boolean var_ba0 = true;
    private float var_bfe = 0.0F;
    public static int var_c37 = -1;
    public static String var_c52 = "";
    private Class_1849[] var_c86 = null;

    public Class_1204() {
        try {
            this.var_7af = Image.createImage(Class_869.sub_2a("/images/ob.png"));
            this.var_803 = Image.createImage(Class_869.sub_2a("/images/arr.png"));
            this.var_865 = Class_410.sub_2be(this.var_803);
            this.var_8f2 = Image.createImage(Class_869.sub_2a("/images/fu.png"));
            this.var_95e = Image.createImage(Class_869.sub_2a("/images/e.png"));
        } catch (IOException var2) {
            var2.printStackTrace();
        }
    }

    public final void sub_58(float var1) {
        if (!(var1 > 0.5F)) {
            this.var_9bd = this.var_9bd + var1 * (float)this.var_a12 * 30.0F;
            if (this.var_9bd > 5.99F) {
                this.var_a12 = -1;
                this.var_9bd = 5.99F;
            }

            if (this.var_9bd < 0.0F) {
                this.var_a12 = 1;
                this.var_9bd = 0.0F;
            }

            this.var_bfe = (4.0F * this.var_bfe + var1) / 5.0F;
            this.var_b4c = this.var_b4c - this.var_bfe * 20.0F;
        }
    }

    public final int sub_f3() {
        boolean var2 = false;
        String var1 = this.var_87;
        byte[] var26;
        if ((var26 = Class_1977.sub_107(this.var_87, var2, null)) != null && var26.length != 0) {
            try {
                byte[] var27 = Class_e06.sub_621(var26);
                ByteArrayInputStream var28 = new ByteArrayInputStream(var27);
                DataInputStream var29 = new DataInputStream(var28);
                ByteArrayOutputStream var31 = new ByteArrayOutputStream();
                DataOutputStream var3 = new DataOutputStream(var31);
                if (Class_2b1.sub_dbb(var29).compareTo("OK") != 0) {
                    return 1;
                } else {
                    byte var4 = var29.readByte();
                    var3.writeByte(var4);
                    this.var_c86 = new Class_1849[var4];

                    for (int var5 = 0; var5 < var4; var5++) {
                        this.var_c86[var5] = new Class_1849();
                        this.var_c86[var5].sub_15(var29);
                        this.var_c86[var5].sub_64(var3);
                    }

                    RecordStore var30 = null;

                    try {
                        var30 = RecordStore.openRecordStore("KORa_tour_list", true, 0, false);
                        byte[] var32 = Class_e06.sub_606(var31.toByteArray());

                        try {
                            var30.setRecord(1, var32, 0, var32.length);
                        } catch (InvalidRecordIDException var22) {
                            var30.addRecord(var32, 0, var32.length);
                            var30.setRecord(1, var32, 0, var32.length);
                        }

                        return 0;
                    } catch (RecordStoreException var23) {
                    } finally {
                        try {
                            if (var30 != null) {
                                var30.closeRecordStore();
                            }
                        } catch (RecordStoreNotOpenException var19) {
                        } catch (RecordStoreException var20) {
                        } catch (NullPointerException var21) {
                        }
                    }

                    return 1;
                }
            } catch (IOException var25) {
                return 1;
            }
        } else {
            return 1;
        }
    }

    public final int sub_131() {
        return this.var_c86.length;
    }

    public final String sub_157(int var1) {
        return this.var_c86[var1].toString();
    }

    public final int sub_19a() {
        boolean var2 = false;
        String var1 = this.var_87;
        byte[] var4;
        if ((var4 = Class_1977.sub_107(this.var_87, var2, null)) != null && var4.length != 0) {
            int var5;
            if ((var5 = this.sub_1e5(var4)) == 0) {
                return 2;
            } else if (var5 == 2) {
                return 3;
            } else {
                ByteArrayOutputStream var6 = new ByteArrayOutputStream();
                DataOutputStream var8 = new DataOutputStream(var6);

                try {
                    var8.writeByte(var_5a);
                    var8.writeUTF(Class_2b1.sub_342());
                    var8.writeInt(50);
                    var8.writeUTF(Class_2b1.var_c82);
                } catch (IOException var3) {
                    var3.printStackTrace();
                }

                byte[] var7;
                if ((var7 = Class_1977.sub_107(this.var_136, false, Class_e06.sub_606(var6.toByteArray()))) != null && this.sub_1f7(var7, true)) {
                    this.sub_479();
                    if (this.sub_32e() <= 0 && this.sub_3e9(var7)) {
                        return 0;
                    } else {
                        this.var_28c = -1;
                        this.sub_499();
                        return 1;
                    }
                } else {
                    if (!this.sub_4c1()) {
                        this.var_28c = -1;
                    }

                    return 1;
                }
            }
        } else {
            return 1;
        }
    }

    private int sub_1e5(byte[] var1) {
        try {
            var1 = Class_e06.sub_621(var1);
            ByteArrayInputStream var11 = new ByteArrayInputStream(var1);
            DataInputStream var12;
            if (Class_2b1.sub_dbb(var12 = new DataInputStream(var11)).compareTo("OK") != 0) {
                return 0;
            } else if (var12.readInt() > 3) {
                return 2;
            } else if (this.var_28c < 0) {
                return 1;
            } else {
                boolean var2;
                if (!(var2 = var12.readInt() != this.var_28c)) {
                    int var3 = var12.readInt();
                    this.var_a95 = new Date().getTime() / 1000L;
                    long var7 = this.var_a95 + (long)var3;
                    this.var_a95 = var7 - (long)this.var_af4;
                    this.var_369 = this.var_a95 + (long)this.var_af4;
                    this.var_ba0 = var12.readByte() != 0;
                    this.sub_41e();
                }

                return var2 ? 1 : 0;
            }
        } catch (IOException var9) {
            return 0;
        }
    }

    private boolean sub_1f7(byte[] var1, boolean var2) {
        try {
            var1 = Class_e06.sub_621(var1);
            ByteArrayInputStream var6 = new ByteArrayInputStream(var1);
            DataInputStream var7;
            if (Class_2b1.sub_dbb(var7 = new DataInputStream(var6)).compareTo("OK") != 0) {
                return false;
            } else {
                Class_2b1.sub_3a1(Class_2b1.sub_dbb(var7));
                Class_2b1.sub_279();
                this.var_28c = var7.readInt();
                this.var_af4 = var7.readInt();
                if (var2) {
                    this.var_a95 = new Date().getTime() / 1000L;
                    this.var_369 = this.var_a95 + (long)this.var_af4;
                }

                this.var_b00 = Class_2b1.sub_dbb(var7);
                this.var_ba0 = var7.readByte() != 0;
                this.var_3c2 = var7.readByte();
                this.var_40b = new int[this.var_3c2];
                this.var_458 = new int[this.var_3c2];
                this.var_481 = new byte[this.var_3c2][];
                this.var_4d2 = new String[this.var_3c2];
                this.var_513 = new int[this.var_3c2];
                this.var_54e = new int[this.var_3c2];
                this.var_591 = new byte[this.var_3c2][];

                for (int var8 = 0; var8 < this.var_3c2; var8++) {
                    this.var_40b[var8] = var7.readInt();
                    this.var_458[var8] = var7.readByte();
                    this.var_513[var8] = var7.readByte();
                    this.var_54e[var8] = var7.readByte();
                    int var3 = var7.readInt();
                    this.var_591[var8] = new byte[var3];
                    var7.read(this.var_591[var8]);
                    this.var_4d2[var8] = Class_2b1.sub_dbb(var7);
                    var3 = var7.readInt();
                    this.var_481[var8] = new byte[var3];
                    var7.read(this.var_481[var8]);
                }

                var_c37 = var7.readInt();
                var_c52 = Class_2b1.sub_dbb(var7);
                this.sub_499();
                return true;
            }
        } catch (Exception var4) {
            var4.printStackTrace();
            return false;
        }
    }

    public final int sub_244() {
        if (var_c37 < 0) {
            return 1;
        } else {
            ByteArrayOutputStream var1 = new ByteArrayOutputStream();
            DataOutputStream var2 = new DataOutputStream(var1);

            try {
                var2.writeByte(var_5a);
                var2.writeUTF(Class_2b1.sub_342());
                var2.writeInt(var_c37);
                byte[] var4;
                if ((var4 = Class_1977.sub_107(this.var_1a0, false, Class_e06.sub_606(var1.toByteArray()))) != null && var4.length != 0) {
                    byte[] var5 = Class_e06.sub_621(var4);
                    ByteArrayInputStream var6 = new ByteArrayInputStream(var5);
                    DataInputStream var7;
                    if (Class_2b1.sub_dbb(var7 = new DataInputStream(var6)).compareTo("OK") != 0) {
                        return 1;
                    } else {
                        var_c37 = var7.readInt();
                        var_c52 = Class_2b1.sub_dbb(var7);
                        return 0;
                    }
                } else {
                    return 1;
                }
            } catch (IOException var3) {
                var3.printStackTrace();
                return 1;
            }
        }
    }

    public final int sub_278(String var1, String var2) {
        ByteArrayOutputStream var3 = new ByteArrayOutputStream();
        DataOutputStream var4 = new DataOutputStream(var3);

        try {
            var4.writeByte(var_5a);
            var4.writeUTF(Class_2b1.sub_342());
            var4.writeUTF(var1);
            var4.writeUTF(var2);
            byte[] var6;
            if ((var6 = Class_1977.sub_107(this.var_1f6, false, Class_e06.sub_606(var3.toByteArray()))) != null && var6.length != 0) {
                byte[] var7 = Class_e06.sub_621(var6);
                ByteArrayInputStream var8 = new ByteArrayInputStream(var7);
                DataInputStream var9;
                if (Class_2b1.sub_dbb(var9 = new DataInputStream(var8)).compareTo("OK") != 0) {
                    return 100;
                } else {
                    byte var10;
                    if ((var10 = var9.readByte()) != 1 && var10 != 2) {
                        var_c37 = var9.readInt();
                        var_c52 = Class_2b1.sub_dbb(var9);
                        return var10;
                    } else {
                        return var10;
                    }
                }
            } else {
                return 1;
            }
        } catch (IOException var5) {
            var5.printStackTrace();
            return 100;
        }
    }

    public final int sub_2c6(String var1, String var2) {
        ByteArrayOutputStream var3 = new ByteArrayOutputStream();
        DataOutputStream var4 = new DataOutputStream(var3);

        try {
            var4.writeByte(var_5a);
            var4.writeUTF(Class_2b1.sub_342());
            var4.writeUTF(var1);
            var4.writeUTF(var2);
            byte[] var6;
            if ((var6 = Class_1977.sub_107(this.var_22b, false, Class_e06.sub_606(var3.toByteArray()))) != null && var6.length != 0) {
                byte[] var7 = Class_e06.sub_621(var6);
                ByteArrayInputStream var8 = new ByteArrayInputStream(var7);
                DataInputStream var9;
                if (Class_2b1.sub_dbb(var9 = new DataInputStream(var8)).compareTo("OK") != 0) {
                    return 100;
                } else {
                    byte var10;
                    if ((var10 = var9.readByte()) != 1 && var10 != 2) {
                        var_c37 = var9.readInt();
                        var_c52 = Class_2b1.sub_dbb(var9);
                        return var10;
                    } else {
                        return var10;
                    }
                }
            } else {
                return 1;
            }
        } catch (IOException var5) {
            var5.printStackTrace();
            return 100;
        }
    }

    public final int sub_2e1(String var1, String var2) {
        ByteArrayOutputStream var3 = new ByteArrayOutputStream();
        DataOutputStream var4 = new DataOutputStream(var3);

        try {
            var4.writeByte(var_5a);
            var4.writeUTF(Class_2b1.sub_342());
            var4.writeUTF(var1);
            var4.writeUTF(var2);
            byte[] var6;
            if ((var6 = Class_1977.sub_107(this.var_26a, false, Class_e06.sub_606(var3.toByteArray()))) != null && var6.length != 0) {
                byte[] var7 = Class_e06.sub_621(var6);
                ByteArrayInputStream var8 = new ByteArrayInputStream(var7);
                DataInputStream var9;
                if (Class_2b1.sub_dbb(var9 = new DataInputStream(var8)).compareTo("OK") != 0) {
                    return 100;
                } else {
                    byte var10;
                    if ((var10 = var9.readByte()) == 1) {
                        return var10;
                    } else {
                        var_c37 = var9.readInt();
                        var_c52 = Class_2b1.sub_dbb(var9);
                        return var10;
                    }
                }
            } else {
                return 1;
            }
        } catch (IOException var5) {
            var5.printStackTrace();
            return 100;
        }
    }

    public final int sub_32e() {
        if (this.var_a3f < 0) {
            return 3;
        } else {
            ByteArrayOutputStream var1 = new ByteArrayOutputStream();
            DataOutputStream var2 = new DataOutputStream(var1);

            try {
                var2.writeByte(var_5a);
                var2.writeUTF(Class_2b1.sub_342());
                var2.writeUTF(Class_2b1.var_8f9);
                var2.writeInt(this.var_a3f);
                var2.writeByte(this.var_5f1.length);

                for (int var3 = 0; var3 < this.var_5f1.length; var3++) {
                    var2.writeInt(this.var_40b[var3]);
                    var2.writeInt(this.var_5f1[var3]);
                }

                var2.writeUTF(Class_2b1.var_c82);
            } catch (IOException var4) {
                var4.printStackTrace();
            }

            return this.sub_38d(Class_1977.sub_107(this.var_15f, false, Class_e06.sub_606(var1.toByteArray())));
        }
    }

    private int sub_38d(byte[] var1) {
        if (var1 != null && var1.length != 0) {
            var1 = Class_e06.sub_621(var1);

            try {
                ByteArrayInputStream var11 = new ByteArrayInputStream(var1);
                DataInputStream var12;
                if (Class_2b1.sub_dbb(var12 = new DataInputStream(var11)).compareTo("OK") != 0) {
                    return 1;
                } else if (var12.readByte() != 123) {
                    return 2;
                } else {
                    int var2 = var12.readInt();
                    this.var_a95 = new Date().getTime() / 1000L;
                    long var6 = this.var_a95 + (long)var2;
                    this.var_a95 = var6 - (long)this.var_af4;
                    this.var_369 = this.var_a95 + (long)this.var_af4;
                    this.var_ba0 = var12.readByte() != 0;
                    this.var_b00 = Class_2b1.sub_dbb(var12);
                    var_c37 = var12.readInt();
                    var_c52 = Class_2b1.sub_dbb(var12);
                    String[] var13 = new String[var12.readInt()];

                    for (int var3 = 0; var3 < var13.length; var3++) {
                        var13[var3] = Class_2b1.sub_dbb(var12);
                    }

                    for (int var14 = 0; var14 < this.var_5f1.length; var14++) {
                        this.var_5f1[var14] = var12.readInt();
                        this.var_60f[var14] = var12.readInt();
                        this.var_634[var14] = var12.readInt();
                        int var4 = var12.readInt();
                        this.var_63e[var14] = new int[var4];
                        this.var_666[var14] = new String[var4];

                        for (int var5 = 0; var5 < var4; var5++) {
                            this.var_666[var14][var5] = var13[var12.readInt() - 1];
                            this.var_63e[var14][var5] = var12.readInt();
                        }
                    }

                    this.var_751 = var12.readInt();
                    this.var_714 = var12.readInt();
                    this.var_a68 = 0;

                    for (int var15 = 0; var15 < 3; var15++) {
                        try {
                            this.var_6b8[var15] = var13[var12.readInt() - 1];
                            this.var_684[var15] = var12.readInt();
                            this.var_a68++;
                        } catch (IOException var8) {
                            this.var_6b8[var15] = "";
                            this.var_684[var15] = 0;
                            this.var_a68++;
                        }
                    }

                    return !this.sub_41e() ? 1 : 0;
                }
            } catch (IOException var9) {
                return 1;
            }
        } else {
            return 1;
        }
    }

    private boolean sub_3e9(byte[] var1) {
        RecordStore var2 = null;

        try {
            var2 = RecordStore.openRecordStore("KORa_tour", true, 0, false);

            try {
                var2.setRecord(1, var1, 0, var1.length);
            } catch (InvalidRecordIDException var14) {
                var2.addRecord(var1, 0, var1.length);
                var2.setRecord(1, var1, 0, var1.length);
            }

            this.sub_41e();
            return true;
        } catch (RecordStoreException var15) {
        } finally {
            try {
                if (var2 != null) {
                    var2.closeRecordStore();
                }
            } catch (RecordStoreNotOpenException var12) {
                var12.printStackTrace();
            } catch (RecordStoreException var13) {
                var13.printStackTrace();
            }
        }

        return false;
    }

    private boolean sub_41e() {
        RecordStore var1 = null;
        ByteArrayOutputStream var2 = new ByteArrayOutputStream();
        DataOutputStream var3 = new DataOutputStream(var2);

        try {
            var1 = RecordStore.openRecordStore("KORa_record", true, 0, false);

            try {
                var3.writeInt(this.var_28c);

                for (int var4 = 0; var4 < this.var_5f1.length; var4++) {
                    var3.writeInt(this.var_5f1[var4]);
                }

                for (int var34 = 0; var34 < this.var_60f.length; var34++) {
                    var3.writeInt(this.var_60f[var34]);
                    var3.writeInt(this.var_634[var34]);
                    var3.writeInt(this.var_63e[var34].length);

                    for (int var5 = 0; var5 < this.var_63e[var34].length; var5++) {
                        var3.writeInt(this.var_63e[var34][var5]);
                        var3.writeUTF(this.var_666[var34][var5]);
                    }
                }

                var3.writeByte(this.var_a68);

                for (int var35 = 0; var35 < this.var_a68; var35++) {
                    var3.writeInt(this.var_684[var35]);
                    var3.writeUTF(this.var_6b8[var35]);
                }

                var3.writeInt(this.var_751);
                var3.writeInt(this.var_714);
                var3.writeLong(this.var_a95);
                var3.writeBoolean(this.var_ba0);
                var3.writeUTF(this.var_b00);
                var3.writeInt(var_c37);
                var3.writeUTF(var_c52);
            } catch (IOException var31) {
                var31.printStackTrace();
                return false;
            }

            byte[] var36 = Class_e06.sub_606(var2.toByteArray());

            try {
                var1.setRecord(1, var36, 0, var36.length);
            } catch (InvalidRecordIDException var30) {
                var1.addRecord(var36, 0, var36.length);
                var1.setRecord(1, var36, 0, var36.length);
            }
        } catch (RecordStoreException var32) {
            var32.printStackTrace();
            return true;
        } finally {
            try {
                if (var1 != null) {
                    var1.closeRecordStore();
                }

                var3.close();
            } catch (RecordStoreNotOpenException var26) {
                var26.printStackTrace();
            } catch (RecordStoreException var27) {
                var27.printStackTrace();
            } catch (IOException var28) {
                var28.printStackTrace();
            } catch (NullPointerException var29) {
                var29.printStackTrace();
            }
        }

        return true;
    }

    private void sub_479() {
        this.var_5f1 = new int[this.var_3c2];

        for (int var1 = 0; var1 < this.var_3c2; var1++) {
            this.var_5f1[var1] = 0;
        }

        this.var_60f = new int[this.var_3c2];

        for (int var2 = 0; var2 < this.var_3c2; var2++) {
            this.var_60f[var2] = 0;
        }

        this.var_634 = new int[this.var_3c2];

        for (int var3 = 0; var3 < this.var_3c2; var3++) {
            this.var_634[var3] = 0;
        }

        this.var_a68 = 0;
        this.var_63e = new int[this.var_3c2][];
        this.var_666 = new String[this.var_3c2][];

        for (int var4 = 0; var4 < this.var_3c2; var4++) {
            this.var_63e[var4] = null;
        }

        this.var_684 = new int[3];
        this.var_6b8 = new String[3];
        this.var_751 = 0;
        this.var_714 = 0;
        this.var_a3f = this.var_28c;
    }

    // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private void sub_499() {
        RecordStore var1 = null;
        DataInputStream var3 = null;
        this.sub_479();
        boolean var25 = false /* VF: Semaphore variable */;

        label198: {
            label197: {
                try {
                    var25 = true;
                    var1 = RecordStore.openRecordStore("KORa_record", false, 0, false);

                    try {
                        byte[] var2 = Class_e06.sub_621(var1.getRecord(1));
                        ByteArrayInputStream var45 = new ByteArrayInputStream(var2);
                        var3 = new DataInputStream(var45);
                        this.var_a3f = var3.readInt();
                        if (this.var_a3f != this.var_28c) {
                            this.var_a3f = this.var_28c;
                            var25 = false;
                            break label197;
                        }

                        for (int var46 = 0; var46 < this.var_5f1.length; var46++) {
                            this.var_5f1[var46] = var3.readInt();
                        }

                        for (int var47 = 0; var47 < this.var_60f.length; var47++) {
                            this.var_60f[var47] = var3.readInt();
                            this.var_634[var47] = var3.readInt();
                            int var4 = var3.readInt();
                            this.var_63e[var47] = new int[var4];
                            this.var_666[var47] = new String[var4];

                            for (int var5 = 0; var5 < var4; var5++) {
                                this.var_63e[var47][var5] = var3.readInt();
                                this.var_666[var47][var5] = var3.readUTF();
                            }
                        }

                        this.var_a68 = var3.readByte();

                        for (int var48 = 0; var48 < this.var_a68; var48++) {
                            this.var_684[var48] = var3.readInt();
                            this.var_6b8[var48] = var3.readUTF();
                        }

                        this.var_751 = var3.readInt();
                        this.var_714 = var3.readInt();
                        this.var_a95 = var3.readLong();
                        this.var_369 = this.var_a95 + (long)this.var_af4;
                        this.var_ba0 = var3.readBoolean();
                        this.var_b00 = var3.readUTF();
                        var_c37 = var3.readInt();
                        var_c52 = var3.readUTF();
                        var25 = false;
                    } catch (IOException var42) {
                        var25 = false;
                    }
                } catch (RecordStoreException var43) {
                    var25 = false;
                    break label198;
                } finally {
                    if (var25) {
                        try {
                            if (var1 != null) {
                                var1.closeRecordStore();
                            }

                            if (var3 != null) {
                                var3.close();
                            }
                        } catch (RecordStoreNotOpenException var26) {
                            var26.printStackTrace();
                        } catch (RecordStoreException var27) {
                            var27.printStackTrace();
                        } catch (IOException var28) {
                            var28.printStackTrace();
                        } catch (NullPointerException var29) {
                            var29.printStackTrace();
                        }
                    }
                }

                try {
                    if (var1 != null) {
                        var1.closeRecordStore();
                    }

                    if (var3 != null) {
                        var3.close();
                    }

                    return;
                } catch (RecordStoreNotOpenException var38) {
                    var38.printStackTrace();
                    return;
                } catch (RecordStoreException var39) {
                    var39.printStackTrace();
                    return;
                } catch (IOException var40) {
                    var40.printStackTrace();
                    return;
                } catch (NullPointerException var41) {
                    var41.printStackTrace();
                    return;
                }
            }

            try {
                if (var1 != null) {
                    var1.closeRecordStore();
                }

                var3.close();
                return;
            } catch (RecordStoreNotOpenException var34) {
                var34.printStackTrace();
                return;
            } catch (RecordStoreException var35) {
                var35.printStackTrace();
                return;
            } catch (IOException var36) {
                var36.printStackTrace();
                return;
            } catch (NullPointerException var37) {
                var37.printStackTrace();
                return;
            }
        }

        try {
            if (var1 != null) {
                var1.closeRecordStore();
            }

            if (var3 != null) {
                var3.close();
            }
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

    public final boolean sub_4c1() {
        RecordStore var1 = null;

        try {
            var1 = RecordStore.openRecordStore("KORa_tour", false, 0, false);
            return this.sub_1f7(var1.getRecord(1), false);
        } catch (RecordStoreException var9) {
        } finally {
            try {
                if (var1 != null) {
                    var1.closeRecordStore();
                }
            } catch (Exception var8) {
            }
        }

        return false;
    }

    public final void sub_504(Graphics var1) {
        int var2 = this.var_7af.getWidth();
        int var3 = this.var_7af.getHeight();
        int var4 = (var1.getClipWidth() - var2) / 2;
        int var5 = var1.getClipHeight() - var3 - 20;
        var1.setColor(0);
        var1.fillRect(0, var5 + 12, var1.getClipWidth(), var3 + 20 - 12);
        var1.setColor(1184274);
        var1.drawLine(0, var5 + 12, var1.getClipWidth(), var5 + 12);
        var3 = (int)(this.var_369 - new Date().getTime() / 1000L);
        byte var6 = 0;
        if (this.var_b00 != null && this.var_b00.length() > 0 && var3 > 0 || var_c37 > 0) {
            var6 = 10;
        }

        int var7 = var6 + 25;
        var1.setColor(0);
        var1.fillRect(0, 0, var1.getClipWidth(), var7);
        var1.drawImage(this.var_7af, var4, var5, 20);
        var1.drawImage(this.var_865, var4 + var2 + 5 - (int)this.var_9bd, var5 + 5, 20);
        var1.drawImage(this.var_803, var4 - 5 - this.var_803.getWidth() + (int)this.var_9bd, var5 + 5, 20);
        var5 += 5;
        Class_410.var_35b
            .sub_47f(
                var1,
                Class_410.sub_129(161 + this.var_54e[this.var_780]),
                (var1.getClipWidth() - Class_410.var_35b.sub_277(Class_410.sub_129(161 + this.var_54e[this.var_780]))) / 2,
                var5
            );
        short var10;
        if (var1.getClipWidth() > 200) {
            var10 = 140;
        } else {
            var10 = 128;
        }

        if ((var4 = this.var_780 * var1.getClipWidth() / this.var_3c2 + var1.getClipWidth() / this.var_3c2 / 2 - var10 / 2) < 10) {
            var4 = 10;
        }

        if (var4 + var10 + 8 > var1.getClipWidth()) {
            var4 = var1.getClipWidth() - var10 - 8;
        }

        var1.setColor(5658198);
        var1.fillRect(var4 - 3, var7 - 1, var10 - 2, 82);
        var1.setColor(0);
        var1.drawRect(var4 - 4, var7 - 2, var10, 84);
        var1.drawRect(var4 - 3, var7 - 1, var10 - 2, 82);
        var10 -= 12;
        var4 += 2;
        var5 = var7 + 8;
        Class_410.var_d0.sub_47f(var1, Class_410.sub_129(160), var4, var5);
        Class_410.var_d0.sub_46a(var1, this.var_4d2[this.var_780], var4 + var10 - Class_410.var_d0.sub_215(this.var_4d2[this.var_780]), var5);
        var5 += 12;
        Class_410.var_d0.sub_47f(var1, Class_410.sub_129(165), var4, var5);
        Class_410.var_d0
            .sub_47f(
                var1,
                Class_410.sub_129(76 + this.var_513[this.var_780]),
                var4 + var10 - Class_410.var_d0.sub_277(Class_410.sub_129(76 + this.var_513[this.var_780])),
                var5
            );
        var5 += 12;
        Class_410.var_d0.sub_47f(var1, Class_410.sub_129(57), var4, var5);
        Class_410.var_d0.sub_42f(var1, this.var_458[this.var_780], var4 + var10 - Class_410.var_d0.sub_256(this.var_458[this.var_780]), var5);
        var5 += 12;
        Class_410.var_d0.sub_47f(var1, Class_410.sub_129(71 + this.var_54e[this.var_780]), var4, var5);
        if (this.var_54e[this.var_780] < 2) {
            Class_410.var_d0.sub_668(var1, (long)this.var_5f1[this.var_780], var4 + var10 - Class_410.var_d0.sub_6fe((long)this.var_5f1[this.var_780]), var5);
        } else {
            Class_410.var_d0.sub_42f(var1, this.var_5f1[this.var_780], var4 + var10 - Class_410.var_d0.sub_256(this.var_5f1[this.var_780]), var5);
        }

        var5 += 12;
        Class_410.var_d0.sub_47f(var1, Class_410.sub_129(164), var4, var5);
        if (this.var_60f[this.var_780] > 0) {
            Class_410.var_d0.sub_42f(var1, this.var_60f[this.var_780], var4 + var10 - Class_410.var_d0.sub_256(this.var_60f[this.var_780]) - 3, var5);
            Class_410.var_d0.sub_46a(var1, ".", var4 + var10 - 3, var5);
        } else {
            Class_410.var_d0.sub_47f(var1, Class_410.sub_129(174), var4 + var10 - Class_410.var_d0.sub_277(Class_410.sub_129(174)), var5);
        }

        var5 += 12;
        Class_410.var_d0.sub_47f(var1, Class_410.sub_129(194), var4, var5);
        if (this.var_60f[this.var_780] > 0) {
            StringBuffer var10000 = new StringBuffer();
            int var9 = this.var_780;
            String var8 = var10000.append(this.var_634[var9]).append(" PTS").toString();
            Class_410.var_d0.sub_46a(var1, var8, var4 + var10 - Class_410.var_d0.sub_215(var8), var5);
        } else {
            Class_410.var_d0.sub_47f(var1, Class_410.sub_129(174), var4 + var10 - Class_410.var_d0.sub_277(Class_410.sub_129(174)), var5);
        }

        if (var3 > 0) {
            int var27 = Class_410.var_d0.sub_277(Class_410.sub_129(168));
            var10 = Class_410.var_d0.sub_6b6(var3);
            var4 = (var1.getClipWidth() - var27 - var10) / 2;
            Class_410.var_d0.sub_47f(var1, Class_410.sub_129(168), var4, var6 + 8);
            if (this.var_ba0) {
                Class_410.var_d0.sub_622(var1, var3, var4 + var27, var6 + 8);
            } else {
                Class_410.var_d0.sub_47f(var1, Class_410.sub_129(174), var4 + var27, var6 + 8);
            }
        } else {
            Class_410.var_d0.sub_47f(var1, Class_410.sub_129(169), (var1.getClipWidth() - Class_410.var_d0.sub_277(Class_410.sub_129(169))) / 2, var6 + 8);
        }

        if (this.var_b00 != null && this.var_b00.length() > 0 || var_c52.length() > 0) {
            var1.setColor(16777215);
            var1.fillRect(0, 0, var1.getClipWidth(), 12);
            String var28 = this.var_b00;
            if (this.var_b00.length() > 0) {
                var28 = "   |   " + var28;
            }

            if (var_c52.length() > 0) {
                var28 = var_c52 + var28;
                if (this.var_b00.length() > 0) {
                    var28 = "   |   " + var28;
                }
            }

            var10 = Class_410.var_84a.sub_215(var28);
            var4 = (var1.getClipWidth() - var10) / 2;

            while (this.var_b4c < 0.0F) {
                this.var_b4c += (float)var10;
            }

            if (var10 > var1.getClipWidth()) {
                var4 = (int)this.var_b4c;
                Class_410.var_84a.sub_46a(var1, var28, var4, 2);
                Class_410.var_84a.sub_46a(var1, var28, var4 - var10, 2);
            } else {
                Class_410.var_84a.sub_46a(var1, var28, var4, 2);
            }
        }

        for (int var29 = 0; var29 < this.var_3c2; var29++) {
            var1.drawImage(
                var29 == this.var_780 ? this.var_8f2 : this.var_95e,
                var29 * var1.getClipWidth() / this.var_3c2 + var1.getClipWidth() / this.var_3c2 / 2 - this.var_95e.getWidth() / 2,
                var7 - 6,
                20
            );
        }
    }

    public final boolean sub_52d(int var1, int var2) {
        int var3 = this.var_7af.getWidth();
        int var4 = this.var_7af.getHeight();
        int var5 = (Class_410.var_a97 - var3) / 2;
        var4 = Class_410.var_aa9 - var4 - 20;
        var3 = var5 + var3 + 5 - (int)this.var_9bd;
        var4 += 5;
        if (var1 > var3 - 50 && var1 < var3 + this.var_803.getWidth() + 50 && var2 > var4 - 15 && var2 < var4 + this.var_803.getHeight() + 15) {
            this.sub_55a();
            return true;
        } else {
            var3 = var5 - 5 - this.var_803.getWidth() + (int)this.var_9bd;
            if (var1 > var3 - 50 && var1 < var3 + this.var_803.getWidth() + 50 && var2 > var4 - 15 && var2 < var4 + this.var_803.getHeight() + 15) {
                this.sub_576();
                return true;
            } else {
                return false;
            }
        }
    }

    public final InputStream sub_54a() {
        return new ByteArrayInputStream(this.var_591[this.var_780]);
    }

    public final void sub_55a() {
        this.var_780 = (this.var_780 + 1) % this.var_3c2;
    }

    public final void sub_576() {
        this.var_780 = (this.var_780 - 1 + this.var_3c2) % this.var_3c2;
    }

    public final int sub_583() {
        return this.var_458[this.var_780];
    }

    public final int sub_5d1() {
        return this.var_513[this.var_780];
    }

    public final byte[] sub_614() {
        return this.var_481[this.var_780];
    }

    public final int sub_648() {
        return this.var_54e[this.var_780];
    }

    public final int sub_6a7(int var1) {
        return this.var_54e[var1];
    }

    public final void sub_6e2(Class_14d3 var1) {
        label20: {
            if (this.var_a3f >= 0) {
                if (this.var_a3f == this.var_28c) {
                    break label20;
                }

                for (int var2 = 0; var2 < this.var_5f1.length; var2++) {
                    this.var_5f1[var2] = 0;
                }
            }

            this.var_a3f = this.var_28c;
        }

        this.var_5f1[this.var_780] = var1.sub_32c(this.var_5f1[this.var_780]);
        this.sub_41e();
    }

    public final int sub_73e() {
        return this.var_5f1[this.var_780];
    }

    public final boolean sub_794() {
        return this.var_369 > 0L && this.var_369 - (long)((int)(new Date().getTime() / 1000L)) < 0L;
    }

    public final String sub_7c4(int var1) {
        return this.var_6b8[var1];
    }

    public final int sub_821(int var1) {
        return this.var_684[var1];
    }

    public final String sub_844(int var1, int var2) {
        return this.var_666[var1][var2];
    }

    public final int sub_858(int var1, int var2) {
        return this.var_63e[var1][var2];
    }

    public final int sub_898(int var1) {
        return this.var_63e[var1].length;
    }

    public final int sub_8d2() {
        return this.var_714;
    }

    public final int sub_8e8() {
        return this.var_751;
    }

    public final int sub_942() {
        return this.var_a68;
    }

    public final int sub_951() {
        return this.var_3c2;
    }

    public final int sub_9b3(int var1) {
        return this.var_5f1[var1];
    }

    public final int sub_9f5(int var1) {
        return this.var_60f[var1];
    }

    public final int sub_a53(int var1) {
        return this.var_634[var1];
    }
}
