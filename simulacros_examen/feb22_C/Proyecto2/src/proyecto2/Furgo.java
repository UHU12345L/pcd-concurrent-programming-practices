package proyecto2;

import java.util.Random;

/**
 *
 * @author laura
 */
public class Furgo implements Runnable{
    //tres tuneles
    //furgos usan dos laterales, prioridad en derecha
    //turismos usan los 3, prioridad izquierda
    //coche Thread 1-3s
    //furgo runnable, 1-3s
    //lanzar 10 vehiculos a intervalos 1-2s
    
    private int id;
    private Tunel tunel;
    public Furgo(int id, Tunel tunel){
        this.id=id;
        this.tunel=tunel;
    }
    @Override
    public void run() {
        try {
            Random r=new Random(System.nanoTime());
            System.out.println("Furgo "+id+" llega");
            int puestoOcupado=tunel.entraFurgo(id);
            System.out.println("Furgo "+id+" entra");
            Thread.sleep(r.nextInt(1000, 3001));
            tunel.saleFurgo(id, puestoOcupado);
            System.out.println("Furgo "+id+" se va");
        } catch (InterruptedException ex) {
        }
    }
}
