package arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Ejercicio9OrdenarSeparar {
    public static void ejecutar(){

        Random random = new Random();
        ArrayList<Integer> lista = new ArrayList<>();

        for(int i = 0; i < 20; i++){
            lista.add(random.nextInt(100) + 1);
        }

        System.out.println("Lista original:");

        for(int i = 0; i < lista.size(); i++){
            System.out.print(lista.get(i) + " ");
        }

        // Ordenar ascendente
        Collections.sort(lista);

        System.out.println("\nOrden ascendente:");

        for(int i = 0; i < lista.size(); i++){
            System.out.print(lista.get(i) + " ");
        }

        // ordenar descendente
        Collections.reverse(lista);

        System.out.println("\nOrden descendente:");

        for(int i = 0; i < lista.size(); i++){
            System.out.print(lista.get(i) + " ");
        }

        ArrayList<Integer> pares = new ArrayList<>();
        ArrayList<Integer> impares = new ArrayList<>();

        for(int i = 0; i < lista.size(); i++){
            if(lista.get(i) % 2 == 0){
                pares.add(lista.get(i));
            }
            else{
                impares.add(lista.get(i));
            }
        }

        System.out.println("\nPares:");

        for(int i = 0; i < pares.size(); i++){
            System.out.print(pares.get(i) + " ");
        }

        System.out.println("\nImpares:");

        for(int i = 0; i < impares.size(); i++){
            System.out.print(impares.get(i) + " ");
        }

        System.out.println();
    }
}
