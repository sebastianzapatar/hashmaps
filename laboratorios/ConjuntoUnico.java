import java.util.HashSet;
import java.util.Set;
import java.util.Objects;

public class ConjuntoUnico {

    // Clase interna para demostrar la unicidad
    static class Estudiante {
        private String codigoUnico;
        private String nombre;

        public Estudiante(String codigoUnico, String nombre) {
            this.codigoUnico = codigoUnico;
            this.nombre = nombre;
        }

        // Para garantizar que el HashSet identifique duplicados correctamente,
        // DEBEMOS sobrescribir equals() y hashCode().
        
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Estudiante que = (Estudiante) o;
            // Dos estudiantes son iguales si tienen el mismo código único
            return Objects.equals(codigoUnico, que.codigoUnico);
        }

        @Override
        public int hashCode() {
            // Generamos el hash basado únicamente en el código único
            return Objects.hash(codigoUnico);
        }

        @Override
        public String toString() {
            return nombre + " (" + codigoUnico + ")";
        }
    }

    public static void main(String[] args) {
        System.out.println("--- Garantizando Unicidad con HashSet ---");

        Set<Estudiante> conjunto = new HashSet<>();

        Estudiante e1 = new Estudiante("A001", "Ana");
        Estudiante e2 = new Estudiante("A002", "Luis");
        
        // ¡Ojo! Este estudiante tiene el mismo código que Ana, aunque diferente nombre.
        Estudiante e3 = new Estudiante("A001", "Ana Maria (Duplicado)");

        System.out.println("Agregando a Ana: " + conjunto.add(e1)); // true
        System.out.println("Agregando a Luis: " + conjunto.add(e2)); // true
        
        // Como sobrescribimos equals y hashCode basados en el 'codigoUnico', 
        // el HashSet detectará a e3 como un duplicado de e1 y NO lo agregará.
        System.out.println("Agregando a Ana Maria (mismo código): " + conjunto.add(e3)); // false

        System.out.println("\nEstudiantes en el conjunto:");
        for (Estudiante e : conjunto) {
            System.out.println("- " + e);
        }
        
        System.out.println("\nTamaño del conjunto: " + conjunto.size()); // Debería ser 2
    }
}
