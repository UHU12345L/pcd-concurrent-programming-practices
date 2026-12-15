package proyecto2;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 *
 * @author laura
 */
public class Taller {

    //4 operarios
    //turismos un operario, camiones dos operarios
    //camiones prioridad
    int libres = 4;
    int camionesEsperando = 0;
    int cochesDentro = 0;
    int camionesDentro = 0;
    ReentrantLock lock = new ReentrantLock();
    Condition colaCoche = lock.newCondition();
    Condition colaCamion = lock.newCondition();

    //quitar sunchronized, despierta en todos, quitar notifyAll, await
    private void despierta() {
        if (camionesEsperando > 0 && !(libres < 2)) {
            colaCamion.signal();
        }
        if (!(libres == 0 || (camionesEsperando > 0 && libres >= 2))) {
            colaCoche.signal();
        }
    }

    public void EntraCoche(int id) throws InterruptedException {
        lock.lock();
        try {
            while (libres == 0 || (camionesEsperando > 0 && libres >= 2)) {    //cedo solo si el camion cabe
                colaCoche.await();
            }
            libres--;
            cochesDentro++;
            System.out.println("Coche " + id + " entra, quedan " + libres + " operarios, hay " + cochesDentro + " coches y " + camionesDentro + " camiones dentro");
            despierta();
        } finally {
            lock.unlock();
        }
    }

    public void SaleCoche(int id) {
        lock.lock();
        try {
            libres++;
            cochesDentro--;
            System.out.println("Coche " + id + " sale, quedan " + libres + " operarios, hay " + cochesDentro + " coches y " + camionesDentro + " camiones dentro");

            despierta();
        } finally {
            lock.unlock();
        }
    }

    public void EntraCamion(int id) throws InterruptedException {
        lock.lock();
        try {
            camionesEsperando++;
            while (libres < 2) {    //un camion necesita 2 operarios
                colaCamion.await();
            }
            camionesEsperando--;
            libres = libres - 2;
            camionesDentro++;
            System.out.println("Camion " + id + " entra, quedan " + libres + " operarios, hay " + cochesDentro + " coches y " + camionesDentro + " camiones dentro");
            despierta();
        } finally {
            lock.unlock();
        }
    }

    public void SaleCamion(int id) {
        lock.lock();
        try {
            libres = libres + 2;
            camionesDentro--;
            System.out.println("Camion " + id + " sale, quedan " + libres + " operarios, hay " + cochesDentro + " coches y " + camionesDentro + " camiones dentro");

            despierta();
        } finally {
            lock.unlock();
        }
    }
}
