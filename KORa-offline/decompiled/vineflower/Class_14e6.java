import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Hashtable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.game.GameCanvas;
import javax.microedition.m3g.Graphics3D;
import javax.microedition.m3g.Transform;
import javax.microedition.midlet.MIDlet;

public final class Class_14e6 extends GameCanvas implements Runnable {
    private boolean var_132 = false;
    private Class_994 var_1d9 = null;
    private Class_33f var_25a = null;
    private Class_14d3 var_2c2 = null;
    private Class_172d var_2e5 = null;
    private Class_172d var_3a6 = null;
    private Thread var_406 = null;
    private boolean var_466 = false;
    private Graphics var_48a = null;
    private Class_15e0 var_4a3 = null;
    private boolean var_53e = false;
    private int var_59f = 0;
    private boolean var_5c4 = false;
    public static volatile int var_616 = 0;
    private boolean var_64f = false;
    private boolean var_6a6 = false;
    private boolean var_6fe = false;
    private boolean var_74c = false;
    private boolean var_768 = false;
    private String var_786 = null;
    private String var_7e0 = null;
    private String var_836 = null;
    private Image var_892 = null;
    private Class_9a6 var_8b2 = null;
    public static boolean var_8c7 = false;
    private boolean var_8fb = false;
    private Image var_94f = null;
    private boolean var_974 = false;
    private int var_9d0 = 0;
    private int var_a16 = 0;
    static int var_a28;
    static Hashtable var_a41;
    static MIDlet var_a94;
    static boolean var_ad5;

    public Class_14e6() {
        super(false);
    }

    public final Class_994 sub_11() {
        return this.var_1d9;
    }

    public final Graphics sub_48() {
        return this.var_48a;
    }

