package de.test.sperrtest;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // ====================================================================
    // Die beiden Adressen, die getestet werden.
    // TESTSEITE: harmlose Seite, um zu sehen, ob eine WebView ueberhaupt
    //            laden darf.
    // ZIEL:      die Seite, um die es dir geht.
    // ====================================================================
    private static final String TESTSEITE = "https://example.com";
    private static final String ZIEL      = "https://www.instagram.com";

    private WebView webview;
    private TextView status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        status = findViewById(R.id.status);
        webview = findViewById(R.id.webview);

        WebSettings s = webview.getSettings();
        s.setJavaScriptEnabled(true);          // Instagram braucht JavaScript
        s.setDomStorageEnabled(true);
        s.setUserAgentString(                  // als normaler Handy-Browser auftreten
            "Mozilla/5.0 (Linux; Android 13; Mobile) "
            + "AppleWebKit/537.36 (KHTML, like Gecko) "
            + "Chrome/120.0.0.0 Mobile Safari/537.36");

        // Zeigt sichtbar an, was passiert: Laden, fertig, oder Fehler.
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
                // Nur Fehler der Hauptseite anzeigen, nicht jeder Baustein.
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
    }
}
