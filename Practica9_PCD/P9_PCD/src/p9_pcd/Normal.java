package p9_pcd;

import java.util.Random;

/**
 *
 * @author Laura
 */
public class Normal extends Thread {

    private Tornos t;
    private int id;

    public Normal(Tornos t, int id) {
        this.t = t;
        this.id = id;
    }

    @Override
    public void run() {
        Random r = new Random(System.nanoTime());
        try {
            System.out.println("Normal " + id + " llega");
            int torno = t.entraSimple(id);
            System.out.println("Normal " + id + " pasa por el torno " + torno);
            Thread.sleep(r.nextInt(3000, 5001));
            t.saleSimple(id, torno);
            System.out.println("Normal " + id + " ha pasado");
        } catch (InterruptedException ex) {

        }
    }
}
