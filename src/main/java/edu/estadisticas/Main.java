package edu.estadisticas;

import java.io.IOException;

/**
 * Programa principal para calcular estadísticas de archivos de datos numéricos.
 * Procesa archivos de texto y CSV para calcular media y desviación estándar.
 * 
 * @author Josué
 */
public class Main {
    
    /**
     * Método principal del programa que procesa archivos de datos numéricos.
     * Si se proporcionan archivos como argumentos, los procesa directamente.
     * Si no se proporcionan argumentos, muestra información de uso.
     * 
     * @param args array de rutas de archivos a procesar
     */
    public static void main(String[] args) {
        if (args.length > 0) {
            procesarArchivos(args);
        } else {
            System.out.println("Uso: java Main <archivo1> [archivo2] [archivo3] ...");
            System.out.println("Ejemplo: java Main datos1.txt datos2.csv");
        }
    }
    
    /**
     * Procesa un array de archivos, calculando estadísticas para cada uno.
     * Muestra un mensaje de inicio y procesa cada archivo secuencialmente.
     * 
     * @param archivos array de rutas de archivos a procesar
     */
    private static void procesarArchivos(String[] archivos) {
        System.out.println("Calculadora de Estadísticas - Procesando archivos...\n");
        
        for (String archivo : archivos) {
            procesarArchivo(archivo);
        }
    }
    
    /**
     * Procesa un archivo individual, leyendo sus datos numéricos y calculando estadísticas.
     * Detecta automáticamente el formato del archivo (TXT o CSV) y aplica el lector apropiado.
     * Muestra los resultados de media, desviación estándar y tamaño de muestra.
     * 
     * @param rutaArchivo ruta del archivo a procesar
     */
    private static void procesarArchivo(String rutaArchivo) {
        System.out.println("Procesando: " + rutaArchivo);
        
        try {
            if (!NumberFileReader.isFileReadable(rutaArchivo)) {
                System.out.println("❌ Error: El archivo no existe o no es legible");
                return;
            }
            
            CustomLinkedList<Double> datos;
            
            if (rutaArchivo.toLowerCase().endsWith(".csv")) {
                System.out.println("Detectado archivo CSV - usando columna 0 con header");
                datos = NumberFileReader.readNumbersFromCSV(rutaArchivo, 0, true);
            } else {
                datos = NumberFileReader.readNumbersFromFileOnePerLine(rutaArchivo);
            }
            
            StatisticsResult resultado = StatisticsCalculator.calculate(datos);
            
            System.out.println("✅ Resultado:");
            System.out.println("   Números procesados: " + resultado.getSampleSize());
            System.out.printf("   Media: %.2f%n", resultado.getMean());
            System.out.printf("   Desviación Estándar: %.2f%n", resultado.getStandardDeviation());
            System.out.println();
            
        } catch (IOException e) {
            System.out.println("❌ Error al leer archivo: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}