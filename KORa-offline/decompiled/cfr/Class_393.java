/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class Class_393
extends Class_8d4 {
    private String var_2e = "";
    private long var_4f = 0L;
    private long var_6c = 0L;
    private boolean var_9e = false;
    private int var_fc = 0;
    private int var_131 = 0;
    private int var_171 = 0;
    private char[][] var_1c0 = new char[][]{{' ', '.', '@', '0', '-', '_', '+'}, {' ', '.', '@', '1', '-', '_', '+'}, {'A', 'B', 'C', '2'}, {'D', 'E', 'F', '3'}, {'G', 'H', 'I', '4'}, {'J', 'K', 'L', '5'}, {'M', 'N', 'O', '6'}, {'P', 'Q', 'R', 'S', '7'}, {'T', 'U', 'V', '8'}, {'W', 'X', 'Y', 'Z', '9'}};
    private int var_20f;
    private int var_237;
    private int var_26e;
    private int var_27d;
    private int var_299;
    private int var_2e0;
    private String var_32c;
    private static String var_35a = null;
    private String var_39d;

    public Class_393(Class_8d4 class_8d4, int n, int n2, int n3, int n4, int n5) {
        super(class_8d4, 0, 0, n3, 30);
        char[][] cArrayArray = new char[][]{{'1', '2', '3', '4', '5', '6', '7', '8', '9', '0'}, {'Q', 'W', 'E', 'R', 'T', 'Y', 'U', 'I', 'O', 'P'}, {'A', 'S', 'D', 'F', 'G', 'H', 'J', 'K', 'L'}, {'Z', 'X', 'C', 'V', 'B', 'N', 'M', '_'}, {'.', '@', ' ', ' ', ' ', ' ', '-', '+'}};
        this.var_20f = 0;
        this.var_237 = 0;
        this.var_26e = 0;
        this.var_27d = 250;
        this.var_299 = -1;
        this.var_2e0 = 0;
        this.var_32c = "";
        this.var_39d = "";
        this.var_2e0 = Class_410.var_a97;
        this.var_299 = n5;
        this.var_39d = Class_410.var_d0.sub_329(Class_410.sub_129(this.var_299));
        this.var_293 = Class_410.var_a97 - (Class_410.var_f7.sub_277(Class_410.sub_129(this.var_299)) + 20);
        this.sub_20f(true);
    }

    public static void sub_52(String string) {
        var_35a = string;
    }

    public final void sub_109(Graphics graphics, int n, int n2) {
        int n3;
        int n4;
        if (this.sub_1c9() && var_35a != null) {
            this.sub_225(var_35a);
            var_35a = null;
        }
        int n5 = this.var_185 + n2;
        int n6 = (Class_410.var_a97 - this.var_293) / 2;
        Graphics graphics2 = graphics;
        Class_393 class_393 = this;
        try {
            int n7;
            if (class_393.var_2e0 != Class_410.var_a97) {
                class_393.var_293 = Class_410.var_a97 < Class_410.var_aa9 ? 200 : Class_410.var_a97 - (Class_410.var_f7.sub_277(Class_410.sub_129(class_393.var_299)) + 20);
                class_393.var_2e0 = Class_410.var_a97;
                String string = class_393.var_2e;
                class_393.var_2e = "";
                class_393.var_20f = 0;
                class_393.var_237 = 0;
                class_393.var_26e = 0;
                for (n7 = 0; n7 < string.length(); ++n7) {
                    class_393.sub_12a(string.charAt(n7));
                }
            }
            graphics2.setColor(0);
            graphics2.fillRect(n6 + 1, n5 + 1, class_393.var_293 - 2, class_393.var_2d0 - 2);
            graphics2.setColor(0x444444);
            graphics2.drawLine(n6 + 1, n5 + 1, n6 + class_393.var_293 - 2, n5 + 1);
            graphics2.drawLine(n6 + 1, n5 + 1, n6 + 1, n5 + class_393.var_2d0 - 2);
            graphics2.setColor(0xAAAAAA);
            graphics2.drawLine(n6 + 1, n5 + class_393.var_2d0 - 2, n6 + class_393.var_293 - 2, n5 + class_393.var_2d0 - 2);
            graphics2.drawLine(n6 + class_393.var_293 - 2, n5 + 2, n6 + class_393.var_293 - 2, n5 + class_393.var_2d0 - 2);
            int n8 = graphics2.getClipX();
            n7 = graphics2.getClipY();
            n4 = graphics2.getClipWidth();
            n3 = graphics2.getClipHeight();
            graphics2.setClip(n6 + 4, n5 + 2, class_393.var_293 - 7, class_393.var_2d0 - 2);
            Class_410.var_f7.sub_215(class_393.var_2e.substring(0, class_393.var_20f));
            Class_410.var_f7.sub_46a(graphics2, class_393.var_2e, n6 + 4 + class_393.var_26e, n5 + (class_393.var_2d0 - Class_410.var_f7.sub_54e()) / 2);
            if (class_393.sub_1c9() && System.currentTimeMillis() % 500L <= 250L) {
                graphics2.setColor(0xAAAAAA);
                graphics2.drawLine(n6 + 5 + class_393.var_237, n5 + (class_393.var_2d0 - Class_410.var_f7.sub_54e()) / 2, n6 + 5 + class_393.var_237, n5 + (class_393.var_2d0 + Class_410.var_f7.sub_54e() - 1) / 2);
            }
            graphics2.setClip(n8, n7, n4, n3);
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
        }
        if (this.var_9e) {
            n5 = this.var_185 + n2;
            n6 = this.var_f1 + n;
            graphics2 = graphics;
            class_393 = this;
            byte by = Class_393.sub_6b(class_393.var_fc);
            String string = "";
            for (n4 = 0; n4 < class_393.var_1c0[by].length; ++n4) {
                string = string + class_393.var_1c0[by][n4];
            }
            n4 = Class_410.var_f7.sub_215(string.substring(0, class_393.var_131));
            if (n4 > 0) {
                n4 += 2;
            }
            n3 = Class_410.var_f7.sub_2b2(class_393.var_1c0[by][class_393.var_131]);
            int n9 = n4 + n3 + Class_410.var_f7.sub_215(string.substring(class_393.var_131 + 1)) + 8;
            if (class_393.var_131 + 1 == string.length()) {
                --n9;
            }
            n = n6 + class_393.var_293 - (n9 + 5);
            graphics2.setColor(0xDDDDDD);
            graphics2.fillRect(n, n5, n9, 30);
            graphics2.setColor(0x999999);
            graphics2.drawRect(n, n5, n9, 30);
            Class_410.var_f7.sub_46a(graphics2, string.substring(0, class_393.var_131), n + 4, n5 + (30 - Class_410.var_f7.sub_54e()) / 2);
            Class_410.var_f7.sub_46a(graphics2, string.substring(class_393.var_131 + 1), n + 4 + n4 + n3, n5 + (30 - Class_410.var_f7.sub_54e()) / 2);
            graphics2.setColor(0);
            graphics2.fillRect(n + 4 + n4, n5 + 2, n3, 27);
            Class_410.var_f7.sub_46a(graphics2, class_393.var_1c0[by][class_393.var_131] + "", n + 4 + n4, n5 + (30 - Class_410.var_f7.sub_54e()) / 2);
        }
    }

    private static byte sub_6b(int n) {
        if (n >= 48 && n <= 57) {
            return (byte)(n - 48);
        }
        return -1;
    }

    private boolean sub_e5() {
        if (!this.var_9e) {
            return false;
        }
        return this.sub_12a(this.var_1c0[Class_393.sub_6b(this.var_fc)][this.var_131]);
    }

    private boolean sub_12a(char c) {
        if (this.var_2e.length() > 50) {
            return false;
        }
        this.var_2e = this.var_2e.substring(0, this.var_20f) + c + this.var_2e.substring(this.var_20f);
        if (this.var_237 + (c = (char)(Class_410.var_f7.sub_2b2(c) - 2)) < this.var_293 - 8) {
            this.var_237 += c;
        } else {
            this.var_26e -= this.var_237 + c - (this.var_293 - 8);
            this.var_237 = this.var_293 - 8;
        }
        ++this.var_20f;
        return true;
    }

    private void sub_16d() {
        if (this.var_20f > 0) {
            int n = Class_410.var_f7.sub_2b2(this.var_2e.charAt(this.var_20f - 1)) - 2;
            this.var_2e = this.var_2e.substring(0, this.var_20f - 1) + this.var_2e.substring(this.var_20f);
            if (this.var_26e + n < 0) {
                this.var_26e += n;
            } else {
                this.var_237 -= n + this.var_26e;
                this.var_26e = 0;
            }
            --this.var_20f;
        }
    }

    public final boolean sub_139(int n) {
        block21: {
            try {
                int n2;
                block22: {
                    int n3;
                    block24: {
                        int n4;
                        block30: {
                            block26: {
                                Class_393 class_393;
                                int n5;
                                block27: {
                                    block28: {
                                        block29: {
                                            block25: {
                                                block23: {
                                                    if (!this.sub_1c9()) break block21;
                                                    if (Class_170.var_149 == null) {
                                                        Class_170.sub_1c8();
                                                    }
                                                    Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
                                                    if (this.sub_23e().length() > 0) {
                                                        Class_170.sub_20d().sub_dc(Class_170.var_10c, -7);
                                                    } else {
                                                        Class_170.sub_20d().sub_dc(Class_170.var_c1, -7);
                                                    }
                                                    n2 = 0;
                                                    if (n != this.var_171) {
                                                        this.var_6c = System.currentTimeMillis();
                                                    }
                                                    if (n == Integer.MAX_VALUE) break block22;
                                                    n5 = n;
                                                    class_393 = this;
                                                    if (n5 != class_393.var_171 || System.currentTimeMillis() - class_393.var_4f >= 500L) break block23;
                                                    n3 = 0;
                                                    break block24;
                                                }
                                                n4 = 0;
                                                if (n5 < 32 || Class_410.sub_1d9(n5)) break block25;
                                                class_393.sub_12a(("" + (char)n5).toUpperCase().charAt(0));
                                                break block26;
                                            }
                                            if (Class_393.sub_6b(n5) != -1) break block27;
                                            if (n5 != 42 && Class_410.sub_18b(n5) != -7 && Class_410.sub_18b(n5) != -8) break block28;
                                            if (n5 != class_393.var_171 || System.currentTimeMillis() - class_393.var_6c < 1000L) break block29;
                                            class_393.var_2e = "";
                                            class_393.var_20f = 0;
                                            class_393.var_237 = 0;
                                            class_393.var_26e = 0;
                                            break block26;
                                        }
                                        Class_393 class_3932 = class_393;
                                        if (class_3932.var_2e.length() > 0) {
                                            n4 = 1;
                                        }
                                        class_3932 = class_393;
                                        if (class_3932.var_9e) {
                                            class_393.var_9e = false;
                                        } else {
                                            class_393.sub_16d();
                                        }
                                        break block30;
                                    }
                                    if (Class_410.sub_18b(n5) == -6 || n5 == 35) {
                                        if (class_393.var_9e) {
                                            class_393.sub_e5();
                                            class_393.var_9e = false;
                                        }
                                        n4 = 1;
                                    }
                                    break block30;
                                }
                                if (class_393.var_171 == n5) break block30;
                                if (n5 != class_393.var_fc || !class_393.var_9e) {
                                    n4 = n5;
                                    Class_393 class_3933 = class_393;
                                    class_3933.sub_e5();
                                    if (Class_393.sub_6b(n4) != -1) {
                                        class_3933.var_9e = true;
                                        class_3933.var_fc = n4;
                                        class_3933.var_131 = 0;
                                    }
                                } else {
                                    class_393.var_131 = (class_393.var_131 + 1) % class_393.var_1c0[Class_393.sub_6b(class_393.var_fc)].length;
                                }
                            }
                            n4 = 1;
                        }
                        class_393.var_4f = System.currentTimeMillis();
                        n3 = n4;
                    }
                    n2 = n3;
                }
                this.var_171 = n;
                if (this.var_9e && System.currentTimeMillis() - this.var_6c > 700L) {
                    n2 = this.sub_e5();
                    this.var_9e = false;
                }
                if (n < 0) {
                    if (Class_410.sub_1e4(n) == 1 || Class_410.sub_1e4(n) == 6) {
                        this.sub_e5();
                        this.var_9e = false;
                        this.sub_34c(false);
                        return true;
                    }
                    if (Class_410.sub_1e4(n) == 2) {
                        this.sub_16d();
                    }
                }
                return n2 != 0;
            }
            catch (Exception exception) {
                Exception exception2 = exception;
                exception.printStackTrace();
            }
        }
        return true;
    }

    public final int sub_1ec() {
        return this.var_20f;
    }

    public final void sub_225(String string) {
        this.var_2e = string;
        while (this.var_20f < this.var_2e.length()) {
            int n = Class_410.var_f7.sub_2b2(this.var_2e.charAt(this.var_20f)) - 2;
            if (this.var_237 + n < this.var_293 - 8) {
                this.var_237 += n;
            } else {
                this.var_26e -= this.var_237 + n - (this.var_293 - 8);
                this.var_237 = this.var_293 - 8;
            }
            ++this.var_20f;
        }
    }

    public final String sub_23e() {
        int n;
        for (n = 0; n < this.var_2e.length() && this.var_2e.charAt(n) == ' '; ++n) {
        }
        String string = this.var_2e.substring(n);
        return string;
    }

    public final int sub_176() {
        return 40;
    }

    public final boolean sub_28c(int n, int n2) {
        if (super.sub_28c(n, n2)) {
            ((KORa)KORa.var_339).sub_32(this.var_39d, this.sub_23e());
            return true;
        }
        return false;
    }

    public final void sub_2f0(int n, int n2) {
    }

    public final boolean sub_31d(int n, int n2) {
        return false;
    }

    public final void sub_34c(boolean bl) {
        if (!this.sub_1c9() && bl) {
            this.var_32c = this.var_2e;
        }
        super.sub_34c(bl);
    }
}

