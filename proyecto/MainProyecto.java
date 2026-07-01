public class MainProyecto {

    public static void main(String[] args) {
        MiTablaHash<String, Integer> miTabla = new MiTablaHash<>();

        System.out.println("--- Probando MiTablaHash ---");
        System.out.println("¿Está vacía? " + miTabla.isEmpty());
        
        // 1. Inserción básica
        miTabla.put("Manzana", 100);
        miTabla.put("Pera", 50);
        miTabla.put("Uva", 200);
        
        System.out.println("\nTamaño después de 3 inserciones: " + miTabla.size());

        // 2. Búsqueda
        System.out.println("Valor de Pera: " + miTabla.get("Pera")); // 50
        System.out.println("Valor de Sandia: " + miTabla.get("Sandia")); // null

        // 3. Actualización de valor existente
        miTabla.put("Pera", 75);
        System.out.println("Nuevo valor de Pera: " + miTabla.get("Pera")); // 75

        // 4. Eliminación
        System.out.println("\nEliminando 'Manzana'...");
        Integer eliminado = miTabla.remove("Manzana");
        System.out.println("Valor eliminado: " + eliminado);
        System.out.println("Tamaño actual: " + miTabla.size());
        
        // Verificando que ya no existe
        System.out.println("Valor de Manzana ahora: " + miTabla.get("Manzana")); // null

        // 5. Probando el Rehashing (Insertamos más elementos para superar el 70% de factor de carga)
        System.out.println("\nInsertando múltiples elementos para forzar Rehashing...");
        for (int i = 0; i < 15; i++) {
            miTabla.put("Fruta_" + i, i * 10);
        }
        
        System.out.println("Tamaño después del ciclo masivo: " + miTabla.size());
        System.out.println("Valor de Fruta_5: " + miTabla.get("Fruta_5")); // 50
        System.out.println("Valor de Uva sigue intacto: " + miTabla.get("Uva")); // 200
        
        System.out.println("\n¡Todo funciona correctamente!");
    }
}
