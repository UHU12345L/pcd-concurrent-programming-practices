package proyecto2;

import java.util.Random;

/**
 *
 * @author laura
 */
public class Coche extends Thread{
    int id;
    Tunel tu;
    
    public Coche(int id, Tunel tu){
        this.id=id;
        this.tu=tu;
    }

    @Override
    public void run() {
        try {
            Random r=new Random(System.nanoTime());
            System.out.println("Coche "+id+" llega");
            tu.lavaCoche(id);
            Thread.sleep(r.nextInt(1000, 3001));
            System.out.println("Coche "+id+" lavada");
            tu.secaCoche(id);
            System.out.println("Coche "+id+" secada");
            tu.salir(id);
            System.out.println("Coche "+id+" se va");
        } catch (InterruptedException ex) {
        }
    }
}
