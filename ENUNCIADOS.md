# Enunciados de los Laboratorios y Proyecto

Este documento contiene los enunciados de los ejercicios prácticos para el Tema 1. Haz clic en el nombre de cada archivo para abrirlo y comenzar a programar tu solución.

## Laboratorios (Práctica de Colecciones Nativas)

1. **[ContadorPalabras.java](./laboratorios/ContadorPalabras.java)**
   * **Enunciado:** Escribe un programa que reciba un texto (cadena de caracteres) y cuente cuántas veces aparece cada palabra en él. Utiliza un `HashMap` donde la llave sea la palabra y el valor sea la frecuencia.

2. **[DeteccionDuplicados.java](./laboratorios/DeteccionDuplicados.java)**
   * **Enunciado:** Dada una lista de números enteros, determina si existe algún número duplicado en la lista. Implementa una solución en tiempo O(n) utilizando un `HashSet`.

3. **[Anagramas.java](./laboratorios/Anagramas.java)**
   * **Enunciado:** Dada una lista de palabras, agrupa aquellas que sean anagramas entre sí (por ejemplo, "amor" y "roma"). Utiliza un `HashMap` donde la llave sea la palabra ordenada alfabéticamente y el valor sea una lista de palabras que coinciden con esa llave.

4. **[AgendaTelefonica.java](./laboratorios/AgendaTelefonica.java)**
   * **Enunciado:** Crea una simulación de una agenda telefónica que permita agregar contactos (nombre y teléfono), buscar el teléfono de un contacto por su nombre, y eliminar contactos, todo en tiempo constante O(1) usando un `HashMap`.

5. **[TablaSimbolos.java](./laboratorios/TablaSimbolos.java)**
   * **Enunciado:** Simula el comportamiento de una "Tabla de Símbolos" de un compilador. Asocia nombres de variables (identificadores) con su información técnica (tipo de dato y alcance). Debe permitir definir variables y consultar si una variable ha sido declarada.

6. **[TwoSum.java](./laboratorios/TwoSum.java)**
   * **Enunciado:** Dado un arreglo de enteros y un número objetivo, encuentra los índices de los dos números que suman el objetivo. Resuelve el problema en O(n) guardando los complementos necesarios en un `HashMap`.

7. **[LRUCacheEjemplo.java](./laboratorios/LRUCacheEjemplo.java)**
   * **Enunciado:** Implementa un sistema de caché con una capacidad máxima que descarte automáticamente el elemento que lleva más tiempo sin ser utilizado. Aprovecha la clase `LinkedHashMap` de Java y su modo de ordenamiento por acceso (`access-order`).

8. **[PrimerCaracterUnico.java](./laboratorios/PrimerCaracterUnico.java)**
   * **Enunciado:** Dada una cadena de texto, encuentra el índice del primer carácter que no se repite en toda la cadena. Utiliza un `LinkedHashMap` para contar las frecuencias de los caracteres y preservar el orden en el que aparecieron.

9. **[ConjuntoUnico.java](./laboratorios/ConjuntoUnico.java)**
   * **Enunciado:** Crea una clase `Estudiante` con un atributo `codigoUnico`. Sobrescribe correctamente los métodos `hashCode()` y `equals()` para garantizar que un `HashSet` rechace agregar a dos estudiantes distintos que compartan el mismo código único.

---

## Proyecto Final: Tabla Hash desde Cero

* **Archivos base:** [MiTablaHash.java](./proyecto/MiTablaHash.java) y [MainProyecto.java](./proyecto/MainProyecto.java)
* **Enunciado del Proyecto:** Construir una Tabla Hash genérica desde cero en Java utilizando arreglos y listas enlazadas.
* **Requisitos:**
  1. Utilizar el método de **Encadenamiento Separado** (Separate Chaining) para manejar las colisiones.
  2. Soportar tipos genéricos `<K, V>`.
  3. Implementar operaciones básicas: `put(K llave, V valor)`, `get(K llave)`, y `remove(K llave)`.
  4. Implementar control del **Factor de Carga**: Si el número de elementos supera el 70% de la capacidad del arreglo (load factor > 0.7), la tabla debe redimensionarse automáticamente (rehashing) duplicando su capacidad.
