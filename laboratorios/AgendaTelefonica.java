import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class AgendaTelefonica {

    public static void main(String[] args) {
        // La llave es el nombre (String) y el valor es el número de teléfono (String)
        Map<String, String> agenda = new HashMap<>();

        // Datos iniciales
        agenda.put("Ana", "555-1234");
        agenda.put("Luis", "555-5678");
        agenda.put("Carlos", "555-9012");

        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Agenda Telefónica ---");
        
        while (true) {
            System.out.print("Ingrese un nombre a buscar (o 'salir' para terminar): ");
            String nombre = scanner.nextLine();

            if (nombre.equalsIgnoreCase("salir")) {
                break;
            }

            // Búsqueda en O(1)
            if (agenda.containsKey(nombre)) {
                System.out.println("El número de " + nombre + " es: " + agenda.get(nombre));
            } else {
                System.out.println("No se encontró a " + nombre + " en la agenda.");
                System.out.print("¿Desea agregarlo? (s/n): ");
                String respuesta = scanner.nextLine();
                
                if (respuesta.equalsIgnoreCase("s")) {
                    System.out.print("Ingrese el número de teléfono: ");
                    String telefono = scanner.nextLine();
                    agenda.put(nombre, telefono);
                    System.out.println("¡Contacto guardado exitosamente!");
                }
            }
            System.out.println();
        }
        
        System.out.println("Contactos actuales en la agenda:");
        // Imprimiendo todos los contactos
        for (Map.Entry<String, String> contacto : agenda.entrySet()) {
            System.out.println("- " + contacto.getKey() + ": " + contacto.getValue());
        }
        
        scanner.close();
    }
}
