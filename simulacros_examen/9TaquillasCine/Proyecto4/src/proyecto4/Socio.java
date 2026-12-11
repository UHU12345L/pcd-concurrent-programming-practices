package proyecto4;

import java.util.Random;

/**
 *
 * @author laura
 */
public class Socio extends Thread{
    
    int id;
    Cine cine;
    public Socio(int id, Cine cine){
        this.id=id;
        this.cine=cine;
    }
    
    @Override
    public void run(){
        try {
            Random r=new Random(System.nanoTime());
            System.out.println("Socio con id "+id+" llega");
            cine.entraSocio(id);
            System.out.println("Socio con id "+id+" dentro");
            Thread.sleep(r.nextInt(2000,4001));
            System.out.println("Socio con id "+id+" se va");
            cine.saleSocio(id);
        } catch (InterruptedException ex) {
            
        }
    }
}
