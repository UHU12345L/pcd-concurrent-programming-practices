package proyecto4;

import java.util.Random;

/**
 *
 * @author laura
 */
public class Grande implements Runnable {
    //5 libres mesas
    //peques ocupan 1 mesa
    //grandes ocupan 2 mesas
    //maximo 2 perros grandes
    //prioridad los grandes

    int id;
    Peluqueria pelu;

    public Grande(int id, Peluqueria pelu) {
        this.id = id;
        this.pelu = pelu;
    }

    @Override
    public void run() {
        try {
            Random r = new Random(System.nanoTime());
            System.out.println("Soy grande con id " + id);
            pelu.entraGrande(id);
            System.out.println("Grande con id " + id + " dentro");
            try {
                Thread.sleep(r.nextInt(2000, 4001));
            } catch (InterruptedException ex) {
            }
            pelu.saleGrande(id);
            System.out.println("Grande con id " + id + " sale");
        } catch (InterruptedException ex) {
        }
    }
}
