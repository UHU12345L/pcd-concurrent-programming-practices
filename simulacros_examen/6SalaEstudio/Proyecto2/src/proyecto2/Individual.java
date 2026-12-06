package proyecto2;

import java.util.Random;

/**
 *
 * @author Laura
 */
public class Individual extends Thread {
    
    private int id;
    private Sala sala;
    
    public Individual(int id, Sala sala) {
        this.id = id;
        this.sala = sala;
    }
    
    @Override
    public void run() {
        Random r = new Random(System.nanoTime());
        try {
            System.out.println("Individual " + id + " llega");
            sala.entraIndividual(id);
            System.out.println("Individual " + id + " esta dentro");
            Thread.sleep(r.nextInt(1000, 3001));
            sala.saleIndividual(id);
            System.out.println("Individual " + id + " sale");
            
        } catch (InterruptedException ex) {
            
        }
    }
}