    private void sub_e4() {
        if (var_616 > 0) {
            this.var_48a.setColor(7829367);
            this.var_48a.fillRect(this.var_48a.getClipWidth() / 2 - 50, this.var_48a.getClipHeight() / 2 - 7, 100, 16);
            this.var_48a.setColor(5592405);
            this.var_48a.drawRect(this.var_48a.getClipWidth() / 2 - 50, this.var_48a.getClipHeight() / 2 - 7, 100, 16);
            if (var_616 != 0) {
                byte[] var1 = Class_410.sub_129(182 + var_616);
                Class_410.var_d0
                    .sub_47f(this.var_48a, var1, (this.var_48a.getClipWidth() - Class_410.var_d0.sub_277(var1)) / 2, this.var_48a.getClipHeight() / 2 - 5);
            }
        } else if (!this.var_974) {
            this.var_974 = true;
            this.var_48a.setClip(0, 0, this.getWidth(), this.getHeight());
            if (Class_2b1.sub_9fc() % 2 == 1 && this.var_3a6 != this.var_2c2) {
                if (this.var_892 == null || this.var_892.getWidth() != this.var_48a.getClipHeight()) {
                    this.var_892 = Image.createImage(this.var_48a.getClipHeight(), this.var_48a.getClipWidth());
                }

                this.var_48a = this.var_892.getGraphics();
            }

            if (this.getHeight() != Class_410.var_aa9 || this.getWidth() != Class_410.var_a97) {
                Class_410.var_aa9 = this.getHeight();
                Class_410.var_a97 = this.getWidth();
                this.sub_209(this.getWidth(), this.getHeight());
            }

            if (this.var_3a6 != null && (!Class_1164.sub_605() || !Class_1164.sub_10d()) && !this.var_6fe && var_616 == 0) {
                this.var_3a6.sub_17e(this.var_48a);
            }

            if (Class_14d3.var_3ab != 25 || this.var_8fb || Class_2b1.sub_9fc() == 0) {
                try {
                    if (Class_14d3.var_3ab == 25 && this.var_8fb && Class_2b1.sub_9fc() != 0) {
                        if (this.var_94f == null) {
                            this.var_94f = Image.createImage(this.var_48a.getClipWidth(), this.var_48a.getClipHeight());
                        }

                        this.var_1d9.sub_74(this.var_94f.getGraphics());
                    } else {
                        this.var_1d9.sub_74(this.var_48a);
                    }

                    if (Class_14d3.var_3ab == 25 && Class_2b1.sub_9fc() != 0 && var_616 == 0) {
                        this.var_2c2.sub_e8();
                    } else if (this.var_3a6 != null && this.var_3a6 == this.var_2c2 && var_616 == 0) {
                        this.var_3a6.sub_e8();
                    } else {
                        if (this.var_3a6 != null && var_616 == 0 && (!Class_1164.sub_605() || !Class_1164.sub_10d())) {
                            this.var_3a6.sub_e8();
                        }

                        if (Class_1164.sub_605() && var_616 == 0) {
                            Class_1164.sub_1ca();
                        }
                    }
                } catch (Exception var6) {
                    System.out.println(var6.getMessage());
                    System.out.println(var6);
                    var6.printStackTrace();
                } finally {
                    this.var_1d9.sub_153();
                }
            }

            if (Class_14d3.var_3ab == 25 && Class_2b1.sub_9fc() != 0) {
                this.var_48a.drawRegion(this.var_94f, 0, 0, this.var_94f.getWidth(), this.var_94f.getHeight(), 6, 0, 0, 20);
            }

            if (this.var_3a6 != null && this.var_3a6 == this.var_2c2 && !this.var_6fe && var_616 == 0) {
                this.var_3a6.sub_1ab(this.var_48a);
            } else {
                if (!Class_1164.sub_605() && Class_1164.sub_cc()) {
                    Class_1164.sub_208(this.var_48a);
                }

                if (this.var_3a6 != null && (!Class_1164.sub_605() || !Class_1164.sub_10d()) && !this.var_6fe && var_616 == 0) {
                    this.var_3a6.sub_1ab(this.var_48a);
                }

                if (Class_1164.sub_605() && var_616 == 0) {
                    Class_1164.sub_208(this.var_48a);
                }
            }

            if (this.var_6fe && !this.var_74c && var_616 == 0) {
                Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
                Class_170.sub_20d().sub_dc(Class_170.var_c1, -7);
                Class_170.sub_1b5(this.var_48a, 0, Class_410.var_aa9 - 28);
            }

            if (Class_2b1.sub_9fc() % 2 == 1 && this.var_3a6 != this.var_2c2) {
                try {
                    this.var_48a.drawRegion(this.var_892, 0, 0, this.var_892.getWidth(), this.var_892.getHeight(), 5, 0, 0, 20);
                } catch (Exception var5) {
                }
            }

            this.var_974 = false;
        }
    }

    public static void sub_155() {
        KORa.var_230.sub_e4();
        KORa.var_230.flushGraphics();
    }

    public final void run() {
        while (this.var_132) {
            try {
                this.var_25a.sub_1a();
                if (this.var_74c && !Class_1164.sub_605()) {
                    Class_1164.sub_e6(true);
                    if (!this.var_768) {
                        Class_1164.sub_48e(67);
                    } else {
                        Class_1164.sub_52d(69);
                    }

                    Class_1164.sub_616(false);
                    this.var_74c = false;
                }

                label44: {
                    Class_33f var2 = this.var_25a;
                    float var4 = (float)this.var_25a.var_48 / 1000.0F;
                    if (this.var_3a6 != null && !Class_1164.sub_605() && !this.var_6fe) {
                        if (this.var_3a6 == this.var_2c2 && Class_14d3.sub_17a() == 24 && var4 > 1.0F) {
                            this.sub_a34();
                            break label44;
                        }

                        this.var_3a6.sub_2f1(var4);
                        this.var_3a6.sub_2c2();
                    }

                    Class_1164.sub_29b(var4);
                    if (this.var_6a6) {
                        this.sub_4bf();
                    }
                }

                if (!this.var_466) {
                    this.sub_e4();
                    this.flushGraphics();
                }

                this.var_466 = false;
                Thread.sleep(1L);
                Thread.yield();
            } catch (Exception var3) {
                var3.printStackTrace();
            }
        }

        this.var_132 = false;
        KORa.sub_a1();
    }

