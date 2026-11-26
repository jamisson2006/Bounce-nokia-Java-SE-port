/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;
import javax.microedition.media.Manager;
import javax.microedition.media.MediaException;
import javax.microedition.media.Player;
import javax.microedition.media.PlayerListener;
import javax.microedition.media.control.VolumeControl;

public class Class_aff
extends Class_15ea {
    protected String var_40 = null;
    protected static int var_83 = -1;
    protected boolean var_b6 = false;
    private static Class var_ff;

    public final Player sub_45(String string) {
        Player player = (Player)this.var_150.get(string);
        if (player == null) {
            try {
                String string2 = string;
                this.var_174[this.var_1ae] = (var_ff == null ? (var_ff = Class_aff.sub_1c0("Class_15ea")) : var_ff).getResourceAsStream(string2);
                if (string2.endsWith("amr")) {
                    player = Manager.createPlayer((InputStream)this.var_174[this.var_1ae], (String)"audio/amr");
                } else if (string2.endsWith("mid")) {
                    player = Manager.createPlayer((InputStream)this.var_174[this.var_1ae], (String)"audio/midi");
                } else if (string2.endsWith("wav")) {
                    player = Manager.createPlayer((InputStream)this.var_174[this.var_1ae], (String)"audio/x-wav");
                }
                player.addPlayerListener((PlayerListener)this);
                this.var_150.put(string, player);
                ++this.var_1ae;
                player.setLoopCount(1);
                player.getDuration();
            }
            catch (Exception exception) {
                System.out.println(exception.toString());
                player = null;
            }
        }
        return player;
    }

    public boolean sub_a6(String string, int n) {
        long l = Math.abs(System.currentTimeMillis() - this.var_25c);
        if (l < 500L || l < 1500L && Class_aff.sub_102() == 4 || string.compareTo(this.var_2c9) == 0) {
            return false;
        }
        Player player = var_29b;
        if (player != null) {
            this.var_40 = string;
            var_83 = n;
            try {
                player.stop();
            }
            catch (MediaException mediaException) {}
            return false;
        }
        var_29b = this.sub_45(string);
        if (var_29b == null) {
            return false;
        }
        try {
            var_29b.realize();
            var_29b.prefetch();
            var_29b.setMediaTime(0L);
            this.sub_55();
            this.var_25c = System.currentTimeMillis();
            var_29b.start();
            var_334 = n;
            this.var_b6 = false;
        }
        catch (Exception exception) {}
        this.var_2c9 = string;
        return true;
    }

    public final void sub_129() {
        this.var_b6 = true;
        if (var_29b != null) {
            try {
                var_29b.stop();
            }
            catch (MediaException mediaException) {}
        }
        this.var_2c9 = "";
        var_29b = null;
        var_334 = -1;
        this.var_2d3 = -1;
    }

    public void playerUpdate(Player player, String string, Object object) {
        block8: {
            if (this.var_b6) {
                return;
            }
            try {
                if (string.equals("stopped")) {
                    var_29b = null;
                    this.var_2c9 = "";
                    this.sub_a6(this.var_40, var_83);
                    break block8;
                }
                if (string.equals("endOfMedia")) {
                    var_29b = null;
                    this.var_2c9 = "";
                    Class_48a.sub_22e();
                    break block8;
                }
                if (!(string.equals("stopped") || string.equals("stoppedAtTime") || string.equals("error"))) {
                    if (string.equals("deviceUnavailable")) {
                        player.stop();
                        break block8;
                    }
                    if (string.equals("deviceAvailable")) {
                        player.start();
                    }
                }
                return;
            }
            catch (Exception exception) {}
        }
    }

    public final void sub_144() {
        this.sub_55();
    }

    public final void sub_158() {
        this.sub_171();
    }

    public final void sub_171() {
        VolumeControl volumeControl;
        if (var_29b != null && var_29b.getState() == 400 && (volumeControl = (VolumeControl)var_29b.getControl("VolumeControl")) != null) {
            volumeControl.setLevel(0);
        }
    }

    private static Class sub_1c0(String string) {
        try {
            return Class.forName(string);
        }
        catch (ClassNotFoundException classNotFoundException) {
            throw new NoClassDefFoundError(classNotFoundException.getMessage());
        }
    }
}

