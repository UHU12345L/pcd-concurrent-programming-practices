package cliente;

import IRevision.IRevision;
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
    public static void main(String[] args) throws NotBoundException, MalformedURLException, RemoteException, InterruptedException {
         Random r=new Random(System.nanoTime());
         int id=100+r.nextInt(100);
         IRevision rev=(IRevision)Naming.lookup("rmi://localhost:2026/Revision");
            System.out.println("Alumno revisar remoto "+id+" llega");
            int profe=rev.EntraTeoria(id);
            System.out.println("Alumno revisar remoto "+id+" entra");
            Thread.sleep(r.nextInt(2000,5001));
            rev.SaleTeoria(id, profe);
            System.out.println("Alumno revisar remoto "+id+" sale");
    }
    
}
