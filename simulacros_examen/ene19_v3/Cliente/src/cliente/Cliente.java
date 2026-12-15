package cliente;

import IPiscina.IPiscina;
import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.util.Random;

/**
 *
 * @author laura
 */
public class Cliente {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws RemoteException, NotBoundException, MalformedURLException {
        Random r= new Random(System.nanoTime());
        int id=r.nextInt(100)+100;
        IPiscina ipi=(IPiscina) Naming.lookup("rmi://localhost:2026/Piscina");   //mismo nombre que en el rebind del servidor
        try {
            
            System.out.println("Cliente remoto "+id+" LLEGA");
            
            if (ipi.EntraNinyo(id)) {   //true si ha entrado
                System.out.println("Cliente remoto "+id+" DENTRO");
                Thread.sleep(r.nextInt(2000,4001));
                ipi.SaleNinyo(id);
                System.out.println("Cliente remoto "+id+" SE VA");
            } else {
                System.out.println("Cliente remoto "+id+" SE MARCHA (no hay adultos)");
            }
        } catch (InterruptedException ex) {
        }
    }
    
}