    public final void sub_1b2(int var1, int var2) {
        if (Class_2b1.sub_9fc() % 2 == 1 && this.var_3a6 != this.var_2c2) {
            Class_410.sub_234(var2, var1);
            this.sub_209(var2, var1);
        } else {
            Class_410.sub_234(var1, var2);
            this.sub_209(var1, var2);
        }
    }

    private void sub_209(int var1, int var2) {
        this.var_1d9.sub_5a(var1, var2, 90.0F);
    }

    public final void sub_236() {
        try {
            KORa.var_339.getAppProperty("Key");
        } catch (Exception var4) {
        }

        this.var_132 = true;
        Class_410.sub_63(this);
        this.var_1d9 = new Class_994();
        Class_410.var_ab4 = (Integer)Graphics3D.getProperties().get("numTextureUnits");
        this.setFullScreenMode(true);
        this.var_48a = this.getGraphics();
        this.var_25a = new Class_33f();
        this.sub_ae9(this.var_48a.getClipWidth(), this.var_48a.getClipHeight());
        Class_14e6 var1 = this;

        try {
            var1.var_2e5 = new Class_6af(var1);
            var1.var_3a6 = var1.var_2e5;
            var1.sub_209(Class_410.var_a97, Class_410.var_aa9);
            var1.var_4a3 = new Class_15e0(var1, "/campaign/campaign");
            var_8c7 = false;
            if (!Class_2b1.sub_cde()) {
                Class_1164.sub_52d(0);
                Class_1164.sub_52d(1);
                Class_1164.sub_e6(true);
                ((Class_6af)var1.var_2e5).sub_5af();
            }
        } catch (Exception var3) {
            var3.printStackTrace();
        }

        this.var_406 = new Thread(this);
        this.var_406.start();
    }

    public final void sub_285() {
        byte var1 = -1;
        if (System.getProperty("wireless.messaging.sms.smsc").startsWith("+420")) {
            var1 = 0;
        } else if (System.getProperty("wireless.messaging.sms.smsc").startsWith("+421")) {
            var1 = 1;
        } else if (System.getProperty("wireless.messaging.sms.smsc").startsWith("+48")) {
            var1 = 2;
        }

        if (var1 >= 0) {
            this.var_3a6 = this.var_2e5;
            this.var_7e0 = Class_410.var_b1c[var1][1];
            this.var_786 = Class_410.var_b1c[var1][2];
            int var2 = KORa.var_38f.nextInt();
            int var3 = KORa.var_38f.nextInt();
            int var4 = KORa.var_38f.nextInt();
            if (var2 < 0) {
                var2 = -var2;
            }

            if (var3 < 0) {
                var3 = -var3;
            }

            if (var4 < 0) {
                var4 = -var4;
            }

            this.var_836 = var2 + "" + var3 + "" + var4;
            this.var_786 = this.var_786 + " " + this.var_836;
            Class_1164.sub_4e1(Class_410.var_b1c[var1][0]);
            this.var_6fe = true;
            this.var_74c = true;
        } else {
            this.var_3a6 = this.var_2e5;
            Class_1164.sub_e6(true);
            Class_1164.sub_48e(66);
            ((Class_6af)this.var_2e5).sub_574();
        }
    }

    public final void sub_29a() {
        Class_1164.sub_e6(false);
        ((Class_6af)this.var_2e5).sub_5e4();
    }

    public final void sub_2ae() {
        this.var_6fe = true;
        this.var_74c = true;
        this.var_768 = true;
    }

    public final void sub_2dc(String var1) {
        ByteArrayOutputStream var2 = new ByteArrayOutputStream();
        DataOutputStream var3 = new DataOutputStream(var2);

        try {
            var3.writeByte(111);
            var3.writeUTF(var1);
            var3.writeUTF(System.getProperty("wireless.messaging.sms.smsc"));
            byte[] var5 = Class_1977.sub_107(Class_2b1.var_807, true, Class_e06.sub_606(var2.toByteArray()));
            var3.close();
            var2.close();
            ByteArrayInputStream var6 = new ByteArrayInputStream(var5);
            DataInputStream var7;
            if (Class_2b1.sub_dbb(var7 = new DataInputStream(var6)).compareTo("OK") != 0) {
                Class_1164.sub_52d(15);
                return;
            }

            String var8 = Class_2b1.sub_e0e(var7);
            this.var_7e0 = Class_2b1.sub_dbb(var7);
            this.var_786 = Class_2b1.sub_dbb(var7);
            this.var_836 = Class_2b1.sub_dbb(var7);
            Class_1164.sub_4e1(var8);
            if (this.var_7e0.length() <= 1) {
                this.sub_29a();
                return;
            }

            this.var_6fe = true;
            this.var_74c = true;
        } catch (Exception var4) {
            Class_1164.sub_52d(15);
            this.sub_29a();
        }
    }

