import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;

public class TwoSum {

    public static int[] encontrarSuma(int[] numeros, int objetivo) {
        // Mapa donde la llave es el número y el valor es su índice en el arreglo
        Map<Integer, Integer> complementos = new HashMap<>();

        for (int i = 0; i < numeros.length; i++) {
            int numeroActual = numeros[i];
            int complementoNecesario = objetivo - numeroActual;

            // Si el complemento necesario ya está en nuestro mapa, hemos encontrado la respuesta
            if (complementos.containsKey(complementoNecesario)) {
                return new int[] { complementos.get(complementoNecesario), i };
            }

            // Si no, guardamos el número actual y su índice para futuras iteraciones
            complementos.put(numeroActual, i);
        }

        // Retornamos un arreglo vacío si no hay solución
        return new int[] {};
    }

    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;

        System.out.println("Arreglo original: " + Arrays.toString(nums));
        System.out.println("Objetivo: " + target);
        
        int[] resultado = encontrarSuma(nums, target);
        
        if (resultado.length == 2) {
            System.out.println("Índices encontrados: " + Arrays.toString(resultado));
            System.out.println("Números: " + nums[resultado[0]] + " + " + nums[resultado[1]] + " = " + target);
        } else {
            System.out.println("No se encontró ninguna pareja que sume " + target);
        }
    }
}
