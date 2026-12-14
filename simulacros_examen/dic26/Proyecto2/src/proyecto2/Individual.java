package proyecto2;

import java.util.Random;

/**
 *
 * @author laura
 */
public class Individual extends Thread{
    int id;
    Pistas pi;
    
    public Individual(int id, Pistas pi){
        this.id=id;
        this.pi=pi;
    }

    @Override
    public void run() {
        try {
            Random r=new Random(System.nanoTime());
            System.out.println("Individual "+id +" llegan");
            pi.EntraIndividual(id);
            System.out.println("Individual "+id +" dentro");
            Thread.sleep(r.nextInt(2000,3001));
            pi.SaleIndividual(id);
            System.out.println("Individual "+id +" se van");
        } catch (InterruptedException ex) {
        }
    }
}
