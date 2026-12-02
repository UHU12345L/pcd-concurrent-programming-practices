package p9_pcd;

import java.util.Random;

/**
 *
 * @author Laura
 */
public class Especial implements Runnable {

    private Tornos t;
    private int id;

    public Especial(Tornos t, int id) {
        this.t = t;
        this.id = id;
    }

    @Override
    public void run() {
        Random r = new Random(System.nanoTime());
        try {
            System.out.println("Especial " + id + " llega");
            int lado = t.entraCarro(id);
            System.out.println("Especial " + id + " pasa por los tornos 1 y " + lado);
            Thread.sleep(r.nextInt(4000, 6001));
            t.saleCarro(id, lado);
            System.out.println("Especial " + id + " ha pasado");
        } catch (InterruptedException ex) {

        }
    }
}
