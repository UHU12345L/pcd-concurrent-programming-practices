package cliente;

import ITunel.ITunel;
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
    public static void main(String[] args) throws InterruptedException, NotBoundException, MalformedURLException, RemoteException {
Random r=new Random(System.nanoTime());    
int id=100+r.nextInt(100);
ITunel tu=(ITunel)Naming.lookup("rmi://localhost:2026/Tunel");
        System.out.println("Remoto "+id+" llega");
    tu.lavaCoche(id);
            Thread.sleep(r.nextInt(1000, 3001));
            System.out.println("Remoto "+id+" lavada");
            tu.secaCoche(id);
            System.out.println("Remoto "+id+" secada");
            tu.salir(id);
            System.out.println("Remoto "+id+" se va");
    }
    
}
