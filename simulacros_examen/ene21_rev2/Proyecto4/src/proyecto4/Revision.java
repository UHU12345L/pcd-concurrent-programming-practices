package proyecto4;

/**
 *
 * @author laura
 */
public class Revision {
    MiCanvas cv;
    public Revision(MiCanvas cv) {
        this.cv=cv;
    }
    //3 profesores
    //solo 2 revisan practicas

    //alumno teoria puede ir con profeTodo1, profeTodo2, profeTeoria
    //alumno practicas puede ir con profeTodo1, profeTodo2
    int profeTodo1 = 0; //0 es libre, es el 0
    int profeTodo2 = 0; //es el 1
    int profeTeoria = 0; //es el 2

    public synchronized int EntraPracticas(int id) throws InterruptedException {
        cv.mete(cv.colaPracticas, id, 'P');
        while (profeTodo1 == 1 && profeTodo2 == 1) {
            wait();
        }
        cv.saca(cv.colaPracticas,id);
        cv.mete(cv.colaDentro, id, 'P');
        int profe = 0;
        if (profeTodo1 == 0) {
            profeTodo1 = 1;
            profe = 0;
        } else if (profeTodo2 == 0) {
            profeTodo2 = 1;
            profe = 1;
        }
        return profe;
    }

    public synchronized void SalePracticas(int id, int profe) {
        cv.saca(cv.colaDentro,id);
        if (profe == 0) {
            profeTodo1 = 0;
        } else if (profe == 1) {
            profeTodo2 = 0;
        }
        notifyAll();
    }

    public synchronized int EntraTeoria(int id) throws InterruptedException {
        cv.mete(cv.colaTeoria, id, 'T');
        while (profeTodo1 == 1 && profeTodo2 == 1 && profeTeoria == 1) {
            wait();
        }
        cv.saca(cv.colaTeoria,id);
        cv.mete(cv.colaDentro, id, 'T');
        int profe = 0;
        if (profeTeoria == 0) {
            profeTeoria = 1;
            profe = 2;
        } else if (profeTodo1 == 0) {
            profeTodo1 = 1;
            profe = 0;
        } else {
            profeTodo2 = 1;
            profe = 1;
        }
        return profe;
    }

    public synchronized void SaleTeoria(int id, int profe) {
        cv.saca(cv.colaDentro,id);
        if (profe == 0) {
            profeTodo1 = 0;
        } else if (profe == 1) {
            profeTodo2 = 0;
        } else if (profe == 2) {
            profeTeoria = 0;
        }
        notifyAll();
    }
}