    public final void sub_2fb() {
        if (this.var_4a3 != null) {
            this.var_4a3.sub_62d();
            Class_1164.sub_52d(26);
        }
    }

    protected final void keyPressed(int var1) {
        if (!this.var_64f) {
            if (!Class_1164.sub_605() && this.var_6fe) {
                if (Class_780.sub_299(var1) == -11) {
                    this.var_6fe = false;
                    this.sub_29a();
                } else {
                    if (Class_410.sub_18b(var1) == -5 || Class_410.sub_18b(var1) == -6 || Class_410.sub_1e4(var1) == 8) {
                        Class_1164.sub_e6(false);
                        if (!this.var_768) {
                            if (Class_410.sub_96(this.var_7e0, this.var_786)) {
                                Class_2b1.sub_d7e(this.var_836);
                                Class_1164.sub_52d(68);
                                this.sub_2ae();
                                return;
                            }

                            Class_1164.sub_52d(72);
                            this.var_6fe = false;
                            ((Class_6af)this.var_2e5).sub_5e4();
                            return;
                        }

                        this.var_6fe = false;
                        this.sub_29a();
                        if (Class_2b1.sub_e8b()) {
                            this.sub_9ff();
                            this.var_4a3.sub_18b();
                            ((Class_6af)this.var_2e5).sub_7b1();
                        }
                    }
                }
            } else if (Class_1164.sub_605()) {
                Class_1164.sub_65d(var1);
            } else {
                if (this.var_3a6 != null) {
                    this.var_3a6.sub_1ef(var1);
                }
            }
        }
    }

    protected final void keyReleased(int var1) {
        if (Class_1164.sub_605()) {
            Class_1164.sub_68d(var1);
        } else {
            if (this.var_3a6 != null) {
                this.var_3a6.sub_314(var1);
            }
        }
    }

    public final void sub_339() {
        this.var_132 = false;
    }

    public final void sub_385() {
        this.var_2e5.sub_3d7();
        this.var_466 = true;
        this.var_4a3.sub_28b();
        this.var_3a6 = this.var_4a3;
        this.var_25a.sub_1a();
    }

    public final void sub_3c6() {
        this.var_2e5.sub_3d7();
        this.var_466 = true;
        this.var_4a3.sub_16();
        this.var_8b2 = new Class_9a6(this, "/campaign/deluxe");
        this.var_8b2.sub_28b();
        this.var_3a6 = this.var_8b2;
        this.var_25a.sub_1a();
        var_8c7 = true;
    }

    public final void sub_462() {
        this.var_8b2.sub_16();
        this.var_8b2.sub_419();
        this.var_8b2 = null;
        var_8c7 = false;
        System.gc();
        this.var_4a3.sub_151();
        this.var_3a6 = this.var_2e5;
    }

