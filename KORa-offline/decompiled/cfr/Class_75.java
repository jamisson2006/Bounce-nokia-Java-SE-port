/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class Class_75
extends Class_1545 {
    private byte[][][] var_57 = new byte[127][][];
    private boolean[] var_90 = null;
    private boolean[] var_bf = new boolean[127];
    private int[] var_101 = null;

    public Class_75(int n, Class_1204 class_1204) {
        super(n, Class_410.var_f7);
        int n2;
        this.var_90 = new boolean[127];
        this.var_101 = new int[127];
        Class_75 class_75 = this;
        class_75.sub_d2(Class_410.sub_129(210));
        class_75.sub_45();
        class_75.sub_45();
        class_75.var_90[class_75.var_c5] = true;
        class_75.sub_d2(Class_410.sub_129(Class_1204.var_c37 <= 0 ? 175 : 223));
        class_75.sub_45();
        if (class_1204.sub_942() == 0) {
            class_75.sub_45();
            class_75.sub_15f(Class_410.sub_129(177), false);
        } else {
            for (n2 = 0; n2 < class_1204.sub_942(); ++n2) {
                if (class_1204.sub_8d2() != n2 + 1) {
                    class_75.sub_4d(n2 + 1 + ".", class_1204.sub_7c4(n2), class_1204.sub_821(n2) + " PTS");
                    continue;
                }
                class_75.sub_82(">> " + (n2 + 1) + ".", class_1204.sub_7c4(n2), class_1204.sub_821(n2) + " PTS", " <<");
            }
        }
        if (class_1204.sub_8d2() > 3) {
            String string = Class_2b1.var_8f9;
            if (string.length() > 5) {
                string = string.substring(0, 5);
            }
            class_75.sub_82(">> " + class_1204.sub_8d2() + ".", string, class_1204.sub_8e8() + " PTS", " <<");
        }
        class_75.sub_45();
        class_75.sub_45();
        class_75.sub_45();
        class_75.sub_45();
        try {
            for (n2 = 0; n2 < class_1204.sub_951(); ++n2) {
                class_75.var_90[class_75.var_c5] = true;
                String string = class_1204.sub_a53(n2) + " PTS";
                byte[] byArray = Class_410.sub_129(n2 + 179);
                Object object = class_75;
                ((Class_75)object).var_bf[((Class_75)object).var_c5] = true;
                ((Class_75)object).var_57[((Class_75)object).var_c5] = new byte[4][];
                ((Class_75)object).var_57[((Class_75)object).var_c5][0] = byArray;
                ((Class_75)object).var_57[((Class_75)object).var_c5][2] = ((Class_75)object).var_17d.sub_365(string);
                ((Class_1545)object).sub_45();
                class_75.sub_45();
                if (Class_1204.var_c37 <= 0) {
                    if (class_1204.sub_858(n2, 0) > 0) {
                        if (class_1204.sub_9f5(n2) != 1) {
                            if (class_1204.sub_6a7(n2) < 2) {
                                class_75.var_101[class_75.var_c5] = class_1204.sub_858(n2, 0);
                            }
                            class_75.sub_4d("1.", class_1204.sub_844(n2, 0), class_1204.sub_858(n2, 0) + "");
                        }
                        if (class_1204.sub_9f5(n2) > 0) {
                            object = Class_2b1.var_8f9;
                            if (((String)object).length() > 5) {
                                object = ((String)object).substring(0, 5);
                            }
                            if (class_1204.sub_6a7(n2) < 2) {
                                class_75.var_101[class_75.var_c5] = class_1204.sub_9b3(n2);
                            }
                            class_75.sub_82(">> " + class_1204.sub_9f5(n2) + ".", (String)object, class_1204.sub_9b3(n2) + "", " <<");
                        }
                    } else {
                        class_75.sub_45();
                        class_75.sub_15f(Class_410.sub_129(177), false);
                    }
                } else {
                    for (int i = 0; i < class_1204.sub_898(n2); ++i) {
                        if (class_1204.sub_6a7(n2) < 2) {
                            class_75.var_101[class_75.var_c5] = class_1204.sub_858(n2, i);
                        }
                        if (class_1204.sub_9b3(n2) == class_1204.sub_858(n2, i) && Class_2b1.var_8f9.indexOf(class_1204.sub_844(n2, i)) == 0) {
                            class_75.sub_82(">> " + (i + 1) + ".", class_1204.sub_844(n2, i), class_1204.sub_9b3(n2) + "", " <<");
                            continue;
                        }
                        class_75.sub_4d(i + 1 + ".", class_1204.sub_844(n2, i), class_1204.sub_858(n2, i) + "");
                    }
                }
                class_75.sub_45();
                class_75.sub_45();
                class_75.sub_45();
                class_75.sub_45();
            }
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.getMessage();
            return;
        }
    }

    private void sub_4d(String string, String string2, String string3) {
        this.var_bf[this.var_c5] = true;
        this.var_57[this.var_c5] = new byte[4][];
        this.var_57[this.var_c5][0] = this.var_17d.sub_365(string);
        this.var_57[this.var_c5][1] = this.var_17d.sub_365(string2);
        this.var_57[this.var_c5][2] = this.var_17d.sub_365(string3);
        this.sub_45();
    }

    private void sub_82(String string, String string2, String string3, String string4) {
        this.var_bf[this.var_c5] = true;
        this.var_57[this.var_c5] = new byte[4][];
        this.var_57[this.var_c5][0] = this.var_17d.sub_365(string);
        this.var_57[this.var_c5][1] = this.var_17d.sub_365(string2);
        this.var_57[this.var_c5][2] = this.var_17d.sub_365(string3);
        this.var_57[this.var_c5][3] = this.var_17d.sub_365(string4);
        this.sub_45();
    }

    public final void sub_c2(Graphics graphics, int n, int n2, int n3) {
        if (this.var_90[n]) {
            graphics.setColor(0x888888);
            graphics.fillRect(n2, n3 - 1, this.var_11d, this.var_17d.sub_54e() + 2);
            graphics.setColor(0xAAAAAA);
            graphics.drawRect(n2, n3 - 1, this.var_11d, this.var_17d.sub_54e() + 2);
        }
        if (!this.var_bf[n]) {
            this.var_17d.sub_47f(graphics, this.sub_155(n), n2, n3);
            return;
        }
        if (!this.var_90[n]) {
            graphics.setColor(128 + ((n + 1) % 2 << 5), 128 + ((n + 1) % 2 << 5), 128 + ((n + 1) % 2 << 5));
            graphics.fillRect(n2, n3 - 1, this.var_11d, this.var_17d.sub_54e() + 2);
            this.var_17d.sub_47f(graphics, this.var_57[n][0], n2 + this.var_11d / 4 - this.var_17d.sub_277(this.var_57[n][0]), n3);
        } else {
            this.var_17d.sub_47f(graphics, this.var_57[n][0], n2, n3);
        }
        this.var_17d.sub_47f(graphics, this.var_57[n][1], n2 + 1 * this.var_11d / 4 + 7, n3);
        if (this.var_101[n] == 0) {
            this.var_17d.sub_47f(graphics, this.var_57[n][2], n2 + 7 * this.var_11d / 8 - this.var_17d.sub_277(this.var_57[n][2]), n3);
        } else {
            this.var_17d.sub_668(graphics, this.var_101[n], n2 + 7 * this.var_11d / 8 - this.var_17d.sub_6fe(this.var_101[n]), n3);
        }
        if (this.var_57[n].length > 3) {
            this.var_17d.sub_47f(graphics, this.var_57[n][3], n2 + 7 * this.var_11d / 8, n3);
        }
    }
}

