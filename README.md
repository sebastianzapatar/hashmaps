# Tema 1: Tablas Hash - Guía del Estudiante

¡Bienvenidos al Tema 1! En este repositorio exploraremos a fondo una de las estructuras de datos más eficientes y utilizadas en el mundo del desarrollo de software: las **Tablas Hash**.

## ¿Qué aprenderás aquí?

El objetivo principal de este módulo es entender cómo las Tablas Hash logran almacenar y recuperar datos en tiempo constante **O(1)**. Aprenderemos tanto la teoría detrás de su funcionamiento como su implementación práctica en Java.

### Conceptos Clave Cubiertos:
1. **La Función Hash:** Qué es, qué la hace "buena" (determinismo, distribución uniforme) y por qué es el corazón de la estructura.
2. **El Contrato `hashCode()` y `equals()`:** Las reglas fundamentales que debes seguir en Java si deseas usar tus propios objetos como llaves o guardarlos en un Conjunto (`Set`).
3. **Manejo de Colisiones:** Comprender el "Principio del Palomar". Las colisiones son inevitables, y aprenderemos a manejarlas principalmente mediante **Encadenamiento Separado** (Separate Chaining).
4. **Factor de Carga y Rehashing:** Cómo y por qué las tablas hash crecen dinámicamente cuando se llenan para no perder su eficiencia.
5. **Colecciones Nativas (API de Java):** Uso en el mundo real de `HashMap`, `HashSet` y `LinkedHashMap`.

## Estructura del Proyecto

Este directorio está diseñado para llevarte desde la teoría hasta la construcción de tu propia estructura de datos:

* **Presentación Interactiva (`index.html`):** 
  Abre este archivo en tu navegador web. Contiene las diapositivas de clase teórica, explicaciones de la API de Java (con referencias a W3Schools) y un **Simulador Interactivo** para que juegues insertando y buscando datos y veas cómo se resuelven las colisiones en vivo.

* **Laboratorios (`/laboratorios/`):**
  Una colección de 9 ejercicios prácticos resueltos en Java. Te servirán como ejemplos perfectos de cómo utilizar diccionarios y conjuntos para resolver problemas reales (como validación de anagramas, caches LRU, o el famoso "Two Sum" de LeetCode).

* **Proyecto Final (`/proyecto/`):**
  El desafío principal del tema. En lugar de usar las clases listas de Java, construirás una `MiTablaHash` desde cero, programando tu propia lógica de arreglos, listas enlazadas, y control de crecimiento (rehashing).

## Enunciados y Ejercicios

¿Listo para programar? Hemos preparado un documento separado con los ejercicios que debes completar.

👉 **[Ver Enunciados de los Laboratorios y el Proyecto Final](./ENUNCIADOS.md)**

*(Nota: En ese documento encontrarás enlaces directos a los archivos `.java` para que puedas abrirlos rápidamente y empezar a codificar).*
