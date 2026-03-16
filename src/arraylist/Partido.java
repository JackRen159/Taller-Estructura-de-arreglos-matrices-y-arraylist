package arraylist;

public class Partido {
    private String local;
    private String visitante;
    private int golesLocal;
    private int golesVisitante;

    public Partido(String local, String visitante, int golesLocal, int golesVisitante){
        this.local = local;
        this.visitante = visitante;
        setGolesLocal(golesLocal);
        setGolesVisitante(golesVisitante);
    }
    public String getLocal(){
        return local;
    }
    public void setLocal(String local){
        this.local = local;
    }
    public String getVisitante(){
        return visitante;
    }
    public void setVisitante(String visitante){
        this.visitante = visitante;
    }
    public int getGolesLocal(){
        return golesLocal;
    }
    public void setGolesLocal(int golesLocal){
        if (golesLocal >= 0){
            this.golesLocal = golesLocal;
        } else {
            System.out.println("Error, los goles del equipo local no pueden ser negativos");
            this.golesLocal = 0;
        }
    }
    public int getGolesVisitante(){
        return golesVisitante;
    }
    public void setGolesVisitante(int golesVisitante){
        if (golesVisitante >= 0){
            this.golesVisitante = golesVisitante;
        } else {
            System.out.println("Error, los goles del equipo visitante no pueden ser negativos");
            this.golesVisitante = 0;
        }
    }
}
