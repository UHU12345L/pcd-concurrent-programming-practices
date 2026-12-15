package proyecto1;

/**
 *
 * @author laura
 */
public class Taller {
    //4 operarios
    //turismos un operario, camiones dos operarios
    //camiones prioridad
    int libres=4;
    int camionesEsperando=0;
    int cochesDentro=0;
    int camionesDentro=0;

    public synchronized void EntraCoche(int id) throws InterruptedException {
        while(libres==0 ||(camionesEsperando>0 && libres>=2)){    //cedo solo si el camion cabe
            wait();
        }
        libres--;
        cochesDentro++;
        System.out.println("Coche "+id+" entra, quedan "+libres+" operarios, hay "+cochesDentro+" coches y "+camionesDentro+" camiones dentro");
    }

    public synchronized void SaleCoche(int id) {
        libres++;
        cochesDentro--;
        System.out.println("Coche "+id+" sale, quedan "+libres+" operarios, hay "+cochesDentro+" coches y "+camionesDentro+" camiones dentro");

        notifyAll();
    }

    public synchronized void EntraCamion(int id) throws InterruptedException {
        camionesEsperando++;
         while(libres<2){    //un camion necesita 2 operarios
             wait();
         }
         camionesEsperando--;
         libres=libres-2;
         camionesDentro++;
         System.out.println("Camion "+id+" entra, quedan "+libres+" operarios, hay "+cochesDentro+" coches y "+camionesDentro+" camiones dentro");

    }

    public synchronized void SaleCamion(int id) {
        libres=libres+2;
        camionesDentro--;
        System.out.println("Camion "+id+" sale, quedan "+libres+" operarios, hay "+cochesDentro+" coches y "+camionesDentro+" camiones dentro");

        notifyAll();
    }
}
