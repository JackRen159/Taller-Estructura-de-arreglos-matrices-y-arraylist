package matrices;

import java.util.Random;

public class Ejercicio13MatrizSimetrica {
    public static void ejecutar(){
        Random random = new Random();

        int n = 3;

        int[][] matriz = new int[n][n];

        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                matriz[i][j] = random.nextInt(10);
                System.out.println(matriz[i][j] + " ");
            }
            System.out.println();
        }
        boolean simetrica = true;
        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                if (matriz[i][j] != matriz[j][i]){
                    simetrica = false;
                }
            }
        }
        if (simetrica){
        System.out.println("La matriz es simetrica");
        } else {
            System.out.println("La matriz no es simetrica");
        }
        System.out.println("Esquinas:");

        System.out.println(matriz[0][0]);
        System.out.println(matriz[0][n-1]);
        System.out.println(matriz[n-1][0]);
        System.out.println(matriz[n-1][n-1]);
    }
}
