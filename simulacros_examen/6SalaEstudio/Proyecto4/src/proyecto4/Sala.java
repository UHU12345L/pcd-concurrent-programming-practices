package proyecto4;

/**
 *
 * @author Laura
 */
public class Sala {
    //4 mesas
    //individuales ocupan 1 mesa, max 3 individuales salvo que no haya grupo esperando q se permiten 4
    //grupos ocupan 2 mesas, tienen prioridad
    
    private int mesasLibres=4;
    private int dentroIndividual=0;
    private int dentroGrupo=0;
    private int esperandoGrupo=0;
    private MiCanvas cv;
    
    public Sala(MiCanvas cv){
        this.cv=cv;
    }
    
    public synchronized void entraIndividual(int id) throws InterruptedException{
        cv.mete(cv.individual, id, 'I');
        while(mesasLibres==0 || dentroIndividual==4||(esperandoGrupo>0 && dentroIndividual>=3)||(esperandoGrupo>0 &&mesasLibres>=2)){
            wait();
        }
        cv.saca(cv.individual, id);
        cv.mete(cv.sala, id, 'I');
        mesasLibres--;
        dentroIndividual++;
        System.out.println("Individual "+id+" entra, quedan "+mesasLibres+" mesas libres");
    }
    
    public synchronized void saleIndividual(int id){
        cv.saca(cv.sala,id);
        mesasLibres++;
        dentroIndividual--;
        System.out.println("Individual "+id+" sale, quedan "+mesasLibres+" mesas libres");
        notifyAll();
    }
    
    public synchronized void entraGrupo(int id) throws InterruptedException{
        cv.mete(cv.grupo,id, 'G');
        esperandoGrupo++;
        while(mesasLibres<2){
            wait();
        }
        esperandoGrupo--;
        cv.saca(cv.grupo,id);
        cv.mete(cv.sala,id, 'G');
        mesasLibres=mesasLibres-2;
        dentroGrupo++;
        System.out.println("Grupo "+id+" entra, quedan "+mesasLibres+" mesas libres");
    }
    
    public synchronized void saleGrupo(int id){
        cv.saca(cv.sala,id);
        mesasLibres=mesasLibres+2;
        dentroGrupo--;
        System.out.println("Grupo "+id+"sale, quedan "+mesasLibres+" mesas libres");
        notifyAll();
    }
}
