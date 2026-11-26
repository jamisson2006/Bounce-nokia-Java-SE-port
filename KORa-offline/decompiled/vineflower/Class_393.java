import javax.microedition.lcdui.Graphics;

public final class Class_393 extends Class_8d4 {
    private String var_2e = "";
    private long var_4f = 0L;
    private long var_6c = 0L;
    private boolean var_9e = false;
    private int var_fc = 0;
    private int var_131 = 0;
    private int var_171 = 0;
    private char[][] var_1c0 = new char[][]{
        {' ', '.', '@', '0', '-', '_', '+'},
        {' ', '.', '@', '1', '-', '_', '+'},
        {'A', 'B', 'C', '2'},
        {'D', 'E', 'F', '3'},
        {'G', 'H', 'I', '4'},
        {'J', 'K', 'L', '5'},
        {'M', 'N', 'O', '6'},
        {'P', 'Q', 'R', 'S', '7'},
        {'T', 'U', 'V', '8'},
        {'W', 'X', 'Y', 'Z', '9'}
    };
    private int var_20f;
    private int var_237;
    private int var_26e;
    private int var_27d;
    private int var_299;
    private int var_2e0;
    private String var_32c;
    private static String var_35a = null;
    private String var_39d;

    public Class_393(Class_8d4 var1, int var2, int var3, int var4, int var5, int var6) {
        super(var1, 0, 0, var4, 30);
        char[][] var10000 = new char[][]{
            {'1', '2', '3', '4', '5', '6', '7', '8', '9', '0'},
            {'Q', 'W', 'E', 'R', 'T', 'Y', 'U', 'I', 'O', 'P'},
            {'A', 'S', 'D', 'F', 'G', 'H', 'J', 'K', 'L'},
            {'Z', 'X', 'C', 'V', 'B', 'N', 'M', '_'},
            {'.', '@', ' ', ' ', ' ', ' ', '-', '+'}
        };
        this.var_20f = 0;
        this.var_237 = 0;
        this.var_26e = 0;
        this.var_27d = 250;
        this.var_299 = -1;
        this.var_2e0 = 0;
        this.var_32c = "";
        this.var_39d = "";
        this.var_2e0 = Class_410.var_a97;
        this.var_299 = var6;
        this.var_39d = Class_410.var_d0.sub_329(Class_410.sub_129(this.var_299));
        this.var_293 = Class_410.var_a97 - (Class_410.var_f7.sub_277(Class_410.sub_129(this.var_299)) + 20);
        this.sub_20f(true);
    }

    public static void sub_52(String var0) {
        var_35a = var0;
    }

