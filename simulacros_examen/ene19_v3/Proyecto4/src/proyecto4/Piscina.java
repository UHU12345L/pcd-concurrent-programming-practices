package proyecto4;

/**
 *
 * @author laura
 */
public class Piscina {
    MiCanvas cv;
    public Piscina(MiCanvas cv) {
        this.cv=cv;
    }
    //5 plazas
    //niños si hay hueco
    //niño ocupa 2 plazas (espera libres==2 y que adulto no esperando)
    //si no hay adulto en piscina se va con return

    int libres = 5;
    int adultoEsperando = 0;
    int adultoDentro = 0;

    public synchronized void EntraAdulto(int id) throws InterruptedException {
        cv.mete(cv.colaAdulto, id, 'A');
        adultoEsperando++;
        while (libres == 0) {
            wait();
        }
        adultoEsperando--;
        cv.saca(cv.colaAdulto, id);
        cv.mete(cv.colaPiscina,id,'A');
        libres--;
        adultoDentro++;
        System.out.println("Adulto " + id + " entra, quedan " + libres + " plazas y hay " + adultoDentro + " adultos dentro");
    }

    public synchronized void SaleAdulto(int id) {
        cv.saca(cv.colaPiscina, id);
        libres++;
        adultoDentro--;
        System.out.println("Adulto " + id + " sale, quedan " + libres + " plazas y hay " + adultoDentro + " adultos dentro");
        notifyAll();
    }

    public synchronized boolean EntraNinyo(int id) throws InterruptedException {
        cv.mete(cv.colaNinyo, id, 'N');
        if (adultoDentro == 0) {
            System.out.println("Soy " +id+" Hay " + adultoDentro + " adultos dentro, me voy");
            cv.saca(cv.colaNinyo, id);
            return false;   //no hay adultos: se va sin entrar
        }
        
        while (libres < 2 || adultoEsperando > 0) {
            wait();
        }
        cv.saca(cv.colaNinyo, id);
        cv.mete(cv.colaPiscina,id,'N');
        libres = libres - 2;
        System.out.println("Ninyo " + id + " entra, quedan " + libres + " plazas ");
        return true;    //ha entrado
    }

    public synchronized void SaleNinyo(int id) {
        cv.saca(cv.colaPiscina, id);
        libres = libres + 2;
        System.out.println("Ninyo " + id + " sale, quedan " + libres + " plazas ");
        notifyAll();
    }
}
