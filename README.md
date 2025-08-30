# Calculadora de Estadísticas con LinkedList Personalizada
## Autor **Josué Hernández**

## Descripción

Este proyecto implementa un programa para calcular la **media** y **desviación estándar** de conjuntos de números reales, utilizando una implementación personalizada de `LinkedList`.


## Características Principales

- ✅ **LinkedList personalizada** compatible con `java.util.List<E>`
- ✅ **Cálculos estadísticos precisos** usando fórmulas matemáticas estándar
- ✅ **Lectura de archivos** en múltiples formatos (TXT, CSV)
- ✅ **10 tests optimizados** incluyendo los casos obligatorios del enunciado
- ✅ **Interfaz de línea de comandos** simple y eficiente
- ✅ **Validación robusta** de datos y manejo de errores
- ✅ **Build con Maven** para compilación y testing profesional

## Fórmulas Matemáticas

### Media (Promedio)
```
x̄ = Σxi / n
```
Donde:
- `xi` = cada valor en el conjunto de datos
- `n` = número total de valores
- `Σ` = sumatoria

### Desviación Estándar
```
σ = √(Σ(xi - x̄)² / (n-1))
```
Donde:
- `xi` = cada valor en el conjunto de datos
- `x̄` = media del conjunto de datos
- `n` = número total de valores

## Arquitectura del Sistema

### Diagrama 

```
┌─────────────────────────────────────┐
│            Main                     │
│  ┌─────────────────────────────────┐│
│  │  • main(String[] args)          ││
│  │  • procesarArchivos(String[])   ││
│  │  • procesarArchivo(String)      ││
│  └─────────────────────────────────┘│
└─────────────────────────────────────┘
                    │
                    │ uses
                    ▼
┌─────────────────────────────────────┐
│        NumberFileReader             │
│  ┌─────────────────────────────────┐│
│  │  • readNumbersFromFile()        ││
│  │  • readNumbersFromCSV()         ││
│  │  • readNumbersFromFileOnePer..()││
│  │  • isFileReadable()             ││
│  └─────────────────────────────────┘│
└─────────────────────────────────────┘
                    │
                    │ returns
                    ▼
┌─────────────────────────────────────┐
│      CustomLinkedList<E>            │
│  ┌─────────────────────────────────┐│
│  │  implements List<E>             ││
│  │  • Node<E> head, tail           ││
│  │  • int size                     ││
│  │  • add(), remove(), get()       ││
│  │  • iterator(), listIterator()   ││
│  │  • toArray(), contains()        ││
│  └─────────────────────────────────┘│
└─────────────────────────────────────┘
                    │
                    │ processed by
                    ▼
┌─────────────────────────────────────┐
│      StatisticsCalculator           │
│  ┌─────────────────────────────────┐│
│  │  • calculate(List<Double>)      ││
│  │  • calculateMean()              ││
│  │  • calculateStandardDeviation() ││
│  │  • isValidNumber()              ││
│  │  • arrayToCustomList()          ││
│  └─────────────────────────────────┘│
└─────────────────────────────────────┘
                    │
                    │ returns
                    ▼
┌─────────────────────────────────────┐
│       StatisticsResult              │
│  ┌─────────────────────────────────┐│
│  │  • double mean                  ││
│  │  • double standardDeviation     ││
│  │  • int sampleSize               ││
│  │  • toFormattedString()          ││
│  └─────────────────────────────────┘│
└─────────────────────────────────────┘
```

### Componentes del Sistema

#### 1. `CustomLinkedList<E>`
- **Propósito**: Implementación personalizada de lista enlazada doblemente ligada
- **Características**: 
  - Compatible con `java.util.List<E>`
  - Implementa todos los métodos requeridos por Collections API
  - Soporte completo para iteradores y list iterators
  - Optimizada para inserción/eliminación O(1) en extremos

#### 2. `StatisticsCalculator`
- **Propósito**: Realiza cálculos estadísticos usando las fórmulas matemáticas estándar
- **Características**:
  - Cálculo de media aritmética
  - Cálculo de desviación estándar muestral (n-1)
  - Validación de números (NaN, Infinity, null)
  - Métodos estáticos para facilidad de uso