    public final void sub_109(Graphics var1, int var2, int var3) {
        if (this.sub_1c9() && var_35a != null) {
            this.sub_225(var_35a);
            var_35a = null;
        }

        int var10002 = (Class_410.var_a97 - this.var_293) / 2;
        int var7 = this.var_185 + var3;
        int var6 = var10002;
        Graphics var5 = var1;
        Class_393 var4 = this;

        try {
            if (var4.var_2e0 != Class_410.var_a97) {
                if (Class_410.var_a97 < Class_410.var_aa9) {
                    var4.var_293 = 200;
                } else {
                    var4.var_293 = Class_410.var_a97 - (Class_410.var_f7.sub_277(Class_410.sub_129(var4.var_299)) + 20);
                }

                var4.var_2e0 = Class_410.var_a97;
                String var8 = var4.var_2e;
                var4.var_2e = "";
                var4.var_20f = 0;
                var4.var_237 = 0;
                var4.var_26e = 0;

                for (int var9 = 0; var9 < var8.length(); var9++) {
                    var4.sub_12a(var8.charAt(var9));
                }
            }

            var5.setColor(0);
            var5.fillRect(var6 + 1, var7 + 1, var4.var_293 - 2, var4.var_2d0 - 2);
            var5.setColor(4473924);
            var5.drawLine(var6 + 1, var7 + 1, var6 + var4.var_293 - 2, var7 + 1);
            var5.drawLine(var6 + 1, var7 + 1, var6 + 1, var7 + var4.var_2d0 - 2);
            var5.setColor(11184810);
            var5.drawLine(var6 + 1, var7 + var4.var_2d0 - 2, var6 + var4.var_293 - 2, var7 + var4.var_2d0 - 2);
            var5.drawLine(var6 + var4.var_293 - 2, var7 + 2, var6 + var4.var_293 - 2, var7 + var4.var_2d0 - 2);
            int var19 = var5.getClipX();
            int var21 = var5.getClipY();
            int var10 = var5.getClipWidth();
            int var11 = var5.getClipHeight();
            var5.setClip(var6 + 4, var7 + 2, var4.var_293 - 7, var4.var_2d0 - 2);
            Class_410.var_f7.sub_215(var4.var_2e.substring(0, var4.var_20f));
            Class_410.var_f7.sub_46a(var5, var4.var_2e, var6 + 4 + var4.var_26e, var7 + (var4.var_2d0 - Class_410.var_f7.sub_54e()) / 2);
            if (var4.sub_1c9() && System.currentTimeMillis() % 500L <= 250L) {
                var5.setColor(11184810);
                var5.drawLine(
                    var6 + 5 + var4.var_237,
                    var7 + (var4.var_2d0 - Class_410.var_f7.sub_54e()) / 2,
                    var6 + 5 + var4.var_237,
                    var7 + (var4.var_2d0 + Class_410.var_f7.sub_54e() - 1) / 2
                );
            }

            var5.setClip(var19, var21, var10, var11);
        } catch (Exception var12) {
            var12.printStackTrace();
        }

        if (this.var_9e) {
            var10002 = this.var_f1 + var2;
            var7 = this.var_185 + var3;
            var6 = var10002;
            var4 = this;
            byte var20 = sub_6b(this.var_fc);
            String var22 = "";

            for (int var23 = 0; var23 < var4.var_1c0[var20].length; var23++) {
                var22 = var22 + var4.var_1c0[var20][var23];
            }

            int var24;
            if ((var24 = Class_410.var_f7.sub_215(var22.substring(0, var4.var_131))) > 0) {
                var24 += 2;
            }

            int var25 = Class_410.var_f7.sub_2b2(var4.var_1c0[var20][var4.var_131]);
            int var13 = var24 + var25 + Class_410.var_f7.sub_215(var22.substring(var4.var_131 + 1)) + 8;
            if (var4.var_131 + 1 == var22.length()) {
                var13--;
            }

            var2 = var6 + var4.var_293 - (var13 + 5);
            var1.setColor(14540253);
            var1.fillRect(var2, var7, var13, 30);
            var1.setColor(10066329);
            var1.drawRect(var2, var7, var13, 30);
            Class_410.var_f7.sub_46a(var1, var22.substring(0, var4.var_131), var2 + 4, var7 + (30 - Class_410.var_f7.sub_54e()) / 2);
            Class_410.var_f7.sub_46a(var1, var22.substring(var4.var_131 + 1), var2 + 4 + var24 + var25, var7 + (30 - Class_410.var_f7.sub_54e()) / 2);
            var1.setColor(0);
            var1.fillRect(var2 + 4 + var24, var7 + 2, var25, 27);
            Class_410.var_f7.sub_46a(var1, var4.var_1c0[var20][var4.var_131] + "", var2 + 4 + var24, var7 + (30 - Class_410.var_f7.sub_54e()) / 2);
        }
    }

    private static byte sub_6b(int var0) {
        return var0 >= 48 && var0 <= 57 ? (byte)(var0 - 48) : -1;
    }

    private boolean sub_e5() {
        return !this.var_9e ? false : this.sub_12a(this.var_1c0[sub_6b(this.var_fc)][this.var_131]);
    }

    private boolean sub_12a(char var1) {
        if (this.var_2e.length() > 50) {
            return false;
        } else {
            this.var_2e = this.var_2e.substring(0, this.var_20f) + var1 + this.var_2e.substring(this.var_20f);
            var1 = Class_410.var_f7.sub_2b2((char)var1) - 2;
            if (this.var_237 + var1 < this.var_293 - 8) {
                this.var_237 += var1;
            } else {
                this.var_26e = this.var_26e - (this.var_237 + var1 - (this.var_293 - 8));
                this.var_237 = this.var_293 - 8;
            }

            this.var_20f++;
            return true;
        }
    }

    private void sub_16d() {
        if (this.var_20f > 0) {
            int var1 = Class_410.var_f7.sub_2b2(this.var_2e.charAt(this.var_20f - 1)) - 2;
            this.var_2e = this.var_2e.substring(0, this.var_20f - 1) + this.var_2e.substring(this.var_20f);
            if (this.var_26e + var1 < 0) {
                this.var_26e += var1;
            } else {
                this.var_237 = this.var_237 - (var1 + this.var_26e);
                this.var_26e = 0;
            }

            this.var_20f--;
        }
    }

