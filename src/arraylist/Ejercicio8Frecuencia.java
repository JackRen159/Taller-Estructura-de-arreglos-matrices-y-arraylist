package arraylist;

import java.util.ArrayList;
import java.util.Random;

public class Ejercicio8Frecuencia {

    public static void ejecutar(){

        Random random = new Random();

        ArrayList<Integer> lista = new ArrayList<>();

        // generar 100 numeros
        for(int i = 0; i < 100; i++){

            lista.add(random.nextInt(20) + 1);
        }

        int numeroMasFrecuente = 0;
        int mayorFrecuencia = 0;

        System.out.println("Numero  Frecuencia");

        for(int num = 1; num <= 20; num++){

            int contador = 0;

            for(int i = 0; i < lista.size(); i++){

                if(lista.get(i) == num){

                    contador++;
                }
            }

            System.out.println(num + "       " + contador);

            if(contador > mayorFrecuencia){

                mayorFrecuencia = contador;
                numeroMasFrecuente = num;
            }
        }

        System.out.println("Numero mas repetido: " + numeroMasFrecuente);
    }
}
