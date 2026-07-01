import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Anagramas {

    public static void main(String[] args) {
        String[] palabras = {"amor", "roma", "mora", "gato", "toga", "perro", "ramo"};

        // Mapa para agrupar anagramas
        // La llave será la palabra ordenada alfabéticamente (ej. "amor" -> "amor", "roma" -> "amor")
        // El valor será una lista con todas las palabras originales que corresponden a esa llave.
        Map<String, List<String>> gruposAnagramas = new HashMap<>();

        for (String palabra : palabras) {
            // 1. Convertir a arreglo de caracteres y ordenar
            char[] arregloCaracteres = palabra.toCharArray();
            Arrays.sort(arregloCaracteres);
            String llaveOrdenada = new String(arregloCaracteres);

            // 2. Si la llave no existe, inicializamos una nueva lista
            gruposAnagramas.putIfAbsent(llaveOrdenada, new ArrayList<>());
            
            // 3. Agregamos la palabra original a la lista correspondiente
            gruposAnagramas.get(llaveOrdenada).add(palabra);
        }

        System.out.println("Grupos de anagramas:");
        for (List<String> grupo : gruposAnagramas.values()) {
            if (grupo.size() > 1) {
                System.out.println(grupo);
            }
        }
    }
}
