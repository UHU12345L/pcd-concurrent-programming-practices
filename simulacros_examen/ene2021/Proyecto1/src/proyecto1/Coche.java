package proyecto1;

import java.util.Random;

/**
 *
 * @author Laura
 */
public class Coche implements Runnable {

    // prelavado, lavado secado
    //estancia 2 s
    //4 coches y 3 furgonetas que se lavan 3 veces esperando 3-5s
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
            for (int vez = 0; vez < 3; vez++) {
                tu.entraPrelavado(id, 'C');             //tu (el objeto), no Tunel (la clase)
                Thread.sleep(2000);                     //2 s en cada zona
                tu.pasaLavado(id, 'C');
                Thread.sleep(2000);
                tu.pasaSecado(id, 'C');
                Thread.sleep(2000);
                tu.sale(id, 'C');
                Thread.sleep(r.nextInt(3000, 5001));
            }

        } catch (InterruptedException ex) {
        }
    }
}
