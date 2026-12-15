package proyecto1;

import java.util.Random;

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
            pi.EntraAdulto(id);
            System.out.println("Adulto "+id+" DENTRO");
            Thread.sleep(r.nextInt(3000,6001));
            pi.SaleAdulto(id);
            System.out.println("Adulto "+id+" SE VA");
        } catch (InterruptedException ex) {
        }
    }
}
