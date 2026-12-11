package proyecto3;

import java.util.Random;
import java.util.concurrent.Semaphore;

/**
 *
 * @author laura
 */
public class Socio extends Thread{
    
    int id;
    private Semaphore semSocio;
    private Semaphore semTotal;
    
    public Socio(int id, Semaphore semSocio, Semaphore semTotal ){
        this.id=id;
        this.semSocio = semSocio;
        this.semTotal=semTotal;
    }
    
    @Override
    public void run(){
        try {
            Random r=new Random(System.nanoTime());
            System.out.println("Socio con id "+id+" llega");
            semSocio.acquire();   //primero el de mi tipo (no ocupo taquilla mientras espero turno de tipo)
            semTotal.acquire();   //despues la taquilla
            System.out.println("Socio con id "+id+" dentro");
            Thread.sleep(r.nextInt(2000,4001));
            System.out.println("Socio con id "+id+" se va");
            semTotal.release();
            semSocio.release();
        } catch (InterruptedException ex) {
            
        }
    }
}
