package arreglos;

public class Ejercicio1Primos {
    public static void ejecutar(){
        // Arreglo inicializado directamente
        int[] primos = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29};

        System.out.println("Primeros 10 numeros primos:");

        // Recorremos el arreglo
        for (int i = 0; i < primos.length; i++){
            System.out.println(primos[i] + " ");
        }
        System.out.println();
    }
}
