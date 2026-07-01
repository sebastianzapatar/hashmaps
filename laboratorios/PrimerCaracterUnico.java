import java.util.LinkedHashMap;
import java.util.Map;

public class PrimerCaracterUnico {

    public static int primerCaracterUnico(String s) {
        // LinkedHashMap mantiene el orden de inserción de las llaves
        // Esto es útil si quisiéramos iterar sobre él después, aunque
        // en este algoritmo iteramos sobre el string de nuevo.
        Map<Character, Integer> frecuencias = new LinkedHashMap<>();

        // 1. Contar la frecuencia de cada caracter
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            frecuencias.put(c, frecuencias.getOrDefault(c, 0) + 1);
        }

        // 2. Volver a recorrer el string y encontrar el primero que tenga frecuencia 1
        for (int i = 0; i < s.length(); i++) {
            if (frecuencias.get(s.charAt(i)) == 1) {
                return i; // Retornamos el índice del primer carácter único
            }
        }

        return -1; // No se encontraron caracteres únicos
    }

    public static void main(String[] args) {
        String texto1 = "programacion";
        String texto2 = "aabbcc";

        System.out.println("Texto: '" + texto1 + "'");
        int indice1 = primerCaracterUnico(texto1);
        if (indice1 != -1) {
            System.out.println("El primer carácter único es '" + texto1.charAt(indice1) + "' en el índice " + indice1);
        } else {
            System.out.println("No hay caracteres únicos.");
        }
        
        System.out.println("\nTexto: '" + texto2 + "'");
        int indice2 = primerCaracterUnico(texto2);
        if (indice2 != -1) {
            System.out.println("El primer carácter único es '" + texto2.charAt(indice2) + "' en el índice " + indice2);
        } else {
            System.out.println("No hay caracteres únicos.");
        }
    }
}
