/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import javax.microedition.lcdui.Graphics;

public final class Class_a89
extends Class_148b {
    private boolean var_88 = true;
    private Class_1944 var_14d = null;
    private int var_18b = 0;
    private boolean var_1bb = false;
    private boolean var_206 = false;
    private boolean var_26f = false;
    private boolean var_2cd = false;
    private boolean var_349 = false;
    private volatile boolean var_371 = false;

    public Class_a89(Class_14e6 class_14e6, boolean bl) {
        super(class_14e6);
        this.var_88 = bl;
        var_843 = 1;
        var_869 = new int[1];
        var_934 = false;
    }

    public final void sub_36() {
        var_934 = false;
    }

    public final void sub_61() {
        var_3ab = (byte)14;
        this.var_2cd = true;
    }

    public final void sub_cf() {
        super.sub_40a();
        var_3ab = (byte)19;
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
        var_3ab = (byte)18;
    }

    protected final void sub_f8() {
    }

    public final void sub_111(OutputStream outputStream) {
        if (var_3ab != 18 && var_3ab != 17 && var_3ab != 14 && var_3ab < 24) {
            return;
        }
        Object object = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream((OutputStream)object);
        if (var_3ab == 18) {
            if (this.var_88) {
                dataOutputStream.writeUTF(var_775);
                dataOutputStream.writeByte(var_814);
                dataOutputStream.writeByte(var_7d6);
            }
            dataOutputStream.writeByte(var_723);
            dataOutputStream.writeUTF(this.var_526[0]);
        } else if (var_3ab == 17) {
            dataOutputStream.writeByte(-52);
            var_3ab = (byte)16;
        } else if (var_3ab == 14) {
            dataOutputStream.writeByte(-51);
            this.var_61.sub_696();
        } else if (var_3ab == 25) {
            dataOutputStream.writeByte(-50);
        } else if (var_3ab >= 24) {
            if (!this.var_359.sub_133()) {
                dataOutputStream.writeByte(-55);
                dataOutputStream.writeFloat(this.var_359.sub_164());
            } else {
                if (this.var_359.sub_1df(0).sub_9f5()) {
                    dataOutputStream.writeByte(-53);
                    dataOutputStream.writeInt(this.var_359.sub_1df(0).sub_8a7());
                } else {
                    dataOutputStream.writeByte(-54);
                }
                this.var_359.sub_1df(0).sub_a69(dataOutputStream);
            }
        }
        byte[] byArray = ((ByteArrayOutputStream)object).toByteArray();
        object = byArray;
        if (byArray == null || ((Object)object).length <= 0) {
            return;
        }
        outputStream.write(((Object)object).length % 256);
        outputStream.write(((Object)object).length / 256 % 256);
        outputStream.write((byte[])object);
        outputStream.flush();
    }

    public final int sub_16b() {
        return 1;
    }

    public final void sub_1ca(InputStream inputStream) {
        if (var_3ab != 18 && var_3ab != 16 && var_3ab < 24) {
            return;
        }
        int n = inputStream.read();
        byte[] byArray = new byte[n += 256 * inputStream.read()];
        inputStream.read(byArray);
        inputStream = new ByteArrayInputStream(byArray, 0, n);
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        if (var_3ab == 18) {
            if (this.var_88) {
                Class_a89.var_869[0] = dataInputStream.readByte();
            } else {
                var_775 = dataInputStream.readUTF();
                var_814 = dataInputStream.readByte();
                var_7d6 = dataInputStream.readByte();
                Class_a89.var_869[0] = dataInputStream.readByte();
            }
            this.var_526[1] = dataInputStream.readUTF();
            var_3ab = (byte)19;
        } else if (var_3ab == 16) {
            byte by = dataInputStream.readByte();
            if (by == -52) {
                this.var_206 = true;
            }
        } else {
            byte by = dataInputStream.readByte();
            if (by == -49) {
                this.var_349 = true;
            } else if (by == -51) {
                this.var_61.sub_696();
            } else if (by == -50) {
                this.var_26f = true;
            } else {
                this.var_26f = false;
                if (var_3ab >= 24) {
                    if (by == -55) {
                        this.var_359.sub_124(dataInputStream.readFloat() + 0.3f);
                    } else if (by == -54) {
                        if (!this.var_359.sub_133()) {
                            this.var_359.sub_124(3.0f);
                        }
                        if (!this.var_1bb) {
                            this.var_359.sub_1df(1).sub_a9d(dataInputStream);
                        }
                    } else if (by == -53) {
                        this.var_359.sub_1df(1).sub_aca(dataInputStream.readInt());
                        if (!this.var_359.sub_1df(1).sub_9f5()) {
                            this.var_359.sub_1df(1).sub_a0a();
                            this.sub_2d6(1);
                        }
                        if (!this.var_1bb) {
                            this.var_359.sub_1df(1).sub_a9d(dataInputStream);
                        }
                    }
                }
            }
        }
        ((ByteArrayInputStream)inputStream).close();
    }

    public final void sub_2f1(float f) {
        if (var_3ab < 19 && !this.var_2cd) {
            this.var_61.sub_94f().sub_2f1(f);
        }
        super.sub_2f1(f);
        if (var_3ab == 19) {
            this.var_61.sub_968();
            super.sub_3b6();
            return;
        }
        if (var_3ab == 16 && this.var_206) {
            var_3ab = (byte)24;
            this.var_206 = false;
        }
    }

    public final void sub_1ef(int n) {
        if (var_3ab == 22) {
            var_3ab = (byte)17;
            return;
        }
        if (var_3ab == 18) {
            if (Class_410.sub_18b(n) == -6) {
                this.var_61.sub_770();
                return;
            }
        } else if (var_3ab == 16) {
            if (Class_410.sub_18b(n) == -6) {
                this.var_61.sub_765();
                return;
            }
        } else {
            if (var_3ab == 24) {
                if (Class_410.sub_18b(n) == -6 || Class_410.sub_18b(n) == -7) {
                    var_3ab = (byte)25;
                    this.var_61.sub_7c7();
                    return;
                }
                this.var_359.sub_1ef(n);
                return;
            }
            if (var_3ab == 26 || var_3ab == 27) {
                if (Class_410.sub_18b(n) == -6) {
                    this.var_61.sub_687();
                    return;
                }
                if (Class_410.sub_18b(n) == -7) {
                    if (var_3ab == 26) {
                        var_3ab = (byte)27;
                        return;
                    }
                    if (var_3ab == 27) {
                        this.var_61.sub_765();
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
            return;
        }
        super.sub_e8();
    }

    public final void sub_1ab(Graphics graphics) {
        if (!(this.var_2cd || var_3ab != 18 && var_3ab != 16)) {
            graphics.setColor(0);
            graphics.fillRect(0, Class_410.var_aa9 - 25, Class_410.var_a97, 25);
            if (var_3ab == 18 && !this.var_2cd) {
                this.var_61.sub_94f().sub_1ab(graphics);
            }
        }
        super.sub_1ab(graphics);
        if (var_3ab == 18 || var_3ab == 16) {
            Class_170.sub_20d().sub_57(Class_170.var_c1, -6);
            Class_170.sub_20d().sub_dc(null, -7);
            Class_170.sub_1b5(graphics, 0, graphics.getClipHeight() - 28);
        }
        if (this.var_1bb) {
            int n = Class_410.var_d0.sub_215(this.var_526[1] + " ");
            int n2 = Class_410.var_d0.sub_277(Class_410.sub_129(118));
            Class_410.var_d0.sub_46a(graphics, this.var_526[1] + " ", (Class_410.var_a97 - n - n2) / 2, Class_410.var_aa9 / 2 - 8);
            Class_410.var_d0.sub_47f(graphics, Class_410.sub_129(118), (Class_410.var_a97 + n - n2) / 2, Class_410.var_aa9 / 2 - 8);
            return;
        }
        if (this.var_349) {
            int n = Class_410.var_d0.sub_215(this.var_526[1] + " ");
            int n3 = Class_410.var_d0.sub_277(Class_410.sub_129(140));
            Class_410.var_d0.sub_46a(graphics, this.var_526[1] + " ", (Class_410.var_a97 - n - n3) / 2, Class_410.var_aa9 / 2 - 8);
            Class_410.var_d0.sub_47f(graphics, Class_410.sub_129(140), (Class_410.var_a97 + n - n3) / 2, Class_410.var_aa9 / 2 - 8);
            return;
        }
        if (this.var_26f) {
            int n = Class_410.var_d0.sub_215(this.var_526[1] + " ");
            int n4 = Class_410.var_d0.sub_277(Class_410.sub_129(124));
            Class_410.var_d0.sub_46a(graphics, this.var_526[1] + " ", (Class_410.var_a97 - n - n4) / 2, Class_410.var_aa9 / 2 - 8);
            Class_410.var_d0.sub_47f(graphics, Class_410.sub_129(124), (Class_410.var_a97 + n - n4) / 2, Class_410.var_aa9 / 2 - 8);
        }
    }

    public final void sub_20e(int n) {
        this.var_18b = n;
    }

    public final int sub_2a4() {
        if (var_3ab == 21) {
            return 55;
        }
        if (var_3ab == 22) {
            return 62;
        }
        if (var_3ab == 16) {
            return 114;
        }
        if (var_3ab > 24) {
            return 63;
        }
        return this.var_18b;
    }

    public final void sub_40a() {
        this.var_14d.sub_de();
        System.gc();
        super.sub_40a();
    }

    protected final void sub_2bf() {
        if (Class_2b1.var_8f9.length() > 0) {
            this.var_526[0] = Class_2b1.var_8f9;
            return;
        }
        this.var_526[0] = "PLAYER" + (this.var_88 ? 1 : 2);
    }

    protected final void sub_2c9() {
        this.var_2e7 = new Class_a04(Class_670.var_15b, Class_869.sub_2a("/levels/" + this.var_2d1), var_934);
    }

    protected final void sub_2df() {
        Class_a89.sub_34b(Class_869.sub_2a("/levels/" + this.var_2d1));
    }
}

