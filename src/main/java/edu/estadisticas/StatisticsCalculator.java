package edu.estadisticas;

import java.util.List;

/**
 * Calculadora de estadísticas que proporciona métodos para calcular media y desviación estándar.
 * Utiliza las fórmulas matemáticas estándar: media aritmética y desviación estándar muestral (n-1).
 * Todos los métodos son estáticos para facilitar su uso sin necesidad de instanciación.
 * 
 * @author Josué
 */
public class StatisticsCalculator {
    
    /**
     * Calcula la media y desviación estándar de una lista de números.
     * Utiliza la desviación estándar muestral (n-1) para el cálculo.
     * 
     * @param numbers lista de números para calcular las estadísticas (no puede ser null ni vacía)
     * @return StatisticsResult con la media, desviación estándar y tamaño de muestra
     * @throws IllegalArgumentException si la lista es null, vacía o contiene valores null
     */
    public static StatisticsResult calculate(List<Double> numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("La lista de números no puede ser null");
        }
        
        if (numbers.isEmpty()) {
            throw new IllegalArgumentException("La lista de números no puede estar vacía");
        }
        
        if (numbers.size() == 1) {
            return new StatisticsResult(numbers.get(0), 0.0, 1);
        }
        
        double mean = calculateMean(numbers);
        double standardDeviation = calculateStandardDeviation(numbers, mean);
        
        return new StatisticsResult(mean, standardDeviation, numbers.size());
    }
    
    /**
     * Calcula la media aritmética de una lista de números.
     * Utiliza la fórmula: x̄ = Σxi / n
     * 
     * @param numbers lista de números (se asume que no es null ni vacía)
     * @return la media aritmética de los números
     * @throws IllegalArgumentException si algún número es null
     */
    private static double calculateMean(List<Double> numbers) {
        double sum = 0.0;
        

        for (Double number : numbers) {
            if (number == null) {
                throw new IllegalArgumentException("La lista no puede contener valores null");
            }
            sum += number;
        }

        return sum / numbers.size();
    }
    
    /**
     * Calcula la desviación estándar muestral de una lista de números.
     * Utiliza la fórmula: σ = √(Σ(xi - x̄)² / (n-1))
     * 
     * @param numbers lista de números (se asume que no es null ni vacía)
     * @param mean la media previamente calculada de los números
     * @return la desviación estándar muestral de los números
     */
    private static double calculateStandardDeviation(List<Double> numbers, double mean) {
        double sumOfSquaredDifferences = 0.0;
        

        for (Double number : numbers) {
            double difference = number - mean;
            sumOfSquaredDifferences += difference * difference;
        }

        double variance = sumOfSquaredDifferences / (numbers.size() - 1);
        return Math.sqrt(variance);
    }
    
    /**
     * Calcula estadísticas utilizando una CustomLinkedList como entrada.
     * Método de conveniencia que delega al método calculate principal.
     * 
     * @param customList lista personalizada de números
     * @return StatisticsResult con las estadísticas calculadas
     * @see #calculate(List)
     */
    public static StatisticsResult calculateWithCustomList(CustomLinkedList<Double> customList) {
        return calculate(customList);
    }
    
    /**
     * Verifica si un número es válido para cálculos estadísticos.
     * Un número es válido si no es null, NaN o infinito.
     * 
     * @param number el número a validar
     * @return true si el número es válido, false en caso contrario
     */
    public static boolean isValidNumber(Double number) {
        return number != null && !Double.isNaN(number) && !Double.isInfinite(number);
    }
    
    /**
     * Filtra una lista de números, manteniendo solo los valores válidos.
     * Elimina números null, NaN e infinitos.
     * 
     * @param numbers lista de números a filtrar
     * @return nueva CustomLinkedList que contiene solo números válidos
     */
    public static CustomLinkedList<Double> filterValidNumbers(List<Double> numbers) {
        CustomLinkedList<Double> validNumbers = new CustomLinkedList<>();
        
        for (Double number : numbers) {
            if (isValidNumber(number)) {
                validNumbers.add(number);
            }
        }
        
        return validNumbers;
    }
    
    /**
     * Convierte un array de doubles primitivos a una CustomLinkedList.
     * Método de utilidad para facilitar la creación de listas desde arrays.
     * 
     * @param numbers array variable de números primitivos
     * @return nueva CustomLinkedList con los números del array
     */
    public static CustomLinkedList<Double> arrayToCustomList(double... numbers) {
        CustomLinkedList<Double> list = new CustomLinkedList<>();
        for (double number : numbers) {
            list.add(number);
        }
        return list;
    }
}
