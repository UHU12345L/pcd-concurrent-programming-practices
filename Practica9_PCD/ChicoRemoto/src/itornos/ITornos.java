package itornos;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 *
 * @author Laura
 */
public interface ITornos extends Remote{
    int entraSimple(int id)throws RemoteException,InterruptedException;
    
    void saleSimple(int id, int torno)throws RemoteException;
}
