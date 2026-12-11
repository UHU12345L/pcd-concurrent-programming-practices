package proyecto2;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 *
 * @author laura
 */
public class Cine {
    //3 taquillas, max 2 no socios a la vez, prioridad socios
    //no socios: si los despiertan 3 veces y siguen sin poder entrar, se marchan

    int libres = 3;
    int dentroSocio = 0;
    int dentroNoSocio = 0;
    int esperandoSocio = 0;
    int esperandoNoSocio = 0;
    int marchados = 0;                 //no socios que se han ido sin entrada
    private ReentrantLock lock=new ReentrantLock();
    private Condition colaSocio=lock.newCondition();
    private Condition colaNoSocio=lock.newCondition();
    
    private void despierta(){
        if(!(libres == 0) && esperandoSocio>0){
            colaSocio.signal();
        }
        if(esperandoNoSocio>0 ){
            colaNoSocio.signal();
        }
    }
    public void entraSocio(int id) throws InterruptedException {
        lock.lock();
        try{
        esperandoSocio++;
        while (libres == 0) {          //el socio tiene prioridad: solo espera si no hay taquilla
            colaSocio.await();
        }
        esperandoSocio--;
        libres--;
        dentroSocio++;
        System.out.println("Socio " + id + " entra, quedan " + libres + " taquillas");
        }finally{
            lock.unlock();
        }
    }

    public void saleSocio(int id) {
        lock.lock();
        try{
        libres++;
        dentroSocio--;
        System.out.println("Socio " + id + " sale");
        despierta();
        }finally{
            lock.unlock();
        }
    }

    //devuelve true si consigue taquilla, false si se marcha
    public boolean entraNoSocio(int id) throws InterruptedException {
        lock.lock();
        try{
        int intentos = 0;              //LOCAL: cada no socio cuenta sus propios despertares
        esperandoNoSocio++;
        //espero si no puedo entrar Y aun me quedan intentos
        while ((libres == 0 || dentroNoSocio == 2 || (esperandoSocio > 0 && libres > 0)) && intentos < 3) {
            colaNoSocio.await();
            intentos++;                //me han despertado una vez mas
        }
        esperandoNoSocio--;
        //he salido del while: o puedo entrar, o se me han acabado los intentos
        if (libres == 0 || dentroNoSocio == 2 || (esperandoSocio > 0 && libres > 0)) {
            marchados++;
            System.out.println("No socio " + id + " se marcha sin entrada");
            return false;
        }
        libres--;
        dentroNoSocio++;
        System.out.println("No socio " + id + " entra, quedan " + libres + " taquillas");
        return true;
        }finally{
            lock.unlock();
        }
    }

    public void saleNoSocio(int id) {
        lock.lock();
        try{
        libres++;
        dentroNoSocio--;
        System.out.println("No socio " + id + " sale");
        despierta();
        }finally{
            lock.unlock();
        }
    }
}