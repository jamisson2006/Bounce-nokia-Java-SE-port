import java.util.Hashtable;
import java.util.Random;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Form;
import javax.microedition.lcdui.TextField;
import javax.microedition.midlet.MIDlet;

public class KORa extends MIDlet implements CommandListener {
    public static Class_14e6 var_230 = null;
    public static Display var_27a = null;
    public static MIDlet var_339 = null;
    public static Random var_38f = null;
    private Command var_3c4;
    private Command var_408;
    private Form var_43a;
    private TextField var_450;
    static Hashtable var_4b0;
    static MIDlet var_5e8;
    static boolean var_6a8;
    static boolean var_825;

    public void sub_18() {
        if (var_27a != null) {
            var_230.sub_a34();
        } else {
            try {
                Class_2b1.var_ce2 = this.getAppProperty("rotate_labels").compareTo("true") == 0;
            } catch (Exception var1) {
                Class_2b1.var_ce2 = false;
            }

            var_339 = this;
            var_38f = new Random();
            var_27a = Display.getDisplay(this);
            (var_230 = new Class_14e6()).sub_236();
            var_230.setCommandListener(this);
            var_27a.setCurrent(var_230);
            this.var_3c4 = new Command("OK", 4, 1);
            this.var_408 = new Command("Cancel", 2, 2);
            this.var_43a = new Form("");
            this.var_450 = new TextField("", "", 255, 0);
            this.var_43a.append(this.var_450);
            this.var_43a.setCommandListener(null);
            this.var_43a.addCommand(this.var_3c4);
            this.var_43a.addCommand(this.var_408);
        }
    }

    public void sub_32(String var1, String var2) {
        this.var_450.setLabel(var1);
        this.var_450.setString(var2);
        var_27a.setCurrent(this.var_43a);
        this.var_43a.setCommandListener(this);
        var_230.setCommandListener(null);
    }

    public void sub_5c() {
    }

    public void destroyApp(boolean var1) {
        var_230.sub_339();
    }

    public void commandAction(Command var1, Displayable var2) {
        if (var1 == this.var_3c4) {
            if (var_27a.getCurrent() == this.var_43a) {
                var_27a.setCurrent(var_230);
                Class_393.sub_52(this.var_450.getString());
                this.var_43a.setCommandListener(null);
                var_230.setCommandListener(this);
                return;
            }
        } else if (var1 == this.var_408 && var_27a.getCurrent() == this.var_43a) {
            var_27a.setCurrent(var_230);
            this.var_43a.setCommandListener(null);
            var_230.setCommandListener(this);
        }
    }

    public static void sub_a1() {
    }

    public static void sub_178() {
        if (Class_2b1.sub_bf8() > 0) {
            var_27a.vibrate(15);

            try {
                Thread.sleep(30L);
                Thread.yield();
                return;
            } catch (Exception var0) {
            }
        }
    }

    public void pauseApp() {
    }

    public void sub_1ba() {
        this.var_3c4 = null;
        this.var_408 = null;
        this.var_43a = null;
        this.var_450 = null;
    }

    protected void startApp() {
        this.sub_18();
    }
}
