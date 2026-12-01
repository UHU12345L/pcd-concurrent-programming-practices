package proyecto1;

import java.util.Random;

/**
 *
 * @author Laura
 */
public class Furgo implements Runnable {

    private int id;
    private Tunel tu;

    public Furgo(int id, Tunel tu) {
        this.id = id;
        this.tu = tu;
    }

    @Override
    public void run() {
        Random r = new Random(System.nanoTime());
        try {
            System.out.println("Furgo " + id + " llego");
            tu.entraFurgo(id);
            System.out.println("Furgo " + id + " lavando");
            Thread.sleep(r.nextInt(1000, 3001));
            tu.saleFurgo(id);
            System.out.println("Furgo " + id + " se va");
        } catch (InterruptedException ex) {

        }
    }
}
