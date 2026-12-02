package remoto;

import iremoto.IEjemplo;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 * Todo para q pueda ser invocado desde fuera, funcionar como clase remota
 * @author Laura
 */
public class Ejemplo extends UnicastRemoteObject implements IEjemplo{
    private int contador=0;
    public Ejemplo() throws RemoteException{
        super();
    }
    //sincronizacion obligatoria porq al ser remoto es concurrente
   //esto es lo q yo quiero q sea remoto, q cualquier otra maquina pueda incrementar
    @Override
    public synchronized int incrementa(String quien,int valor)throws RemoteException{
        contador=contador+valor;
        System.out.println(quien + " incrementa el contador y queda en "+contador+
                " desde el hilo "+Thread.currentThread().getName());
        return contador;
    }
}
