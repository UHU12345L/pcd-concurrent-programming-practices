package proyecto2;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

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
    int cocheEsperandoLavado=0;       //nuevo: con Lock cada cola necesita su contador
    int esperandoSecado=0;            //nuevo: los que esperan sitio en secado
    int secadoLibre=2;
    int lavadoLibre=3;
    
    ReentrantLock lock=new ReentrantLock();
    Condition colaLavaCoche=lock.newCondition();
    Condition colaLavaFurgo=lock.newCondition();
    Condition colaSeca=lock.newCondition();       //nuevo: tercera cola, la de secado
    
    //se llama cuando queda un sitio libre en LAVADO: despierto a UNO que quepa
    private void despiertaLavado(){
        if(furgoEsperandoLavado>0 && !(lavadoLibre==0 || furgoLavado==2)){
            colaLavaFurgo.signal();                 //primero la furgo (prioridad) si cabe
        }else if(cocheEsperandoLavado>0 && !(lavadoLibre==0 || (furgoEsperandoLavado>0 && furgoLavado<2))){
            colaLavaCoche.signal();                 //si no, un coche si cabe
        }
    }
    
    public void lavaCoche(int id) throws InterruptedException{
        lock.lock();
        try{
            cocheEsperandoLavado++;
            //espero si no hay sitio, o si hay una furgo esperando que SI cabe (menos de 2 furgos lavando)
            while(lavadoLibre==0 || (furgoEsperandoLavado>0 && furgoLavado<2)){
                colaLavaCoche.await();
            }
            cocheEsperandoLavado--;
            lavadoLibre--;
            vehiculoLavado++;
            System.out.println("Coche "+id+" entra lavado");
        }finally{
            lock.unlock();
        }
    }
    
    public void secaCoche(int id) throws InterruptedException{
        lock.lock();
        try{
            esperandoSecado++;
            while(secadoLibre==0){
                colaSeca.await();                   //espero ocupando todavia mi puesto de lavado
            }
            esperandoSecado--;
            secadoLibre--;
            vehiculoSecado++;
            lavadoLibre++;                          //suelto lavado...
            vehiculoLavado--;
            System.out.println("Coche "+id+" entra secado");
            despiertaLavado();                      //...y aviso a alguien de lavado
        }finally{
            lock.unlock();
        }
    }
    
    public void lavaFurgo(int id) throws InterruptedException{
        lock.lock();
        try{
            furgoEsperandoLavado++;
            while(lavadoLibre==0 || furgoLavado==2){    //max 2 furgos lavando
                colaLavaFurgo.await();
            }
            furgoEsperandoLavado--;
            lavadoLibre--;
            vehiculoLavado++;
            furgoLavado++;
            System.out.println("Furgo "+id+" entra lavado");
            despiertaLavado();      //cascada: al dejar de esperar esta furgo, puede que ahora quepa un coche
        }finally{
            lock.unlock();
        }
    }
    
    public void secaFurgo(int id) throws InterruptedException{
        lock.lock();
        try{
            esperandoSecado++;
            while(secadoLibre==0){
                colaSeca.await();
            }
            esperandoSecado--;
            secadoLibre--;
            vehiculoSecado++;
            lavadoLibre++;
            vehiculoLavado--;
            furgoLavado--;                  //la furgo deja su puesto de lavado
            System.out.println("Furgo "+id+" entra secado");
            despiertaLavado();
        }finally{
            lock.unlock();
        }
    }
    
    public void salir(int id){
        lock.lock();
        try{
            secadoLibre++;
            vehiculoSecado--;
            System.out.println(id+" sale secado");
            if(esperandoSecado>0){
                colaSeca.signal();          //ha quedado un sitio en secado
            }
        }finally{
            lock.unlock();
        }
    }
}
