package proyecto2;

import java.util.Random;

/**
 *
 * @author laura
 */
public class Furgo implements Runnable{
    int id;
    Tunel tu;
    
    public Furgo(int id, Tunel tu){
        this.id=id;
        this.tu=tu;
    }

    @Override
    public void run() {
        try {
            Random r=new Random(System.nanoTime());
            System.out.println("Furgo "+id+" llega");
            tu.lavaFurgo(id);
            Thread.sleep(r.nextInt(1000, 3001));
            System.out.println("Furgo "+id+" lavada");
            tu.secaFurgo(id);
            System.out.println("Furgo "+id+" secada");
            tu.salir(id);
            System.out.println("Furgo "+id+" se va");
        } catch (InterruptedException ex) {
        }
    }
    
}
