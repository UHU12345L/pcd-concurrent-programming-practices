package proyecto3;

import java.util.Random;

/**
 *
 * @author Laura
 */
public class Electrica implements Runnable{
    private int id;
    private Taller taller;
    
    public Electrica(int id, Taller taller){
        this.id=id;
        this.taller=taller;
    }
    
    @Override
    public void run(){
        Random r=new Random(System.nanoTime());
        try{
            System.out.println("Electrica "+id+" llega");
            int puesto=taller.entraElectrica(id);
            System.out.println("Electrica "+id+" está dentro");
            Thread.sleep(r.nextInt(3000,5001));
            taller.saleElectrica(id, puesto);
            System.out.println("Electrica "+id+" se va");
        }catch(InterruptedException ex){
            
        }
    }
}