#### 3. `NumberFileReader`
- **Propósito**: Lee números desde archivos de texto en diversos formatos
- **Formatos soportados**:
  - Archivos de texto plano (un número por línea)
  - Archivos CSV con headers opcionales
  - Múltiples separadores (espacio, coma, punto y coma, tab)

#### 4. `StatisticsResult`
- **Propósito**: Encapsula los resultados de cálculos estadísticos
- **Características**:
  - Inmutable (final fields)
  - Formateo legible para presentación
  - Implementa equals() y hashCode()

#### 5. `Main`
- **Propósito**: Programa principal simplificado para procesamiento de archivos
- **Características**:
  - Procesamiento por línea de comandos
  - Detección automática de formato de archivo
  - Manejo de errores y validación

## Instalación y Ejecución

### Requisitos
- Java 17 o superior
- Maven 3.8 o superior

### Clonar el repositorio
```bash
git clone https://github.com/Josuehmz/Genericos-y-Lambda
cd genericos-y-lambda
```

### Compilar el proyecto
```bash
mvn clean compile
```

### Ejecutar tests
```bash
mvn test
```

### Crear JAR ejecutable
```bash
mvn clean package
```

### Ejecutar el programa principal
```bash
# Con Maven
mvn exec:java -Dexec.args="archivo1.txt archivo2.csv"

# Con JAR compilado
java -jar target/genericos-lambda-1.0.0.jar archivo1.txt archivo2.csv

# Con clases compiladas
java -cp target/classes edu.estadisticas.Main archivo1.txt archivo2.csv
```

### Generar Javadoc
```bash
mvn javadoc:javadoc
```
La documentación se generará en `target/site/apidocs/`

### Acceder a la Documentación Javadoc
Una vez generada la documentación, puedes acceder a ella en tu navegador:

#### Windows:
```bash
# Abrir directamente en el navegador predeterminado
start target/site/apidocs/index.html

# O navegar manualmente al archivo
explorer target\site\apidocs
```

#### macOS:
```bash
# Abrir directamente en el navegador predeterminado
open target/site/apidocs/index.html
```

#### Linux:
```bash
# Abrir directamente en el navegador predeterminado
xdg-open target/site/apidocs/index.html

# O con un navegador específico
firefox target/site/apidocs/index.html
google-chrome target/site/apidocs/index.html
```
## Uso del Programa

### Línea de Comandos
```bash
# Procesar un archivo
java -cp target/classes edu.estadisticas.Main datos.txt

# Procesar múltiples archivos
java -cp target/classes edu.estadisticas.Main datos1.txt datos2.csv datos3.txt

# Mostrar ayuda
java -cp target/classes edu.estadisticas.Main
```

### Formatos de Archivo Soportados

#### Archivo de texto (.txt)
```
# Comentarios
160
591
114
229
230
```

#### Archivo CSV (.csv)
```
Estimate Proxy Size,Development Hours
160,15.0
591,69.9
114,6.5
229,22.4
```

## Tests Obligatorios del Enunciado

Los tests obligatorios se ejecutan con Maven y están implementados como tests unitarios:

### Test 1: Tabla 1 - Columna 1 (Estimate Proxy Size)
- **Datos**: [160, 591, 114, 229, 230, 270, 128, 1657, 624, 1503]
- **Media esperada**: 550.6
- **Desviación estándar esperada**: 572.03

### Test 2: Tabla 1 - Columna 2 (Development Hours)
- **Datos**: [15.0, 69.9, 6.5, 22.4, 28.4, 65.9, 19.4, 198.7, 38.8, 138.2]
- **Media esperada**: 60.32
- **Desviación estándar esperada**: 62.26

### Ejecutar solo los tests obligatorios:
```bash
mvn test -Dtest="StatisticsCalculatorTest#testTabla1Columna1,StatisticsCalculatorTest#testTabla1Columna2"
```

## Estructura del Proyecto

