package androididchanger.app.wavers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/** Setelah HP menyala: pasang ulang Android ID yang dikunci (file keep_id) lewat root. */
public class BootReceiver extends BroadcastReceiver {
    static final String KEEP = "/data/media/0/Android/data/androididchanger.app.wavers/keep_id";
    static final String CMD = "f=\"" + KEEP + "\"; [ -f \"$f\" ] || exit 0; id=$(tr -d \" \\r\\n\" < \"$f\"); "
            + "echo \"$id\" | grep -qE \"^[0-9a-f]{16}$\" && settings put secure android_id \"$id\"";

    @Override
    public void onReceive(Context context, Intent intent) {
        try {
            Runtime.getRuntime().exec(new String[]{"sh", "-c", "su -c \"$1\"", "x", CMD}).waitFor();
        } catch (Exception ignored) {
        }
    }
}
