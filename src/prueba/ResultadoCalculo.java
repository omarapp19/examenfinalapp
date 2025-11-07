package prueba;

/**
 * Esta es una clase POJO (Plain Old Java Object).
 * Su única función es actuar como un "contenedor" de datos para
 * pasar los resultados desde la Lógica (CalculadoraLogica) 
 * hacia la Vista (Home).
 */
public class ResultadoCalculo {
    
    // Cantidades calculadas
    public double cantHarinaKg;
    public double cantAceiteL;
    public double cantVegetalesKg;
    public double cantEspeciasGr;
    public double cantAditivosKg;
    public double cantEnvolturaKg;
    public int    cantManoDeObra;
    public double cantProteinaKg;
    
    // Datos extra
    public String nombreProteina;
    public double costoTotal;

    // Constructor vacío
    public ResultadoCalculo() { }
    
}