package es.tartamoto.estacion;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.view.KeyEvent;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.Toast;

/** Al abrir la app: enseña la estación y, con OK, lleva a elegir el salvapantallas. */
public class Principal extends Activity {
    private WebView web;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        web = Web.crear(this);
        setContentView(web);
        web.loadUrl(Web.URL + "?app=1");
    }

    @Override
    public boolean onKeyDown(int tecla, KeyEvent e) {
        if (tecla == KeyEvent.KEYCODE_DPAD_CENTER || tecla == KeyEvent.KEYCODE_ENTER
                || tecla == KeyEvent.KEYCODE_NUMPAD_ENTER || tecla == KeyEvent.KEYCODE_MENU) {
            abrirAjustes();
            return true;
        }
        return super.onKeyDown(tecla, e);
    }

    private void abrirAjustes() {
        Toast.makeText(this, "Elige «Estación meteorológica»", Toast.LENGTH_LONG).show();
        try {
            startActivity(new Intent(Settings.ACTION_DREAM_SETTINGS));
        } catch (Exception e1) {
            try {
                startActivity(new Intent(Settings.ACTION_SETTINGS));
            } catch (Exception e2) {
                Toast.makeText(this, "Ve a Ajustes → Preferencias del dispositivo → Salvapantallas", Toast.LENGTH_LONG).show();
            }
        }
    }

    @Override
    protected void onDestroy() {
        if (web != null) web.destroy();
        super.onDestroy();
    }
}
