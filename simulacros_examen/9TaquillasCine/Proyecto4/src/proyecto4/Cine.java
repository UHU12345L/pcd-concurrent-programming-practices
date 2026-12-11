package proyecto4;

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

    MiCanvas cv;
    public Cine(MiCanvas cv){
        this.cv=cv;
    }
    
    public synchronized void entraSocio(int id) throws InterruptedException {
        cv.mete(cv.colaSocio, id, 'S');
        esperandoSocio++;
        while (libres == 0) {          //el socio tiene prioridad: solo espera si no hay taquilla
            wait();
        }
        cv.saca(cv.colaSocio, id);
        cv.mete(cv.colaCine, id, 'S');
        esperandoSocio--;
        libres--;
        dentroSocio++;
        System.out.println("Socio " + id + " entra, quedan " + libres + " taquillas");
    }

    public synchronized void saleSocio(int id) {
        cv.saca(cv.colaCine, id);
        libres++;
        dentroSocio--;
        System.out.println("Socio " + id + " sale");
        notifyAll();
    }

    //devuelve true si consigue taquilla, false si se marcha
    public synchronized boolean entraNoSocio(int id) throws InterruptedException {
        cv.mete(cv.colaNoSocio, id, 'N');
        int intentos = 0;              //LOCAL: cada no socio cuenta sus propios despertares
        //espero si no puedo entrar Y aun me quedan intentos
        while ((libres == 0 || dentroNoSocio == 2 || (esperandoSocio > 0 && libres > 0)) && intentos < 3) {
            wait();
            intentos++;                //me han despertado una vez mas
        }
        //he salido del while: o puedo entrar, o se me han acabado los intentos
        if (libres == 0 || dentroNoSocio == 2 || (esperandoSocio > 0 && libres > 0)) {
            marchados++;
            cv.saca(cv.colaNoSocio, id);           //ya no esta esperando: lo quito de la cola
            cv.mete(cv.marchados, id, 'N');        //y lo apunto en los que se han ido
            System.out.println("No socio " + id + " se marcha sin entrada");
            return false;
        }
        cv.saca(cv.colaNoSocio, id);
        cv.mete(cv.colaCine, id, 'N');
        libres--;
        dentroNoSocio++;
        System.out.println("No socio " + id + " entra, quedan " + libres + " taquillas");
        return true;
    }

    public synchronized void saleNoSocio(int id) {
        cv.saca(cv.colaCine, id);
        libres++;
        dentroNoSocio--;
        System.out.println("No socio " + id + " sale");
        notifyAll();
    }
}