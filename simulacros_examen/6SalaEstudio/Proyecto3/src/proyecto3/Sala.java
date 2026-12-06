package proyecto3;

import isala.ISala;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 *
 * @author Laura
 */
public class Sala extends UnicastRemoteObject implements ISala {   //objeto remoto que implementa la interfaz
    //4 mesas
    //individuales ocupan 1 mesa, max 3 individuales salvo que no haya grupo esperando q se permiten 4
    //grupos ocupan 2 mesas, tienen prioridad
    
    private int mesasLibres=4;
    private int dentroIndividual=0;
    private int dentroGrupo=0;
    private int esperandoGrupo=0;
    
    //el constructor de un objeto remoto tiene que lanzar RemoteException y llamar a super()
    public Sala() throws RemoteException {
        super();
    }
    
    public synchronized void entraIndividual(int id) throws InterruptedException{
        while(mesasLibres==0 || dentroIndividual==4||(esperandoGrupo>0 && dentroIndividual>=3)||(esperandoGrupo>0 &&mesasLibres>=2)){
            wait();
        }
        mesasLibres--;
        dentroIndividual++;
        System.out.println("Individual "+id+" entra, quedan "+mesasLibres+" mesas libres");
    }
    
    public synchronized void saleIndividual(int id){
        mesasLibres++;
        dentroIndividual--;
        System.out.println("Individual "+id+" sale, quedan "+mesasLibres+" mesas libres");
        notifyAll();
    }
    
    public synchronized void entraGrupo(int id) throws InterruptedException{
        esperandoGrupo++;
        while(mesasLibres<2){
            wait();
        }
        esperandoGrupo--;
        mesasLibres=mesasLibres-2;
        dentroGrupo++;
        System.out.println("Grupo "+id+" entra, quedan "+mesasLibres+" mesas libres");
    }
    
    public synchronized void saleGrupo(int id){
        mesasLibres=mesasLibres+2;
        dentroGrupo--;
        System.out.println("Grupo "+id+" sale, quedan "+mesasLibres+" mesas libres");
        notifyAll();
    }
}
