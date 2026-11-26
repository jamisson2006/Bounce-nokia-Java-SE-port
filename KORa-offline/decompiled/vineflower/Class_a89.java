import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import javax.microedition.lcdui.Graphics;

public final class Class_a89 extends Class_148b {
    private boolean var_88 = true;
    private Class_1944 var_14d = null;
    private int var_18b = 0;
    private boolean var_1bb = false;
    private boolean var_206 = false;
    private boolean var_26f = false;
    private boolean var_2cd = false;
    private boolean var_349 = false;
    private volatile boolean var_371 = false;

    public Class_a89(Class_14e6 var1, boolean var2) {
        super(var1);
        this.var_88 = var2;
        var_843 = 1;
        var_869 = new int[1];
        var_934 = false;
    }

    public final void sub_36() {
        var_934 = false;
    }

    public final void sub_61() {
        var_3ab = 14;
        this.var_2cd = true;
    }

    public final void sub_cf() {
        super.sub_40a();
        var_3ab = 19;
    }

    public final void sub_42d() {
        super.sub_42d();
        if (!this.var_88) {
            this.var_259[0] = 1;
            this.var_508[0] = 1;
            this.var_259[1] = 0;
            this.var_508[1] = 0;
        }
    }

    public final void sub_3b6() {
        this.var_14d = new Class_1944(this, this.var_88);
        var_3ab = 18;
    }

    protected final void sub_f8() {
    }

    public final void sub_111(OutputStream var1) {
        if (var_3ab == 18 || var_3ab == 17 || var_3ab == 14 || var_3ab >= 24) {
            ByteArrayOutputStream var2 = new ByteArrayOutputStream();
            DataOutputStream var3 = new DataOutputStream(var2);
            if (var_3ab == 18) {
                if (this.var_88) {
                    var3.writeUTF(var_775);
                    var3.writeByte(var_814);
                    var3.writeByte(var_7d6);
                }

                var3.writeByte(var_723);
                var3.writeUTF(this.var_526[0]);
            } else if (var_3ab == 17) {
                var3.writeByte(-52);
                var_3ab = 16;
            } else if (var_3ab == 14) {
                var3.writeByte(-51);
                this.var_61.sub_696();
            } else if (var_3ab == 25) {
                var3.writeByte(-50);
            } else if (var_3ab >= 24) {
                if (!this.var_359.sub_133()) {
                    var3.writeByte(-55);
                    var3.writeFloat(this.var_359.sub_164());
                } else {
                    if (this.var_359.sub_1df(0).sub_9f5()) {
                        var3.writeByte(-53);
                        var3.writeInt(this.var_359.sub_1df(0).sub_8a7());
                    } else {
                        var3.writeByte(-54);
                    }

                    this.var_359.sub_1df(0).sub_a69(var3);
                }
            }

            byte[] var4;
            if ((var4 = var2.toByteArray()) != null && var4.length > 0) {
                var1.write(var4.length % 256);
                var1.write(var4.length / 256 % 256);
                var1.write(var4);
                var1.flush();
            }
        }
    }

    public final int sub_16b() {
        return 1;
    }

    public final void sub_1ca(InputStream var1) {
        if (var_3ab == 18 || var_3ab == 16 || var_3ab >= 24) {
            int var2;
            byte[] var3 = new byte[var2 = var1.read() + 256 * var1.read()];
            var1.read(var3);
            ByteArrayInputStream var4 = new ByteArrayInputStream(var3, 0, var2);
            DataInputStream var5 = new DataInputStream(var4);
            if (var_3ab == 18) {
                if (this.var_88) {
                    var_869[0] = var5.readByte();
                } else {
                    var_775 = var5.readUTF();
                    var_814 = var5.readByte();
                    var_7d6 = var5.readByte();
                    var_869[0] = var5.readByte();
                }

                this.var_526[1] = var5.readUTF();
                var_3ab = 19;
            } else if (var_3ab == 16) {
                if (var5.readByte() == -52) {
                    this.var_206 = true;
                }
            } else {
                byte var6;
                if ((var6 = var5.readByte()) == -49) {
                    this.var_349 = true;
                } else if (var6 == -51) {
                    this.var_61.sub_696();
                } else if (var6 == -50) {
                    this.var_26f = true;
                } else {
                    this.var_26f = false;
                    if (var_3ab >= 24) {
                        if (var6 == -55) {
                            this.var_359.sub_124(var5.readFloat() + 0.3F);
                        } else if (var6 == -54) {
                            if (!this.var_359.sub_133()) {
                                this.var_359.sub_124(3.0F);
                            }

                            if (!this.var_1bb) {
                                this.var_359.sub_1df(1).sub_a9d(var5);
                            }
                        } else if (var6 == -53) {
                            this.var_359.sub_1df(1).sub_aca(var5.readInt());
                            if (!this.var_359.sub_1df(1).sub_9f5()) {
                                this.var_359.sub_1df(1).sub_a0a();
                                this.sub_2d6(1);
                            }

                            if (!this.var_1bb) {
                                this.var_359.sub_1df(1).sub_a9d(var5);
                            }
                        }
                    }
                }
            }

            var4.close();
        }
    }

