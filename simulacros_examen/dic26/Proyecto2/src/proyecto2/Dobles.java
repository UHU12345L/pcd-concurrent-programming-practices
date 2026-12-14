package proyecto2;

import java.util.Random;

/**
 *
 * @author laura
 */
public class Dobles implements Runnable{
    int id;
    Pistas pi;
    
    public Dobles(int id, Pistas pi){
        this.id=id;
        this.pi=pi;
    }

    @Override
    public void run() {
        try {
            Random r=new Random(System.nanoTime());
            System.out.println("Dobles "+id +" llegan");
            pi.EntraDoble(id);
            System.out.println("Dobles "+id +" dentro");
            Thread.sleep(r.nextInt(2000,3001));
            pi.SaleDoble(id);
            System.out.println("Dobles "+id +" se van");
        } catch (InterruptedException ex) {
        }
    }
    
}
