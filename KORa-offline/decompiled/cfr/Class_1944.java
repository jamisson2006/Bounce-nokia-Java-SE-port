/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import java.util.Vector;
import javax.bluetooth.BluetoothStateException;
import javax.bluetooth.DataElement;
import javax.bluetooth.DeviceClass;
import javax.bluetooth.DiscoveryAgent;
import javax.bluetooth.DiscoveryListener;
import javax.bluetooth.LocalDevice;
import javax.bluetooth.RemoteDevice;
import javax.bluetooth.ServiceRecord;
import javax.bluetooth.UUID;
import javax.microedition.io.Connector;
import javax.microedition.io.StreamConnection;
import javax.microedition.io.StreamConnectionNotifier;

public final class Class_1944
implements Runnable,
DiscoveryListener {
    private Object var_13b = null;
    private UUID var_198 = new UUID("32253635BF2E4FE0898AF505D430A394", false);
    private StreamConnection var_27e = null;
    private LocalDevice var_2e8 = null;
    private InputStream var_2fb = null;
    private OutputStream var_337 = null;
    private StreamConnectionNotifier var_3ae = null;
    private boolean var_411 = false;
    private boolean var_463 = false;
    private boolean var_4be = false;
    private String var_4e2 = null;
    private DiscoveryAgent var_521 = null;
    private Thread var_5b1 = null;
    private boolean var_6a5 = false;
    private int var_6d9 = 0;
    private Vector var_70b = new Vector();
    private int var_732 = -1;
    private volatile boolean var_774 = false;
    private volatile boolean var_7a9 = false;
    private Class_a89 var_7c7 = null;

    public Class_1944(Class_a89 object, boolean bl) {
        this.var_7c7 = object;
        this.var_411 = bl;
        this.var_13b = new Object();
        object = this;
        this.var_5b1 = new Thread((Runnable)object);
        ((Class_1944)object).var_5b1.setPriority(1);
        ((Class_1944)object).var_5b1.start();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void sub_2a() {
        try {
            Object object;
            this.var_2e8 = LocalDevice.getLocalDevice();
            this.var_521 = this.var_2e8.getDiscoveryAgent();
            this.var_521.startInquiry(10390323, (DiscoveryListener)this);
            this.var_7c7.sub_20e(110);
            try {
                object = this.var_13b;
                synchronized (object) {
                    this.var_13b.wait();
                }
            }
            catch (InterruptedException interruptedException) {}
            object = this;
            try {
                for (int i = 0; i < ((Class_1944)object).var_70b.size(); ++i) {
                    UUID[] uUIDArray = new UUID[1];
                    Object object2 = uUIDArray;
                    uUIDArray[0] = ((Class_1944)object).var_198;
                    ((Class_1944)object).var_732 = ((Class_1944)object).var_521.searchServices(null, object2, (RemoteDevice)((Class_1944)object).var_70b.elementAt(i), (DiscoveryListener)object);
                    try {
                        object2 = ((Class_1944)object).var_13b;
                        synchronized (object2) {
                            ((Class_1944)object).var_13b.wait();
                            continue;
                        }
                    }
                    catch (InterruptedException interruptedException) {
                        object2 = interruptedException;
                        interruptedException.printStackTrace();
                    }
                }
            }
            catch (Exception exception) {
                ((Class_1944)object).var_7c7.sub_20e(115);
            }
            ((Class_1944)object).var_732 = -1;
            return;
        }
        catch (BluetoothStateException bluetoothStateException) {
            this.var_7c7.sub_20e(115);
            return;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void inquiryCompleted(int n) {
        Object object = this.var_13b;
        synchronized (object) {
            this.var_13b.notify();
            return;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void serviceSearchCompleted(int n, int n2) {
        Object object = this.var_13b;
        synchronized (object) {
            this.var_13b.notify();
            return;
        }
    }

    public final void servicesDiscovered(int n, ServiceRecord[] serviceRecordArray) {
        if (serviceRecordArray != null && serviceRecordArray.length > 0) {
            this.var_4e2 = Class_1944.sub_4e(serviceRecordArray[0], 0, false);
            this.var_7c7.sub_20e(111);
            ++this.var_6d9;
            this.var_463 = true;
        }
    }

    private static String sub_4e(ServiceRecord serviceRecord, int n, boolean bl) {
        if (serviceRecord == null) {
            throw new IllegalArgumentException("Record might not be Null.");
        }
        try {
            Object object = serviceRecord;
            object = object.getAttributeValue(4);
            long l = Class_1944.sub_89((DataElement)object);
            if (l <= 0L) {
                throw new NullPointerException();
            }
            object = new StringBuffer(69);
            ((StringBuffer)object).append("btspp");
            ((StringBuffer)object).append("://");
            ((StringBuffer)object).append(serviceRecord.getHostDevice().getBluetoothAddress());
            ((StringBuffer)object).append(":");
            ((StringBuffer)object).append(l);
            ((StringBuffer)object).append(";authenticate=");
            ((StringBuffer)object).append(false);
            ((StringBuffer)object).append(";encrypt=");
            ((StringBuffer)object).append(false);
            ((StringBuffer)object).append(";master=");
            ((StringBuffer)object).append(false);
            return ((StringBuffer)object).toString();
        }
        catch (Exception exception) {
            return serviceRecord.getConnectionURL(0, false);
        }
    }

    private static long sub_89(DataElement object) {
        long l = 0L;
        object = (Enumeration)object.getValue();
        while (object.hasMoreElements()) {
            DataElement dataElement = (DataElement)object.nextElement();
            if (48 == dataElement.getDataType() || 56 == dataElement.getDataType()) {
                l = Class_1944.sub_89(dataElement);
            }
            if (0L < l) {
                return l;
            }
            if (24 != dataElement.getDataType() || !dataElement.getValue().equals(new UUID(3L))) continue;
            if (11 == (object = (DataElement)object.nextElement()).getDataType() || 12 == object.getDataType() || 20 == object.getDataType()) {
                byte[] byArray = (byte[])object.getValue();
                object = byArray;
                return byArray[0];
            }
            return object.getLong();
        }
        return l;
    }

    public final void deviceDiscovered(RemoteDevice remoteDevice, DeviceClass deviceClass) {
        if (!this.var_70b.contains(remoteDevice)) {
            this.var_70b.addElement(remoteDevice);
        }
    }

    public final void run() {
        if (!this.var_4be) {
            Class_1944 class_1944 = this;
            if (class_1944.var_411) {
                Class_1944 class_19442 = class_1944;
                class_1944.var_4e2 = "btspp://localhost:" + class_19442.var_198 + ";name=kora;authenticate=false;authorize=false;encrypt=false";
                try {
                    class_19442.var_2e8 = LocalDevice.getLocalDevice();
                    class_19442.var_2e8.setDiscoverable(10390323);
                    class_19442.var_3ae = (StreamConnectionNotifier)Connector.open((String)class_19442.var_4e2);
                }
                catch (BluetoothStateException bluetoothStateException) {
                    class_19442.var_7c7.sub_20e(115);
                }
                catch (IOException iOException) {
                    class_19442.var_7c7.sub_20e(115);
                }
                catch (Exception exception) {
                    class_19442.var_7c7.sub_20e(115);
                }
            } else {
                class_1944.sub_2a();
            }
            class_1944.var_4be = true;
            try {
                if (this.var_411) {
                    this.var_7c7.sub_20e(109);
                    this.var_27e = this.var_3ae.acceptAndOpen();
                    this.var_7c7.sub_20e(116);
                    this.var_337 = this.var_27e.openOutputStream();
                    this.var_2fb = this.var_27e.openInputStream();
                } else {
                    if (this.var_4e2 == null) {
                        this.var_7c7.sub_20e(112);
                        return;
                    }
                    this.var_27e = (StreamConnection)Connector.open((String)this.var_4e2);
                    this.var_337 = this.var_27e.openOutputStream();
                    this.var_2fb = this.var_27e.openInputStream();
                    this.var_7c7.sub_20e(117);
                }
            }
            catch (IOException iOException) {
            }
            catch (Exception exception) {}
        }
        this.var_774 = false;
        this.var_7a9 = false;
        while (!this.var_774) {
            try {
                if (Thread.currentThread() != this.var_5b1 || this.var_6a5) continue;
                this.var_6a5 = true;
                this.var_7c7.sub_111(this.var_337);
                this.var_7c7.sub_1ca(this.var_2fb);
                this.var_6a5 = false;
                Thread.sleep(100L);
            }
            catch (Exception exception) {
                this.var_7c7.sub_1f8();
                return;
            }
        }
        this.var_7a9 = true;
    }

    public final void sub_de() {
        try {
            if (this.var_411) {
                if (this.var_3ae != null) {
                    this.var_3ae.close();
                }
            } else if (this.var_521 != null) {
                this.var_521.cancelInquiry((DiscoveryListener)this);
                if (this.var_732 >= 0) {
                    this.var_521.cancelServiceSearch(this.var_732);
                }
            }
            if (this.var_2fb != null) {
                this.var_2fb.close();
            }
            if (this.var_337 != null) {
                this.var_337.close();
            }
            this.var_2fb = null;
            this.var_337 = null;
        }
        catch (IOException iOException) {
        }
        catch (Exception exception) {}
        this.var_774 = true;
        if (!Class_2b1.var_610) {
            System.gc();
        }
    }
}

