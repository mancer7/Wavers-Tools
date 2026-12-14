package androididchanger.app.wavers;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Window;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;

import java.io.File;
import java.io.FileOutputStream;
import java.util.Scanner;

/**
 * Android id Changer (wajib root).
 * Tampilan ada di assets/index.html, perintah root dijalankan lewat bridge "Root".
 */
public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);

        getWindow().setStatusBarColor(0xFFE65100);
        getWindow().setNavigationBarColor(0xFF000000);
        int bg = 0xFFF1F1F1;

        WebView web = new WebView(this);
        web.setBackgroundColor(bg);
        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setDomStorageEnabled(true); // simpan pilihan bahasa
        web.addJavascriptInterface(this, "Root");
        web.loadUrl("file:///android_asset/index.html");
        setContentView(web);

        getWindow().getDecorView().setSystemUiVisibility(0);
    }

    /** Jalankan perintah sebagai root: su -c "cmd". Mengembalikan output-nya. */
    @JavascriptInterface
    public String run(String cmd) throws Exception {
        Process p = Runtime.getRuntime().exec(new String[]{"su", "-c", cmd});
        Scanner s = new Scanner(p.getInputStream()).useDelimiter("\\A");
        String out = s.hasNext() ? s.next() : "";
        p.waitFor();
        return out;
    }

    /** Android ID tanpa root (lewat API Android biasa). */
    @JavascriptInterface
    public String androidId() {
        return Settings.Secure.getString(getContentResolver(), Settings.Secure.ANDROID_ID);
    }

    /** Salin teks ke clipboard. */
    @JavascriptInterface
    public void copy(String text) {
        ClipboardManager cm = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
        cm.setPrimaryClip(ClipData.newPlainText("Android ID", text));
    }

    /** Simpan file di Android/data/<package>/<rel> (contoh: "©wavers", "recent id/xxx.txt"). */
    @JavascriptInterface
    public void save(String rel, String content) throws Exception {
        File base = getExternalFilesDir(null).getParentFile();
        File f = new File(base, rel);
        f.getParentFile().mkdirs();
        FileOutputStream out = new FileOutputStream(f);
        out.write(content.getBytes());
        out.close();
    }
}
