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

public final class Class_1944 implements Runnable, DiscoveryListener {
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

    public Class_1944(Class_a89 var1, boolean var2) {
        this.var_7c7 = var1;
        this.var_411 = var2;
        this.var_13b = new Object();
        this.var_5b1 = new Thread(this);
        this.var_5b1.setPriority(1);
        this.var_5b1.start();
    }

    private void sub_2a() {
        try {
            this.var_2e8 = LocalDevice.getLocalDevice();
            this.var_521 = this.var_2e8.getDiscoveryAgent();
            this.var_521.startInquiry(10390323, this);
            this.var_7c7.sub_20e(110);

            try {
                synchronized (this.var_13b) {
                    this.var_13b.wait();
                }
            } catch (InterruptedException var8) {
            }

            Class_1944 var11 = this;

            try {
                for (int var2 = 0; var2 < var11.var_70b.size(); var2++) {
                    UUID[] var3;
                    (var3 = new UUID[1])[0] = var11.var_198;
                    var11.var_732 = var11.var_521.searchServices(null, var3, (RemoteDevice)var11.var_70b.elementAt(var2), var11);

                    try {
                        synchronized (var11.var_13b) {
                            var11.var_13b.wait();
                        }
                    } catch (InterruptedException var6) {
                        var6.printStackTrace();
                    }
                }
            } catch (Exception var9) {
                var11.var_7c7.sub_20e(115);
            }

            var11.var_732 = -1;
        } catch (BluetoothStateException var10) {
            this.var_7c7.sub_20e(115);
        }
    }

    public final void inquiryCompleted(int var1) {
        synchronized (this.var_13b) {
            this.var_13b.notify();
        }
    }

    public final void serviceSearchCompleted(int var1, int var2) {
        synchronized (this.var_13b) {
            this.var_13b.notify();
        }
    }

    public final void servicesDiscovered(int var1, ServiceRecord[] var2) {
        if (var2 != null && var2.length > 0) {
            this.var_4e2 = sub_4e(var2[0], 0, false);
            this.var_7c7.sub_20e(111);
            this.var_6d9++;
            this.var_463 = true;
        }
    }

    private static String sub_4e(ServiceRecord var0, int var1, boolean var2) {
        if (var0 == null) {
            throw new IllegalArgumentException("Record might not be Null.");
        } else {
            try {
                long var3;
                if ((var3 = sub_89(var0.getAttributeValue(4))) <= 0L) {
                    throw new NullPointerException();
                } else {
                    StringBuffer var6;
                    (var6 = new StringBuffer(69)).append("btspp");
                    var6.append("://");
                    var6.append(var0.getHostDevice().getBluetoothAddress());
                    var6.append(":");
                    var6.append(var3);
                    var6.append(";authenticate=");
                    var6.append(false);
                    var6.append(";encrypt=");
                    var6.append(false);
                    var6.append(";master=");
                    var6.append(false);
                    return var6.toString();
                }
            } catch (Exception var5) {
                return var0.getConnectionURL(0, false);
            }
        }
    }

    private static long sub_89(DataElement var0) {
        long var1 = 0L;
        Enumeration var4 = (Enumeration)var0.getValue();

        while (var4.hasMoreElements()) {
            DataElement var3 = (DataElement)var4.nextElement();
            if (48 == var3.getDataType() || 56 == var3.getDataType()) {
                var1 = sub_89(var3);
            }

            if (0L < var1) {
                return var1;
            }

            if (24 == var3.getDataType() && var3.getValue().equals(new UUID(3L))) {
                var0 = (DataElement)var4.nextElement();
                if (11 != var0.getDataType() && 12 != var0.getDataType() && 20 != var0.getDataType()) {
                    return var0.getLong();
                }

                return (long)((byte[])var0.getValue())[0];
            }
        }

        return var1;
    }

    public final void deviceDiscovered(RemoteDevice var1, DeviceClass var2) {
        if (!this.var_70b.contains(var1)) {
            this.var_70b.addElement(var1);
        }
    }

    public final void run() {
        if (!this.var_4be) {
            if (this.var_411) {
                Class_1944 var2 = this;
                this.var_4e2 = "btspp://localhost:" + this.var_198 + ";name=kora;authenticate=false;authorize=false;encrypt=false";

                try {
                    var2.var_2e8 = LocalDevice.getLocalDevice();
                    var2.var_2e8.setDiscoverable(10390323);
                    var2.var_3ae = (StreamConnectionNotifier)Connector.open(var2.var_4e2);
                } catch (BluetoothStateException var6) {
                    this.var_7c7.sub_20e(115);
                } catch (IOException var7) {
                    this.var_7c7.sub_20e(115);
                } catch (Exception var8) {
                    this.var_7c7.sub_20e(115);
                }
            } else {
                this.sub_2a();
            }

            this.var_4be = true;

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

                    this.var_27e = (StreamConnection)Connector.open(this.var_4e2);
                    this.var_337 = this.var_27e.openOutputStream();
                    this.var_2fb = this.var_27e.openInputStream();
                    this.var_7c7.sub_20e(117);
                }
            } catch (IOException var4) {
            } catch (Exception var5) {
            }
        }

        this.var_774 = false;
        this.var_7a9 = false;

        while (!this.var_774) {
            try {
                if (Thread.currentThread() == this.var_5b1 && !this.var_6a5) {
                    this.var_6a5 = true;
                    this.var_7c7.sub_111(this.var_337);
                    this.var_7c7.sub_1ca(this.var_2fb);
                    this.var_6a5 = false;
                    Thread.sleep(100L);
                }
            } catch (Exception var3) {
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
                this.var_521.cancelInquiry(this);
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
        } catch (IOException var1) {
        } catch (Exception var2) {
        }

        this.var_774 = true;
        if (!Class_2b1.var_610) {
            System.gc();
        }
    }
}
