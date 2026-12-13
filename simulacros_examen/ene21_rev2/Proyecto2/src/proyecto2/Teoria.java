package proyecto2;

import java.util.Random;

/**
 *
 * @author laura
 */
public class Teoria extends Thread{
    //3 profesores
    //solo 2 revisan practicas
    
    private int id;
    private Revision rev;
    
    public Teoria (int id, Revision rev){
        this.id=id;
        this.rev=rev;
    }
    
    @Override
    public void run() {
        try {
            Random r=new Random(System.nanoTime());
            System.out.println("Alumno revisar Teoria "+id+" llega");
            int profe=rev.EntraTeoria(id);
            System.out.println("Alumno revisar Teoria "+id+" entra");
            Thread.sleep(r.nextInt(2000,5001));
            rev.SaleTeoria(id, profe);
            System.out.println("Alumno revisar Teoria "+id+" sale");
        } catch (InterruptedException ex) {
        }
    }
}
