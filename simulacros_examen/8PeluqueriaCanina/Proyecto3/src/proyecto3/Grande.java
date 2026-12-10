package proyecto3;

import java.util.Random;
import java.util.concurrent.Callable;

/**
 *
 * @author laura
 */
public class Grande implements Callable<Integer> {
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

   public Integer call() {
    int espera = 0;
    try {
        Random r = new Random(System.nanoTime());
        System.out.println("Soy grande con id " + id);
        long llega = System.currentTimeMillis();                    //hora a la que llego (en ms)
        pelu.entraGrande(id);                                       //aqui puedo quedarme esperando
        espera = (int) (System.currentTimeMillis() - llega);        //lo que he tardado en entrar (ms)
        System.out.println("Grande con id " + id + " dentro, ha esperado " + espera + " ms");
        Thread.sleep(r.nextInt(2000, 4001));                        //2-4 s dentro (ya en ms)
        pelu.saleGrande(id);
        System.out.println("Grande con id " + id + " sale");
    } catch (InterruptedException ex) {
    }
    return espera;
}
}
