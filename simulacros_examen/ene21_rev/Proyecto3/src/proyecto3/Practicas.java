package proyecto3;

import java.util.Random;
import java.util.concurrent.Callable;

/**
 *
 * @author laura
 */
public class Practicas implements Callable<Integer>{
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
    public Integer call() {
        Integer tiempo=0;
        try {
            Random r=new Random(System.nanoTime());
            System.out.println("Alumno revisar practicas "+id+" llega");
            rev.EntraPracticas(id);
            System.out.println("Alumno revisar practicas "+id+" revisa");
             tiempo=r.nextInt(2, 5);
            Thread.sleep(tiempo*1000);
            rev.SalePracticas(id);
            System.out.println("Alumno revisar practicas "+id+" se va");
        } catch (InterruptedException ex) {
        }
        return tiempo;
    }
}
