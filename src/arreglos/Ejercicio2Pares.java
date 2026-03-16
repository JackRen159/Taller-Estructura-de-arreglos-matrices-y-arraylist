package arreglos;

public class Ejercicio2Pares {
    public static void ejecutar(){
        int[] pares = new int[100];
        // Llenamos el arreglo con numeros pares
        for (int i = 0; i < pares.length; i++){
            pares[i] = (i + 1) * 2;
        }
        System.out.println("Pares en una sola linea:");
        for (int i = 0; i < pares.length; i++){
            System.out.println(pares[i] + " ");
        }
        System.out.println("\n");
        System.out.println("Pares en 10 lineas:");
        int contador = 0;
        int linea = 1;
        for (int i = 0; i < pares.length; i++){
            System.out.println(pares[i] + " ");
            contador++;
            if (contador == 10){
                System.out.println("Linea " + linea);
                contador = 0;
                linea++;
            }
        }
    }
}
