package ITaller;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 *
 * @author Laura
 */
public interface ITaller extends Remote{

    int entraElectrica(int id) throws RemoteException, InterruptedException;

    int entraNormal(int id) throws RemoteException, InterruptedException;

    void saleElectrica(int id, int puesto) throws RemoteException;

    void saleNormal(int id, int puesto) throws RemoteException;
    
}
