package proyecto2;

import java.util.Random;

/**
 *
 * @author laura
 */
public class Pequeno extends Thread {
    //5 libres mesas
    //peques ocupan 1 mesa
    //grandes ocupan 2 mesas
    //maximo 2 perros grandes
    //prioridad los grandes

    int id;
    Peluqueria pelu;

    public Pequeno(int id, Peluqueria pelu) {
        this.id = id;
        this.pelu = pelu;
    }

    @Override
    public void run() {
        try {
            Random r = new Random(System.nanoTime());
            System.out.println("Soy peque con id " + id);
            pelu.entraPeque(id);
            System.out.println("peque con id " + id + " dentro");
            try {
                Thread.sleep(r.nextInt(1000, 3001));
            } catch (InterruptedException ex) {
            }
            pelu.salePeque(id);
            System.out.println("peque con id " + id + " sale");
        } catch (InterruptedException ex) {
        }
    }
}
