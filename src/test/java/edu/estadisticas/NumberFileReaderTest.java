package edu.estadisticas;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

/**
 * Tests unitarios para la clase NumberFileReader.
 * Verifica la lectura correcta de archivos con datos numéricos.
 * 
 * @author Josué
 */
class NumberFileReaderTest {
    
    private static final double DELTA = 0.01;
    
    @Test
    @DisplayName("Test lectura archivo Tabla 1 - Columna 1")
    void testLecturaTabla1Columna1() throws IOException {
        String filePath = "src/test/resources/tabla1_columna1.txt";
        
        CustomLinkedList<Double> datos = NumberFileReader.readNumbersFromFileOnePerLine(filePath);
        
        assertNotNull(datos);
        assertEquals(10, datos.size());
        
        assertEquals(160.0, datos.get(0));
        assertEquals(591.0, datos.get(1));
        assertEquals(1503.0, datos.get(9));
        
        StatisticsResult result = StatisticsCalculator.calculate(datos);
        assertEquals(550.6, result.getMean(), DELTA);
        assertEquals(572.03, result.getStandardDeviation(), DELTA);
    }
    
    @Test
    @DisplayName("Test lectura archivo CSV - Columna 1")
    void testLecturaCSVColumna1() throws IOException {
        String filePath = "src/test/resources/tabla1_datos_completos.csv";
        
        CustomLinkedList<Double> datos = NumberFileReader.readNumbersFromCSV(filePath, 0, true);
        
        assertNotNull(datos);
        assertEquals(10, datos.size());
        
        StatisticsResult result = StatisticsCalculator.calculate(datos);
        assertEquals(550.6, result.getMean(), DELTA);
        assertEquals(572.03, result.getStandardDeviation(), DELTA);
    }
    
    @Test
    @DisplayName("Test archivo inexistente debe lanzar excepción")
    void testArchivoInexistente() {
        String filePath = "archivo_que_no_existe.txt";
        
        assertThrows(java.io.FileNotFoundException.class, () -> {
            NumberFileReader.readNumbersFromFile(filePath);
        });
    }
}