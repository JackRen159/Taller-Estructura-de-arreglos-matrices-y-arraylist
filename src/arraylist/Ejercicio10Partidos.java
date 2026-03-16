package arraylist;

import java.util.ArrayList;

public class Ejercicio10Partidos {
    public static void ejecutar(){

        ArrayList<Partido> partidos = new ArrayList<>();

        // Algunos partidos de ejemplo (porque son demasiados)
        partidos.add(new Partido("Barcelona","Girona",0,4));
        partidos.add(new Partido("Real Madrid","Barcelona",2,3));
        partidos.add(new Partido("Granada","Barcelona",2,2));
        partidos.add(new Partido("Barcelona","Valencia",3,2));
        partidos.add(new Partido("Atletico Madrid","Barcelona",5,2));

        // 1 Mostrar partidos donde ganó el visitante

        System.out.println("Partidos donde gano el visitante:");

        for(int i = 0; i < partidos.size(); i++){
            Partido p = partidos.get(i);
            if(p.getGolesVisitante() > p.getGolesLocal()){
                System.out.println(
                        p.getLocal() + " " + p.getGolesLocal() +
                        " - " +
                        p.getVisitante() + " " + p.getGolesVisitante()
                );
            }
        }

        // 2 Contar victorias Barcelona

        int victoriasBarcelona = 0;

        for(int i = 0; i < partidos.size(); i++){
            Partido p = partidos.get(i);
            if(p.getLocal().equals("Barcelona") && p.getGolesLocal() > p.getGolesVisitante()){
                victoriasBarcelona++;
            }
            if(p.getVisitante().equals("Barcelona") && p.getGolesVisitante() > p.getGolesLocal()){
                victoriasBarcelona++;
            }
        }

        System.out.println("Victorias del Barcelona: " + victoriasBarcelona);

        // 3 Eliminar partidos que no son empate

        for(int i = partidos.size()-1; i >= 0; i--){
            Partido p = partidos.get(i);
            if(p.getGolesLocal() != p.getGolesVisitante()){
                partidos.remove(i);
            }
        }

        System.out.println("Partidos que terminaron en empate:");

        for(int i = 0; i < partidos.size(); i++){
            Partido p = partidos.get(i);
            System.out.println(
                    p.getLocal() + " " + p.getGolesLocal() +
                    " - " +
                    p.getVisitante() + " " + p.getGolesVisitante()
            );
        }
        // 4 Contar victorias local

        int victoriasLocal = 0;

        for(int i = 0; i < partidos.size(); i++){
            Partido p = partidos.get(i);
            if(p.getGolesLocal() > p.getGolesVisitante()){
                victoriasLocal++;
            }
        }
        System.out.println("Victorias del equipo local: " + victoriasLocal);
    }
}