package proyecto4;

/**
 *
 * @author laura
 */
public class Taller {
    MiCanvas cv;
    public Taller(MiCanvas cv) {
        this.cv=cv;
    }
    //4 operarios
    //turismos un operario, camiones dos operarios
    //camiones prioridad
    int libres=4;
    int camionesEsperando=0;
    int cochesDentro=0;
    int camionesDentro=0;

    public synchronized void EntraCoche(int id) throws InterruptedException {
        cv.mete(cv.colaCoche, id, 'C');
        while(libres==0 ||(camionesEsperando>0 && libres>=2)){    //cedo solo si el camion cabe
            wait();
        }
        cv.saca(cv.colaCoche,id);
        cv.mete(cv.colaTaller, id, 'C');
        libres--;
        cochesDentro++;
        System.out.println("Coche "+id+" entra, quedan "+libres+" operarios, hay "+cochesDentro+" coches y "+camionesDentro+" camiones dentro");
    }

    public synchronized void SaleCoche(int id) {
        cv.saca(cv.colaTaller,id);
        libres++;
        cochesDentro--;
        System.out.println("Coche "+id+" sale, quedan "+libres+" operarios, hay "+cochesDentro+" coches y "+camionesDentro+" camiones dentro");

        notifyAll();
    }

    public synchronized void EntraCamion(int id) throws InterruptedException {
        cv.mete(cv.colaCamion, id, 'T');
        camionesEsperando++;
         while(libres<2){    //un camion necesita 2 operarios
             wait();
         }
         camionesEsperando--;
         cv.saca(cv.colaCamion,id);
        cv.mete(cv.colaTaller, id, 'T');
         libres=libres-2;
         camionesDentro++;
         System.out.println("Camion "+id+" entra, quedan "+libres+" operarios, hay "+cochesDentro+" coches y "+camionesDentro+" camiones dentro");

    }

    public synchronized void SaleCamion(int id) {
        cv.saca(cv.colaTaller,id);
        libres=libres+2;
        camionesDentro--;
        System.out.println("Camion "+id+" sale, quedan "+libres+" operarios, hay "+cochesDentro+" coches y "+camionesDentro+" camiones dentro");

        notifyAll();
    }
}
