package ITunel;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ITunel extends Remote {        //extends Remote: se puede llamar desde otro programa

    int entraCoche(int id) throws RemoteException, InterruptedException;

    int entraFurgo(int id) throws RemoteException, InterruptedException;

    void saleCoche(int id, int puestoOcupado) throws RemoteException;

    void saleFurgo(int id, int puestoOcupado) throws RemoteException;
}
