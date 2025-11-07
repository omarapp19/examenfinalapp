package prueba;

// Imports de Codename One (UI)
import com.codename1.ui.Form;
import com.codename1.ui.Dialog;
import com.codename1.ui.Label;
import com.codename1.ui.layouts.BoxLayout;
import com.codename1.ui.Button;
// import com.codename1.ui.ButtonGroup; // Ya no se usa
import com.codename1.ui.Container;
// import com.codename1.ui.RadioButton; // Ya no se usa
import com.codename1.ui.TextArea;
import com.codename1.ui.TextField;
import com.codename1.ui.layouts.BorderLayout;
import com.codename1.ui.Command; 
import com.codename1.ui.Toolbar; 

// Imports para los eventos (ActionListener y ActionEvent)
import com.codename1.ui.events.ActionListener;
import com.codename1.ui.events.ActionEvent; 


/**
 * Esta es la VISTA (UI) 100% manual.
 * VERSIÓN 7: Arreglo del constructor de Command usando sintaxis clásica.
 */
public class Home extends Form {

    // --- Componentes de la UI ---
    private Label lblHarina, lblAceite, lblVegetales, lblEspecias,
                  lblAditivos, lblEnvoltura, lblManoDeObra, lblProteina,
                  lblTotalCosto;

    private TextField tfCantidad;
    
    // --- Variable para guardar la selección ---
    private String saborSeleccionado;


    // --- Referencia a la Lógica ---
    private CalculadoraLogica logica;
    
    /**
     * Constructor público y vacío.
     */
    public Home() {
        super("Calculadora de Hallacas", new BorderLayout());
        this.logica = new CalculadoraLogica();
        
        configurarMenuLateral();
        Container panel = construirUI();
        this.add(BorderLayout.CENTER, panel);
    }
    
    /**
     * --- CÓDIGO CORREGIDO AQUÍ ---
     * Crea los 'Commands' usando la sintaxis clásica de
     * "clase interna anónima" que siempre funciona.
     */
    private void configurarMenuLateral() {
        Toolbar tb = this.getToolbar();

        // 1. Poner la selección por defecto
        saborSeleccionado = CalculadoraLogica.TIPO_CARNE;

        // 2. Crear los Comandos y sus acciones
        
        Command cmdCarne = new Command("Carne") {
            @Override
            public void actionPerformed(ActionEvent evt) {
                saborSeleccionado = CalculadoraLogica.TIPO_CARNE;
                // Opcional: Mostrar un aviso de que se seleccionó
                // Dialog.show("Sabor", "Ha seleccionado Carne", "OK", null);
            }
        };
        
        Command cmdPollo = new Command("Pollo") {
            @Override
            public void actionPerformed(ActionEvent evt) {
                saborSeleccionado = CalculadoraLogica.TIPO_POLLO;
                // Dialog.show("Sabor", "Ha seleccionado Pollo", "OK", null);
            }
        };

        Command cmdPuerco = new Command("Puerco") {
            @Override
            public void actionPerformed(ActionEvent evt) {
                saborSeleccionado = CalculadoraLogica.TIPO_PUERCO;
                // Dialog.show("Sabor", "Ha seleccionado Puerco", "OK", null);
            }
        };


        // 3. Añadirlos al menú lateral
        tb.addCommandToSideMenu(cmdCarne);
        tb.addCommandToSideMenu(cmdPollo);
        tb.addCommandToSideMenu(cmdPuerco);
    }


