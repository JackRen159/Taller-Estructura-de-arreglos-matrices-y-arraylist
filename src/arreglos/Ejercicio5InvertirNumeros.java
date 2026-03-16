package arreglos;

import java.util.Random;

public class Ejercicio5InvertirNumeros {
    public static void ejecutar(){
        Random random = new Random();
        int[] numeros = new int[20];
        int[] invertidos = new int[20];
        
        for (int i = 0; i < numeros.length; i++){
            numeros[i] = random.nextInt(900) + 100;
            invertidos[i] = invertirNumero(numeros[i]);
        }
        System.out.println("Arreglo original:");
        for (int i = 0; i < numeros.length; i++){
            System.out.println(numeros[i] + " ");
        }
        System.out.println("\nArreglo invertido:");
        for (int i = 0; i < invertidos.length; i++){
            System.out.println(invertidos[i] + " ");
        }
        System.out.println();
    }
    public static int invertirNumero(int num){
        int invertido = 0;
        while (num > 0){
            int digito = num % 10;
            invertido = invertido * 10 + digito;
            num = num / 10;
        }
        return invertido;
    }
}
