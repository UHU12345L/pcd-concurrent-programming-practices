package proyecto1;

/**
 *
 * @author laura
 */
public class Tunel {
    //lavado: 3 vehiculos, max 2 furgo
    //furgo prioridad lavado
    //secado 2 vehiculos
    //mantener lavado hasta tener secado
    int furgoLavado=0;
    int vehiculoLavado=0;
    int vehiculoSecado=0;
    int furgoEsperandoLavado=0;
    int secadoLibre=2;
    int lavadoLibre=3;
    
    public synchronized void lavaCoche(int id) throws InterruptedException{
        //espero si no hay sitio, o si hay una furgo esperando que SI cabe (menos de 2 furgos lavando)
        while(lavadoLibre==0 || (furgoEsperandoLavado>0 && furgoLavado<2)){
            wait();
        }
        lavadoLibre--;
        vehiculoLavado++;
        System.out.println("Coche "+id+" entra lavado");
    }
    
    public synchronized void secaCoche(int id) throws InterruptedException{
        while(secadoLibre==0){
            wait();
        }
        secadoLibre--;
        vehiculoSecado++;
        lavadoLibre++;
        vehiculoLavado--;
        
        System.out.println("Coche "+id+" entra secado");
        notifyAll();
    }
    
    public synchronized void lavaFurgo(int id) throws InterruptedException{
        furgoEsperandoLavado++;
        while(lavadoLibre==0 || furgoLavado==2){    //max 2 furgos lavando
            wait();
        }
        furgoEsperandoLavado--;
        lavadoLibre--;
        vehiculoLavado++;
        furgoLavado++;
        System.out.println("Furgo "+id+" entra lavado");
    }
    
    public synchronized void secaFurgo(int id) throws InterruptedException{
        while(secadoLibre==0){
            wait();
        }
        
        secadoLibre--;
        vehiculoSecado++;
        lavadoLibre++;
        vehiculoLavado--;
        furgoLavado--;                  //la furgo deja su puesto de lavado
        System.out.println("Furgo "+id+" entra secado");
        notifyAll();
    }
    
    public synchronized void salir(int id){
        secadoLibre++;
        vehiculoSecado--;
        System.out.println(id+" sale secado");
        notifyAll();
    }
}
