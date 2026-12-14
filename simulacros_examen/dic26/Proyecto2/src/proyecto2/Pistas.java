package proyecto2;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 *
 * @author laura
 */
public class Pistas {
//3 pistas
    //máx 2 dobles
    //dobles tienen prioridad 
    //hay 2 jugadores indivudual (1 partido), 4 jugadores dobles (1partido)

    //ReentrantLock y Conditions: await, quitar synchronized, despierta quitar notifyAll
    int libres = 3;
    int doblesDentro = 0;
    int doblesEsperando = 0;

    ReentrantLock lock = new ReentrantLock();
    Condition colaDoble = lock.newCondition();
    Condition colaIndividual = lock.newCondition();

    private void despierta() {
        if (!(libres == 0 || doblesDentro == 2)) {
            colaDoble.signal();
        }
        if (!(libres == 0 || (doblesEsperando > 0 && doblesDentro < 2))) {
            colaIndividual.signal();
        }
    }

    public void EntraDoble(int id) throws InterruptedException {
        lock.lock();
        try {
            doblesEsperando++;
            while (libres == 0 || doblesDentro == 2) {
                colaDoble.await();
            }
            doblesEsperando--;
            libres--;
            doblesDentro++;
            System.out.println("Dobles con id " + id + " entra");
            despierta();
        } finally {
            lock.unlock();
        }
    }

    public void SaleDoble(int id) {
        lock.lock();
        try {
            libres++;
            doblesDentro--;
            System.out.println("Doble con id " + id + " se va");
            despierta();
        } finally {
            lock.unlock();
        }
    }

    public void EntraIndividual(int id) throws InterruptedException {
        lock.lock();
        try {
            while (libres == 0 || (doblesEsperando > 0 && doblesDentro < 2)) {
                colaIndividual.await();
            }
            libres--;
            System.out.println("Individual con id " + id + " entra");
            despierta();
        } finally {
            lock.unlock();
        }
    }

    public void SaleIndividual(int id) {
        lock.lock();
        try {
            libres++;
            System.out.println("Individual con id " + id + " se va");
            despierta();
        } finally {
            lock.unlock();
        }
    }

}
