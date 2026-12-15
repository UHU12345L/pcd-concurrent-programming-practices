package proyecto1;

import IPiscina.IPiscina;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 *
 * @author laura
 */
public class Piscina extends UnicastRemoteObject implements IPiscina {
    //5 plazas
    //niños si hay hueco
    //niño ocupa 2 plazas (espera libres==2 y que adulto no esperando)
    //si no hay adulto en piscina se va con return

    int libres = 5;
    int adultoEsperando = 0;
    int adultoDentro = 0;
    
    public Piscina() throws RemoteException{
        super();
    }

    @Override
    public synchronized void EntraAdulto(int id) throws RemoteException,InterruptedException {
        adultoEsperando++;
        while (libres == 0) {
            wait();
        }
        adultoEsperando--;
        libres--;
        adultoDentro++;
        System.out.println("Adulto " + id + " entra, quedan " + libres + " plazas y hay " + adultoDentro + " adultos dentro");
    }

    @Override
    public synchronized void SaleAdulto(int id) {
        libres++;
        adultoDentro--;
        System.out.println("Adulto " + id + " sale, quedan " + libres + " plazas y hay " + adultoDentro + " adultos dentro");
        notifyAll();
    }

    @Override
    public synchronized boolean EntraNinyo(int id) throws RemoteException, InterruptedException {
        if (adultoDentro == 0) {
            System.out.println("Soy " +id+" Hay " + adultoDentro + " adultos dentro, me voy");
            return false;   //no hay adultos: se va sin entrar
        }
        
        while (libres < 2 || adultoEsperando > 0) {
            wait();
        }
        libres = libres - 2;
        System.out.println("Ninyo " + id + " entra, quedan " + libres + " plazas ");
        return true;    //ha entrado
    }

    @Override
    public synchronized void SaleNinyo(int id) {
        libres = libres + 2;
        System.out.println("Ninyo " + id + " sale, quedan " + libres + " plazas ");
        notifyAll();
    }
}