    public final void sub_2f1(float var1) {
        if (var_3ab < 19 && !this.var_2cd) {
            this.var_61.sub_94f().sub_2f1(var1);
        }

        super.sub_2f1(var1);
        if (var_3ab == 19) {
            this.var_61.sub_968();
            super.sub_3b6();
        } else {
            if (var_3ab == 16 && this.var_206) {
                var_3ab = 24;
                this.var_206 = false;
            }
        }
    }

    public final void sub_1ef(int var1) {
        if (var_3ab == 22) {
            var_3ab = 17;
        } else {
            if (var_3ab == 18) {
                if (Class_410.sub_18b(var1) == -6) {
                    this.var_61.sub_770();
                    return;
                }
            } else if (var_3ab == 16) {
                if (Class_410.sub_18b(var1) == -6) {
                    this.var_61.sub_765();
                    return;
                }
            } else {
                if (var_3ab == 24) {
                    if (Class_410.sub_18b(var1) != -6 && Class_410.sub_18b(var1) != -7) {
                        this.var_359.sub_1ef(var1);
                        return;
                    }

                    var_3ab = 25;
                    this.var_61.sub_7c7();
                    return;
                }

                if (var_3ab == 26 || var_3ab == 27) {
                    if (Class_410.sub_18b(var1) == -6) {
                        this.var_61.sub_687();
                        return;
                    }

                    if (Class_410.sub_18b(var1) == -7) {
                        if (var_3ab == 26) {
                            var_3ab = 27;
                            return;
                        }

                        if (var_3ab == 27) {
                            this.var_61.sub_765();
                        }
                    }
                }
            }
        }
    }

    public final void sub_1f8() {
        this.var_1bb = true;
    }

    public final void sub_e8() {
        if (var_3ab < 19 && !this.var_2cd) {
            this.var_61.sub_94f().sub_e8();
        } else {
            super.sub_e8();
        }
    }

    public final void sub_1ab(Graphics var1) {
        if (!this.var_2cd && (var_3ab == 18 || var_3ab == 16)) {
            var1.setColor(0);
            var1.fillRect(0, Class_410.var_aa9 - 25, Class_410.var_a97, 25);
            if (var_3ab == 18 && !this.var_2cd) {
                this.var_61.sub_94f().sub_1ab(var1);
            }
        }

        super.sub_1ab(var1);
        if (var_3ab == 18 || var_3ab == 16) {
            Class_170.sub_20d().sub_57(Class_170.var_c1, -6);
            Class_170.sub_20d().sub_dc(null, -7);
            Class_170.sub_1b5(var1, 0, var1.getClipHeight() - 28);
        }

        if (this.var_1bb) {
            int var5 = Class_410.var_d0.sub_215(this.var_526[1] + " ");
            int var7 = Class_410.var_d0.sub_277(Class_410.sub_129(118));
            Class_410.var_d0.sub_46a(var1, this.var_526[1] + " ", (Class_410.var_a97 - var5 - var7) / 2, Class_410.var_aa9 / 2 - 8);
            Class_410.var_d0.sub_47f(var1, Class_410.sub_129(118), (Class_410.var_a97 + var5 - var7) / 2, Class_410.var_aa9 / 2 - 8);
        } else if (this.var_349) {
            int var4 = Class_410.var_d0.sub_215(this.var_526[1] + " ");
            int var6 = Class_410.var_d0.sub_277(Class_410.sub_129(140));
            Class_410.var_d0.sub_46a(var1, this.var_526[1] + " ", (Class_410.var_a97 - var4 - var6) / 2, Class_410.var_aa9 / 2 - 8);
            Class_410.var_d0.sub_47f(var1, Class_410.sub_129(140), (Class_410.var_a97 + var4 - var6) / 2, Class_410.var_aa9 / 2 - 8);
        } else {
            if (this.var_26f) {
                int var2 = Class_410.var_d0.sub_215(this.var_526[1] + " ");
                int var3 = Class_410.var_d0.sub_277(Class_410.sub_129(124));
                Class_410.var_d0.sub_46a(var1, this.var_526[1] + " ", (Class_410.var_a97 - var2 - var3) / 2, Class_410.var_aa9 / 2 - 8);
                Class_410.var_d0.sub_47f(var1, Class_410.sub_129(124), (Class_410.var_a97 + var2 - var3) / 2, Class_410.var_aa9 / 2 - 8);
            }
        }
    }

    public final void sub_20e(int var1) {
        this.var_18b = var1;
    }

    public final int sub_2a4() {
        if (var_3ab == 21) {
            return 55;
        } else if (var_3ab == 22) {
            return 62;
        } else if (var_3ab == 16) {
            return 114;
        } else {
            return var_3ab > 24 ? 63 : this.var_18b;
        }
    }

    public final void sub_40a() {
        this.var_14d.sub_de();
        System.gc();
        super.sub_40a();
    }

    protected final void sub_2bf() {
        if (Class_2b1.var_8f9.length() > 0) {
            this.var_526[0] = Class_2b1.var_8f9;
        } else {
            this.var_526[0] = "PLAYER" + (this.var_88 ? 1 : 2);
        }
    }

    protected final void sub_2c9() {
        this.var_2e7 = new Class_a04(Class_670.var_15b, Class_869.sub_2a("/levels/" + this.var_2d1), var_934);
    }

    protected final void sub_2df() {
        sub_34b(Class_869.sub_2a("/levels/" + this.var_2d1));
    }
}
