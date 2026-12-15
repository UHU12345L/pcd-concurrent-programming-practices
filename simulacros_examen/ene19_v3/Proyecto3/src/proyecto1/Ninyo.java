package proyecto1;

import java.rmi.RemoteException;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author laura
 */
public class Ninyo extends Thread{
    int id;
    Piscina pi;
    
    public Ninyo(int id, Piscina pi){
        this.id=id;
        this.pi=pi;
    }

    @Override
    public void run() {
        try {
            Random r= new Random(System.nanoTime());
            System.out.println("Ninyo "+id+" LLEGA");
            boolean dentro=false;
            try {
                dentro=pi.EntraNinyo(id);   //true si ha entrado
            } catch (RemoteException ex) {
            }
            if (dentro) {
                System.out.println("Ninyo "+id+" DENTRO");
                Thread.sleep(r.nextInt(2000,4001));
                pi.SaleNinyo(id);
                System.out.println("Ninyo "+id+" SE VA");
            } else {
                System.out.println("Ninyo "+id+" SE MARCHA (no hay adultos)");
            }
        } catch (InterruptedException ex) {
        }
    }
}