    public final void sub_4bf() {
        try {
            if (!this.var_53e) {
                if (this.var_3a6 == this.var_4a3 && !Class_2b1.sub_161()) {
                    Class_1164.sub_52d(33);
                    Class_1164.sub_52d(63);
                    Class_1164.sub_52d(41);
                    Class_1164.sub_52d(Class_2b1.sub_9b3() < 3 ? 34 : 35);
                    Class_1164.sub_52d(36);
                    Class_1164.sub_52d(37);
                    if (Class_2b1.sub_9b3() < 2) {
                        Class_1164.sub_52d(46);
                    }

                    Class_1164.sub_52d(38);
                    this.var_6a6 = true;
                    Class_2b1.sub_201();
                    return;
                }

                if (this.var_6a6) {
                    if (Class_1164.sub_24c() > 0) {
                        return;
                    }

                    this.var_6a6 = false;
                }

                sub_155();
            }

            this.var_59f = 0;
            this.var_3a6 = null;

            try {
                Thread.sleep(100L);
            } catch (Exception var2) {
            }

            this.var_2e5.sub_3d7();
            this.var_466 = true;
            if (!this.var_53e) {
                Class_1164.sub_230();
                this.var_4a3.sub_16();
                if (this.var_8b2 != null) {
                    this.var_8b2.sub_16();
                }

                this.var_2e5.sub_419();
                this.var_2e5 = null;
                if (!Class_2b1.var_610) {
                    System.gc();
                }

                this.var_2e5 = new Class_780(this);
            }

            if (Class_14d3.var_685 == 0) {
                this.var_2c2 = new Class_148b(this);
            } else if (Class_14d3.var_685 == 1) {
                this.var_2c2 = new Class_14d3(this);
            } else if (Class_14d3.var_685 == 2) {
                this.var_2c2 = new Class_19b4(this);
            } else if (Class_14d3.var_685 == 3) {
                this.var_2c2 = new Class_c7f(this);
            } else if (Class_14d3.var_685 == 4) {
                this.var_2c2 = new Class_93(this);
            } else if (Class_14d3.var_685 == 5) {
                this.var_2c2 = new Class_a94(this);
            } else if (Class_14d3.var_685 == 6) {
                this.var_2c2 = new Class_da5(this);
            }

            this.var_2c2.sub_3b6();
            this.var_466 = false;
            this.var_25a.sub_1a();
            this.var_3a6 = this.var_2c2;
            this.sub_209(Class_410.var_a97, Class_410.var_aa9);
        } catch (Exception var3) {
            var3.printStackTrace();
        }
    }

    public static void sub_512() {
        Class_1164.sub_5a6();
        Class_1164.sub_e6(true);
    }

    public final void sub_549() {
        ((Class_6af)this.var_2e5).sub_656();
        Class_1164.sub_52d(4);
        ((Class_6af)this.var_2e5).sub_622();
    }

    public final void sub_581() {
        Class_1164.sub_52d(45);
        ((Class_6af)this.var_2e5).sub_633();
    }

    public final void sub_5a2() {
        this.sub_618();
    }

    public final void sub_5d2() {
        Class_1164.sub_52d(45);
        ((Class_6af)this.var_2e5).sub_633();
    }

    public final void sub_618() {
        Class_1164.sub_52d(10);
        Class_1164.sub_e6(false);
        if (!Class_2b1.sub_cde()) {
            Class_2b1.sub_c9e(true);
            Class_2b1.sub_279();
            this.sub_9ff();
        }
    }

    public final void sub_65a() {
        Class_1164.sub_52d(9);
        this.sub_618();
    }

    public final void sub_665() {
        this.var_2e5.sub_2c2();
        this.var_2e5.sub_3d7();
        this.var_3a6 = this.var_2c2;
        this.var_3a6.sub_28b();
    }

    public final void sub_687() {
        try {
            this.var_64f = true;
            if (this.var_59f == 1) {
                ((Class_a89)this.var_2c2).sub_61();
            } else if (this.var_59f == 0 || this.var_59f == 2 || this.var_59f == 3) {
                this.var_53e = true;
                this.sub_73d();
                if (this.var_59f == 0) {
                    this.sub_4bf();
                } else if (this.var_59f == 2) {
                    this.sub_897();
                } else if (this.var_59f == 3) {
                    this.sub_916();
                }

                this.var_53e = false;
            }

            this.var_64f = false;
        } catch (Exception var2) {
            var2.printStackTrace();
        }
    }

    public final void sub_696() {
        this.var_64f = true;
        this.var_53e = true;
        this.var_3a6 = null;

        try {
            Thread.sleep(100L);
        } catch (Exception var1) {
        }

        ((Class_780)this.var_2e5).sub_369(null);
        ((Class_a89)this.var_2c2).sub_cf();
        if (!Class_2b1.var_610) {
            System.gc();
        }

        this.var_25a.sub_1a();
        this.var_3a6 = this.var_2c2;
        this.var_64f = false;
    }

