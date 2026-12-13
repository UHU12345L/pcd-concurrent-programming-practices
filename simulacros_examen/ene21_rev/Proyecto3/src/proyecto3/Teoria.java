package proyecto3;

import java.util.Random;

/**
 *
 * @author laura
 */
public class Teoria extends Thread{
    //3 libres
    //los 3 revisan teoria y practicas
    //dos revisan practicas a la vez
    //estudiantes practicas prioridad si pueden entrar
    
    int id;
    Revision rev;
    public Teoria(int id, Revision rev){
        this.id=id;
        this.rev=rev;
    }
    @Override
    public void run() {
        try {
            Random r=new Random(System.nanoTime());
            System.out.println("Alumno revisar teoria "+id+" llega");
            rev.EntraTeoria(id);
            System.out.println("Alumno revisar teoria "+id+" revisa");
            Thread.sleep(r.nextInt(2000, 5001));
            rev.SaleTeoria(id);
            System.out.println("Alumno revisar teoria "+id+" se va");
        } catch (InterruptedException ex) {
        }
    }
    
}
