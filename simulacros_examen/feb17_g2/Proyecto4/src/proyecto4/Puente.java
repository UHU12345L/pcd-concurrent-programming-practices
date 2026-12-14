package proyecto4;

/**
 *
 * @author laura
 */
public class Puente {
    MiCanvas cv;
    
    public Puente(MiCanvas cv) {
        this.cv=cv;
    }
    //2 adultos
    //3 niños
    //1 adulto+1 niño
    int numAdultos=0;
    int numNinos=0;
    int ninosEsperando=0;     //para la preferencia de los ninos

    public synchronized void EntraNino(int id) throws InterruptedException {
        cv.mete(cv.colaNino, id, 'N');
        ninosEsperando++;
        while(numAdultos==2 || numNinos==3 || (numAdultos==1 && numNinos==1)){
            wait();
        }
        ninosEsperando--;
        cv.saca(cv.colaNino, id);
        cv.mete(cv.colaPuente, id, 'N');
        numNinos++;
        System.out.println("Nino "+id+" entra");
    }

    public synchronized void SaleNino(int id) {
        cv.saca(cv.colaPuente, id);
        numNinos--;
        System.out.println("Nino "+id+" sale");
        notifyAll();
    }

    public synchronized void EntraAdulto(int id) throws InterruptedException {
        cv.mete(cv.colaAdulto, id, 'A');
        //espero si no cabe un adulto, o si hay un nino esperando que SI cabe (preferencia ninos)
        while(numAdultos==2 || (numAdultos==0 && numNinos>1) || (numAdultos==1 && numNinos>0)
                || (ninosEsperando>0 && !(numAdultos==2 || numNinos==3 || (numAdultos==1 && numNinos==1)))){
            wait();
        }
        cv.saca(cv.colaAdulto, id);
        cv.mete(cv.colaPuente, id, 'A');
        numAdultos++;
        System.out.println("Adulto "+id+" entra");
    }

    public synchronized void SaleAdulto(int id) {
        cv.saca(cv.colaPuente, id);
        numAdultos--;
        System.out.println("Adulto "+id+" sale");
        notifyAll();
    }
    
}
