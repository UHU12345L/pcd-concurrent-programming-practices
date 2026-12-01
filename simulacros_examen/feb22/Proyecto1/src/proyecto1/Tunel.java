package proyecto1;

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
    //prioridad furgos
    //sin coches esperando se admiten 3 furgos, sino 2
    //se admiten 2 coches

    public synchronized void entraCoche(int id) throws InterruptedException {
        cochesEsperando++;
        while (libres == 0 || (furgosEsperando > 0 && furgos < 2) || coches == 2) {
            wait();
        }
        libres--;
        cochesEsperando--;
        coches++;
        System.out.println("Coche " + id + " entra");
    }

    public synchronized void saleCoche(int id) {
        libres++;
        coches--;
        System.out.println("Coche " + id + " sale");
        notifyAll();
    }

    public synchronized void entraFurgo(int id) throws InterruptedException {
        furgosEsperando++;
        while (libres == 0 || (cochesEsperando > 0 && furgos == 2) || (cochesEsperando == 0 && furgos == 3)) {
            wait();
        }
        libres--;
        furgosEsperando--;
        furgos++;
        System.out.println("Furgo " + id + " entra");
    }

    public synchronized void saleFurgo(int id) {
        libres++;
        furgos--;
        System.out.println("Furgo " + id + " sale");
        notifyAll();
    }

}
