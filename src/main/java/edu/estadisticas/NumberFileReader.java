package edu.estadisticas;

import java.io.*;
import java.nio.file.*;
import java.util.Scanner;

/**
 * Utilidad para leer números desde archivos de texto en diversos formatos.
 * Soporta archivos de texto plano, CSV con diferentes separadores, y maneja
 * comentarios y números inválidos. Proporciona métodos estáticos para 
 * diferentes casos de uso de lectura de archivos.
 * 
 * @author Josué
 */
public class NumberFileReader {
    
    /**
     * Lee números desde un archivo usando múltiples delimitadores.
     * Soporta espacios, comas, punto y coma, y tabulaciones como separadores.
     * Ignora números inválidos (NaN, Infinity) y los reporta como advertencias.
     * 
     * @param filePath ruta del archivo a leer
     * @return CustomLinkedList con los números válidos encontrados
     * @throws IOException si hay problemas al leer el archivo
     * @throws FileNotFoundException si el archivo no existe
     * @throws NumberFormatException si encuentra valores no numéricos
     */
    public static CustomLinkedList<Double> readNumbersFromFile(String filePath) throws IOException {
        Path path = Paths.get(filePath);
        
        if (!Files.exists(path)) {
            throw new FileNotFoundException("El archivo no existe: " + filePath);
        }
        
        if (!Files.isReadable(path)) {
            throw new IOException("El archivo no es legible: " + filePath);
        }
        
        CustomLinkedList<Double> numbers = new CustomLinkedList<>();
        
        try (Scanner scanner = new Scanner(Files.newBufferedReader(path))) {
            scanner.useDelimiter("[\\s,;]+");
            
            while (scanner.hasNext()) {
                String token = scanner.next().trim();
                if (!token.isEmpty()) {
                    try {
                        double number = Double.parseDouble(token);
                        if (StatisticsCalculator.isValidNumber(number)) {
                            numbers.add(number);
                        } else {
                            System.err.println("Advertencia: Número inválido ignorado: " + token);
                        }
                    } catch (NumberFormatException e) {
                        throw new NumberFormatException("Valor no numérico encontrado: '" + token + "' en el archivo: " + filePath);
                    }
                }
            }
        }
        
        if (numbers.isEmpty()) {
            throw new IOException("El archivo no contiene números válidos: " + filePath);
        }
        
        return numbers;
    }
    
