package proyecto1;

import java.util.Random;

/**
 *
 * @author laura
 */
public class Nino implements Runnable{
    int id;
    Puente pu;
    
    public Nino(int id, Puente pu){
        this.id=id;
        this.pu=pu;
    }  
       
    @Override
    public void run() {
        try {
            Random r=new Random(System.nanoTime());
            System.out.println("NINO "+id+" LLEGA");
            pu.EntraNino(id);
            System.out.println("NINO "+id+" DENTRO");
            Thread.sleep(r.nextInt(2000, 5001));    //2-5 s cruzando el puente
            pu.SaleNino(id);
            System.out.println("NINO "+id+" SE VA");
        } catch (InterruptedException ex) {
        }
    }
    
}
