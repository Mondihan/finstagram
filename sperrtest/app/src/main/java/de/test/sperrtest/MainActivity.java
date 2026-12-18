package de.test.sperrtest;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.TextView;

import androidx.webkit.ProxyConfig;
import androidx.webkit.ProxyController;
import androidx.webkit.WebViewFeature;

public class MainActivity extends Activity {

    private static final String TESTSEITE = "https://example.com";
    private static final String ZIEL      = "https://www.instagram.com";

    // ====================================================================
    // PROXY: Host:Port deines Proxy-Servers.
    // Leer lassen ("") = kein Proxy, die App geht direkt ins Netz.
    // Beispiel Laptop im selben WLAN: "192.168.178.56:8899"
    // Spaeter ein VPS: "deine-vps-adresse:8899"
    // ====================================================================
    private static final String PROXY = "192.168.178.56:8899";

    private WebView webview;
    private TextView status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        status = findViewById(R.id.status);
        webview = findViewById(R.id.webview);

        WebSettings s = webview.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setUserAgentString(
            "Mozilla/5.0 (Linux; Android 13; Mobile) "
            + "AppleWebKit/537.36 (KHTML, like Gecko) "
            + "Chrome/120.0.0.0 Mobile Safari/537.36");

        webview.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                status.setText("Lade: " + url);
            }
            @Override
            public void onPageFinished(WebView view, String url) {
                status.setText("Fertig geladen: " + url);
            }
            @Override
            public void onReceivedError(WebView view, WebResourceRequest request,
                                        WebResourceError error) {
                if (request.isForMainFrame()) {
                    status.setText("FEHLER: " + error.getDescription()
                        + "  (" + request.getUrl() + ")");
                }
            }
        });

        Button btnTest = findViewById(R.id.btnTest);
        Button btnZiel = findViewById(R.id.btnZiel);
        btnTest.setOnClickListener(v -> webview.loadUrl(TESTSEITE));
        btnZiel.setOnClickListener(v -> webview.loadUrl(ZIEL));

        proxyEinrichten();
    }

    private void proxyEinrichten() {
        if (PROXY == null || PROXY.isEmpty()) {
            status.setText("Kein Proxy gesetzt. Tippe oben auf einen Knopf.");
            return;
        }
        if (!WebViewFeature.isFeatureSupported(WebViewFeature.PROXY_OVERRIDE)) {
            status.setText("Proxy wird von dieser WebView nicht unterstuetzt.");
            return;
        }
        ProxyConfig config = new ProxyConfig.Builder()
            .addProxyRule(PROXY)
            .build();
        ProxyController.getInstance().setProxyOverride(
            config,
            runnable -> runnable.run(),
            () -> status.setText("Proxy aktiv (" + PROXY + "). Tippe oben auf einen Knopf.")
        );
    }
}
