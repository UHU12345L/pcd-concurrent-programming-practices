package proyecto3;

import java.util.Random;
import java.util.concurrent.Semaphore;

/**
 *
 * @author Laura
 */
public class Furgoneta implements Runnable {
    // prelavado, lavado secado
    //estancia 2 s
    //4 coches y 3 furgonetas que se lavan 3 veces esperando 3-5s
    private int id;
private Semaphore semP;
    private Semaphore semL;
    private Semaphore semS;
    
    public Furgoneta(int id, Semaphore semP, Semaphore semL, Semaphore semS) {
        this.id = id;
        this.semP=semP;
        this.semL=semL;
        this.semS=semS;
    }

    @Override
    public void run() {
        Random r = new Random(System.nanoTime());
        try {
            for (int vez = 0; vez < 3; vez++) {
               System.out.println("Llega furgo "+id);
                semP.acquire();
                System.out.println("Entra furgo "+id+" a prelavado");
                Thread.sleep(2000);                     //2 s en cada zona
                
                semL.acquire();
                semP.release();
                System.out.println("Entra furgo "+id+" a lavado");
                Thread.sleep(2000);                     //2 s en cada zona semP.acquire();
                
                semS.acquire();
                semL.release();
                System.out.println("Entra furgo "+id+" a secado");
                Thread.sleep(2000);                     //2 s en cada zona
               
                System.out.println("furgo "+id+" se va");
                semS.release();
                Thread.sleep(r.nextInt(3000, 5001));
            }

        } catch (InterruptedException ex) {
        }
    }
}
