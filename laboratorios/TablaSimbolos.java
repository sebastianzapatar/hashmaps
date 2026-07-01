import java.util.HashMap;
import java.util.Map;

public class TablaSimbolos {

    // Clase auxiliar para guardar la información del símbolo
    static class InfoSimbolo {
        String tipo;
        int alcance; // 0 para global, 1 para local, etc.

        public InfoSimbolo(String tipo, int alcance) {
            this.tipo = tipo;
            this.alcance = alcance;
        }

        @Override
        public String toString() {
            return "{tipo: '" + tipo + "', alcance: " + alcance + "}";
        }
    }

    public static void main(String[] args) {
        // La llave es el identificador (nombre de la variable)
        // El valor es la información asociada (tipo de dato, alcance, etc.)
        Map<String, InfoSimbolo> tabla = new HashMap<>();

        System.out.println("--- Compilando... ---");

        // Simulando que el analizador léxico/sintáctico encuentra variables:
        // int contador; (global)
        tabla.put("contador", new InfoSimbolo("int", 0));
        
        // float promedio; (local)
        tabla.put("promedio", new InfoSimbolo("float", 1));
        
        // String nombre; (local)
        tabla.put("nombre", new InfoSimbolo("String", 1));

        System.out.println("\nTabla de Símbolos construida:");
        for (Map.Entry<String, InfoSimbolo> simbolo : tabla.entrySet()) {
            System.out.println("ID: " + simbolo.getKey() + " -> " + simbolo.getValue());
        }

        System.out.println("\n--- Análisis Semántico ---");
        // Simulando que encontramos una variable en el código y verificamos su tipo
        String idBuscado = "promedio";
        
        if (tabla.containsKey(idBuscado)) {
            System.out.println("La variable '" + idBuscado + "' ha sido declarada previamente.");
            System.out.println("Su tipo es: " + tabla.get(idBuscado).tipo);
        } else {
            System.out.println("Error Semántico: La variable '" + idBuscado + "' NO ha sido declarada.");
        }
    }
}
