package proyecto3;

import java.util.Random;
import java.util.concurrent.Semaphore;

/**
 *
 * @author laura
 */
public class NoSocio implements Runnable {

    int id;
    private Semaphore semNoSocio;
    private Semaphore semTotal;

    public NoSocio(int id, Semaphore semNoSocio, Semaphore semTotal ) {
        this.id = id;
        this.semNoSocio = semNoSocio;
        this.semTotal=semTotal;
    }

    @Override
    public void run() {
        try {
            Random r = new Random(System.nanoTime());
            System.out.println("No Socio con id " + id + " llega");
            semNoSocio.acquire();   //primero el de mi tipo (no ocupo taquilla mientras espero turno de tipo)
            semTotal.acquire();   //despues la taquilla

            System.out.println("No Socio con id " + id + " dentro");
            Thread.sleep(r.nextInt(1000, 3001));
            System.out.println("No Socio con id " + id + " se va");
            semTotal.release();
            semNoSocio.release();
        } catch (InterruptedException ex) {

        }
    }
}
