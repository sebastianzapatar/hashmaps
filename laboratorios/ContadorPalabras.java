import java.util.HashMap;
import java.util.Map;

public class ContadorPalabras {

    public static void main(String[] args) {
        String texto = "hola mundo hola java mundo de la programacion en java";
        System.out.println("Texto original: " + texto);

        // HashMap para guardar la palabra (String) y su frecuencia (Integer)
        Map<String, Integer> frecuencias = new HashMap<>();

        // Separar el texto por espacios
        String[] palabras = texto.split(" ");

        for (String palabra : palabras) {
            // Si la palabra ya existe, obtenemos su cuenta actual y le sumamos 1.
            // Si no existe, usamos 0 como valor por defecto y le sumamos 1.
            frecuencias.put(palabra, frecuencias.getOrDefault(palabra, 0) + 1);
        }

        System.out.println("\nFrecuencia de palabras:");
        for (Map.Entry<String, Integer> entrada : frecuencias.entrySet()) {
            System.out.println(entrada.getKey() + ": " + entrada.getValue());
        }
    }
}
