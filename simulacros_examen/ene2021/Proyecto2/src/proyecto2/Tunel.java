package proyecto2;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class Tunel {

    private ReentrantLock lock = new ReentrantLock();
    private Condition colaPrelavadoCoche = lock.newCondition();
    private Condition colaPrelavadoFurgo = lock.newCondition();
    private Condition colaLavado = lock.newCondition();
    private Condition colaSecado = lock.newCondition();

    private boolean prelavadoLibre = true;   //en cada zona cabe un vehiculo
    private boolean lavadoLibre = true;
    private boolean secadoLibre = true;
    private int esperandoCoches = 0;
    private int esperandoFurgos = 0;

    private void despierta() {
        if (esperandoCoches > 0) {
            colaPrelavadoCoche.signal();
        } else if (esperandoFurgos > 0) {
            colaPrelavadoFurgo.signal();
        }
    }

    //paso 1: entrar en Prelavado
    public synchronized void entraPrelavado(int id, char tipo) throws InterruptedException {
        lock.lock();
        try {
            if (tipo == 'C') {
                esperandoCoches++;
                while (!prelavadoLibre) {
                    colaPrelavadoCoche.await();
                }
                esperandoCoches--;
            } else {
                esperandoFurgos++;
                while (!prelavadoLibre || esperandoCoches > 0) {
                    colaPrelavadoFurgo.await();
                }
                esperandoFurgos--;
            }

            prelavadoLibre = false;
            System.out.println(tipo + "" + id + " entra en PRELAVADO");
        } finally {
            lock.unlock();
        }
    }

    //paso 2: de Prelavado a Lavado
    public synchronized void pasaLavado(int id, char tipo) throws InterruptedException {
        //espero si Lavado esta ocupado, o si soy furgo y hay una furgo en Secado
        lock.lock();
        try {
            while (!lavadoLibre) {
                colaLavado.await();                          //mientras espero, sigo ocupando Prelavado
            }
            lavadoLibre = false;                 //cojo Lavado...
            prelavadoLibre = true;               //...y en ese momento suelto Prelavado
            System.out.println(tipo + "" + id + " pasa a LAVADO");
            despierta();
        } finally {
            lock.unlock();
        }
    }

    //paso 3: de Lavado a Secado
    public synchronized void pasaSecado(int id, char tipo) throws InterruptedException {
        lock.lock();
        try {
            while (!secadoLibre) {
                colaSecado.await();
            }
            secadoLibre = false;
            lavadoLibre = true;
            System.out.println(tipo + "" + id + " pasa a SECADO");
            colaLavado.signal();
        } finally {
            lock.unlock();
        }

    }

    //paso 4: salir de Secado
    public synchronized void sale(int id, char tipo) {
        lock.lock();
        try {
            secadoLibre = true;
            System.out.println(tipo + "" + id + " sale del tunel");
            colaSecado.signal();
        } finally {
            lock.unlock();
        }

    }
}
