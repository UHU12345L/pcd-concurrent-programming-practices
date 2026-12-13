package proyecto4;

import java.util.Random;

/**
 *
 * @author laura
 */
public class Practicas implements Runnable{
    //3 profesores
    //solo 2 revisan practicas
    
    private int id;
    private Revision rev;
    
    public Practicas (int id, Revision rev){
        this.id=id;
        this.rev=rev;
    }
    
    @Override
    public void run() {
        try {
            Random r=new Random(System.nanoTime());
            System.out.println("Alumno revisar practicas "+id+" llega");
            int profe=rev.EntraPracticas(id);
            System.out.println("Alumno revisar practicas "+id+" entra");
            Thread.sleep(r.nextInt(2000,5001));
            rev.SalePracticas(id, profe);
            System.out.println("Alumno revisar practicas "+id+" sale");
        } catch (InterruptedException ex) {
        }
    }
}
