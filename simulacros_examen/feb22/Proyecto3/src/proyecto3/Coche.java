package proyecto3;

import java.util.Random;

/**
 *
 * @author Laura
 */
public class Coche extends Thread {

    private int id;
    private Tunel tu;

    public Coche(int id, Tunel tu) {
        this.id = id;
        this.tu = tu;
    }

    @Override
    public void run() {
        Random r = new Random(System.nanoTime());
        try {
            System.out.println("Coche " + id + " llego");
            tu.entraCoche(id);
            System.out.println("Coche " + id + " lavando");
            Thread.sleep(r.nextInt(1000, 3001));
            tu.saleCoche(id);
            System.out.println("Coche " + id + " se va");
        } catch (InterruptedException ex) {

        }
    }
}
