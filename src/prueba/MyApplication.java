package prueba; // Asegúrate que esté en el paquete 'prueba'

import com.codename1.ui.Form;
import com.codename1.ui.Dialog;
import com.codename1.ui.plaf.UIManager;
import com.codename1.ui.util.Resources;
import com.codename1.io.Log;
import com.codename1.ui.Toolbar;

/**
 * Esta es la clase principal (Main) de tu aplicación.
 * Su único trabajo es iniciar la app y mostrar tu formulario 'Home'.
 */
public class MyApplication {

    private Form current;
    private Resources theme;

    public void init(Object context) {
        // Carga el archivo de tema (theme.res)
        // Si tu theme.res tiene otro nombre, cámbialo aquí.
        try {
            theme = Resources.openLayered("/theme");
            UIManager.getInstance().setThemeProps(theme.getTheme(theme.getThemeResourceNames()[0]));
        } catch(java.io.IOException e){
            e.printStackTrace();
        }
        
        Toolbar.setGlobalToolbar(true);
        Log.bindCrashProtection(true);
    }
    
    public void start() {
        if(current != null){
            current.show();
            return;
        }
        
        // ¡Aquí es donde se llama a tu calculadora!
        new Home().show();
    }

    public void stop() {
        current = com.codename1.ui.Display.getInstance().getCurrent();
        if(current instanceof Dialog) {
            ((Dialog)current).dispose();
            current = com.codename1.ui.Display.getInstance().getCurrent();
        }
    }
    
    public void destroy() {
    }
}
