package proyecto3;

import IRevision.IRevision;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 *
 * @author laura
 */
public class Revision extends UnicastRemoteObject implements IRevision{
    //3 profesores
    //solo 2 revisan practicas

    //alumno teoria puede ir con profeTodo1, profeTodo2, profeTeoria
    //alumno practicas puede ir con profeTodo1, profeTodo2
    int profeTodo1 = 0; //0 es libre, es el 0
    int profeTodo2 = 0; //es el 1
    int profeTeoria = 0; //es el 2

    public Revision() throws RemoteException{
        super();
    }
    @Override
    public synchronized int EntraPracticas(int id) throws InterruptedException {
        while (profeTodo1 == 1 && profeTodo2 == 1) {
            wait();
        }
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

    @Override
    public synchronized void SalePracticas(int id, int profe) {
        if (profe == 0) {
            profeTodo1 = 0;
        } else if (profe == 1) {
            profeTodo2 = 0;
        }
        notifyAll();
    }

    @Override
    public synchronized int EntraTeoria(int id) throws InterruptedException {
        while (profeTodo1 == 1 && profeTodo2 == 1 && profeTeoria == 1) {
            wait();
        }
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

    @Override
    public synchronized void SaleTeoria(int id, int profe) {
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
