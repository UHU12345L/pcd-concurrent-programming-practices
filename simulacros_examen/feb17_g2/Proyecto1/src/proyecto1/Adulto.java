package proyecto1;

import java.util.Random;

/**
 *
 * @author laura
 */
public class Adulto extends Thread{
    int id;
    Puente pu;
    
    public Adulto(int id, Puente pu){
        this.id=id;
        this.pu=pu;
    }  
       
    @Override
    public void run() {
        try {
            Random r=new Random(System.nanoTime());
            System.out.println("ADULTO "+id+" LLEGA");
            pu.EntraAdulto(id);
            System.out.println("ADULTO "+id+" DENTRO");
            Thread.sleep(r.nextInt(3000, 5001));    //3-5 s cruzando el puente
            pu.SaleAdulto(id);
            System.out.println("ADULTO "+id+" SE VA");
        } catch (InterruptedException ex) {
        }
    }
}
