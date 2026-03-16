package arreglos;

import java.util.Random;

public class Ejercicio4MayorMenor {
    public static void ejecutar(){
        Random random = new Random();
        int[] numeros = new int[25];
        for (int i = 0; i < numeros.length; i++){
            numeros[i] = random.nextInt(101) - 50;
        }
        int menor = numeros[0];
        int mayor = numeros[0];
        for (int i = 0; i < numeros.length; i++){
            if (numeros[i] < menor){
                menor = numeros[i];
            }
            if (numeros[i] > mayor){
                mayor = numeros[i];
            }
        }
        System.out.println("Arreglo generado:");
        for (int i = 0; i < numeros.length; i++){
            System.out.println(numeros[i] + " ");
        }
        System.out.println("\n");

        System.out.println("Numero menor: " + menor);
        System.out.println("Numero mayor: " + mayor);
    }
}
