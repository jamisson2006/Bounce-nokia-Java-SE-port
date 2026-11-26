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
import java.io.OutputStream;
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
    private float var_9bd = 0.0f;
    private int var_a12 = 1;
    private int var_a3f = -1;
    private int var_a68 = 0;
    private long var_a95 = 0L;
    private int var_af4 = 0;
    private String var_b00 = "";
    private float var_b4c = 50.0f;
    private boolean var_ba0 = true;
    private float var_bfe = 0.0f;
    public static int var_c37 = -1;
    public static String var_c52 = "";
    private Class_1849[] var_c86 = null;

    public Class_1204() {
        try {
            this.var_7af = Image.createImage((InputStream)Class_869.sub_2a("/images/ob.png"));
            this.var_803 = Image.createImage((InputStream)Class_869.sub_2a("/images/arr.png"));
            this.var_865 = Class_410.sub_2be(this.var_803);
            this.var_8f2 = Image.createImage((InputStream)Class_869.sub_2a("/images/fu.png"));
            this.var_95e = Image.createImage((InputStream)Class_869.sub_2a("/images/e.png"));
            return;
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return;
        }
    }

    public final void sub_58(float f) {
        if (f > 0.5f) {
            return;
        }
        this.var_9bd += f * (float)this.var_a12 * 30.0f;
        if (this.var_9bd > 5.99f) {
            this.var_a12 = -1;
            this.var_9bd = 5.99f;
        }
        if (this.var_9bd < 0.0f) {
            this.var_a12 = 1;
            this.var_9bd = 0.0f;
        }
        this.var_bfe = (4.0f * this.var_bfe + f) / 5.0f;
        this.var_b4c -= this.var_bfe * 20.0f;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final int sub_f3() {
        boolean bl = false;
        Object object = this.var_87;
        byte[] byArray = Class_1977.sub_107((String)object, bl, null);
        object = byArray;
        if (byArray == null) return 1;
        if (((Object)object).length == 0) {
            return 1;
        }
        try {
            object = Class_e06.sub_621((byte[])object);
            object = new ByteArrayInputStream((byte[])object);
            object = new DataInputStream((InputStream)object);
            Object object2 = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream((OutputStream)object2);
            if (Class_2b1.sub_dbb((DataInputStream)object).compareTo("OK") != 0) {
                return 1;
            }
            int n = ((DataInputStream)object).readByte();
            dataOutputStream.writeByte(n);
            this.var_c86 = new Class_1849[n];
            for (int i = 0; i < n; ++i) {
                this.var_c86[i] = new Class_1849();
                this.var_c86[i].sub_15((DataInputStream)object);
                this.var_c86[i].sub_64(dataOutputStream);
            }
            object = null;
            try {
                object = RecordStore.openRecordStore((String)"KORa_tour_list", (boolean)true, (int)0, (boolean)false);
                object2 = Class_e06.sub_606(((ByteArrayOutputStream)object2).toByteArray());
                try {
                    object.setRecord(1, (byte[])object2, 0, ((Object)object2).length);
                }
                catch (InvalidRecordIDException invalidRecordIDException) {
                    object.addRecord((byte[])object2, 0, ((Object)object2).length);
                    object.setRecord(1, (byte[])object2, 0, ((Object)object2).length);
                }
            }
            catch (RecordStoreException recordStoreException) {
                try {
                    if (object == null) return 1;
                    object.closeRecordStore();
                    return 1;
                }
                catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                    return 1;
                }
                catch (RecordStoreException recordStoreException2) {
                    return 1;
                }
                catch (NullPointerException nullPointerException) {}
                return 1;
            }
            catch (Throwable throwable) {
                try {
                    if (object == null) throw throwable;
                    object.closeRecordStore();
                    throw throwable;
                }
                catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                    throw throwable;
                }
                catch (RecordStoreException recordStoreException) {
                    throw throwable;
                }
                catch (NullPointerException nullPointerException) {}
                throw throwable;
            }
            try {
                if (object == null) return 0;
                object.closeRecordStore();
                return 0;
            }
            catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                return 0;
            }
            catch (RecordStoreException recordStoreException) {
                return 0;
            }
            catch (NullPointerException nullPointerException) {
                return 0;
            }
        }
        catch (IOException iOException) {
            return 1;
        }
    }

    public final int sub_131() {
        return this.var_c86.length;
    }

    public final String sub_157(int n) {
        return this.var_c86[n].toString();
    }

    public final int sub_19a() {
        boolean bl = false;
        Object object = this.var_87;
        byte[] byArray = Class_1977.sub_107((String)object, bl, null);
        object = byArray;
        if (byArray == null || ((Object)object).length == 0) {
            return 1;
        }
        int n = this.sub_1e5((byte[])object);
        if (n == 0) {
            return 2;
        }
        if (n == 2) {
            return 3;
        }
        Object object2 = new ByteArrayOutputStream();
        Object object3 = new DataOutputStream((OutputStream)object2);
        try {
            ((DataOutputStream)object3).writeByte(var_5a);
            ((DataOutputStream)object3).writeUTF(Class_2b1.sub_342());
            ((DataOutputStream)object3).writeInt(50);
            ((DataOutputStream)object3).writeUTF(Class_2b1.var_c82);
        }
        catch (IOException iOException) {
            object3 = iOException;
            iOException.printStackTrace();
        }
        byte[] byArray2 = Class_1977.sub_107(this.var_136, false, Class_e06.sub_606(((ByteArrayOutputStream)object2).toByteArray()));
        object2 = byArray2;
        if (byArray2 == null || !this.sub_1f7((byte[])object2, true)) {
            if (!this.sub_4c1()) {
                this.var_28c = -1;
            }
            return 1;
        }
        this.sub_479();
        if (this.sub_32e() > 0 || !this.sub_3e9((byte[])object2)) {
            this.var_28c = -1;
            this.sub_499();
            return 1;
        }
        return 0;
    }

    private int sub_1e5(byte[] object) {
        try {
            object = Class_e06.sub_621((byte[])object);
            object = new ByteArrayInputStream((byte[])object);
            DataInputStream dataInputStream = new DataInputStream((InputStream)object);
            object = dataInputStream;
            if (Class_2b1.sub_dbb(dataInputStream).compareTo("OK") != 0) {
                return 0;
            }
            int n = ((DataInputStream)object).readInt();
            if (n > 3) {
                return 2;
            }
            if (this.var_28c < 0) {
                return 1;
            }
            n = ((DataInputStream)object).readInt() != this.var_28c ? 1 : 0;
            if (n == 0) {
                int n2 = ((DataInputStream)object).readInt();
                this.var_a95 = new Date().getTime() / 1000L;
                long l = this.var_a95 + (long)n2;
                this.var_a95 = l - (long)this.var_af4;
                this.var_369 = this.var_a95 + (long)this.var_af4;
                this.var_ba0 = ((DataInputStream)object).readByte() != 0;
                this.sub_41e();
            }
            if (n != 0) {
                return 1;
            }
            return 0;
        }
        catch (IOException iOException) {
            return 0;
        }
    }

    private boolean sub_1f7(byte[] object, boolean n) {
        try {
            object = Class_e06.sub_621((byte[])object);
            object = new ByteArrayInputStream((byte[])object);
            DataInputStream dataInputStream = new DataInputStream((InputStream)object);
            object = dataInputStream;
            if (Class_2b1.sub_dbb(dataInputStream).compareTo("OK") != 0) {
                return false;
            }
            Class_2b1.sub_3a1(Class_2b1.sub_dbb((DataInputStream)object));
            Class_2b1.sub_279();
            this.var_28c = ((DataInputStream)object).readInt();
            this.var_af4 = ((DataInputStream)object).readInt();
            if (n != 0) {
                this.var_a95 = new Date().getTime() / 1000L;
                this.var_369 = this.var_a95 + (long)this.var_af4;
            }
            this.var_b00 = Class_2b1.sub_dbb((DataInputStream)object);
            this.var_ba0 = ((DataInputStream)object).readByte() != 0;
            this.var_3c2 = ((DataInputStream)object).readByte();
            this.var_40b = new int[this.var_3c2];
            this.var_458 = new int[this.var_3c2];
            this.var_481 = new byte[this.var_3c2][];
            this.var_4d2 = new String[this.var_3c2];
            this.var_513 = new int[this.var_3c2];
            this.var_54e = new int[this.var_3c2];
            this.var_591 = new byte[this.var_3c2][];
            for (n = 0; n < this.var_3c2; ++n) {
                this.var_40b[n] = ((DataInputStream)object).readInt();
                this.var_458[n] = ((DataInputStream)object).readByte();
                this.var_513[n] = ((DataInputStream)object).readByte();
                this.var_54e[n] = ((DataInputStream)object).readByte();
                int n2 = ((DataInputStream)object).readInt();
                this.var_591[n] = new byte[n2];
                ((DataInputStream)object).read(this.var_591[n]);
                this.var_4d2[n] = Class_2b1.sub_dbb((DataInputStream)object);
                n2 = ((DataInputStream)object).readInt();
                this.var_481[n] = new byte[n2];
                ((DataInputStream)object).read(this.var_481[n]);
            }
            var_c37 = ((DataInputStream)object).readInt();
            var_c52 = Class_2b1.sub_dbb((DataInputStream)object);
            this.sub_499();
            return true;
        }
        catch (Exception exception) {
            object = exception;
            exception.printStackTrace();
            return false;
        }
    }

    public final int sub_244() {
        if (var_c37 < 0) {
            return 1;
        }
        Object object = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream((OutputStream)object);
        try {
            dataOutputStream.writeByte(var_5a);
            dataOutputStream.writeUTF(Class_2b1.sub_342());
            dataOutputStream.writeInt(var_c37);
            byte[] byArray = Class_1977.sub_107(this.var_1a0, false, Class_e06.sub_606(((ByteArrayOutputStream)object).toByteArray()));
            object = byArray;
            if (byArray == null || ((Object)object).length == 0) {
                return 1;
            }
            object = Class_e06.sub_621((byte[])object);
            object = new ByteArrayInputStream((byte[])object);
            if (Class_2b1.sub_dbb((DataInputStream)(object = new DataInputStream((InputStream)object))).compareTo("OK") != 0) {
                return 1;
            }
            var_c37 = ((DataInputStream)object).readInt();
            var_c52 = Class_2b1.sub_dbb((DataInputStream)object);
            return 0;
        }
        catch (IOException iOException) {
            object = iOException;
            iOException.printStackTrace();
            return 1;
        }
    }

    public final int sub_278(String object, String string) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(var_5a);
            dataOutputStream.writeUTF(Class_2b1.sub_342());
            dataOutputStream.writeUTF((String)object);
            dataOutputStream.writeUTF(string);
            byte[] byArray = Class_1977.sub_107(this.var_1f6, false, Class_e06.sub_606(byteArrayOutputStream.toByteArray()));
            object = byArray;
            if (byArray == null || ((Object)object).length == 0) {
                return 1;
            }
            object = Class_e06.sub_621((byte[])object);
            object = new ByteArrayInputStream((byte[])object);
            if (Class_2b1.sub_dbb((DataInputStream)(object = new DataInputStream((InputStream)object))).compareTo("OK") != 0) {
                return 100;
            }
            byte by = ((DataInputStream)object).readByte();
            if (by == 1 || by == 2) {
                return by;
            }
            var_c37 = ((DataInputStream)object).readInt();
            var_c52 = Class_2b1.sub_dbb((DataInputStream)object);
            return by;
        }
        catch (IOException iOException) {
            object = iOException;
            iOException.printStackTrace();
            return 100;
        }
    }

    public final int sub_2c6(String object, String string) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(var_5a);
            dataOutputStream.writeUTF(Class_2b1.sub_342());
            dataOutputStream.writeUTF((String)object);
            dataOutputStream.writeUTF(string);
            byte[] byArray = Class_1977.sub_107(this.var_22b, false, Class_e06.sub_606(byteArrayOutputStream.toByteArray()));
            object = byArray;
            if (byArray == null || ((Object)object).length == 0) {
                return 1;
            }
            object = Class_e06.sub_621((byte[])object);
            object = new ByteArrayInputStream((byte[])object);
            if (Class_2b1.sub_dbb((DataInputStream)(object = new DataInputStream((InputStream)object))).compareTo("OK") != 0) {
                return 100;
            }
            byte by = ((DataInputStream)object).readByte();
            if (by == 1 || by == 2) {
                return by;
            }
            var_c37 = ((DataInputStream)object).readInt();
            var_c52 = Class_2b1.sub_dbb((DataInputStream)object);
            return by;
        }
        catch (IOException iOException) {
            object = iOException;
            iOException.printStackTrace();
            return 100;
        }
    }

    public final int sub_2e1(String object, String string) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(var_5a);
            dataOutputStream.writeUTF(Class_2b1.sub_342());
            dataOutputStream.writeUTF((String)object);
            dataOutputStream.writeUTF(string);
            byte[] byArray = Class_1977.sub_107(this.var_26a, false, Class_e06.sub_606(byteArrayOutputStream.toByteArray()));
            object = byArray;
            if (byArray == null || ((Object)object).length == 0) {
                return 1;
            }
            object = Class_e06.sub_621((byte[])object);
            object = new ByteArrayInputStream((byte[])object);
            if (Class_2b1.sub_dbb((DataInputStream)(object = new DataInputStream((InputStream)object))).compareTo("OK") != 0) {
                return 100;
            }
            byte by = ((DataInputStream)object).readByte();
            if (by == 1) {
                return by;
            }
            var_c37 = ((DataInputStream)object).readInt();
            var_c52 = Class_2b1.sub_dbb((DataInputStream)object);
            return by;
        }
        catch (IOException iOException) {
            object = iOException;
            iOException.printStackTrace();
            return 100;
        }
    }

    public final int sub_32e() {
        if (this.var_a3f < 0) {
            return 3;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(var_5a);
            dataOutputStream.writeUTF(Class_2b1.sub_342());
            dataOutputStream.writeUTF(Class_2b1.var_8f9);
            dataOutputStream.writeInt(this.var_a3f);
            dataOutputStream.writeByte(this.var_5f1.length);
            for (int i = 0; i < this.var_5f1.length; ++i) {
                dataOutputStream.writeInt(this.var_40b[i]);
                dataOutputStream.writeInt(this.var_5f1[i]);
            }
            dataOutputStream.writeUTF(Class_2b1.var_c82);
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
        }
        return this.sub_38d(Class_1977.sub_107(this.var_15f, false, Class_e06.sub_606(byteArrayOutputStream.toByteArray())));
    }

    private int sub_38d(byte[] object) {
        if (object == null || ((byte[])object).length == 0) {
            return 1;
        }
        object = Class_e06.sub_621((byte[])object);
        try {
            int n;
            object = new ByteArrayInputStream((byte[])object);
            DataInputStream dataInputStream = new DataInputStream((InputStream)object);
            object = dataInputStream;
            if (Class_2b1.sub_dbb(dataInputStream).compareTo("OK") != 0) {
                return 1;
            }
            int n2 = ((DataInputStream)object).readByte();
            if (n2 != 123) {
                return 2;
            }
            n2 = ((DataInputStream)object).readInt();
            this.var_a95 = new Date().getTime() / 1000L;
            long l = this.var_a95 + (long)n2;
            this.var_a95 = l - (long)this.var_af4;
            this.var_369 = this.var_a95 + (long)this.var_af4;
            this.var_ba0 = ((DataInputStream)object).readByte() != 0;
            this.var_b00 = Class_2b1.sub_dbb((DataInputStream)object);
            var_c37 = ((DataInputStream)object).readInt();
            var_c52 = Class_2b1.sub_dbb((DataInputStream)object);
            n2 = ((DataInputStream)object).readInt();
            String[] stringArray = new String[n2];
            for (n = 0; n < stringArray.length; ++n) {
                stringArray[n] = Class_2b1.sub_dbb((DataInputStream)object);
            }
            for (n = 0; n < this.var_5f1.length; ++n) {
                this.var_5f1[n] = ((DataInputStream)object).readInt();
                this.var_60f[n] = ((DataInputStream)object).readInt();
                this.var_634[n] = ((DataInputStream)object).readInt();
                int n3 = ((DataInputStream)object).readInt();
                this.var_63e[n] = new int[n3];
                this.var_666[n] = new String[n3];
                for (int i = 0; i < n3; ++i) {
                    this.var_666[n][i] = stringArray[((DataInputStream)object).readInt() - 1];
                    this.var_63e[n][i] = ((DataInputStream)object).readInt();
                }
            }
            this.var_751 = ((DataInputStream)object).readInt();
            this.var_714 = ((DataInputStream)object).readInt();
            this.var_a68 = 0;
            for (n = 0; n < 3; ++n) {
                try {
                    this.var_6b8[n] = stringArray[((DataInputStream)object).readInt() - 1];
                    this.var_684[n] = ((DataInputStream)object).readInt();
                    ++this.var_a68;
                    continue;
                }
                catch (IOException iOException) {
                    this.var_6b8[n] = "";
                    this.var_684[n] = 0;
                    ++this.var_a68;
                }
            }
            if (!this.sub_41e()) {
                return 1;
            }
            return 0;
        }
        catch (IOException iOException) {
            return 1;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean sub_3e9(byte[] object) {
        Object object2 = null;
        try {
            object2 = RecordStore.openRecordStore((String)"KORa_tour", (boolean)true, (int)0, (boolean)false);
            try {
                object2.setRecord(1, object, 0, ((byte[])object).length);
            }
            catch (InvalidRecordIDException invalidRecordIDException) {
                object2.addRecord(object, 0, ((byte[])object).length);
                object2.setRecord(1, object, 0, ((byte[])object).length);
            }
            this.sub_41e();
        }
        catch (RecordStoreException recordStoreException) {
            try {
                if (object2 == null) return false;
                object2.closeRecordStore();
                return false;
            }
            catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                object = recordStoreNotOpenException;
                recordStoreNotOpenException.printStackTrace();
                return false;
            }
            catch (RecordStoreException recordStoreException2) {
                object = (Object)recordStoreException2;
                recordStoreException2.printStackTrace();
                return false;
            }
        }
        catch (Throwable throwable) {
            try {
                if (object2 == null) throw throwable;
                object2.closeRecordStore();
                throw throwable;
            }
            catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                object2 = recordStoreNotOpenException;
                recordStoreNotOpenException.printStackTrace();
                throw throwable;
            }
            catch (RecordStoreException recordStoreException) {
                object2 = recordStoreException;
                recordStoreException.printStackTrace();
            }
            throw throwable;
        }
        try {
            if (object2 == null) return true;
            object2.closeRecordStore();
            return true;
        }
        catch (RecordStoreNotOpenException recordStoreNotOpenException) {
            object = (Object)recordStoreNotOpenException;
            recordStoreNotOpenException.printStackTrace();
            return true;
        }
        catch (RecordStoreException recordStoreException) {
            object = (Object)recordStoreException;
            recordStoreException.printStackTrace();
        }
        return true;
    }

    /*
     * Loose catch block
     */
    private boolean sub_41e() {
        block38: {
            Object object = null;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            object = RecordStore.openRecordStore((String)"KORa_record", (boolean)true, (int)0, (boolean)false);
            try {
                int n;
                dataOutputStream.writeInt(this.var_28c);
                for (n = 0; n < this.var_5f1.length; ++n) {
                    dataOutputStream.writeInt(this.var_5f1[n]);
                }
                for (n = 0; n < this.var_60f.length; ++n) {
                    dataOutputStream.writeInt(this.var_60f[n]);
                    dataOutputStream.writeInt(this.var_634[n]);
                    dataOutputStream.writeInt(this.var_63e[n].length);
                    for (int i = 0; i < this.var_63e[n].length; ++i) {
                        dataOutputStream.writeInt(this.var_63e[n][i]);
                        dataOutputStream.writeUTF(this.var_666[n][i]);
                    }
                }
                dataOutputStream.writeByte(this.var_a68);
                for (n = 0; n < this.var_a68; ++n) {
                    dataOutputStream.writeInt(this.var_684[n]);
                    dataOutputStream.writeUTF(this.var_6b8[n]);
                }
                dataOutputStream.writeInt(this.var_751);
                dataOutputStream.writeInt(this.var_714);
                dataOutputStream.writeLong(this.var_a95);
                dataOutputStream.writeBoolean(this.var_ba0);
                dataOutputStream.writeUTF(this.var_b00);
                dataOutputStream.writeInt(var_c37);
                dataOutputStream.writeUTF(var_c52);
            }
            catch (IOException iOException) {
                IOException iOException2 = iOException;
                iOException.printStackTrace();
                try {
                    if (object != null) {
                        object.closeRecordStore();
                    }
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
                catch (IOException iOException3) {
                    object = iOException3;
                    iOException3.printStackTrace();
                }
                catch (NullPointerException nullPointerException) {
                    object = nullPointerException;
                    nullPointerException.printStackTrace();
                }
                return false;
            }
            Object object2 = Class_e06.sub_606(byteArrayOutputStream.toByteArray());
            try {
                object.setRecord(1, object2, 0, ((byte[])object2).length);
            }
            catch (InvalidRecordIDException invalidRecordIDException) {
                object.addRecord(object2, 0, ((byte[])object2).length);
                object.setRecord(1, object2, 0, ((byte[])object2).length);
            }
            try {
                if (object != null) {
                    object.closeRecordStore();
                }
                dataOutputStream.close();
            }
            catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                object2 = (Object)recordStoreNotOpenException;
                recordStoreNotOpenException.printStackTrace();
            }
            catch (RecordStoreException recordStoreException) {
                object2 = (Object)recordStoreException;
                recordStoreException.printStackTrace();
            }
            catch (IOException iOException) {
                object2 = iOException;
                iOException.printStackTrace();
            }
            catch (NullPointerException nullPointerException) {
                object2 = nullPointerException;
                nullPointerException.printStackTrace();
            }
            break block38;
            catch (RecordStoreException recordStoreException) {
                Throwable throwable;
                try {
                    throwable = recordStoreException;
                    recordStoreException.printStackTrace();
                }
                catch (Throwable throwable2) {
                    try {
                        if (object != null) {
                            object.closeRecordStore();
                        }
                        dataOutputStream.close();
                    }
                    catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                        object = recordStoreNotOpenException;
                        recordStoreNotOpenException.printStackTrace();
                    }
                    catch (RecordStoreException recordStoreException2) {
                        object = recordStoreException2;
                        recordStoreException2.printStackTrace();
                    }
                    catch (IOException iOException) {
                        object = iOException;
                        iOException.printStackTrace();
                    }
                    catch (NullPointerException nullPointerException) {
                        object = nullPointerException;
                        nullPointerException.printStackTrace();
                    }
                    throw throwable2;
                }
                try {
                    if (object != null) {
                        object.closeRecordStore();
                    }
                    dataOutputStream.close();
                }
                catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                    throwable = recordStoreNotOpenException;
                    recordStoreNotOpenException.printStackTrace();
                }
                catch (RecordStoreException recordStoreException3) {
                    throwable = recordStoreException3;
                    recordStoreException3.printStackTrace();
                }
                catch (IOException iOException) {
                    throwable = iOException;
                    iOException.printStackTrace();
                }
                catch (NullPointerException nullPointerException) {
                    throwable = nullPointerException;
                    nullPointerException.printStackTrace();
                }
            }
        }
        return true;
    }

    private void sub_479() {
        int n;
        this.var_5f1 = new int[this.var_3c2];
        for (n = 0; n < this.var_3c2; ++n) {
            this.var_5f1[n] = 0;
        }
        this.var_60f = new int[this.var_3c2];
        for (n = 0; n < this.var_3c2; ++n) {
            this.var_60f[n] = 0;
        }
        this.var_634 = new int[this.var_3c2];
        for (n = 0; n < this.var_3c2; ++n) {
            this.var_634[n] = 0;
        }
        this.var_a68 = 0;
        this.var_63e = new int[this.var_3c2][];
        this.var_666 = new String[this.var_3c2][];
        for (n = 0; n < this.var_3c2; ++n) {
            this.var_63e[n] = null;
        }
        this.var_684 = new int[3];
        this.var_6b8 = new String[3];
        this.var_751 = 0;
        this.var_714 = 0;
        this.var_a3f = this.var_28c;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void sub_499() {
        FilterInputStream filterInputStream;
        Object object2;
        block37: {
            int n;
            block36: {
                Object object;
                object2 = null;
                filterInputStream = null;
                this.sub_479();
                try {
                    block35: {
                        object2 = RecordStore.openRecordStore((String)"KORa_record", (boolean)false, (int)0, (boolean)false);
                        object = Class_e06.sub_621(object2.getRecord(1));
                        object = new ByteArrayInputStream((byte[])object);
                        filterInputStream = new DataInputStream((InputStream)object);
                        this.var_a3f = ((DataInputStream)filterInputStream).readInt();
                        if (this.var_a3f == this.var_28c) break block35;
                        this.var_a3f = this.var_28c;
                        try {
                            if (object2 != null) {
                                object2.closeRecordStore();
                            }
                            filterInputStream.close();
                            return;
                        }
                        catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                            object = recordStoreNotOpenException;
                            recordStoreNotOpenException.printStackTrace();
                            return;
                        }
                        catch (RecordStoreException recordStoreException) {
                            object = recordStoreException;
                            recordStoreException.printStackTrace();
                            return;
                        }
                        catch (IOException iOException) {
                            object = iOException;
                            iOException.printStackTrace();
                            return;
                        }
                        catch (NullPointerException nullPointerException) {
                            object = nullPointerException;
                            nullPointerException.printStackTrace();
                            return;
                        }
                    }
                    try {
                        for (n = 0; n < this.var_5f1.length; ++n) {
                            this.var_5f1[n] = ((DataInputStream)filterInputStream).readInt();
                        }
                        break block36;
                    }
                    catch (IOException iOException) {}
                    break block37;
                }
                catch (RecordStoreException recordStoreException) {
                    try {
                        if (object2 != null) {
                            object2.closeRecordStore();
                        }
                        if (filterInputStream == null) return;
                        filterInputStream.close();
                        return;
                    }
                    catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                        object = recordStoreNotOpenException;
                        recordStoreNotOpenException.printStackTrace();
                        return;
                    }
                    catch (RecordStoreException recordStoreException2) {
                        object = recordStoreException2;
                        recordStoreException2.printStackTrace();
                        return;
                    }
                    catch (IOException iOException) {
                        object = iOException;
                        iOException.printStackTrace();
                        return;
                    }
                    catch (NullPointerException nullPointerException) {
                        object = nullPointerException;
                        nullPointerException.printStackTrace();
                        return;
                    }
                }
                catch (Throwable throwable) {
                    try {
                        if (object2 != null) {
                            object2.closeRecordStore();
                        }
                        if (filterInputStream == null) throw throwable;
                        filterInputStream.close();
                        throw throwable;
                    }
                    catch (RecordStoreNotOpenException recordStoreNotOpenException) {
                        object2 = recordStoreNotOpenException;
                        recordStoreNotOpenException.printStackTrace();
                        throw throwable;
                    }
                    catch (RecordStoreException recordStoreException) {
                        object2 = recordStoreException;
                        recordStoreException.printStackTrace();
                        throw throwable;
                    }
                    catch (IOException iOException) {
                        object2 = iOException;
                        iOException.printStackTrace();
                        throw throwable;
                    }
                    catch (NullPointerException nullPointerException) {
                        object2 = nullPointerException;
                        nullPointerException.printStackTrace();
                    }
                    throw throwable;
                }
            }
            for (n = 0; n < this.var_60f.length; ++n) {
                this.var_60f[n] = ((DataInputStream)filterInputStream).readInt();
                this.var_634[n] = ((DataInputStream)filterInputStream).readInt();
                int n2 = ((DataInputStream)filterInputStream).readInt();
                this.var_63e[n] = new int[n2];
                this.var_666[n] = new String[n2];
                for (int i = 0; i < n2; ++i) {
                    this.var_63e[n][i] = ((DataInputStream)filterInputStream).readInt();
                    this.var_666[n][i] = ((DataInputStream)filterInputStream).readUTF();
                }
            }
            this.var_a68 = ((DataInputStream)filterInputStream).readByte();
            for (n = 0; n < this.var_a68; ++n) {
                this.var_684[n] = ((DataInputStream)filterInputStream).readInt();
                this.var_6b8[n] = ((DataInputStream)filterInputStream).readUTF();
            }
            this.var_751 = ((DataInputStream)filterInputStream).readInt();
            this.var_714 = ((DataInputStream)filterInputStream).readInt();
            this.var_a95 = ((DataInputStream)filterInputStream).readLong();
            this.var_369 = this.var_a95 + (long)this.var_af4;
            this.var_ba0 = ((DataInputStream)filterInputStream).readBoolean();
            this.var_b00 = ((DataInputStream)filterInputStream).readUTF();
            var_c37 = ((DataInputStream)filterInputStream).readInt();
            var_c52 = ((DataInputStream)filterInputStream).readUTF();
        }
        try {
            if (object2 != null) {
                object2.closeRecordStore();
            }
            if (filterInputStream == null) return;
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
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean sub_4c1() {
        boolean bl;
        RecordStore recordStore = null;
        try {
            recordStore = RecordStore.openRecordStore((String)"KORa_tour", (boolean)false, (int)0, (boolean)false);
            bl = this.sub_1f7(recordStore.getRecord(1), false);
        }
        catch (RecordStoreException recordStoreException) {
            try {
                if (recordStore == null) return false;
                recordStore.closeRecordStore();
                return false;
            }
            catch (Exception exception) {
                return false;
            }
        }
        catch (Throwable throwable) {
            try {
                if (recordStore == null) throw throwable;
                recordStore.closeRecordStore();
                throw throwable;
            }
            catch (Exception exception) {}
            throw throwable;
        }
        try {
            if (recordStore == null) return bl;
            recordStore.closeRecordStore();
            return bl;
        }
        catch (Exception exception) {}
        return bl;
    }

    public final void sub_504(Graphics graphics) {
        int n = this.var_7af.getWidth();
        int n2 = this.var_7af.getHeight();
        int n3 = (graphics.getClipWidth() - n) / 2;
        int n4 = graphics.getClipHeight() - n2 - 20;
        graphics.setColor(0);
        graphics.fillRect(0, n4 + 12, graphics.getClipWidth(), n2 + 20 - 12);
        graphics.setColor(0x121212);
        graphics.drawLine(0, n4 + 12, graphics.getClipWidth(), n4 + 12);
        n2 = (int)(this.var_369 - new Date().getTime() / 1000L);
        int n5 = 0;
        if (this.var_b00 != null && this.var_b00.length() > 0 && n2 > 0 || var_c37 > 0) {
            n5 = 10;
        }
        int n6 = n5 + 25;
        graphics.setColor(0);
        graphics.fillRect(0, 0, graphics.getClipWidth(), n6);
        graphics.drawImage(this.var_7af, n3, n4, 20);
        graphics.drawImage(this.var_865, n3 + n + 5 - (int)this.var_9bd, n4 + 5, 20);
        graphics.drawImage(this.var_803, n3 - 5 - this.var_803.getWidth() + (int)this.var_9bd, n4 + 5, 20);
        Class_410.var_35b.sub_47f(graphics, Class_410.sub_129(161 + this.var_54e[this.var_780]), (graphics.getClipWidth() - Class_410.var_35b.sub_277(Class_410.sub_129(161 + this.var_54e[this.var_780]))) / 2, n4 += 5);
        n = graphics.getClipWidth() > 200 ? 140 : 128;
        n3 = this.var_780 * graphics.getClipWidth() / this.var_3c2 + graphics.getClipWidth() / this.var_3c2 / 2 - n / 2;
        if (n3 < 10) {
            n3 = 10;
        }
        if (n3 + n + 8 > graphics.getClipWidth()) {
            n3 = graphics.getClipWidth() - n - 8;
        }
        graphics.setColor(0x565656);
        graphics.fillRect(n3 - 3, n6 - 1, n - 2, 82);
        graphics.setColor(0);
        graphics.drawRect(n3 - 4, n6 - 2, n, 84);
        graphics.drawRect(n3 - 3, n6 - 1, n - 2, 82);
        n4 = n6 + 8;
        Class_410.var_d0.sub_47f(graphics, Class_410.sub_129(160), n3 += 2, n4);
        Class_410.var_d0.sub_46a(graphics, this.var_4d2[this.var_780], n3 + (n -= 12) - Class_410.var_d0.sub_215(this.var_4d2[this.var_780]), n4);
        Class_410.var_d0.sub_47f(graphics, Class_410.sub_129(165), n3, n4 += 12);
        Class_410.var_d0.sub_47f(graphics, Class_410.sub_129(76 + this.var_513[this.var_780]), n3 + n - Class_410.var_d0.sub_277(Class_410.sub_129(76 + this.var_513[this.var_780])), n4);
        Class_410.var_d0.sub_47f(graphics, Class_410.sub_129(57), n3, n4 += 12);
        Class_410.var_d0.sub_42f(graphics, this.var_458[this.var_780], n3 + n - Class_410.var_d0.sub_256(this.var_458[this.var_780]), n4);
        Class_410.var_d0.sub_47f(graphics, Class_410.sub_129(71 + this.var_54e[this.var_780]), n3, n4 += 12);
        if (this.var_54e[this.var_780] < 2) {
            Class_410.var_d0.sub_668(graphics, this.var_5f1[this.var_780], n3 + n - Class_410.var_d0.sub_6fe(this.var_5f1[this.var_780]), n4);
        } else {
            Class_410.var_d0.sub_42f(graphics, this.var_5f1[this.var_780], n3 + n - Class_410.var_d0.sub_256(this.var_5f1[this.var_780]), n4);
        }
        Class_410.var_d0.sub_47f(graphics, Class_410.sub_129(164), n3, n4 += 12);
        if (this.var_60f[this.var_780] > 0) {
            Class_410.var_d0.sub_42f(graphics, this.var_60f[this.var_780], n3 + n - Class_410.var_d0.sub_256(this.var_60f[this.var_780]) - 3, n4);
            Class_410.var_d0.sub_46a(graphics, ".", n3 + n - 3, n4);
        } else {
            Class_410.var_d0.sub_47f(graphics, Class_410.sub_129(174), n3 + n - Class_410.var_d0.sub_277(Class_410.sub_129(174)), n4);
        }
        Class_410.var_d0.sub_47f(graphics, Class_410.sub_129(194), n3, n4 += 12);
        if (this.var_60f[this.var_780] > 0) {
            int n7 = this.var_780;
            Object object = this;
            object = ((Class_1204)object).var_634[n7] + " PTS";
            Class_410.var_d0.sub_46a(graphics, (String)object, n3 + n - Class_410.var_d0.sub_215((String)object), n4);
        } else {
            Class_410.var_d0.sub_47f(graphics, Class_410.sub_129(174), n3 + n - Class_410.var_d0.sub_277(Class_410.sub_129(174)), n4);
        }
        if (n2 > 0) {
            int n8 = Class_410.var_d0.sub_277(Class_410.sub_129(168));
            n = Class_410.var_d0.sub_6b6(n2);
            n3 = (graphics.getClipWidth() - n8 - n) / 2;
            Class_410.var_d0.sub_47f(graphics, Class_410.sub_129(168), n3, n5 + 8);
            if (this.var_ba0) {
                Class_410.var_d0.sub_622(graphics, n2, n3 + n8, n5 + 8);
            } else {
                Class_410.var_d0.sub_47f(graphics, Class_410.sub_129(174), n3 + n8, n5 + 8);
            }
        } else {
            Class_410.var_d0.sub_47f(graphics, Class_410.sub_129(169), (graphics.getClipWidth() - Class_410.var_d0.sub_277(Class_410.sub_129(169))) / 2, n5 + 8);
        }
        if (this.var_b00 != null && this.var_b00.length() > 0 || var_c52.length() > 0) {
            graphics.setColor(0xFFFFFF);
            graphics.fillRect(0, 0, graphics.getClipWidth(), 12);
            String string = this.var_b00;
            if (this.var_b00.length() > 0) {
                string = "   |   " + string;
            }
            if (var_c52.length() > 0) {
                string = var_c52 + string;
                if (this.var_b00.length() > 0) {
                    string = "   |   " + string;
                }
            }
            n = Class_410.var_84a.sub_215(string);
            n3 = (graphics.getClipWidth() - n) / 2;
            while (this.var_b4c < 0.0f) {
                this.var_b4c += (float)n;
            }
            if (n > graphics.getClipWidth()) {
                n3 = (int)this.var_b4c;
                Class_410.var_84a.sub_46a(graphics, string, n3, 2);
                Class_410.var_84a.sub_46a(graphics, string, n3 - n, 2);
            } else {
                Class_410.var_84a.sub_46a(graphics, string, n3, 2);
            }
        }
        for (int i = 0; i < this.var_3c2; ++i) {
            graphics.drawImage(i == this.var_780 ? this.var_8f2 : this.var_95e, i * graphics.getClipWidth() / this.var_3c2 + graphics.getClipWidth() / this.var_3c2 / 2 - this.var_95e.getWidth() / 2, n6 - 6, 20);
        }
    }

    public final boolean sub_52d(int n, int n2) {
        int n3 = this.var_7af.getWidth();
        int n4 = this.var_7af.getHeight();
        int n5 = (Class_410.var_a97 - n3) / 2;
        n4 = Class_410.var_aa9 - n4 - 20;
        if (n > (n3 = n5 + n3 + 5 - (int)this.var_9bd) - 50 && n < n3 + this.var_803.getWidth() + 50 && n2 > (n4 += 5) - 15 && n2 < n4 + this.var_803.getHeight() + 15) {
            this.sub_55a();
            return true;
        }
        n3 = n5 - 5 - this.var_803.getWidth() + (int)this.var_9bd;
        if (n > n3 - 50 && n < n3 + this.var_803.getWidth() + 50 && n2 > n4 - 15 && n2 < n4 + this.var_803.getHeight() + 15) {
            this.sub_576();
            return true;
        }
        return false;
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

    public final int sub_6a7(int n) {
        return this.var_54e[n];
    }

    public final void sub_6e2(Class_14d3 class_14d3) {
        if (this.var_a3f >= 0) {
            if (this.var_a3f != this.var_28c) {
                for (int i = 0; i < this.var_5f1.length; ++i) {
                    this.var_5f1[i] = 0;
                }
            }
        } else {
            this.var_a3f = this.var_28c;
        }
        this.var_5f1[this.var_780] = class_14d3.sub_32c(this.var_5f1[this.var_780]);
        this.sub_41e();
    }

    public final int sub_73e() {
        return this.var_5f1[this.var_780];
    }

    public final boolean sub_794() {
        return this.var_369 > 0L && this.var_369 - (long)((int)(new Date().getTime() / 1000L)) < 0L;
    }

    public final String sub_7c4(int n) {
        return this.var_6b8[n];
    }

    public final int sub_821(int n) {
        return this.var_684[n];
    }

    public final String sub_844(int n, int n2) {
        return this.var_666[n][n2];
    }

    public final int sub_858(int n, int n2) {
        return this.var_63e[n][n2];
    }

    public final int sub_898(int n) {
        return this.var_63e[n].length;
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

    public final int sub_9b3(int n) {
        return this.var_5f1[n];
    }

    public final int sub_9f5(int n) {
        return this.var_60f[n];
    }

    public final int sub_a53(int n) {
        return this.var_634[n];
    }
}

