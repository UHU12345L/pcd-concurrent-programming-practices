package proyecto3;

import java.util.Random;
import java.util.concurrent.Callable;

/**
 *
 * @author laura
 */
public class Coche implements Callable<Integer>{
    int id;
    Taller ta;
    
    public Coche(int id, Taller ta){
        this.id=id;
        this.ta=ta;
    }

    @Override
    public Integer call() {
        Integer total=0;
        try {
            Random r=new Random(System.nanoTime());
            System.out.println("Coche "+id+" llega");
            ta.EntraCoche(id);
            System.out.println("Coche "+id+" entra");
            total=r.nextInt(2,5);
            Thread.sleep(total*1000);
            ta.SaleCoche(id);
            System.out.println("Coche "+id+" se va");
        } catch (InterruptedException ex) {
        }
        return total;
    }
    
}
