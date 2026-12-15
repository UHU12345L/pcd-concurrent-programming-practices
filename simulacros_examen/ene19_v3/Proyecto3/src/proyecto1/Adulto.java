package proyecto1;

import java.rmi.RemoteException;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author laura
 */
public class Adulto implements Runnable{
    int id;
    Piscina pi;
    
    public Adulto(int id, Piscina pi){
        this.id=id;
        this.pi=pi;
    }

    @Override
    public void run() {
        try {
            Random r= new Random(System.nanoTime());
            System.out.println("Adulto "+id+" LLEGA");
            try {
                pi.EntraAdulto(id);
            } catch (RemoteException ex) {
            }
            System.out.println("Adulto "+id+" DENTRO");
            Thread.sleep(r.nextInt(3000,6001));
            pi.SaleAdulto(id);
            System.out.println("Adulto "+id+" SE VA");
        } catch (InterruptedException ex) {
        }
    }
}