    public final void sub_6e1() {
        this.var_5c4 = true;
        this.sub_73d();
        this.var_5c4 = false;
    }

    public final void sub_73d() {
        Class_14d3.var_3ab = 21;
        this.var_64f = true;
        if (this.var_59f == 1) {
            this.sub_765();
        } else {
            this.var_3a6 = null;

            try {
                Thread.sleep(100L);
            } catch (Exception var2) {
            }

            ((Class_780)this.var_2e5).sub_369(null);
            int var1 = 0;
            if (!this.var_53e && !this.var_5c4) {
                if (this.var_59f == 0) {
                    if (var_8c7) {
                        var1 = this.var_8b2.sub_568(this.var_2c2);
                    } else {
                        var1 = this.var_4a3.sub_568(this.var_2c2);
                    }
                } else if (this.var_59f == 3) {
                    Class_16a1.var_219.sub_6e2(this.var_2c2);
                }
            }

            this.var_2c2.sub_40a();
            if (!this.var_53e) {
                this.var_2e5.sub_419();
                this.var_2e5 = null;
                System.gc();
                if (var_8c7 && this.var_59f == 0) {
                    this.var_8b2.sub_151();
                } else {
                    this.var_4a3.sub_151();
                }

                this.var_2e5 = new Class_6af(this);
                if (this.var_59f == 0) {
                    if (!var_8c7) {
                        ((Class_6af)this.var_2e5).sub_463();
                    }

                    if (var1 != 0) {
                        if (var1 > 0) {
                            Class_1164.sub_52d(var1);
                        } else if (var1 == -1) {
                            Transform var3;
                            (var3 = new Transform()).setIdentity();
                            var3.postTranslate(0.0F, -0.55F, -2.0F);
                            var3.postRotate(180.0F, 0.0F, 1.0F, 0.0F);
                            var3.postRotate(90.0F, 1.0F, 0.0F, 0.0F);
                            var3.postRotate(300.0F, 0.0F, 0.0F, 1.0F);
                            Class_1164.sub_2f9(47, Class_6af.var_ee9.sub_b2(0, 0.0F), var3);
                            Class_1164.sub_2f9(48, Class_6af.var_ee9.sub_b2(0, 0.0F), var3);
                        } else if (var1 == -2) {
                            Transform var4;
                            (var4 = new Transform()).setIdentity();
                            var4.postTranslate(0.0F, -0.55F, -1.8F);
                            var4.postRotate(180.0F, 0.0F, 1.0F, 0.0F);
                            var4.postRotate(90.0F, 1.0F, 0.0F, 0.0F);
                            var4.postRotate(235.0F, 0.0F, 0.0F, 1.0F);
                            var4.postScale(0.8F, 1.0F, 1.0F);
                            Class_1164.sub_2f9(39, Class_6af.var_ee9.sub_b2(2, 0.0F), var4);
                            Class_1164.sub_2f9(42, Class_6af.var_ee9.sub_b2(2, 0.0F), var4);
                        } else if (var1 == -3) {
                            Transform var5;
                            (var5 = new Transform()).setIdentity();
                            var5.postTranslate(0.0F, -0.55F, -1.9F);
                            var5.postRotate(180.0F, 0.0F, 1.0F, 0.0F);
                            var5.postRotate(90.0F, 1.0F, 0.0F, 0.0F);
                            var5.postRotate(125.0F, 0.0F, 0.0F, 1.0F);
                            Class_1164.sub_2f9(43, Class_6af.var_ee9.sub_b2(3, 0.0F), var5);
                        } else if (var1 == -4) {
                            Transform var6;
                            (var6 = new Transform()).setIdentity();
                            var6.postTranslate(0.0F, -0.55F, -1.9F);
                            var6.postRotate(180.0F, 0.0F, 1.0F, 0.0F);
                            var6.postRotate(90.0F, 1.0F, 0.0F, 0.0F);
                            var6.postRotate(125.0F, 0.0F, 0.0F, 1.0F);
                            Class_1164.sub_2f9(73, Class_6af.var_ee9.sub_b2(5, 0.0F), var6);
                        } else if (var1 == -5) {
                            Transform var7;
                            (var7 = new Transform()).setIdentity();
                            var7.postTranslate(0.0F, -0.55F, -1.9F);
                            var7.postRotate(180.0F, 0.0F, 1.0F, 0.0F);
                            var7.postRotate(90.0F, 1.0F, 0.0F, 0.0F);
                            var7.postRotate(125.0F, 0.0F, 0.0F, 1.0F);
                            Class_1164.sub_2f9(74, Class_6af.var_ee9.sub_b2(6, 0.0F), var7);
                        }

                        sub_155();
                    }

                    if (var_8c7) {
                        this.var_3a6 = this.var_8b2;
                    } else {
                        this.var_3a6 = this.var_4a3;
                    }
                } else {
                    if (this.var_59f == 3) {
                        ((Class_6af)this.var_2e5).sub_312();
                    }

                    this.var_3a6 = this.var_2e5;
                }
            }

            this.var_64f = false;
        }
    }

