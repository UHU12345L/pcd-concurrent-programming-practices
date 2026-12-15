package IPiscina;

import java.rmi.Remote;
import java.rmi.RemoteException;

import java.rmi.RemoteException;

/**
 *
 * @author laura
 */
public interface IPiscina extends Remote{

    void EntraAdulto(int id) throws RemoteException, InterruptedException;

    boolean EntraNinyo(int id) throws RemoteException, InterruptedException;

    void SaleAdulto(int id) throws RemoteException;

    void SaleNinyo(int id)throws RemoteException;
    
}
