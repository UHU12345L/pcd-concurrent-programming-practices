package proyecto1;

/**
 *
 * @author laura
 */
public class Piscina {
    //5 plazas
    //niños si hay hueco
    //niño ocupa 2 plazas (espera libres==2 y que adulto no esperando)
    //si no hay adulto en piscina se va con return

    int libres = 5;
    int adultoEsperando = 0;
    int adultoDentro = 0;

    public synchronized void EntraAdulto(int id) throws InterruptedException {
        adultoEsperando++;
        while (libres == 0) {
            wait();
        }
        adultoEsperando--;
        libres--;
        adultoDentro++;
        System.out.println("Adulto " + id + " entra, quedan " + libres + " plazas y hay " + adultoDentro + " adultos dentro");
    }

    public synchronized void SaleAdulto(int id) {
        libres++;
        adultoDentro--;
        System.out.println("Adulto " + id + " sale, quedan " + libres + " plazas y hay " + adultoDentro + " adultos dentro");
        notifyAll();
    }

    public synchronized boolean EntraNinyo(int id) throws InterruptedException {
        if (adultoDentro == 0) {
            System.out.println("Soy " +id+" Hay " + adultoDentro + " adultos dentro, me voy");
            return false;   //no hay adultos: se va sin entrar
        }
        
        while (libres < 2 || adultoEsperando > 0) {
            wait();
        }
        libres = libres - 2;
        System.out.println("Ninyo " + id + " entra, quedan " + libres + " plazas ");
        return true;    //ha entrado
    }

    public synchronized void SaleNinyo(int id) {
        libres = libres + 2;
        System.out.println("Ninyo " + id + " sale, quedan " + libres + " plazas ");
        notifyAll();
    }
}
