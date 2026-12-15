package proyecto3;

import java.util.concurrent.Semaphore;

/**
 *
 * @author laura
 */
public class Camisa extends Thread{
    int id;
    Semaphore semCorte;
    Semaphore semCoser;
    //2 maquinas corte q se conecta con 1 maquina cosido
    //camisa y pantalon indistintamente maquinas corte
    //al salir de corte van a cosido
    //si maquina cosido ocupada se quedan en maquina de corte hasta q cosido libre
    //pantalones prioridad en cosido cdo salen de cortado
    
    public Camisa(int id, Semaphore semCorte, Semaphore semCoser){
        this.id=id;
        this.semCorte=semCorte;
        this.semCoser=semCoser;
    }
    @Override
    public void run() {
        try {
            System.out.println("Camisa "+id+" llega");
            semCorte.acquire();
            System.out.println("Camisa "+id+" entra corte");
            Thread.sleep(2000);
            semCoser.acquire();
            semCorte.release();
            System.out.println("Camisa "+id+" entra coser");
            Thread.sleep(2000);
            semCoser.release();
            System.out.println("Camisa "+id+" se va");
        } catch (InterruptedException ex) {
        }
    }
}