    public final void sub_765() {
        this.var_64f = true;
        this.var_3a6 = null;

        try {
            Thread.sleep(100L);
        } catch (Exception var1) {
        }

        ((Class_780)this.var_2e5).sub_369(null);
        this.var_2c2.sub_40a();
        this.var_2e5.sub_419();
        this.var_2e5 = null;
        System.gc();
        this.var_2e5 = new Class_6af(this);
        this.var_4a3.sub_151();
        this.var_3a6 = this.var_2e5;
        this.var_64f = false;
    }

    public final void sub_770() {
        ((Class_780)this.var_2e5).sub_369(null);
        ((Class_6af)this.var_2e5).sub_132();
        this.var_3a6 = this.var_2e5;
        this.var_2c2.sub_40a();
        System.gc();
    }

    public final void sub_7c7() {
        this.var_3a6.sub_3d7();
        this.var_8fb = true;
        if (Class_2b1.sub_9fc() == 0) {
            ((Class_780)this.var_2e5).sub_369(this.var_2c2);
        } else {
            ((Class_780)this.var_2e5).sub_369(null);
        }

        this.var_3a6 = this.var_2e5;
        this.var_3a6.sub_28b();
    }

    public final void sub_81e() {
        this.var_3a6.sub_2c2();
        this.var_3a6.sub_3d7();
        this.var_3a6 = this.var_2e5;
        this.var_3a6.sub_28b();
    }

    public final Class_15e0 sub_86e() {
        return (Class_15e0)(var_8c7 ? this.var_8b2 : this.var_4a3);
    }

    public final void sub_897() {
        this.var_59f = 2;
        this.var_3a6 = null;

        try {
            Thread.sleep(100L);
        } catch (Exception var1) {
        }

        this.var_2e5.sub_3d7();
        this.var_466 = true;
        if (!this.var_53e) {
            this.var_4a3.sub_16();
            this.var_2e5.sub_419();
            this.var_2e5 = null;
            if (!Class_2b1.var_610) {
                System.gc();
            }

            this.var_2e5 = new Class_780(this);
        }

        this.var_2c2 = new Class_fda(this);
        if (this.var_53e) {
            ((Class_fda)this.var_2c2).sub_88();
        }

        this.var_2c2.sub_3b6();
        this.var_466 = false;
        this.var_25a.sub_1a();
        this.var_3a6 = this.var_2c2;
    }

    public final void sub_8d6(boolean var1) {
        this.var_59f = 1;
        this.var_3a6 = null;
        this.var_2c2 = new Class_a89(this, var1);
        this.var_2c2.sub_3b6();
        this.var_466 = false;
        this.var_25a.sub_1a();
        this.var_3a6 = this.var_2c2;
    }

    public final void sub_916() {
        this.var_59f = 3;
        this.var_3a6 = null;

        try {
            Thread.sleep(100L);
        } catch (Exception var1) {
        }

        if (!this.var_53e) {
            this.var_4a3.sub_16();
            this.var_2e5.sub_419();
            this.var_2e5 = null;
            if (!Class_2b1.var_610) {
                System.gc();
            }

            this.var_2e5 = new Class_780(this);
        }

        if (Class_16a1.var_685 == 0) {
            this.var_2c2 = new Class_16a1(this, 0);
        } else if (Class_16a1.var_685 == 1) {
            this.var_2c2 = new Class_16a1(this, 1);
        } else if (Class_16a1.var_685 == 2) {
            this.var_2c2 = new Class_164c(this);
        }

        this.var_2c2.sub_3b6();
        this.var_466 = false;
        this.var_25a.sub_1a();
        this.var_3a6 = this.var_2c2;
    }

