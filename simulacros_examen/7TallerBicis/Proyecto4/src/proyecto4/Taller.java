package proyecto4;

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
    private boolean[] puestoLibre = new boolean[3];   //se crea con los 3 a false
    private MiCanvas cv;

    public Taller(MiCanvas cv) {
        this.cv = cv;
        for (int i = 0; i < 3; i++) {
            puestoLibre[i] = true;                     //al principio todos los puestos libres
        }
    }

    public synchronized int entraNormal(int id) throws InterruptedException {
        cv.mete(cv.colaNormal, id, 'N');        //a la cola mientras espera
        while (libres == 0 || (esperandoElectrica > 0 && (puestoLibre[1] || puestoLibre[2]))) {
            wait();
        }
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
        cv.saca(cv.colaNormal, id);             //sale de la cola...
        cv.ocupa(puesto, id, 'N');              //...y ocupa su puesto
        System.out.println("Normal " + id + " entra en el puesto "+puesto);
        return puesto;
    }

    public synchronized void saleNormal(int id, int puesto) {
        libres++;
        dentroNormal--;
        puestoLibre[puesto] = true;
        cv.libera(puesto);
        System.out.println("Normal " + id + " sale");
        notifyAll();
    }

    public synchronized int entraElectrica(int id) throws InterruptedException {
        esperandoElectrica++;
        cv.mete(cv.colaElectrica, id, 'E');
        while (libres == 0 || (!puestoLibre[1] && !puestoLibre[2])) {
            wait();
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
        cv.saca(cv.colaElectrica, id);
        cv.ocupa(puesto, id, 'E');
        System.out.println("Electrica " + id + " entra en el puesto "+puesto);
        return puesto;
    }

    public synchronized void saleElectrica(int id, int puesto) {
        libres++;
        dentroElectrica--;
        puestoLibre[puesto] = true;
        cv.libera(puesto);
        System.out.println("Electrica " + id + " sale");
        notifyAll();
    }
}
