package proyecto1;

/**
 *
 * @author laura
 */
public class Cine {
    //3 taquillas, max 2 no socios a la vez, prioridad socios
    //no socios: si los despiertan 3 veces y siguen sin poder entrar, se marchan

    int libres = 3;
    int dentroSocio = 0;
    int dentroNoSocio = 0;
    int esperandoSocio = 0;
    int marchados = 0;                 //no socios que se han ido sin entrada

    public synchronized void entraSocio(int id) throws InterruptedException {
        esperandoSocio++;
        while (libres == 0) {          //el socio tiene prioridad: solo espera si no hay taquilla
            wait();
        }
        esperandoSocio--;
        libres--;
        dentroSocio++;
        System.out.println("Socio " + id + " entra, quedan " + libres + " taquillas");
    }

    public synchronized void saleSocio(int id) {
        libres++;
        dentroSocio--;
        System.out.println("Socio " + id + " sale");
        notifyAll();
    }

    //devuelve true si consigue taquilla, false si se marcha
    public synchronized boolean entraNoSocio(int id) throws InterruptedException {
        int intentos = 0;              //LOCAL: cada no socio cuenta sus propios despertares
        //espero si no puedo entrar Y aun me quedan intentos
        while ((libres == 0 || dentroNoSocio == 2 || (esperandoSocio > 0 && libres > 0)) && intentos < 3) {
            wait();
            intentos++;                //me han despertado una vez mas
        }
        //he salido del while: o puedo entrar, o se me han acabado los intentos
        if (libres == 0 || dentroNoSocio == 2 || (esperandoSocio > 0 && libres > 0)) {
            marchados++;
            System.out.println("No socio " + id + " se marcha sin entrada");
            return false;
        }
        libres--;
        dentroNoSocio++;
        System.out.println("No socio " + id + " entra, quedan " + libres + " taquillas");
        return true;
    }

    public synchronized void saleNoSocio(int id) {
        libres++;
        dentroNoSocio--;
        System.out.println("No socio " + id + " sale");
        notifyAll();
    }
}