/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;
import java.util.Hashtable;
import javax.microedition.media.Manager;
import javax.microedition.media.MediaException;
import javax.microedition.media.Player;
import javax.microedition.media.PlayerListener;
import javax.microedition.media.control.VolumeControl;

public class Class_15ea
implements PlayerListener {
    protected Hashtable var_150 = new Hashtable();
    protected InputStream[] var_174 = new InputStream[10];
    protected int var_1ae = 0;
    protected long var_25c = 0L;
    protected static Player var_29b = null;
    protected String var_2c9 = "";
    protected int var_2d3 = 100000;
    protected static int var_334 = -1;
    private static Class var_341;

    public Player sub_45(String string) {
        Player player = (Player)this.var_150.get(string);
        if (player == null) {
            try {
                String string2 = string;
                this.var_174[this.var_1ae] = (var_341 == null ? (var_341 = Class_15ea.sub_13d("Class_15ea")) : var_341).getResourceAsStream(string2);
                if (string2.endsWith("amr")) {
                    player = Manager.createPlayer((InputStream)this.var_174[this.var_1ae], (String)"audio/amr");
                } else if (string2.endsWith("mid")) {
                    player = Manager.createPlayer((InputStream)this.var_174[this.var_1ae], (String)"audio/midi");
                } else if (string2.endsWith("wav")) {
                    player = Manager.createPlayer((InputStream)this.var_174[this.var_1ae], (String)"audio/x-wav");
                }
                this.var_150.put(string, player);
                player.addPlayerListener((PlayerListener)this);
                ++this.var_1ae;
                player.setLoopCount(-1);
                player.realize();
                player.prefetch();
            }
            catch (Exception exception) {
                System.out.println(exception.toString());
            }
        }
        return player;
    }

    public final void sub_55() {
        if (var_29b != null) {
            this.var_2d3 = Class_2b1.sub_bc9();
            VolumeControl volumeControl = (VolumeControl)var_29b.getControl("VolumeControl");
            if (volumeControl != null) {
                volumeControl.setLevel(50 * Class_2b1.sub_bc9());
            }
        }
    }

    public final int sub_7c() {
        return this.var_2d3;
    }

    public void sub_158() {
        this.sub_171();
    }

    public void sub_144() {
        try {
            var_29b.start();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public void sub_171() {
        if (var_29b != null && var_29b.getState() == 400) {
            var_29b.deallocate();
        }
    }

    public boolean sub_a6(String string, int n) {
        long l = Math.abs(System.currentTimeMillis() - this.var_25c);
        if (l < 500L || l < 1500L && var_334 == 4 || string.compareTo(this.var_2c9) == 0) {
            return false;
        }
        this.var_25c = System.currentTimeMillis();
        try {
            Player player = var_29b;
            if (player != null) {
                player.deallocate();
                Thread.sleep(70L);
            }
            var_29b = this.sub_45(string);
            this.sub_55();
            try {
                var_29b.setMediaTime(-1L);
            }
            catch (MediaException mediaException) {}
            var_29b.start();
            var_334 = n;
            this.var_2c9 = string;
        }
        catch (Exception exception) {}
        return true;
    }

    public void sub_129() {
        if (var_29b != null) {
            var_29b.deallocate();
            try {
                Thread.sleep(70L);
            }
            catch (InterruptedException interruptedException) {}
        }
        this.var_2c9 = "";
        var_29b = null;
        var_334 = -1;
        this.var_2d3 = -1;
    }

    public void playerUpdate(Player player, String string, Object object) {
        string.equals("endOfMedia");
    }

    public static int sub_102() {
        return var_334;
    }

    private static Class sub_13d(String string) {
        try {
            return Class.forName(string);
        }
        catch (ClassNotFoundException classNotFoundException) {
            throw new NoClassDefFoundError(classNotFoundException.getMessage());
        }
    }
}

