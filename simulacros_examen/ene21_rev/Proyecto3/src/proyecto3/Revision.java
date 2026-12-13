package proyecto3;

/**
 *
 * @author laura
 */
public class Revision {
    //3 libres
    //los 3 revisan teoria y practicas
    //dos revisan practicas a la vez
    //estudiantes practicas prioridad si pueden entrar
    
    private int libres=3;
    private int practicasDentro=0;
    private int practicasEsperando=0;
    
    public synchronized void EntraPracticas(int id) throws InterruptedException {
        practicasEsperando++;
        while(libres==0 ||practicasDentro==2){
            wait();
        }
        practicasEsperando--;
        libres--;
        practicasDentro++;
        System.out.println("Alumno revisa practicas "+id+" dentro, hay "+practicasDentro+"/2 revisando practicas");
    }
    
    public synchronized void SalePracticas(int id) {
        libres++;
        practicasDentro--;
        System.out.println("Alumno revisa practicas "+id+" se va, hay "+practicasDentro+"/2 revisando practicas");
        notifyAll();
    }

    public synchronized void EntraTeoria(int id) throws InterruptedException {
        while(libres==0 ||(practicasEsperando>0 && (practicasDentro<2) &&libres>0)){
            wait();
        }
        libres--;
        System.out.println("Alumno revisa teoria "+id+" dentro");
    }

    public synchronized void SaleTeoria(int id) {
        libres++;
        System.out.println("Alumno revisa teoria "+id+" se va");
        notifyAll();
    }
}
