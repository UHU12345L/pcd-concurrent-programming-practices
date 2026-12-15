package proyecto1;

import java.util.Random;

/**
 *
 * @author laura
 */
public class Coche implements Runnable{
    int id;
    Taller ta;
    
    public Coche(int id, Taller ta){
        this.id=id;
        this.ta=ta;
    }

    @Override
    public void run() {
        try {
            Random r=new Random(System.nanoTime());
            System.out.println("Coche "+id+" llega");
            ta.EntraCoche(id);
            System.out.println("Coche "+id+" entra");
            Thread.sleep(r.nextInt(2000,4001));
            ta.SaleCoche(id);
            System.out.println("Coche "+id+" se va");
        } catch (InterruptedException ex) {
        }
    }
    
}
