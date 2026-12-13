package proyecto2;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 *
 * @author laura
 */
public class Revision {
    //3 profesores, solo 0 y 1 tienen portatil (revisan practicas)
    //P2: si sale alguien de un profesor con portatil, prioridad a practicas


    int profeTodo1 = 0; //0 es libre, es el 0 (con portatil)
    int profeTodo2 = 0; //es el 1 (con portatil)
    int profeTeoria = 0; //es el 2 (sin portatil)
    int esperandoPracticas = 0;
    int esperandoTeoria = 0;
    ReentrantLock lock = new ReentrantLock();
    Condition colaTeoria = lock.newCondition();
    Condition colaPracticas = lock.newCondition();

    //true si un alumno de teoria tiene que esperar:
    //no hay ningun profesor libre, o solo queda libre un portatil y hay alguien de practicas esperando (se lo dejo a el)
    private boolean teoriaEspera() {
        boolean portatilLibre = (profeTodo1 == 0 || profeTodo2 == 0);
        if (profeTeoria == 0) {
            return false;                          //el profesor sin portatil esta libre: entro con el
        }
        return !portatilLibre || esperandoPracticas > 0;
    }

    //profe = el profesor que acaba de quedar libre
    private void despierta(int profe) {
        if ((profe == 0 || profe == 1) && esperandoPracticas > 0) {
            colaPracticas.signal();                //se ha liberado un portatil: primero practicas
        } else if (esperandoTeoria > 0 && !teoriaEspera()) {
            colaTeoria.signal();
        } else if (esperandoPracticas > 0 && !(profeTodo1 == 1 && profeTodo2 == 1)) {
            colaPracticas.signal();
        }
    }

    public int EntraPracticas(int id) throws InterruptedException {
        lock.lock();
        try {
            esperandoPracticas++;
            while (profeTodo1 == 1 && profeTodo2 == 1) {
                colaPracticas.await();
            }
            esperandoPracticas--;
            int profe;
            if (profeTodo1 == 0) {
                profeTodo1 = 1;
                profe = 0;
            } else {
                profeTodo2 = 1;
                profe = 1;
            }
            despierta(-1);                          //cascada (-1: no se ha liberado ningun profesor)
            return profe;
        } finally {
            lock.unlock();
        }
    }

    public void SalePracticas(int id, int profe) {
        lock.lock();
        try {
            if (profe == 0) {
                profeTodo1 = 0;
            } else {
                profeTodo2 = 0;
            }
            despierta(profe);
        } finally {
            lock.unlock();
        }
    }

    public int EntraTeoria(int id) throws InterruptedException {
        lock.lock();
        try {
            esperandoTeoria++;
            while (teoriaEspera()) {
                colaTeoria.await();
            }
            esperandoTeoria--;
            int profe;
            if (profeTeoria == 0) {
                profeTeoria = 1;
                profe = 2;
            } else if (profeTodo1 == 0) {
                profeTodo1 = 1;
                profe = 0;
            } else {
                profeTodo2 = 1;
                profe = 1;
            }
            despierta(-1);                          //cascada
            return profe;
        } finally {
            lock.unlock();
        }
    }

    public void SaleTeoria(int id, int profe) {
        lock.lock();                                //faltaba
        try {
            if (profe == 0) {
                profeTodo1 = 0;
            } else if (profe == 1) {
                profeTodo2 = 0;
            } else {
                profeTeoria = 0;
            }
            despierta(profe);
        } finally {
            lock.unlock();
        }
    }
}
