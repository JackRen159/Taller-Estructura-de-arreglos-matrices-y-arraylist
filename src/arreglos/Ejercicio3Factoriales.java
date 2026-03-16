package arreglos;

import java.util.Random;

public class Ejercicio3Factoriales {
    public static void ejecutar(){

        Random random = new Random();
        int n = 5; // Cantidad de numeros

        int[] numeros = new int[n];
        long[] factoriales = new long[n];

        // Generar numeros aleatorios
        for(int i = 0; i < numeros.length; i++){
            numeros[i] = random.nextInt(6) + 1;
            factoriales[i] = factorial(numeros[i]);
        }
        System.out.println("Arreglo de numeros:");
        for(int i = 0; i < numeros.length; i++){
            System.out.println(numeros[i] + " ");
        }
        System.out.println("\nArreglo de factoriales:");
        for(int i = 0; i < factoriales.length; i++){
            System.out.println(factoriales[i] + " ");
        }
        System.out.println();
    }
    // Metodo para calcular factorial
    public static long factorial(int num){
        long resultado = 1;
        for (int i = 1; i <= num; i++){
            resultado = resultado * i;
        }
        return resultado;
    }
}
