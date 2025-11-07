package prueba;

/**
 * Esta es la LÓGICA (o Modelo).
 * Contiene todas las reglas de negocio (precios, cantidades).
 * No sabe NADA sobre la interfaz gráfica.
 */
public class CalculadoraLogica {

    // --- Constantes de Precios ($) ---
    private static final double PRECIO_HARINA_KG = 1.5;
    private static final double PRECIO_ACEITE_L = 4.5;
    private static final double PRECIO_VEGETALES_KG = 15.0;
    private static final double PRECIO_ESPECIAS_KG = 35.0;
    private static final double PRECIO_ADITIVOS_KG = 8.0;
    private static final double PRECIO_ENVOLTURA_KG = 6.0;
    private static final double PRECIO_MANO_OBRA_UNIDAD = 1.0;
    // Precios de proteína (¡ahora son diferentes!)
    private static final double PRECIO_PROTEINA_CARNE_KG = 15.0;
    private static final double PRECIO_PROTEINA_POLLO_KG = 12.0; // Precio supuesto
    private static final double PRECIO_PROTEINA_PUERCO_KG = 10.0; // Precio supuesto

    // --- Constantes de Cantidades Base (por hallaca) ---
    private static final double BASE_HARINA_GR = 70.0;
    private static final double BASE_ACEITE_ML = 50.0;
    private static final double BASE_VEGETALES_GR = 100.0;
    private static final double BASE_ESPECIAS_GR = 5.0;
    private static final double BASE_ADITIVOS_GR = 50.0;
    private static final double BASE_ENVOLTURA_GR = 30.0;
    private static final double BASE_MANO_OBRA_UNIDAD = 1.0;
    private static final double BASE_PROTEINA_GR = 100.0;

    // --- Constantes para los tipos de Proteína ---
    public static final String TIPO_CARNE = "Carne";
    public static final String TIPO_POLLO = "Pollo";
    public static final String TIPO_PUERCO = "Puerco";

    /**
     * Método principal que ejecuta toda la lógica de cálculo.
     * @param cantidad La cantidad de hallacas a preparar.
     * @param tipoProteina El string del tipo de proteína ("Carne", "Pollo", "Puerco").
     * @return Un objeto ResultadoCalculo con todos los totales.
     */
    public ResultadoCalculo calcular(int cantidad, String tipoProteina) {
        // 1. Crear el objeto contenedor
        ResultadoCalculo res = new ResultadoCalculo();

        // 2. Calcular Cantidades
        res.cantHarinaKg = (BASE_HARINA_GR * cantidad) / 1000.0;
        res.cantAceiteL = (BASE_ACEITE_ML * cantidad) / 1000.0;
        res.cantVegetalesKg = (BASE_VEGETALES_GR * cantidad) / 1000.0;
        res.cantEspeciasGr = BASE_ESPECIAS_GR * cantidad;
        res.cantAditivosKg = (BASE_ADITIVOS_GR * cantidad) / 1000.0;
        res.cantEnvolturaKg = (BASE_ENVOLTURA_GR * cantidad) / 1000.0;
        res.cantManoDeObra = (int) (BASE_MANO_OBRA_UNIDAD * cantidad);
        res.cantProteinaKg = (BASE_PROTEINA_GR * cantidad) / 1000.0;
        res.nombreProteina = tipoProteina; // Guardamos el nombre para la UI

        // 3. Calcular Costos Individuales
        double costoHarina = res.cantHarinaKg * PRECIO_HARINA_KG;
        double costoAceite = res.cantAceiteL * PRECIO_ACEITE_L;
        double costoVegetales = res.cantVegetalesKg * PRECIO_VEGETALES_KG;
        double costoEspecias = (res.cantEspeciasGr / 1000.0) * PRECIO_ESPECIAS_KG; // Convertir gramos a Kg
        double costoAditivos = res.cantAditivosKg * PRECIO_ADITIVOS_KG;
        double costoEnvoltura = res.cantEnvolturaKg * PRECIO_ENVOLTURA_KG;
        double costoManoDeObra = res.cantManoDeObra * PRECIO_MANO_OBRA_UNIDAD;
        
        double costoProteina;
        switch (tipoProteina) {
            case TIPO_POLLO:
                costoProteina = res.cantProteinaKg * PRECIO_PROTEINA_POLLO_KG;
                break;
            case TIPO_PUERCO:
                costoProteina = res.cantProteinaKg * PRECIO_PROTEINA_PUERCO_KG;
                break;
            case TIPO_CARNE:
            default:
                costoProteina = res.cantProteinaKg * PRECIO_PROTEINA_CARNE_KG;
                break;
        }

        // 4. Calcular Total y asignarlo al resultado
        res.costoTotal = costoHarina + costoAceite + costoVegetales + costoEspecias +
                         costoAditivos + costoEnvoltura + costoManoDeObra + costoProteina;

        // 5. Devolver el contenedor
        return res;
    }
}
