import java.util.HashSet;
import java.util.Set;

public class DeteccionDuplicados {

    public static void main(String[] args) {
        int[] numeros = {1, 5, 8, 9, 2, 5, 8, 10, 1};

        System.out.println("Buscando duplicados en la lista...");

        // Usamos un HashSet porque su operación add() toma O(1) promedio.
        // Y además, add() devuelve false si el elemento ya estaba en el conjunto.
        Set<Integer> vistos = new HashSet<>();
        Set<Integer> duplicados = new HashSet<>();

        for (int numero : numeros) {
            if (!vistos.add(numero)) {
                // Si add devuelve false, es porque ya lo habíamos visto.
                duplicados.add(numero);
            }
        }

        System.out.println("Elementos duplicados encontrados: " + duplicados);
    }
}
