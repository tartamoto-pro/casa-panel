package es.tartamoto.estacion;

import android.content.Context;
import android.graphics.Color;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/** Crea el WebView que enseña la página de la estación (publicada en GitHub Pages). */
final class Web {
    static final String URL = "https://tartamoto-pro.github.io/casa-panel/estacion.html";

    static WebView crear(Context ctx) {
        WebView web = new WebView(ctx);
        web.setBackgroundColor(Color.parseColor("#070b16"));
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setCacheMode(WebSettings.LOAD_DEFAULT);
        web.setWebViewClient(new WebViewClient() {
            @Override
            public void onReceivedError(WebView v, int codigo, String desc, String url) {
                // Sin internet: reintenta al cabo de un minuto
                v.postDelayed(() -> v.loadUrl(URL), 60_000);
            }
        });
        web.setFocusable(false);
        return web;
    }

    private Web() {}
}