    /**
     * Lee números desde un archivo de texto, un número por línea.
     * Ignora líneas vacías y comentarios que empiecen con '#'.
     * Ideal para archivos con formato simple de una columna.
     * 
     * @param filePath ruta del archivo a leer
     * @return CustomLinkedList con los números válidos encontrados
     * @throws IOException si hay problemas al leer el archivo
     * @throws FileNotFoundException si el archivo no existe  
     * @throws NumberFormatException si encuentra valores no numéricos
     */
    public static CustomLinkedList<Double> readNumbersFromFileOnePerLine(String filePath) throws IOException {
        Path path = Paths.get(filePath);
        
        if (!Files.exists(path)) {
            throw new FileNotFoundException("El archivo no existe: " + filePath);
        }
        
        CustomLinkedList<Double> numbers = new CustomLinkedList<>();
        
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            int lineNumber = 1;
            
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty() && !line.startsWith("#")) {
                    try {
                        double number = Double.parseDouble(line);
                        if (StatisticsCalculator.isValidNumber(number)) {
                            numbers.add(number);
                        } else {
                            System.err.println("Advertencia: Número inválido en línea " + lineNumber + ": " + line);
                        }
                    } catch (NumberFormatException e) {
                        throw new NumberFormatException("Valor no numérico en línea " + lineNumber + ": '" + line + "' en archivo: " + filePath);
                    }
                }
                lineNumber++;
            }
        }
        
        if (numbers.isEmpty()) {
            throw new IOException("El archivo no contiene números válidos: " + filePath);
        }
        
        return numbers;
    }
    
    /**
     * Lee números desde un archivo CSV especificando la columna a leer.
     * Soporta archivos con o sin headers y múltiples separadores (coma, punto y coma, tab).
     * 
     * @param filePath ruta del archivo CSV a leer
     * @param columnIndex índice de la columna a leer (base 0)
     * @param hasHeader true si el archivo tiene una fila de encabezados
     * @return CustomLinkedList con los números de la columna especificada
     * @throws IOException si hay problemas al leer el archivo
     * @throws FileNotFoundException si el archivo no existe
     * @throws IllegalArgumentException si el índice de columna es inválido
     * @throws NumberFormatException si encuentra valores no numéricos
     */
    public static CustomLinkedList<Double> readNumbersFromCSV(String filePath, int columnIndex, boolean hasHeader) throws IOException {
        Path path = Paths.get(filePath);
        
        if (!Files.exists(path)) {
            throw new FileNotFoundException("El archivo no existe: " + filePath);
        }
        
        if (columnIndex < 0) {
            throw new IllegalArgumentException("El índice de columna debe ser mayor o igual a 0");
        }
        
        CustomLinkedList<Double> numbers = new CustomLinkedList<>();
        
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            int lineNumber = 1;
            boolean isFirstLine = true;
            
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (hasHeader && isFirstLine) {
                    isFirstLine = false;
                    lineNumber++;
                    continue;
                }
                
                if (!line.isEmpty()) {
                    String[] parts = line.split("[,;\\t]+");
                    
                    if (columnIndex >= parts.length) {
                        throw new IllegalArgumentException(
                            "Índice de columna " + columnIndex + " fuera de rango en línea " + lineNumber + 
                            " (columnas disponibles: " + parts.length + ")"
                        );
                    }
                    
                    String value = parts[columnIndex].trim();
                    if (!value.isEmpty()) {
                        try {
                            double number = Double.parseDouble(value);
                            if (StatisticsCalculator.isValidNumber(number)) {
                                numbers.add(number);
                            } else {
                                System.err.println("Advertencia: Número inválido en línea " + lineNumber + ", columna " + columnIndex + ": " + value);
                            }
                        } catch (NumberFormatException e) {
                            throw new NumberFormatException(
                                "Valor no numérico en línea " + lineNumber + ", columna " + columnIndex + ": '" + value + "' en archivo: " + filePath
                            );
                        }
                    }
                }
                lineNumber++;
                isFirstLine = false;
            }
        }
        
        if (numbers.isEmpty()) {
            throw new IOException("El archivo no contiene números válidos en la columna especificada: " + filePath);
        }
        
        return numbers;
    }
    
    /**
     * Verifica si un archivo existe y es legible.
     * Método de utilidad para validación antes de intentar leer.
     * 
     * @param filePath ruta del archivo a verificar
     * @return true si el archivo existe y es legible, false en caso contrario
     */
    public static boolean isFileReadable(String filePath) {
        Path path = Paths.get(filePath);
        return Files.exists(path) && Files.isReadable(path);
    }
    
    /**
     * Obtiene información detallada sobre un archivo.
     * Incluye ruta absoluta, tamaño, permisos de lectura y fecha de modificación.
     * 
     * @param filePath ruta del archivo a analizar
     * @return cadena con la información del archivo
     * @throws IOException si hay problemas al acceder al archivo
     */
    public static String getFileInfo(String filePath) throws IOException {
        Path path = Paths.get(filePath);
        
        if (!Files.exists(path)) {
            return "El archivo no existe: " + filePath;
        }
        
        StringBuilder info = new StringBuilder();
        info.append("Archivo: ").append(path.toAbsolutePath()).append("\n");
        info.append("Tamaño: ").append(Files.size(path)).append(" bytes\n");
        info.append("Legible: ").append(Files.isReadable(path) ? "Sí" : "No").append("\n");
        info.append("Última modificación: ").append(Files.getLastModifiedTime(path)).append("\n");
        
        return info.toString();
    }
}
