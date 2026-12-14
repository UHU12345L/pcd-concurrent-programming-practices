package IPistas;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 *
 * @author laura
 */
public interface IPistas extends Remote{

    void EntraDoble(int id) throws InterruptedException, RemoteException;

    void EntraIndividual(int id) throws InterruptedException, RemoteException;

    void SaleDoble(int id) throws RemoteException;

    void SaleIndividual(int id) throws RemoteException;
    
}
