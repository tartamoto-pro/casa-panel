package es.tartamoto.estacion;

import android.service.dreams.DreamService;
import android.webkit.WebView;

/** El salvapantallas: Android TV lo lanza cuando la tele lleva un rato sin usarse. */
public class Salvapantallas extends DreamService {
    private WebView web;

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setInteractive(false);   // cualquier botón del mando lo cierra
        setFullscreen(true);
        setScreenBright(true);
        web = Web.crear(this);
        setContentView(web);
        web.loadUrl(Web.URL);
    }

    @Override
    public void onDetachedFromWindow() {
        if (web != null) {
            web.destroy();
            web = null;
        }
        super.onDetachedFromWindow();
    }
}
