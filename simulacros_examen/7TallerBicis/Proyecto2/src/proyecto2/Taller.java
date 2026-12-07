package proyecto2;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 *
 * @author Laura
 */
public class Taller {

    //3 puestos
    //normales: cualquier puesto, prefieren el 0. Thread, 2-4 seg
    //electricas: puesto 1 y 2, prefieren el 2. Runnable, 3-5 seg
    //electricas tienen prioridad
    //lanzar 15 bicis a intervalos 1-3s, 60%normales
    private int libres = 3;
    private int dentroNormal = 0;
    private int dentroElectrica = 0;
    private int esperandoElectrica = 0;
    private int esperandoNormal = 0;

    private boolean[] puestoLibre = new boolean[3];   //se crea con los 3 a false

    private ReentrantLock lock=new ReentrantLock();
    private Condition colaNormal=lock.newCondition();
    private Condition colaElectrica=lock.newCondition();
    
    private void despierta(){
        if(esperandoElectrica>0 && !(libres == 0 || (!puestoLibre[1] && !puestoLibre[2]))){
            colaElectrica.signal();
        }else if(esperandoNormal>0 && ! (libres == 0 || (esperandoElectrica > 0 && (puestoLibre[1] || puestoLibre[2])))){
            colaNormal.signal();
        }
    }
    
    public Taller() {
        for (int i = 0; i < 3; i++) {
            puestoLibre[i] = true;                     //al principio todos los puestos libres
        }
    }

    public int entraNormal(int id) throws InterruptedException {
        lock.lock();
        try{
            esperandoNormal++;
        while (libres == 0 || (esperandoElectrica > 0 && (puestoLibre[1] || puestoLibre[2]))) {
            colaNormal.await();
        }
        esperandoNormal--;
        int puesto = 0;
        if (puestoLibre[0]) {
            puestoLibre[0] = false;
        } else if (puestoLibre[1]) {
            puestoLibre[1] = false;
            puesto = 1;
        } else if (puestoLibre[2]) {
            puestoLibre[2] = false;
            puesto = 2;
        }
        libres--;
        dentroNormal++;
        System.out.println("Normal " + id + " entra en el puesto "+puesto);
        despierta();
        return puesto;
        }finally{
            lock.unlock();
        }
    }

    public void saleNormal(int id, int puesto) {
        lock.lock();
        try{
        libres++;
        dentroNormal--;
        puestoLibre[puesto] = true;
        System.out.println("Normal " + id + " sale");
        despierta();
        }finally{
            lock.unlock();
        }
    }

    public int entraElectrica(int id) throws InterruptedException {
        lock.lock();
        try{
        esperandoElectrica++;
        while (libres == 0 || (!puestoLibre[1] && !puestoLibre[2])) {
            colaElectrica.await();
        }
        esperandoElectrica--;
        int puesto;
        if (puestoLibre[2]) {      
            puesto = 2;
        } else {                  
            puesto = 1;
        }
        puestoLibre[puesto] = false;
        libres--;
        dentroElectrica++;
        System.out.println("Electrica " + id + " entra en el puesto "+puesto);
        despierta();
        return puesto;
        }finally{
            lock.unlock();
        }
    }

    public void saleElectrica(int id, int puesto) {
        lock.lock();
        try{
        libres++;
        dentroElectrica--;
        puestoLibre[puesto] = true;
        System.out.println("Electrica " + id + " sale");
        despierta();
        }finally{
            lock.unlock();
        }
    }
}
