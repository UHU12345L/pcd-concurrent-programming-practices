package proyecto4;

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
    
    MiCanvas cv;
    public Tunel(MiCanvas cv){
        this.cv=cv;
    }
    
    public synchronized void lavaCoche(int id) throws InterruptedException{
        //espero si no hay sitio, o si hay una furgo esperando que SI cabe (menos de 2 furgos lavando)
        cv.mete(cv.colaLava, id, 'C');
        while(lavadoLibre==0 || (furgoEsperandoLavado>0 && furgoLavado<2)){
            wait();
        }
        cv.saca(cv.colaLava, id);           //deja la cola...
        cv.mete(cv.lavado, id, 'C');        //...y entra en lavado
        lavadoLibre--;
        vehiculoLavado++;
        System.out.println("Coche "+id+" entra lavado");
    }
    
    public synchronized void secaCoche(int id) throws InterruptedException{
        while(secadoLibre==0){              //mientras espera sigue dibujado en lavado (sigue ocupandolo)
            wait();
        }
        secadoLibre--;
        vehiculoSecado++;
        lavadoLibre++;
        vehiculoLavado--;
        
        cv.saca(cv.lavado, id);             //deja lavado...
        cv.mete(cv.secado, id, 'C');        //...y entra en secado
        System.out.println("Coche "+id+" entra secado");
        notifyAll();
    }
    
    public synchronized void lavaFurgo(int id) throws InterruptedException{
        cv.mete(cv.colaLava, id, 'F');
        furgoEsperandoLavado++;
        while(lavadoLibre==0 || furgoLavado==2){    //max 2 furgos lavando
            wait();
        }
        furgoEsperandoLavado--;
        lavadoLibre--;
        vehiculoLavado++;
        furgoLavado++;
        cv.saca(cv.colaLava, id);
        cv.mete(cv.lavado, id, 'F');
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
        cv.saca(cv.lavado, id);
        cv.mete(cv.secado, id, 'F');
        System.out.println("Furgo "+id+" entra secado");
        notifyAll();
    }
    
    public synchronized void salir(int id){
        cv.saca(cv.secado, id);
        secadoLibre++;
        vehiculoSecado--;
        System.out.println(id+" sale secado");
        notifyAll();
    }
}
