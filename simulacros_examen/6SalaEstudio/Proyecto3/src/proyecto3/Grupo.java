package proyecto3;

import java.util.Random;

/**
 *
 * @author Laura
 */
public class Grupo implements Runnable{
    private int id;
    private Sala sala;
    
    public Grupo(int id, Sala sala) {
        this.id = id;
        this.sala = sala;
    }
    
    @Override
    public void run() {
        Random r = new Random(System.nanoTime());
        try {
            System.out.println("Grupo " + id + " llega");
            sala.entraGrupo(id);
            System.out.println("Grupo " + id + " esta dentro");
            Thread.sleep(r.nextInt(2000, 4001));
            sala.saleGrupo(id);
            System.out.println("Grupo " + id + " sale");
            
        } catch (InterruptedException ex) {
            
        }
    }
}
