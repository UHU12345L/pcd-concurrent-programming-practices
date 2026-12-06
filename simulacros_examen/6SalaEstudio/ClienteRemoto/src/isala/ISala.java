package isala;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Interfaz remota: los metodos de la Sala que se pueden llamar desde otro programa.
 * Este archivo va IGUAL (mismo package isala) en Proyecto3 y en ClienteRemoto.
 *
 * @author Laura
 */
public interface ISala extends Remote {

    void entraIndividual(int id) throws RemoteException, InterruptedException;

    void saleIndividual(int id) throws RemoteException;

    void entraGrupo(int id) throws RemoteException, InterruptedException;

    void saleGrupo(int id) throws RemoteException;
}
