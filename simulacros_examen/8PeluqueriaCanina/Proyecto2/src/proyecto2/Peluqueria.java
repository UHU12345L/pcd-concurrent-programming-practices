package proyecto2;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 *
 * @author laura
 */
public class Peluqueria {

    int libres = 5;
    int dentroGrandes = 0;
    int dentroPeques = 0;
    int esperandoGrandes = 0;
    int esperandoPeques = 0;
    int seguidos = 0;      //grandes que han entrado seguidos mientras habia peques esperando

    private ReentrantLock lock = new ReentrantLock();
    Condition colaPeques = lock.newCondition();
    Condition colaGrandes = lock.newCondition();

    //despierto a UNO, en este orden:
    //1) si ya van 3 grandes seguidos y un peque cabe, le toca al peque
    //2) si no, un grande que espera y puede entrar (es lo contrario de su while)
    //3) si no, un peque que espera y puede entrar (es lo contrario de su while)
    private void despierta() {
        if (seguidos >= 3 && esperandoPeques > 0 && libres >= 1) {
            colaPeques.signal();
        } else if (esperandoGrandes > 0 && !(libres < 2 || dentroGrandes == 2 || (seguidos >= 3 && esperandoPeques > 0))) {
            colaGrandes.signal();
        } else if (esperandoPeques > 0 && !(libres == 0 || (esperandoGrandes > 0 && libres >= 2 && dentroGrandes < 2 && seguidos < 3))) {
            colaPeques.signal();
        }
    }

    public void entraGrande(int id) throws InterruptedException {     //SIN synchronized
        lock.lock();
        try {
            esperandoGrandes++;
            //espero si no quepo, o si ya van 3 grandes seguidos y hay peques esperando
            while (libres < 2 || dentroGrandes == 2 || (seguidos >= 3 && esperandoPeques > 0)) {
                colaGrandes.await();
            }
            esperandoGrandes--;
            libres = libres - 2;
            dentroGrandes++;
            if (esperandoPeques > 0) {
                seguidos++;          //otro grande mas delante de los peques
            } else {
                seguidos = 0;        //no habia peques esperando: no cuenta
            }
            System.out.println("Grande " + id + " dentro, hay " + libres + " mesas libres");
            despierta();             //cascada
        } finally {
            lock.unlock();
        }
    }

    public void saleGrande(int id) {
        lock.lock();
        try {
            libres = libres + 2;
            dentroGrandes--;
            System.out.println("Grande " + id + " sale, hay " + libres + " mesas libres");
            despierta();
        } finally {
            lock.unlock();
        }
    }

    public void entraPeque(int id) throws InterruptedException {
        lock.lock();
        try {
            esperandoPeques++;
            //cedo ante un grande que cabe, salvo que ya hayan entrado 3 grandes seguidos
            while (libres == 0 || (esperandoGrandes > 0 && libres >= 2 && dentroGrandes < 2 && seguidos < 3)) {
                colaPeques.await();
            }
            esperandoPeques--;
            libres--;
            dentroPeques++;
            seguidos = 0;            //ha entrado un peque: se reinicia la cuenta
            System.out.println("Peque " + id + " dentro, hay " + libres + " mesas libres");
            despierta();             //cascada: si sale un grande se liberan 2 mesas
        } finally {
            lock.unlock();
        }
    }

    public void salePeque(int id) {
        lock.lock();
        try {
            libres++;
            dentroPeques--;
            System.out.println("Peque " + id + " sale, hay " + libres + " mesas libres");
            despierta();
        } finally {
            lock.unlock();
        }
    }
}