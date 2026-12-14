package proyecto4;

/**
 *
 * @author laura
 */
public class Pistas {
    MiCanvas cv;
    
    public Pistas(MiCanvas cv) {
        this.cv=cv;
    }
//3 pistas
    //máx 2 dobles
    //dobles tienen prioridad 
    //hay 2 jugadores indivudual (1 partido), 4 jugadores dobles (1partido)
    
    int libres=3;
    int doblesDentro=0;
    int doblesEsperando=0;
    
    public synchronized void EntraDoble(int id) throws InterruptedException {
        cv.mete(cv.colaDoble, id, 'D');
        doblesEsperando++;
        while(libres==0 || doblesDentro==2){
            wait();
        }
        doblesEsperando--;
        cv.saca(cv.colaDoble, id);
        cv.mete(cv.colaPistas, id, 'D');
        libres--;
        doblesDentro++;
        System.out.println("Dobles con id "+id+" entra");
    }

    public synchronized void SaleDoble(int id) {
        cv.saca(cv.colaPistas, id);
        libres++;
        doblesDentro--;
        System.out.println("Doble con id "+id+" se va");
        notifyAll();
    }

    public synchronized void EntraIndividual(int id) throws InterruptedException {
        cv.mete(cv.colaIndividual, id, 'I');
        while(libres==0 || (doblesEsperando>0 && doblesDentro<2)){
            wait();
        }
        cv.saca(cv.colaIndividual, id);
        cv.mete(cv.colaPistas, id, 'I');
        libres--;
        System.out.println("Individual con id "+id+" entra");
    }

    public synchronized void SaleIndividual(int id) {
        cv.saca(cv.colaPistas, id);
         libres++;
        System.out.println("Individual con id "+id+" se va");
        notifyAll();
    }
    
}