```
genericos-y-lambda/
├── pom.xml
├── README.md
├── LICENSE
├── src/
│   ├── main/
│   │   ├── java/edu/estadisticas/
│   │   │   ├── Main.java
│   │   │   ├── CustomLinkedList.java
│   │   │   ├── StatisticsCalculator.java
│   │   │   ├── StatisticsResult.java
│   │   │   └── NumberFileReader.java
│   │   └── resources/
│   └── test/
│       ├── java/edu/estadisticas/
│       │   ├── CustomLinkedListTest.java
│       │   ├── StatisticsCalculatorTest.java
│       │   └── NumberFileReaderTest.java
│       └── resources/
│           ├── tabla1_columna1.txt
│           ├── tabla1_columna2.txt
│           ├── tabla1_datos_completos.csv
│           └── tabla3_ejemplo.txt
```

## Suite de Tests (10 tests optimizados)

### StatisticsCalculatorTest (2 tests)
- ✅ `testTabla1Columna1()` - **Test obligatorio** con datos de Tabla 1, Columna 1
- ✅ `testTabla1Columna2()` - **Test obligatorio** con datos de Tabla 1, Columna 2

### CustomLinkedListTest (5 tests)
- ✅ `testBasicOperations()` - Operaciones básicas (add, size, get)
- ✅ `testAddRemoveOperations()` - Funciones de eliminación
- ✅ `testIterator()` - Compatibilidad con Iterator
- ✅ `testCollectionsAPICompatibility()` - Compatibilidad con Collections.sort()
- ✅ `testIndexOutOfBounds()` - Manejo de errores de índice

### NumberFileReaderTest (3 tests)  
- ✅ `testLecturaTabla1Columna1()` - Lectura de archivos TXT
- ✅ `testLecturaCSVColumna1()` - Lectura de archivos CSV
- ✅ `testArchivoInexistente()` - Manejo de errores de archivos

## Ejemplo de Salida

```
Calculadora de Estadísticas - Procesando archivos...

Procesando: datos.txt
Detectado archivo CSV - usando columna 0 con header
✅ Resultado:
   Números procesados: 10
   Media: 550.60
   Desviación Estándar: 572.03

Procesando: datos2.txt
✅ Resultado:
   Números procesados: 10  
   Media: 60.32
   Desviación Estándar: 62.26
```

## Resultados de Tests Obligatorios

```bash
mvn test
[INFO] Tests run: 10, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

```
Tabla 1 - Columna 1 (Estimate Proxy Size):
Media calculada: 550.6 (esperada: 550.6)
Desv. Est. calculada: 572.026844746915 (esperada: 572.03)

Tabla 1 - Columna 2 (Development Hours):
Media calculada: 60.32000000000001 (esperada: 60.32)
Desv. Est. calculada: 62.25583060601187 (esperada: 62.26)
```

## Decisiones de Diseño

### 1. Implementación de LinkedList
- **Doblemente enlazada**: Permite navegación bidireccional eficiente
- **Head y tail pointers**: O(1) para inserción/eliminación en extremos
- **Implementación completa de List<E>**: Garantiza compatibilidad con Collections API
- **Iteradores robustos**: Soporte para modificación durante iteración

### 2. Cálculos Estadísticos
- **Precisión**: Uso de `double` para mantener precisión en cálculos
- **Fórmula estándar**: Desviación estándar muestral (n-1) según literatura
- **Validación**: Verificación de NaN, Infinity y valores null
- **Inmutabilidad**: StatisticsResult es inmutable para thread-safety

### 3. Lectura de Archivos
- **Flexibilidad**: Soporte para múltiples formatos y separadores
- **Robustez**: Manejo completo de errores de I/O y formato
- **Eficiencia**: Lectura streaming para archivos grandes
- **Compatibilidad**: Funciona con diferentes encodings y formatos

### 4. Arquitectura General
- **Separación de responsabilidades**: Cada clase tiene un propósito específico
- **Simplicidad**: Main.java simplificado para uso directo
- **Reutilización**: Componentes diseñados para ser reutilizables
- **Testeabilidad**: Diseño que facilita testing unitario



---
