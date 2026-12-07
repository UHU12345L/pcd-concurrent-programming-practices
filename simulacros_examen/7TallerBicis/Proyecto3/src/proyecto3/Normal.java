package proyecto3;

import java.util.Random;

/**
 *
 * @author Laura
 */
public class Normal extends Thread{
    private int id;
    private Taller taller;
    
    public Normal(int id, Taller taller){
        this.id=id;
        this.taller=taller;
    }
    
    @Override
    public void run(){
        Random r=new Random(System.nanoTime());
        try{
            System.out.println("Normal "+id+" llega");
            int puesto=taller.entraNormal(id);
            System.out.println("Normal "+id+" está dentro");
            Thread.sleep(r.nextInt(2000,4001));
            taller.saleNormal(id,puesto);
            System.out.println("Normal "+id+" se va");
        }catch(InterruptedException ex){
            
        }
    }
}
