package proyecto2;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 *
 * @author laura
 */
public class Puente {

    //2 adultos
    //3 niños
    //1 adulto+1 niño
    int numAdultos = 0;
    int numNinos = 0;
    int ninosEsperando = 0;     //para la preferencia de los ninos

    ReentrantLock lock = new ReentrantLock();
    Condition colaNino = lock.newCondition();
    Condition colaAdulto = lock.newCondition();

    //quitar synchronized, await, despierta
    public void despierta() {
        if (!(numAdultos == 2 || numNinos == 3 || (numAdultos == 1 && numNinos == 1))) {
            colaNino.signal();
        }
        if (!(numAdultos == 2 || (numAdultos == 0 && numNinos > 1) || (numAdultos == 1 && numNinos > 0)
                || (ninosEsperando > 0 && !(numAdultos == 2 || numNinos == 3 || (numAdultos == 1 && numNinos == 1))))) {
            colaAdulto.signal();
        }
    }

    public void EntraNino(int id) throws InterruptedException {
        lock.lock();
        try {
            ninosEsperando++;
            while (numAdultos == 2 || numNinos == 3 || (numAdultos == 1 && numNinos == 1)) {
                colaNino.await();
            }
            ninosEsperando--;
            numNinos++;
            System.out.println("Nino " + id + " entra");
            despierta();
        } finally {
            lock.unlock();
        }
    }

    public void SaleNino(int id) {
        lock.lock();
        try {
            numNinos--;
            System.out.println("Nino " + id + " sale");
            despierta();
        } finally {
            lock.unlock();
        }
    }

    public void EntraAdulto(int id) throws InterruptedException {
        lock.lock();
        try {
            //espero si no cabe un adulto, o si hay un nino esperando que SI cabe (preferencia ninos)
            while (numAdultos == 2 || (numAdultos == 0 && numNinos > 1) || (numAdultos == 1 && numNinos > 0)
                    || (ninosEsperando > 0 && !(numAdultos == 2 || numNinos == 3 || (numAdultos == 1 && numNinos == 1)))) {
                colaAdulto.await();
            }
            numAdultos++;
            System.out.println("Adulto " + id + " entra");
            despierta();
        } finally {
            lock.unlock();
        }
    }

    public void SaleAdulto(int id) {
        lock.lock();
        try {
            numAdultos--;
            System.out.println("Adulto " + id + " sale");
            despierta();
        } finally {
            lock.unlock();
        }
    }

}
