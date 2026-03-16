package matrices;

public class Ejercicio14Transpuesta {
    public static void ejecutar(){
        int[][] matriz = {{1, 2, 3},{4, 5, 6}};
        int filas = matriz.length;
        int columnas = matriz[0].length;
        int [][] transpuesta = new int[columnas][filas];
        
        for (int i = 0; i < filas; i++){
            for (int j = 0; j < columnas; j++){
                transpuesta[j][i] = matriz[i][j];
            }
        }
        System.out.println("Matriz original:");
        for (int i = 0; i < filas; i++){
            for (int j = 0; j < columnas; j++){
                System.out.println(matriz[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Matriz transpuesta:");
        for (int i = 0; i < columnas; i++){
            for (int j = 0; j < filas; j++){
                System.out.println(transpuesta[i][j] + " ");
            }
            System.out.println();
        }
    }
}
