package ITunel;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 *
 * @author laura
 */
public interface ITunel extends Remote {     //extends Remote: se puede llamar desde otro programa

    void lavaCoche(int id) throws RemoteException, InterruptedException;

    void lavaFurgo(int id) throws RemoteException, InterruptedException;

    void salir(int id) throws RemoteException;

    void secaCoche(int id) throws RemoteException, InterruptedException;

    void secaFurgo(int id) throws RemoteException, InterruptedException;
    
}
