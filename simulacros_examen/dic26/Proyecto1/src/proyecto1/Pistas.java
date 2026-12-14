package proyecto1;

/**
 *
 * @author laura
 */
public class Pistas {
//3 pistas
    //máx 2 dobles
    //dobles tienen prioridad 
    //hay 2 jugadores indivudual (1 partido), 4 jugadores dobles (1partido)
    
    int libres=3;
    int doblesDentro=0;
    int doblesEsperando=0;
    
    public synchronized void EntraDoble(int id) throws InterruptedException {
        doblesEsperando++;
        while(libres==0 || doblesDentro==2){
            wait();
        }
        doblesEsperando--;
        libres--;
        doblesDentro++;
        System.out.println("Dobles con id "+id+" entra");
    }

    public synchronized void SaleDoble(int id) {
        libres++;
        doblesDentro--;
        System.out.println("Doble con id "+id+" se va");
        notifyAll();
    }

    public synchronized void EntraIndividual(int id) throws InterruptedException {
        while(libres==0 || (doblesEsperando>0 && doblesDentro<2)){
            wait();
        }
        libres--;
        System.out.println("Individual con id "+id+" entra");
    }

    public synchronized void SaleIndividual(int id) {
         libres++;
        System.out.println("Individual con id "+id+" se va");
        notifyAll();
    }
    
}
