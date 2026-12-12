package com.prana.breath;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.*;
import android.view.WindowManager;
import android.webkit.*;
import org.json.JSONArray;

public class MainActivity extends Activity {
    WebView w;
    class Bridge {
        @JavascriptInterface public void vibrate(String p) {
            try {
                JSONArray a = new JSONArray(p);
                long[] t = new long[a.length() + 1];
                for (int i = 0; i < a.length(); i++) t[i + 1] = (long) a.getDouble(i);
                Vibrator v = getSystemService(Vibrator.class);
                if (v != null) v.vibrate(VibrationEffect.createWaveform(t, -1));
            } catch (Exception e) {}
        }
    }
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        getWindow().setStatusBarColor(Color.parseColor("#0B0D0E"));
        getWindow().setNavigationBarColor(Color.parseColor("#0B0D0E"));
        w = new WebView(this);
        w.setBackgroundColor(Color.parseColor("#0B0D0E"));
        WebSettings s = w.getSettings();
        s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true);
        s.setMediaPlaybackRequiresUserGesture(false);
        w.addJavascriptInterface(new Bridge(), "Android");
        w.setWebViewClient(new WebViewClient());
        setContentView(w);
        load(getIntent());
    }
    void load(Intent i) {
        int p = i == null ? -1 : i.getIntExtra("preset", -1);
        w.loadUrl("file:///android_asset/index.html?t=" + System.nanoTime() + (p >= 0 ? "#preset=" + p : ""));
    }
    @Override protected void onNewIntent(Intent i) { super.onNewIntent(i); setIntent(i); load(i); }
}
