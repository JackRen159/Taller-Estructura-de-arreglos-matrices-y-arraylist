package matrices;

import java.util.Random;
import java.util.Scanner;

public class Ejercicio15IntercambiarFilas {
    public static void ejecutar(){
        Random random = new Random();
        Scanner consola = new Scanner(System.in);

        System.out.println("Digite el numero de filas: ");
        int filas = Integer.parseInt(consola.nextLine());
        System.out.println("Digite el numero de columnas: ");
        int columnas = Integer.parseInt(consola.nextLine());

        int[][] matriz = new int[filas][columnas];
        for (int i = 0; i < filas; i++){
            for (int j = 0; j < columnas; j++){
                matriz[i][j] = random.nextInt(10);
            }
        }
        int[] temp = matriz[0];
        matriz[0] = matriz[1];
        matriz[1] = temp;

        System.out.println("Matriz despues del intercambio:");
        for (int i = 0; i < filas; i++){
            for (int j = 0; j < columnas; j++){
                System.out.println(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}
