package proyecto2;

import java.util.Random;

/**
 *
 * @author laura
 */
public class Practicas implements Runnable{
    //3 libres
    //los 3 revisan teoria y practicas
    //dos revisan practicas a la vez
    //estudiantes practicas prioridad si pueden entrar
    int id;
    Revision rev;
    public Practicas(int id, Revision rev){
        this.id=id;
        this.rev=rev;
    }
    @Override
    public void run() {
        try {
            Random r=new Random(System.nanoTime());
            System.out.println("Alumno revisar practicas "+id+" llega");
            rev.EntraPracticas(id);
            System.out.println("Alumno revisar practicas "+id+" revisa");
            Thread.sleep(r.nextInt(2000, 5001));
            rev.SalePracticas(id);
            System.out.println("Alumno revisar practicas "+id+" se va");
        } catch (InterruptedException ex) {
        }
    }
}
