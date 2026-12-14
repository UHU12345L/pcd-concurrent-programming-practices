package proyecto3;

import java.util.Random;
import java.util.concurrent.Callable;

/**
 *
 * @author laura
 */
public class Nino implements Callable<Integer>{
    int id;
    Puente pu;
    
    public Nino(int id, Puente pu){
        this.id=id;
        this.pu=pu;
    }  
       
    @Override
    public Integer call() {
        Integer tiempo=0;
        try {
            Random r=new Random(System.nanoTime());
            System.out.println("NINO "+id+" LLEGA");
            pu.EntraNino(id);
            System.out.println("NINO "+id+" DENTRO");
            tiempo=r.nextInt(2, 6);
            Thread.sleep(tiempo*1000);    //2-5 s cruzando el puente
            pu.SaleNino(id);
            System.out.println("NINO "+id+" SE VA");
        } catch (InterruptedException ex) {
        }
        return tiempo;
    }
    
}
