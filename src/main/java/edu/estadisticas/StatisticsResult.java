package edu.estadisticas;

/**
 * Clase inmutable que encapsula los resultados de cálculos estadísticos.
 * Contiene la media, desviación estándar y tamaño de muestra de un conjunto de datos.
 * Implementa equals(), hashCode() y toString() para facilitar comparaciones y representación.
 * 
 * @author Josué
 */
public class StatisticsResult {
    
    private final double mean;
    private final double standardDeviation;
    private final int sampleSize;
    
    /**
     * Constructor para crear un resultado estadístico.
     * Todos los campos son finales, haciendo la instancia inmutable.
     * 
     * @param mean la media aritmética calculada
     * @param standardDeviation la desviación estándar calculada  
     * @param sampleSize el número de elementos en la muestra
     */
    public StatisticsResult(double mean, double standardDeviation, int sampleSize) {
        this.mean = mean;
        this.standardDeviation = standardDeviation;
        this.sampleSize = sampleSize;
    }
    
    /**
     * Obtiene la media aritmética calculada.
     * 
     * @return la media aritmética
     */
    public double getMean() {
        return mean;
    }
    
    /**
     * Obtiene la desviación estándar calculada.
     * 
     * @return la desviación estándar
     */
    public double getStandardDeviation() {
        return standardDeviation;
    }
    
    /**
     * Obtiene el tamaño de la muestra utilizada en los cálculos.
     * 
     * @return el número de elementos en la muestra
     */
    public int getSampleSize() {
        return sampleSize;
    }
    
    /**
     * Devuelve una representación en cadena del objeto StatisticsResult.
     * Formato: "StatisticsResult{mean=X.XX, standardDeviation=Y.YY, sampleSize=Z}"
     * 
     * @return cadena formateada con los valores del resultado
     */
    @Override
    public String toString() {
        return String.format(
            "StatisticsResult{mean=%.2f, standardDeviation=%.2f, sampleSize=%d}", 
            mean, standardDeviation, sampleSize
        );
    }
    
    /**
     * Devuelve una cadena formateada para presentación amigable al usuario.
     * Incluye saltos de línea y etiquetas descriptivas.
     * 
     * @return cadena formateada para mostrar al usuario
     */
    public String toFormattedString() {
        return String.format(
            "Media: %.2f%nDesviación Estándar: %.2f%nTamaño de Muestra: %d", 
            mean, standardDeviation, sampleSize
        );
    }
    
    /**
     * Compara este StatisticsResult con otro objeto para determinar igualdad.
     * Dos resultados son iguales si tienen los mismos valores para media,
     * desviación estándar y tamaño de muestra.
     * 
     * @param obj el objeto a comparar
     * @return true si los objetos son iguales, false en caso contrario
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        StatisticsResult that = (StatisticsResult) obj;
        return Double.compare(that.mean, mean) == 0 &&
               Double.compare(that.standardDeviation, standardDeviation) == 0 &&
               sampleSize == that.sampleSize;
    }
    
    /**
     * Genera un código hash para este StatisticsResult.
     * El hash se basa en los valores de media, desviación estándar y tamaño de muestra.
     * 
     * @return código hash del objeto
     */
    @Override
    public int hashCode() {
        int result;
        long temp;
        temp = Double.doubleToLongBits(mean);
        result = (int) (temp ^ (temp >>> 32));
        temp = Double.doubleToLongBits(standardDeviation);
        result = 31 * result + (int) (temp ^ (temp >>> 32));
        result = 31 * result + sampleSize;
        return result;
    }
}
