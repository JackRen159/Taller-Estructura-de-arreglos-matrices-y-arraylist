package arraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class Ejercicio7InsertarOrdenado {
    public static void ejecutar(){
        Scanner consola = new Scanner(System.in);
        ArrayList<Integer> lista = new ArrayList<>();
        // Llenar con 20 pares
        for (int i = 0; i <= 20; i++){
            lista.add(i * 2);
        }
        System.out.println("Lista inicial:");
        for (int i = 0; i < lista.size(); i++){
            System.out.println(lista.get(i) + " ");
        }
        // Insertar numero
        System.out.println("\nIngrese numero a insertar: ");
        int num = Integer.parseInt(consola.nextLine()); //Costumbre mia de siempre parsear
        int posicion = 0;
        while (posicion < lista.size() && lista.get(posicion) < num){
            posicion++;
        }
        lista.add(posicion, num);
        System.out.println("Lista despues de insertar:");
        for (int i = 0; i < lista.size(); i++){
            System.out.println(lista.get(i) + " ");
        }
        // Eliminar numero
        System.out.println("\nNumero a eliminar: ");
        int eliminar = Integer.parseInt(consola.nextLine());
        lista.remove(Integer.valueOf(eliminar));
        System.out.println("Lista final:");
        for (int i = 0; i < lista.size(); i++){
            System.out.println(lista.get(i) + " ");
        }
        System.out.println();
    }
}
