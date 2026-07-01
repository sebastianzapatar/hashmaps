import java.util.ArrayList;

// Implementación de una Tabla Hash genérica con Encadenamiento Separado
public class MiTablaHash<K, V> {
    
    // Clase interna para representar el nodo de la lista enlazada (Llave-Valor)
    private class HashNodo<K, V> {
        K llave;
        V valor;
        HashNodo<K, V> siguiente;

        public HashNodo(K llave, V valor) {
            this.llave = llave;
            this.valor = valor;
            this.siguiente = null;
        }
    }

    // El arreglo de listas enlazadas
    private ArrayList<HashNodo<K, V>> arreglo;
    private int capacidad; // Tamaño del arreglo
    private int tamaño;    // Número actual de elementos

    public MiTablaHash() {
        this.capacidad = 10;
        this.tamaño = 0;
        this.arreglo = new ArrayList<>();
        
        // Inicializar el arreglo con nulos
        for (int i = 0; i < capacidad; i++) {
            arreglo.add(null);
        }
    }

    public int size() {
        return tamaño;
    }

    public boolean isEmpty() {
        return tamaño == 0;
    }

    // La Función Hash: convierte la llave en un índice válido del arreglo
    private int getIndice(K llave) {
        if (llave == null) return 0;
        int hashCode = llave.hashCode();
        // Aseguramos que el índice sea positivo y esté dentro del rango del arreglo
        int indice = Math.abs(hashCode) % capacidad;
        return indice;
    }

    // Método para insertar o actualizar un valor (O(1) promedio)
    public void put(K llave, V valor) {
        int indice = getIndice(llave);
        HashNodo<K, V> cabeza = arreglo.get(indice);

        // 1. Verificar si la llave ya existe. Si es así, actualizamos su valor.
        HashNodo<K, V> actual = cabeza;
        while (actual != null) {
            if (actual.llave.equals(llave)) {
                actual.valor = valor; // Actualizamos
                return;
            }
            actual = actual.siguiente;
        }

        // 2. Si la llave no existe, insertamos un nuevo nodo al INICIO de la lista.
        tamaño++;
        HashNodo<K, V> nuevoNodo = new HashNodo<>(llave, valor);
        nuevoNodo.siguiente = cabeza;
        arreglo.set(indice, nuevoNodo);

        // 3. Verificar el Factor de Carga (Load Factor). 
        // Si es mayor a 0.7, hacemos Rehashing (duplicar tamaño)
        if ((1.0 * tamaño) / capacidad >= 0.7) {
            rehashing();
        }
    }

    // Método para obtener un valor por su llave (O(1) promedio)
    public V get(K llave) {
        int indice = getIndice(llave);
        HashNodo<K, V> actual = arreglo.get(indice);

        // Recorremos la lista en ese índice buscando la llave
        while (actual != null) {
            if (actual.llave.equals(llave)) {
                return actual.valor;
            }
            actual = actual.siguiente;
        }
        return null; // No se encontró
    }

    // Método para eliminar una llave (O(1) promedio)
    public V remove(K llave) {
        int indice = getIndice(llave);
        HashNodo<K, V> actual = arreglo.get(indice);
        HashNodo<K, V> previo = null;

        while (actual != null) {
            if (actual.llave.equals(llave)) {
                break;
            }
            previo = actual;
            actual = actual.siguiente;
        }

        // Si no se encontró la llave
        if (actual == null) {
            return null;
        }

        tamaño--;

        // Si era el primer elemento de la lista
        if (previo == null) {
            arreglo.set(indice, actual.siguiente);
        } else {
            // Si estaba en medio o al final
            previo.siguiente = actual.siguiente;
        }

        return actual.valor;
    }

    // Método privado para re-estructurar la tabla cuando se llena mucho
    private void rehashing() {
        ArrayList<HashNodo<K, V>> arregloAntiguo = arreglo;
        capacidad = capacidad * 2; // Duplicamos capacidad
        arreglo = new ArrayList<>(capacidad);
        tamaño = 0;

        // Inicializamos el nuevo arreglo
        for (int i = 0; i < capacidad; i++) {
            arreglo.add(null);
        }

        // Re-insertamos todos los nodos en la nueva tabla
        // (sus índices van a cambiar porque la capacidad cambió)
        for (HashNodo<K, V> cabezaLista : arregloAntiguo) {
            while (cabezaLista != null) {
                put(cabezaLista.llave, cabezaLista.valor);
                cabezaLista = cabezaLista.siguiente;
            }
        }
    }
}
