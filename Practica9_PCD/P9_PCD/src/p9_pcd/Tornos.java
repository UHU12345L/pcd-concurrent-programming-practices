package p9_pcd;

import itornos.ITornos;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 *
 * @author Laura
 */
public class Tornos extends UnicastRemoteObject implements ITornos {

    private boolean torno0L = true;
    private boolean torno1L = true;
    private boolean torno2L = true;
    private ReentrantLock lock = new ReentrantLock();
    private Condition colaSimple = lock.newCondition();
    private Condition colaCarro = lock.newCondition();
    private int esperaSimple = 0;
    private int esperaCarro = 0;

    private MiCanvas cv;

    public Tornos(MiCanvas cv) throws RemoteException {
        super();
        this.cv = cv;
    }

    public int entraCarro(int id) throws InterruptedException {
        lock.lock();
        try {
            cv.esperaCarro(id);
            while (!((torno1L && torno0L) || (torno1L && torno2L))) {
                esperaCarro++;
                colaCarro.await();
                esperaCarro--;
            }
            torno1L = false;
            int lado;
            if (torno0L) {
                torno0L = false;
                lado = 0;
            } else {
                torno2L = false;
                lado = 2;
            }
            cv.entraCarro(id, lado);
            if (esperaSimple > 0 && (torno0L || torno2L)) {
                colaSimple.signal();
            }
            return lado;
        } finally {
            lock.unlock();
        }
    }

    public void saleCarro(int id, int lado) {
        lock.lock();
        try {
            torno1L = true;
            if (lado == 0) {
                torno0L = true;
            } else {
                torno2L = true;
            }
            cv.saleCarro(id, lado);
            if (esperaCarro > 0) {
                colaCarro.signal();
            } else {
                colaSimple.signal();
                colaSimple.signal();
            }
        } finally {
            lock.unlock();
        }
    }

    @Override
    public int entraSimple(int id) throws InterruptedException {
        lock.lock();
        try {
            cv.esperaSimple(id);
            while (!torno1L && !torno0L && !torno2L) {
                esperaSimple++;
                colaSimple.await();
                esperaSimple--;
            }
            int torno;
            if (torno0L) {
                torno0L = false;
                torno = 0;
            } else if (torno2L) {
                torno2L = false;
                torno = 2;
            } else {
                torno1L = false;
                torno = 1;
            }
            cv.entraSimple(id, torno);
            if (esperaSimple > 0 && (torno0L || torno1L || torno2L)) {
                colaSimple.signal();
            }
            return torno;
        } finally {
            lock.unlock();
        }
    }

    @Override
    public void saleSimple(int id, int torno) {
        lock.lock();
        try {
            if (torno == 0) {
                torno0L = true;

            } else if (torno == 1) {
                torno1L = true;
            } else {
                torno2L = true;
            }
            cv.saleSimple(id, torno);

            if (esperaCarro > 0 && (torno1L && (torno0L || torno2L))) {
                colaCarro.signal();
            } else {
                colaSimple.signal();
            }
        } finally {
            lock.unlock();
        }
    }
}