    public final boolean sub_139(int var1) {
        try {
            if (this.sub_1c9()) {
                if (Class_170.var_149 == null) {
                    Class_170.sub_1c8();
                }

                Class_170.sub_20d().sub_57(Class_170.var_b4, -6);
                if (this.sub_23e().length() > 0) {
                    Class_170.sub_20d().sub_dc(Class_170.var_10c, -7);
                } else {
                    Class_170.sub_20d().sub_dc(Class_170.var_c1, -7);
                }

                boolean var2 = false;
                if (var1 != this.var_171) {
                    this.var_6c = System.currentTimeMillis();
                }

                if (var1 != Integer.MAX_VALUE) {
                    boolean var10000;
                    if (var1 == this.var_171 && System.currentTimeMillis() - this.var_4f < 500L) {
                        var10000 = false;
                    } else {
                        boolean var4;
                        label136: {
                            var4 = false;
                            if (var1 >= 32 && !Class_410.sub_1d9(var1)) {
                                this.sub_12a(("" + (char)var1).toUpperCase().charAt(0));
                            } else if (sub_6b(var1) == -1) {
                                if (var1 != 42 && Class_410.sub_18b(var1) != -7 && Class_410.sub_18b(var1) != -8) {
                                    if (Class_410.sub_18b(var1) != -6 && var1 != 35) {
                                        break label136;
                                    }

                                    if (this.var_9e) {
                                        this.sub_e5();
                                        this.var_9e = false;
                                    }

                                    var4 = true;
                                    break label136;
                                }

                                if (var1 != this.var_171 || System.currentTimeMillis() - this.var_6c < 1000L) {
                                    if (this.var_2e.length() > 0) {
                                        var4 = true;
                                    }

                                    if (this.var_9e) {
                                        this.var_9e = false;
                                    } else {
                                        this.sub_16d();
                                    }
                                    break label136;
                                }

                                this.var_2e = "";
                                this.var_20f = 0;
                                this.var_237 = 0;
                                this.var_26e = 0;
                            } else {
                                if (this.var_171 == var1) {
                                    break label136;
                                }

                                if (var1 == this.var_fc && this.var_9e) {
                                    this.var_131 = (this.var_131 + 1) % this.var_1c0[sub_6b(this.var_fc)].length;
                                } else {
                                    this.sub_e5();
                                    if (sub_6b(var1) != -1) {
                                        this.var_9e = true;
                                        this.var_fc = var1;
                                        this.var_131 = 0;
                                    }
                                }
                            }

                            var4 = true;
                        }

                        this.var_4f = System.currentTimeMillis();
                        var10000 = var4;
                    }

                    var2 = var10000;
                }

                this.var_171 = var1;
                if (this.var_9e && System.currentTimeMillis() - this.var_6c > 700L) {
                    var2 = this.sub_e5();
                    this.var_9e = false;
                }

                if (var1 < 0) {
                    if (Class_410.sub_1e4(var1) == 1 || Class_410.sub_1e4(var1) == 6) {
                        this.sub_e5();
                        this.var_9e = false;
                        this.sub_34c(false);
                        return true;
                    }

                    if (Class_410.sub_1e4(var1) == 2) {
                        this.sub_16d();
                    }
                }

                return var2;
            }
        } catch (Exception var5) {
            var5.printStackTrace();
        }

        return true;
    }

    public final int sub_1ec() {
        return this.var_20f;
    }

    public final void sub_225(String var1) {
        for (this.var_2e = var1; this.var_20f < this.var_2e.length(); this.var_20f++) {
            int var2 = Class_410.var_f7.sub_2b2(this.var_2e.charAt(this.var_20f)) - 2;
            if (this.var_237 + var2 < this.var_293 - 8) {
                this.var_237 += var2;
            } else {
                this.var_26e = this.var_26e - (this.var_237 + var2 - (this.var_293 - 8));
                this.var_237 = this.var_293 - 8;
            }
        }
    }

    public final String sub_23e() {
        int var1 = 0;

        while (var1 < this.var_2e.length() && this.var_2e.charAt(var1) == ' ') {
            var1++;
        }

        return this.var_2e.substring(var1);
    }

    public final int sub_176() {
        return 40;
    }

    public final boolean sub_28c(int var1, int var2) {
        if (super.sub_28c(var1, var2)) {
            ((KORa)KORa.var_339).sub_32(this.var_39d, this.sub_23e());
            return true;
        } else {
            return false;
        }
    }

    public final void sub_2f0(int var1, int var2) {
    }

    public final boolean sub_31d(int var1, int var2) {
        return false;
    }

    public final void sub_34c(boolean var1) {
        if (!this.sub_1c9() && var1) {
            this.var_32c = this.var_2e;
        }

        super.sub_34c(var1);
    }
}
