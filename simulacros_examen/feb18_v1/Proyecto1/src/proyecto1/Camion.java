package proyecto1;

import java.util.Random;

/**
 *
 * @author laura
 */
public class Camion extends Thread{
    int id;
    Taller ta;
    
    public Camion(int id, Taller ta){
        this.id=id;
        this.ta=ta;
    }

    @Override
    public void run() {
        try {
            Random r=new Random(System.nanoTime());
            System.out.println("Camion "+id+" llega");
            ta.EntraCamion(id);
            System.out.println("Camion "+id+" entra");
            Thread.sleep(r.nextInt(3000,5001));
            ta.SaleCamion(id);
            System.out.println("Camion "+id+" se va");
        } catch (InterruptedException ex) {
        }
    }
}
