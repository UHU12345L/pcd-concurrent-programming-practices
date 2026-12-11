package proyecto1;

import java.util.Random;

/**
 *
 * @author laura
 */
public class NoSocio implements Runnable{
    int id;
    Cine cine;
    public NoSocio(int id, Cine cine){
        this.id=id;
        this.cine=cine;
    }
    
    @Override
    public void run(){
        try {
            Random r=new Random(System.nanoTime());
            System.out.println("No Socio con id "+id+" llega");
            boolean atendido = cine.entraNoSocio(id);      //true si ha conseguido taquilla
            if (atendido) {
                System.out.println("No Socio con id "+id+" dentro");
                Thread.sleep(r.nextInt(1000,3001));
                System.out.println("No Socio con id "+id+" se va");
                cine.saleNoSocio(id);
            }
            //si no ha entrado no llama a saleNoSocio: no tiene taquilla que dejar
        } catch (InterruptedException ex) {
            
        }
    }
}
