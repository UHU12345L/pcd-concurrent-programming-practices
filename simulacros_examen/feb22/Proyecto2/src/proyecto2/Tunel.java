package proyecto2;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class Tunel {

    int libres = 3;
    int cochesDentro = 0;
    int furgosDentro = 0;
    int cochesEsperando = 0;
    int furgosEsperando = 0;

    private ReentrantLock lock = new ReentrantLock();
    private Condition coches = lock.newCondition();    //cola donde esperan los coches
    private Condition furgos = lock.newCondition();    //cola donde esperan las furgos

    //¿puede entrar una furgo ahora? max 2 si hay coches esperando, si no 3
    private boolean cabeFurgo() {
        int max = 3;
        if (cochesEsperando > 0) {
            max = 2;
        }
        return libres > 0 && furgosDentro < max;
    }

    //¿puede entrar un coche ahora? max 2 coches
    private boolean cabeCoche() {
        return libres > 0 && cochesDentro < 2;
    }

    //despierto a UNO: primero furgo (prioridad) si cabe, si no coche si cabe
    private void despierta() {
        if (furgosEsperando > 0 && cabeFurgo()) {
            furgos.signal();
        } else if (cochesEsperando > 0 && cabeCoche()) {
            coches.signal();
        }
    }

    public void entraCoche(int id) throws InterruptedException {
        lock.lock();
        try {
            cochesEsperando++;
            //espero si no quepo, o si hay una furgo esperando que SI cabe (tiene prioridad)
            while (!cabeCoche() || (furgosEsperando > 0 && cabeFurgo())) {
                coches.await();                        //await de MI cola, no wait()
            }
            cochesEsperando--;
            libres--;
            cochesDentro++;
            System.out.println("Coche " + id + " entra");
        } finally {
            lock.unlock();
        }
    }

    public void saleCoche(int id) {
        lock.lock();
        try {
            libres++;
            cochesDentro--;
            System.out.println("Coche " + id + " sale");
            despierta();
        } finally {
            lock.unlock();
        }
    }

    public void entraFurgo(int id) throws InterruptedException {
        lock.lock();
        try {
            furgosEsperando++;
            while (!cabeFurgo()) {                     //la furgo tiene prioridad: solo mira si cabe
                furgos.await();
            }
            furgosEsperando--;
            libres--;
            furgosDentro++;
            System.out.println("Furgo " + id + " entra");
        } finally {
            lock.unlock();
        }
    }

    public void saleFurgo(int id) {
        lock.lock();
        try {
            libres++;
            furgosDentro--;
            System.out.println("Furgo " + id + " sale");
            despierta();
        } finally {
            lock.unlock();
        }
    }
}