    /**
     * Construye y ensambla todos los componentes de la UI.
     */
    private Container construirUI() {
        Container panel = new Container(BoxLayout.y());
        panel.setScrollableY(true);

        panel.add(new Label("Indique la cantidad:"));
        tfCantidad = new TextField("", "Ej: 20", 10, TextArea.NUMERIC);
        panel.add(tfCantidad);

        Button btnProcesar = new Button("Calcular");
        Button btnReiniciar = new Button("Limpiar");

        Container contBotones = new Container(BoxLayout.x());
        contBotones.add(btnProcesar).add(btnReiniciar);
        panel.add(contBotones);

        panel.add(new Label("--- INGREDIENTES NECESARIOS ---"));

        lblHarina = new Label("Harina de Maíz: -");
        lblAceite = new Label("Aceite Vegetal: -");
        lblVegetales = new Label("Vegetales: -");
        lblEspecias = new Label("Especias: -");
        lblAditivos = new Label("Aditivos: -");
        lblEnvoltura = new Label("Envoltura: -");
        lblManoDeObra = new Label("Mano de Obra: -");
        lblProteina = new Label("Proteína: -");
        lblTotalCosto = new Label("Total a Gastar: 0.00 $");
        lblTotalCosto.setUIID("LabelTotal");

        panel.add(lblHarina).add(lblAceite).add(lblVegetales).add(lblEspecias)
             .add(lblAditivos).add(lblEnvoltura).add(lblManoDeObra).add(lblProteina)
             .add(lblTotalCosto);

        btnProcesar.addActionListener(e -> ejecutarCalculo());
        btnReiniciar.addActionListener(e -> limpiarCampos());

        return panel;
    }

    /**
     * Método "Controlador" que se ejecuta al presionar 'Calcular'.
     */
    private void ejecutarCalculo() {
        int cantidad;

        try {
            cantidad = Integer.parseInt(tfCantidad.getText());
            if (cantidad <= 0) {
                Dialog.show("Entrada Inválida", "La cantidad debe ser un número mayor a 0.", "OK", null);
                return;
            }
        } catch (NumberFormatException e) {
            Dialog.show("Entrada Inválida", "Por favor, ingrese solo números.", "OK", null);
            return;
        }

        // Leemos la selección desde nuestra variable
        // (La variable 'saborSeleccionado' se actualiza con los 'Command')
        String tipoProteina = saborSeleccionado;

        ResultadoCalculo resultado = logica.calcular(cantidad, tipoProteina);

        lblHarina.setText(resultado.cantHarinaKg + " Kilo - Harina de Maíz");
        lblAceite.setText(resultado.cantAceiteL + " litro - Aceite Vegetal");
        lblVegetales.setText(resultado.cantVegetalesKg + " Kilo - Vegetales");
        lblEspecias.setText(resultado.cantEspeciasGr + " gramos - Especias");
        lblAditivos.setText(resultado.cantAditivosKg + " kilo - Aditivos");
        lblEnvoltura.setText(resultado.cantEnvolturaKg + " kilo - Envoltura");
        lblManoDeObra.setText(resultado.cantManoDeObra + " - Mano de Obra");
        lblProteina.setText(resultado.cantProteinaKg + " kilo - " + resultado.nombreProteina);
        
        lblTotalCosto.setText("Total a Gastar: " + formatearDecimales(resultado.costoTotal) + " $");
    }

    /**
     * Limpia todos los campos de la UI a su estado inicial.
     */
    private void limpiarCampos() {
        tfCantidad.setText("");
        
        // Reseteamos la variable de selección
        saborSeleccionado = CalculadoraLogica.TIPO_CARNE;

        lblHarina.setText("Harina de Maíz: -");
        lblAceite.setText("Aceite Vegetal: -");
        lblVegetales.setText("Vegetales: -");
        lblEspecias.setText("Especias: -");
        lblAditivos.setText("Aditivos: -");
        lblEnvoltura.setText("Envoltura: -");
        lblManoDeObra.setText("Mano de Obra: -");
        lblProteina.setText("Proteína: -");
        lblTotalCosto.setText("Total a Gastar: 0.00 $");
    }

    
    /**
     * Formatea un 'double' a un String con 2 decimales, pero sin
     * usar DecimalFormat (para evitar el import).
     */
    private String formatearDecimales(double numero) {
        double redondeado = Math.round(numero * 100.0) / 100.0;
        String texto = "" + redondeado; 
        int puntoPos = texto.indexOf('.');
        
        if (puntoPos == -1) {
            return texto + ".00";
        }
        
        int decimales = texto.length() - puntoPos - 1;
        
        if (decimales == 1) { 
            return texto + "0";
        }
        
        return texto;
    }
}