# Algoritmos de Ordenamiento

Aplicación de escritorio en Java (Swing) que anima cuatro algoritmos de ordenamiento **al mismo tiempo y sobre el mismo arreglo**, para comparar visualmente cómo trabaja cada uno y cuál termina primero.

## Algoritmos incluidos

| Algoritmo | Complejidad promedio |
|-----------|----------------------|
| Burbuja   | O(n²)                |
| Selección | O(n²)                |
| Inserción | O(n²)                |
| QuickSort | O(n log n)           |

## Qué muestra

- Una animación de barras por algoritmo. Las barras en **amarillo** y **rojo** son los dos elementos que se están comparando o intercambiando, y en **verde** el arreglo ya ordenado.
- **Tiempo de animación:** cuánto tarda en pantalla, según la velocidad elegida.
- **Tiempo real:** cuánto tarda el algoritmo sin animación (mediana de varias ejecuciones).
- **Comparaciones** e **intercambios** realizados.
- El orden de llegada de cada algoritmo; el ganador se resalta en dorado.

## Controles

- **Iniciar:** arranca los cuatro algoritmos a la vez.
- **Pausar / Continuar:** detiene y reanuda la animación.
- **Nuevo arreglo:** genera un arreglo aleatorio nuevo.
- **Barras:** cantidad de elementos, de 10 a 300.
- **Velocidad (− / +):** 10 niveles, de 250 ms a 1 ms por paso.

## Requisitos

- JDK 19 o superior.

## Cómo ejecutarlo

**Con NetBeans:** abrir la carpeta del proyecto y presionar *Run* (F6).

**Desde la terminal**, en la carpeta del proyecto:

```bash
javac -encoding UTF-8 -d build/classes src/*/*.java
java -cp build/classes Principal.Principal
```