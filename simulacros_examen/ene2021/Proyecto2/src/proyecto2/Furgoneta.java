package proyecto2;

import java.util.Random;

/**
 *
 * @author Laura
 */
public class Furgoneta implements Runnable {
    // prelavado, lavado secado
    //estancia 2 s
    //4 coches y 3 furgonetas que se lavan 3 veces esperando 3-5s
    private int id;
    private Tunel tu;

    public Furgoneta(int id, Tunel tu) {
        this.id = id;
        this.tu = tu;
    }

    @Override
    public void run() {
        Random r = new Random(System.nanoTime());
        try {
            for (int vez = 0; vez < 3; vez++) {
                tu.entraPrelavado(id, 'F');
                Thread.sleep(2000);
                tu.pasaLavado(id, 'F');
                Thread.sleep(2000);
                tu.pasaSecado(id, 'F');
                Thread.sleep(2000);
                tu.sale(id, 'F');
                Thread.sleep(r.nextInt(3000, 5001));
            }

        } catch (InterruptedException ex) {
        }
    }
}
