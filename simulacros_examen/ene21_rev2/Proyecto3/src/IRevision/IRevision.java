package IRevision;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 *
 * @author laura
 */
public interface IRevision extends Remote{

    int EntraPracticas(int id) throws InterruptedException, RemoteException;

    int EntraTeoria(int id) throws InterruptedException, RemoteException;

    void SalePracticas(int id, int profe) throws RemoteException;

    void SaleTeoria(int id, int profe)throws RemoteException;
    
}
