package edu.estadisticas;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitarios para la clase StatisticsCalculator.
 * Incluye las pruebas obligatorias con los datos de las Tablas 1 y 2 del enunciado.
 * 
 * @author Josué
 */
class StatisticsCalculatorTest {
    

    private static final double DELTA = 0.01;
    
    @Test
    @DisplayName("Test con datos de Tabla 1 - Columna 1: Estimate Proxy Size")
    void testTabla1Columna1() {

        CustomLinkedList<Double> datos = StatisticsCalculator.arrayToCustomList(
            160, 591, 114, 229, 230, 270, 128, 1657, 624, 1503
        );
        

        double expectedMean = 550.6;
        double expectedStdDev = 572.03;
        
        StatisticsResult result = StatisticsCalculator.calculate(datos);
        
        assertNotNull(result);
        assertEquals(10, result.getSampleSize());
        assertEquals(expectedMean, result.getMean(), DELTA, 
            "La media calculada no coincide con el valor esperado de la Tabla 2");
        assertEquals(expectedStdDev, result.getStandardDeviation(), DELTA, 
            "La desviación estándar calculada no coincide con el valor esperado de la Tabla 2");
        
        System.out.println("Tabla 1 - Columna 1 (Estimate Proxy Size):");
        System.out.println("Media calculada: " + result.getMean() + " (esperada: " + expectedMean + ")");
        System.out.println("Desv. Est. calculada: " + result.getStandardDeviation() + " (esperada: " + expectedStdDev + ")");
        System.out.println();
    }
    
    @Test
    @DisplayName("Test con datos de Tabla 1 - Columna 2: Development Hours")
    void testTabla1Columna2() {

        CustomLinkedList<Double> datos = StatisticsCalculator.arrayToCustomList(
            15.0, 69.9, 6.5, 22.4, 28.4, 65.9, 19.4, 198.7, 38.8, 138.2
        );
        

        double expectedMean = 60.32;
        double expectedStdDev = 62.26;
        
        StatisticsResult result = StatisticsCalculator.calculate(datos);
        
        assertNotNull(result);
        assertEquals(10, result.getSampleSize());
        assertEquals(expectedMean, result.getMean(), DELTA, 
            "La media calculada no coincide con el valor esperado de la Tabla 2");
        assertEquals(expectedStdDev, result.getStandardDeviation(), DELTA, 
            "La desviación estándar calculada no coincide con el valor esperado de la Tabla 2");
            
        System.out.println("Tabla 1 - Columna 2 (Development Hours):");
        System.out.println("Media calculada: " + result.getMean() + " (esperada: " + expectedMean + ")");
        System.out.println("Desv. Est. calculada: " + result.getStandardDeviation() + " (esperada: " + expectedStdDev + ")");
        System.out.println();
    }
    

    

    

    

    

    

    

    

    

    

    

}
