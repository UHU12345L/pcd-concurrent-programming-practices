package proyecto2;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 *
 * @author laura
 */
public class Piscina {
    //5 plazas
    //niños si hay hueco
    //niño ocupa 2 plazas (espera libres==2 y que adulto no esperando)
    //si no hay adulto en piscina se va con return

    int libres = 5;
    int adultoEsperando = 0;
    int adultoDentro = 0;
    
    ReentrantLock lock=new ReentrantLock();
    Condition colaAdulto=lock.newCondition();
    Condition colaNinyo=lock.newCondition();
    
    private void despierta(){
        if(!(libres == 0)){
            colaAdulto.signal();
        }
        if(!(libres < 2 || adultoEsperando > 0)){
            colaNinyo.signal();
        }
    }

    public void EntraAdulto(int id) throws InterruptedException {
        lock.lock();
        try{
        adultoEsperando++;
        while (libres == 0) {
            colaAdulto.await();
        }
        adultoEsperando--;
        libres--;
        adultoDentro++;
        System.out.println("Adulto " + id + " entra, quedan " + libres + " plazas y hay " + adultoDentro + " adultos dentro");
        despierta();
        }finally{
            lock.unlock();
        }
    }

    public void SaleAdulto(int id) {
        lock.lock();
        try{
        libres++;
        adultoDentro--;
        System.out.println("Adulto " + id + " sale, quedan " + libres + " plazas y hay " + adultoDentro + " adultos dentro");
        despierta();
        }finally{
            lock.unlock();
        }
    }

    public boolean EntraNinyo(int id) throws InterruptedException {
        lock.lock();
        try{
        if (adultoDentro == 0) {
            System.out.println("Soy " +id+" Hay " + adultoDentro + " adultos dentro, me voy");
            return false;   //no hay adultos: se va sin entrar
        }
        
        while (libres < 2 || adultoEsperando > 0) {
            colaNinyo.await();
        }
        libres = libres - 2;
        System.out.println("Ninyo " + id + " entra, quedan " + libres + " plazas ");
        despierta();
        return true;    //ha entrado
        }finally{
            lock.unlock();
        }
    }

    public void SaleNinyo(int id) {
        lock.lock();
        try{
        libres = libres + 2;
        System.out.println("Ninyo " + id + " sale, quedan " + libres + " plazas ");
        despierta();
        }finally{
            lock.unlock();
        }
    }
}
