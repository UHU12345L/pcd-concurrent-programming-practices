package proyecto3;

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

    public synchronized void entraGrande(int id) throws InterruptedException {
        esperandoGrandes++;
        while (libres <2 || dentroGrandes == 2) {
            wait();
        }
        esperandoGrandes--;
        libres = libres - 2;
        dentroGrandes++;
        System.out.println("Grande " + id + " dentro, hay " + libres + " mesas libres");
    }

    public synchronized void saleGrande(int id) {
        libres = libres + 2;
        dentroGrandes--;
        System.out.println("Grande " + id + " sale, hay " + libres + " mesas libres");
        notifyAll();
    }

    public synchronized void entraPeque(int id) throws InterruptedException {
        while (libres == 0 || (esperandoGrandes > 0 && libres >= 2 && dentroGrandes < 2)) {
            wait();
        }
        libres--;
        dentroPeques++;
        System.out.println("Peque " + id + " dentro, hay " + libres + " mesas libres");
    }

    public synchronized void salePeque(int id) {
        libres++;
        dentroPeques--;
        System.out.println("Peque " + id + " sale, hay " + libres + " mesas libres");
        notifyAll();
    }

}