    public final Class_172d sub_94f() {
        return this.var_2e5;
    }

    public final void sub_968() {
        try {
            Thread.sleep(100L);
        } catch (Exception var1) {
        }

        if (!this.var_53e) {
            this.var_2e5.sub_3d7();
            this.var_466 = true;
            this.var_4a3.sub_16();
            this.var_2e5.sub_419();
            this.var_2e5 = null;
            if (!Class_2b1.var_610) {
                System.gc();
            }

            this.var_2e5 = new Class_780(this);
        }

        this.var_53e = false;
    }

    public final void sub_9cb(String var1) {
        if (Class_2b1.sub_e95(var1)) {
            this.sub_9ff();
            this.var_4a3.sub_18b();
            ((Class_6af)this.var_2e5).sub_7b1();
        }
    }

    public final void sub_9ff() {
        this.var_3a6 = null;
        this.var_2e5.sub_419();
        this.var_2e5 = null;
        if (!Class_2b1.var_610) {
            System.gc();
        }

        this.var_2e5 = new Class_6af(this);
        this.var_3a6 = this.var_2e5;
    }

    protected final void pointerDragged(int var1, int var2) {
        if (Math.abs(var1 - this.var_9d0) >= 20 || Math.abs(var2 - this.var_a16) >= 20) {
            if (Class_2b1.sub_9fc() % 2 == 1 && this.var_3a6 != this.var_2c2) {
                int var3 = var1;
                var1 = var2;
                var2 = this.var_48a.getClipWidth() - var3;
            }

            if (!this.var_6fe || this.var_74c) {
                if (Class_1164.sub_605()) {
                    Class_1164.sub_6b7(var1, var2);
                } else {
                    if (this.var_3a6 != null) {
                        this.var_3a6.sub_72d(var1, var2);
                    }
                }
            }
        }
    }

    protected final void pointerPressed(int var1, int var2) {
        this.var_9d0 = var1;
        this.var_a16 = var2;
        if (Class_2b1.sub_9fc() % 2 == 1 && this.var_3a6 != this.var_2c2) {
            int var3 = var1;
            var1 = var2;
            var2 = this.var_48a.getClipWidth() - var3;
        }

        if (!this.var_6fe || this.var_74c) {
            Class_2b1.sub_4d6();
            if (!Class_1164.sub_605() && this.var_3a6 != null) {
                this.var_3a6.sub_6fa(var1, var2);
            }
        }
    }

    protected final void pointerReleased(int var1, int var2) {
        if (Class_2b1.sub_9fc() % 2 == 1 && this.var_3a6 != this.var_2c2) {
            int var3 = var1;
            var1 = var2;
            var2 = this.var_48a.getClipWidth() - var3;
        }

        if (this.var_6fe && !this.var_74c) {
            if (var1 < 50 && var2 > Class_410.var_aa9 - 50) {
                this.keyPressed(-202);
            }

            if (var1 > Class_410.var_a97 - 50 && var2 > Class_410.var_aa9 - 50) {
                this.keyPressed(-203);
            }
        } else if (Class_1164.sub_605()) {
            Class_1164.sub_715(var1, var2);
        } else {
            if (this.var_3a6 != null) {
                this.var_3a6.sub_762(var1, var2);
            }
        }
    }

    public final void sub_a34() {
        if (this.var_3a6 == this.var_2c2 && Class_14d3.sub_17a() == 24) {
            this.sub_7c7();
        }
    }

    protected final void hideNotify() {
        this.sub_a34();
    }

    public static void sub_a89() {
    }

    public final void sub_ae9(int var1, int var2) {
        var_a28++;
        if (var_a28 != 2) {
            this.sub_1b2(var1, var2);
        }
    }
}
