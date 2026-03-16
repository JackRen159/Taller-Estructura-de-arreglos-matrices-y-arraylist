package arraylist;

import java.util.ArrayList;
import java.util.Random;

public class Ejercicio6SumaMedia {
    public static void ejecutar(){
        Random random = new Random();
        ArrayList<Integer> numeros = new ArrayList<>();
        int numero;
        // Generar numeros hasta que salga 10
        do {
            numero = random.nextInt(21) - 10;
            numeros.add(numero);
        } while (numero != 10);
        int suma = 0;
        System.out.println("Numeros generados:");
        for (int i = 0; i < numeros.size(); i++){
            System.out.println(numeros.get(i) + " ");
            suma += numeros.get(i);
        }
        double media = (double) suma / numeros.size();
        System.out.println("\nSuma: " + suma);
        System.out.println("\nMedia: " + media);
    }
}
