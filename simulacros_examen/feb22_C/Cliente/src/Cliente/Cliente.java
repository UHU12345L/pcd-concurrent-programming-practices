package Cliente;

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
     public static void main(String args[]) throws RemoteException, NotBoundException, MalformedURLException, InterruptedException {
         Random r=new Random(System.nanoTime());
         int id=100+r.nextInt(100);
         ITunel tunel=(ITunel)Naming.lookup("rmi://localhost:2026/tunel");
         System.out.println("Remoto "+id+" llega");
         int puestoOcupado=tunel.entraCoche(id);
         System.out.println("Remoto "+id+" entra");
         Thread.sleep(r.nextInt(1000, 3001));
         tunel.saleCoche(id, puestoOcupado);
         System.out.println("Remoto "+id+" se va");
     }
}
