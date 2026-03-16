package matrices;

import java.util.Random;

public class Ejercicio12DiagonalSecundaria {
    public static void ejecutar(){
        Random random = new Random();
        int n = 4;
        int[][] matriz = new int[n][n];
        int suma = 0;
        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                matriz[i][j] = random.nextInt(101) - 50;
                System.out.println(matriz[i][j] + " ");
                if (i + j == n - 1){
                    suma += matriz[i][j];
                }
            }
            System.out.println();
        }
        System.out.println("Suma diagonal secundaria: " + suma);
    }
}
