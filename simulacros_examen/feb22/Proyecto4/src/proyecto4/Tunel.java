package proyecto4;

/**
 *
 * @author Laura
 */
public class Tunel {

    int libres = 3;
    int coches = 0;
    int furgos = 0;
    int cochesEsperando = 0;
    int furgosEsperando = 0;
    private MiCanvas cv;
    //prioridad furgos
    //sin coches esperando se admiten 3 furgos, sino 2
    //se admiten 2 coches

    public Tunel(MiCanvas cv) {
        this.cv = cv;
    }

    public synchronized void entraCoche(int id) throws InterruptedException {
        cochesEsperando++;
        cv.mete(cv.colaCoches, id, 'C');        //se pone en la cola mientras espera
        while (libres == 0 || (furgosEsperando > 0 && furgos < 2) || coches == 2) {
            wait();
        }
        libres--;
        cochesEsperando--;
        coches++;
        cv.saca(cv.colaCoches, id);             //sale de la cola...
        cv.mete(cv.tunel, id, 'C');             //...y entra en el tunel
        System.out.println("Coche " + id + " entra");
    }

    public synchronized void saleCoche(int id) {
        libres++;
        coches--;
        cv.saca(cv.tunel, id);
        System.out.println("Coche " + id + " sale");
        notifyAll();
    }

    public synchronized void entraFurgo(int id) throws InterruptedException {
        furgosEsperando++;
        cv.mete(cv.colaFurgos, id, 'F');
        while (libres == 0 || (cochesEsperando > 0 && furgos == 2) || (cochesEsperando == 0 && furgos == 3)) {
            wait();
        }
        libres--;
        furgosEsperando--;
        furgos++;
        cv.saca(cv.colaFurgos, id);
        cv.mete(cv.tunel, id, 'F');
        System.out.println("Furgo " + id + " entra");
    }

    public synchronized void saleFurgo(int id) {
        libres++;
        furgos--;
        cv.saca(cv.tunel, id);
        System.out.println("Furgo " + id + " sale");
        notifyAll();
    }

}
