package matrices;

import java.util.Random;
import java.util.Scanner;

public class Ejercicio11BuscarNumero {
    public static void ejecutar(){
        Random random = new Random();
        Scanner consola = new Scanner(System.in);

        int m = 4;
        int n = 4;
        int[][] matriz = new int[m][n];
        for (int i = 0; i < m; i++){
            for (int j = 0; j < n; j++){
                matriz[i][j] = random.nextInt(20);
            }
        }
        System.out.println("Matriz:");
        for (int i = 0; i < m; i++){
            for (int j = 0; j < n; j++){
                System.out.println(matriz[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Ingrese numero a buscar: ");
        int numeroBuscar = Integer.parseInt(consola.nextLine());
        boolean encontrado = false;
        for (int i = 0; i < m && !encontrado; i++){
            for (int j = 0; j < n; j++){
                if (matriz[i][j] == numeroBuscar){
                    System.out.println("Encontrado en posicion: [" + i + "][" + j + "]");
                    encontrado = true;
                    break;
                }
            }
        }
        if (!encontrado){
            System.out.println("Numero no encontrado");
        }
    }
}
