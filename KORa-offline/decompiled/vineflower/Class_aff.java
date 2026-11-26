import javax.microedition.media.Manager;
import javax.microedition.media.MediaException;
import javax.microedition.media.Player;
import javax.microedition.media.control.VolumeControl;

public class Class_aff extends Class_15ea {
    protected String var_40 = null;
    protected static int var_83 = -1;
    protected boolean var_b6 = false;
    private static Class var_ff;

    public final Player sub_45(String var1) {
        Player var2;
        if ((var2 = (Player)this.var_150.get(var1)) == null) {
            try {
                this.var_174[this.var_1ae] = (var_ff == null ? (var_ff = sub_1c0("Class_15ea")) : var_ff).getResourceAsStream(var1);
                if (var1.endsWith("amr")) {
                    var2 = Manager.createPlayer(this.var_174[this.var_1ae], "audio/amr");
                } else if (var1.endsWith("mid")) {
                    var2 = Manager.createPlayer(this.var_174[this.var_1ae], "audio/midi");
                } else if (var1.endsWith("wav")) {
                    var2 = Manager.createPlayer(this.var_174[this.var_1ae], "audio/x-wav");
                }

                var2.addPlayerListener(this);
                this.var_150.put(var1, var2);
                this.var_1ae++;
                var2.setLoopCount(1);
                var2.getDuration();
            } catch (Exception var4) {
                System.out.println(var4.toString());
                var2 = null;
            }
        }

        return var2;
    }

    public boolean sub_a6(String var1, int var2) {
        long var3;
        if ((var3 = Math.abs(System.currentTimeMillis() - this.var_25c)) >= 500L && (var3 >= 1500L || sub_102() != 4) && var1.compareTo(this.var_2c9) != 0) {
            Player var7 = var_29b;
            if (var_29b != null) {
                this.var_40 = var1;
                var_83 = var2;

                try {
                    var7.stop();
                } catch (MediaException var5) {
                }

                return false;
            } else if ((var_29b = this.sub_45(var1)) == null) {
                return false;
            } else {
                try {
                    var_29b.realize();
                    var_29b.prefetch();
                    var_29b.setMediaTime(0L);
                    this.sub_55();
                    this.var_25c = System.currentTimeMillis();
                    var_29b.start();
                    var_334 = var2;
                    this.var_b6 = false;
                } catch (Exception var6) {
                }

                this.var_2c9 = var1;
                return true;
            }
        } else {
            return false;
        }
    }

    public final void sub_129() {
        this.var_b6 = true;
        if (var_29b != null) {
            try {
                var_29b.stop();
            } catch (MediaException var1) {
            }
        }

        this.var_2c9 = "";
        var_29b = null;
        var_334 = -1;
        this.var_2d3 = -1;
    }

    public void playerUpdate(Player var1, String var2, Object var3) {
        if (!this.var_b6) {
            try {
                if (var2.equals("stopped")) {
                    var_29b = null;
                    this.var_2c9 = "";
                    this.sub_a6(this.var_40, var_83);
                } else if (var2.equals("endOfMedia")) {
                    var_29b = null;
                    this.var_2c9 = "";
                    Class_48a.sub_22e();
                } else {
                    if (!var2.equals("stopped") && !var2.equals("stoppedAtTime") && !var2.equals("error")) {
                        if (var2.equals("deviceUnavailable")) {
                            var1.stop();
                            return;
                        }

                        if (var2.equals("deviceAvailable")) {
                            var1.start();
                        }
                    }

                    return;
                }
            } catch (Exception var4) {
            }
        }
    }

    public final void sub_144() {
        this.sub_55();
    }

    public final void sub_158() {
        this.sub_171();
    }

    public final void sub_171() {
        VolumeControl var1;
        if (var_29b != null && var_29b.getState() == 400 && (var1 = (VolumeControl)var_29b.getControl("VolumeControl")) != null) {
            var1.setLevel(0);
        }
    }

    private static Class sub_1c0(String var0) {
        try {
            return Class.forName(var0);
        } catch (ClassNotFoundException var1) {
            throw new NoClassDefFoundError(var1.getMessage());
        }
    }
}
