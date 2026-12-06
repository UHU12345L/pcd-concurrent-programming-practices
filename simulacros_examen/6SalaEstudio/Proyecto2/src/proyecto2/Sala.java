package proyecto2;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 *
 * @author Laura
 */
public class Sala {
    //4 mesas
    //individuales ocupan 1 mesa, max 3 individuales salvo que no haya grupo esperando q se permiten 4
    //grupos ocupan 2 mesas, tienen prioridad

    private int mesasLibres = 4;
    private int dentroIndividual = 0;
    private int dentroGrupo = 0;
    private int esperandoGrupo = 0;
    private int esperandoIndividual = 0;
    private ReentrantLock lock = new ReentrantLock();
    private Condition individuales = lock.newCondition();    //cola donde esperan los individuales
    private Condition grupos = lock.newCondition();    //cola donde esperan los grupos

    private void despierta() {
        if (mesasLibres >= 2 && esperandoGrupo > 0) {
            grupos.signal();
        } else if (!(mesasLibres == 0 || esperandoIndividual == 0 || dentroIndividual == 4 || (esperandoGrupo > 0 && dentroIndividual >= 3) || (esperandoGrupo > 0 && mesasLibres >= 2))) {
            individuales.signal();
        }
    }

    public void entraIndividual(int id) throws InterruptedException {
        lock.lock();
        try {
            esperandoIndividual++;
            while (mesasLibres == 0 || dentroIndividual == 4 || (esperandoGrupo > 0 && dentroIndividual >= 3) || (esperandoGrupo > 0 && mesasLibres >= 2)) {
                individuales.await();
            }
            esperandoIndividual--;
            mesasLibres--;
            dentroIndividual++;
            System.out.println("Individual " + id + " entra, quedan " + mesasLibres + " mesas libres");
            despierta();          //cascada: si aun cabe alguien mas, lo despierto
        } finally {
            lock.unlock();
        }
    }

    public void saleIndividual(int id) {
        lock.lock();
        try {
            mesasLibres++;
            dentroIndividual--;
            System.out.println("Individual " + id + " sale, quedan " + mesasLibres + " mesas libres");
            despierta();
        } finally {
            lock.unlock();
        }
    }

    public void entraGrupo(int id) throws InterruptedException {
        lock.lock();
        try {
            esperandoGrupo++;
            while (mesasLibres < 2) {
                grupos.await();
            }
            esperandoGrupo--;
            mesasLibres = mesasLibres - 2;
            dentroGrupo++;
            System.out.println("Grupo " + id + " entra, quedan " + mesasLibres + " mesas libres");
            despierta();          //cascada
        } finally {
            lock.unlock();
        }
    }

    public void saleGrupo(int id) {
        lock.lock();
        try {
            mesasLibres = mesasLibres + 2;
            dentroGrupo--;
            System.out.println("Grupo " + id + " sale, quedan " + mesasLibres + " mesas libres");
            despierta();
        } finally {
            lock.unlock();
        }
    }
}
