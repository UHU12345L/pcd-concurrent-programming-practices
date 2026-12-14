package proyecto3;

import IPistas.IPistas;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 *
 * @author laura
 */
public class Pistas extends UnicastRemoteObject implements IPistas{   //objeto remoto
//3 pistas
    //máx 2 dobles
    //dobles tienen prioridad 
    //hay 2 jugadores indivudual (1 partido), 4 jugadores dobles (1partido)
    
    int libres=3;
    int doblesDentro=0;
    int doblesEsperando=0;
    
    public Pistas() throws RemoteException{
        super();
    }
    
    @Override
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

    @Override
    public synchronized void SaleDoble(int id) {
        libres++;
        doblesDentro--;
        System.out.println("Doble con id "+id+" se va");
        notifyAll();
    }

    @Override
    public synchronized void EntraIndividual(int id) throws InterruptedException {
        while(libres==0 || (doblesEsperando>0 && doblesDentro<2)){
            wait();
        }
        libres--;
        System.out.println("Individual con id "+id+" entra");
    }

    @Override
    public synchronized void SaleIndividual(int id) {
         libres++;
        System.out.println("Individual con id "+id+" se va");
        notifyAll();
    }
    
}
