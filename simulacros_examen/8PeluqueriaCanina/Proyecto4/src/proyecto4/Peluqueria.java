package proyecto4;

/**
 *
 * @author laura
 */
public class Peluqueria {
    //5 libres mesas
    //peques ocupan 1 mesa
    //grandes ocupan 2 mesas
    //maximo 2 perros grandes
    //prioridad los grandes

    int libres = 5;
    int dentroGrandes = 0;
    int dentroPeques = 0;
    int esperandoGrandes = 0;
    
    MiCanvas cv;
    
    public Peluqueria(MiCanvas cv){
        this.cv=cv;
    }

    public synchronized void entraGrande(int id) throws InterruptedException {
        esperandoGrandes++;
        cv.mete(cv.colaGrande, id,'G');
        while (libres <2 || dentroGrandes == 2) {
            wait();
        }
        cv.saca(cv.colaGrande, id);
        cv.mete(cv.colaPelu, id,'G');
        esperandoGrandes--;
        libres = libres - 2;
        dentroGrandes++;
        System.out.println("Grande " + id + " dentro, hay " + libres + " mesas libres");
    }

    public synchronized void saleGrande(int id) {
        cv.saca(cv.colaPelu, id);
        libres = libres + 2;
        dentroGrandes--;
        System.out.println("Grande " + id + " sale, hay " + libres + " mesas libres");
        notifyAll();
    }

    public synchronized void entraPeque(int id) throws InterruptedException {
        cv.mete(cv.colaPeque, id,'P');
        while (libres == 0 || (esperandoGrandes > 0 && libres >= 2 && dentroGrandes < 2)) {
            wait();
        }
        cv.saca(cv.colaPeque, id);
        cv.mete(cv.colaPelu, id,'P');
        libres--;
        dentroPeques++;
        System.out.println("Peque " + id + " dentro, hay " + libres + " mesas libres");
    }

    public synchronized void salePeque(int id) {
        cv.saca(cv.colaPelu, id);
        libres++;
        dentroPeques--;
        System.out.println("Peque " + id + " sale, hay " + libres + " mesas libres");
        notifyAll();
    }

}
