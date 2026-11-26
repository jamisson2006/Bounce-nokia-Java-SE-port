import java.io.InputStream;
import java.util.Hashtable;
import javax.microedition.media.Manager;
import javax.microedition.media.MediaException;
import javax.microedition.media.Player;
import javax.microedition.media.PlayerListener;
import javax.microedition.media.control.VolumeControl;

public class Class_15ea implements PlayerListener {
    protected Hashtable var_150 = new Hashtable();
    protected InputStream[] var_174 = new InputStream[10];
    protected int var_1ae = 0;
    protected long var_25c = 0L;
    protected static Player var_29b = null;
    protected String var_2c9 = "";
    protected int var_2d3 = 100000;
    protected static int var_334 = -1;
    private static Class var_341;

    public Player sub_45(String var1) {
        Player var2;
        if ((var2 = (Player)this.var_150.get(var1)) == null) {
            try {
                this.var_174[this.var_1ae] = (var_341 == null ? (var_341 = sub_13d("Class_15ea")) : var_341).getResourceAsStream(var1);
                if (var1.endsWith("amr")) {
                    var2 = Manager.createPlayer(this.var_174[this.var_1ae], "audio/amr");
                } else if (var1.endsWith("mid")) {
                    var2 = Manager.createPlayer(this.var_174[this.var_1ae], "audio/midi");
                } else if (var1.endsWith("wav")) {
                    var2 = Manager.createPlayer(this.var_174[this.var_1ae], "audio/x-wav");
                }

                this.var_150.put(var1, var2);
                var2.addPlayerListener(this);
                this.var_1ae++;
                var2.setLoopCount(-1);
                var2.realize();
                var2.prefetch();
            } catch (Exception var4) {
                System.out.println(var4.toString());
            }
        }

        return var2;
    }

    public final void sub_55() {
        if (var_29b != null) {
            this.var_2d3 = Class_2b1.sub_bc9();
            VolumeControl var1;
            if ((var1 = (VolumeControl)var_29b.getControl("VolumeControl")) != null) {
                var1.setLevel(50 * Class_2b1.sub_bc9());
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
        } catch (Exception var1) {
        }
    }

    public void sub_171() {
        if (var_29b != null && var_29b.getState() == 400) {
            var_29b.deallocate();
        }
    }

    public boolean sub_a6(String var1, int var2) {
        long var3;
        if ((var3 = Math.abs(System.currentTimeMillis() - this.var_25c)) >= 500L && (var3 >= 1500L || var_334 != 4) && var1.compareTo(this.var_2c9) != 0) {
            this.var_25c = System.currentTimeMillis();

            try {
                Player var7 = var_29b;
                if (var_29b != null) {
                    var7.deallocate();
                    Thread.sleep(70L);
                }

                var_29b = this.sub_45(var1);
                this.sub_55();

                try {
                    var_29b.setMediaTime(-1L);
                } catch (MediaException var5) {
                }

                var_29b.start();
                var_334 = var2;
                this.var_2c9 = var1;
            } catch (Exception var6) {
            }

            return true;
        } else {
            return false;
        }
    }

    public void sub_129() {
        if (var_29b != null) {
            var_29b.deallocate();

            try {
                Thread.sleep(70L);
            } catch (InterruptedException var1) {
            }
        }

        this.var_2c9 = "";
        var_29b = null;
        var_334 = -1;
        this.var_2d3 = -1;
    }

    public void playerUpdate(Player var1, String var2, Object var3) {
        var2.equals("endOfMedia");
    }

    public static int sub_102() {
        return var_334;
    }

    private static Class sub_13d(String var0) {
        try {
            return Class.forName(var0);
        } catch (ClassNotFoundException var1) {
            throw new NoClassDefFoundError(var1.getMessage());
        }
    }
}
