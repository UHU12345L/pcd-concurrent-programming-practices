package proyecto4;

/**
 *
 * @author laura
 */
public class Revision {
    MiCanvas cv;
    public Revision(MiCanvas cv) {
        this.cv=cv;
    }
    //3 libres
    //los 3 revisan teoria y practicas
    //dos revisan practicas a la vez
    //estudiantes practicas prioridad si pueden entrar
    
    private int libres=3;
    private int practicasDentro=0;
    private int practicasEsperando=0;
    
    public synchronized void EntraPracticas(int id) throws InterruptedException {
        cv.mete(cv.colaPracticas, id, 'P');
        practicasEsperando++;
        while(libres==0 ||practicasDentro==2){
            wait();
        }
        cv.saca(cv.colaPracticas, id);
        cv.mete(cv.colaRevision, id, 'P');
        practicasEsperando--;
        libres--;
        practicasDentro++;
        System.out.println("Alumno revisa practicas "+id+" dentro, hay "+practicasDentro+"/2 revisando practicas");
    }
    
    public synchronized void SalePracticas(int id) {
        cv.saca(cv.colaRevision, id);
        libres++;
        practicasDentro--;
        System.out.println("Alumno revisa practicas "+id+" se va, hay "+practicasDentro+"/2 revisando practicas");
        notifyAll();
    }

    public synchronized void EntraTeoria(int id) throws InterruptedException {
        cv.mete(cv.colaTeoria, id, 'T');
        while(libres==0 ||(practicasEsperando>0 && (practicasDentro<2) &&libres>0)){
            wait();
        }
        cv.saca(cv.colaTeoria, id);
        cv.mete(cv.colaRevision, id, 'T');

        libres--;
        System.out.println("Alumno revisa teoria "+id+" dentro");
    }

    public synchronized void SaleTeoria(int id) {
        cv.saca(cv.colaRevision, id);
        libres++;
        System.out.println("Alumno revisa teoria "+id+" se va");
        notifyAll();
    }
}
