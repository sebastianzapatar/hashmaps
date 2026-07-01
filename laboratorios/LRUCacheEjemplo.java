import java.util.LinkedHashMap;
import java.util.Map;

// Un caché LRU (Least Recently Used) descarta el elemento que lleva más tiempo sin ser usado
// cuando se alcanza su capacidad máxima.
public class LRUCacheEjemplo {

    // Extendemos LinkedHashMap para aprovechar su estructura interna
    static class LRUCache<K, V> extends LinkedHashMap<K, V> {
        private final int capacidadMaxima;

        public LRUCache(int capacidadMaxima) {
            // true en el tercer parámetro indica que el orden de la lista ligada
            // interna estará basado en el acceso (access-order), no en la inserción.
            super(capacidadMaxima, 0.75f, true);
            this.capacidadMaxima = capacidadMaxima;
        }

        // Este método es llamado automáticamente por put() y putAll()
        // Si retorna true, se eliminará el elemento más antiguo de la estructura
        @Override
        protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
            return size() > capacidadMaxima;
        }
    }

    public static void main(String[] args) {
        System.out.println("--- Prueba de LRU Cache (Capacidad 3) ---");
        LRUCache<Integer, String> cache = new LRUCache<>(3);

        cache.put(1, "A");
        cache.put(2, "B");
        cache.put(3, "C");
        
        System.out.println("Caché inicial: " + cache); // [1=A, 2=B, 3=C]

        // Accedemos al elemento 1. Como el access-order está activo, el '1' se mueve al final 
        // indicando que es el usado más recientemente.
        cache.get(1);
        System.out.println("Caché tras acceder a '1': " + cache); // [2=B, 3=C, 1=A]

        // Insertamos un cuarto elemento. La capacidad es 3, así que el más antiguo 
        // (el menos usado, que ahora es '2') será eliminado automáticamente.
        cache.put(4, "D");
        System.out.println("Caché tras insertar '4': " + cache); // [3=C, 1=A, 4=D]

        // Accedemos al 3 y luego agregamos un 5.
        cache.get(3);
        cache.put(5, "E");
        System.out.println("Caché tras acceder a '3' e insertar '5': " + cache); // [4=D, 3=C, 5=E]
    }
}
