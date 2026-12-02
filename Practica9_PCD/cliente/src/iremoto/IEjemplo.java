package iremoto;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 *
 * @author Laura
 */
public interface IEjemplo extends Remote{
    //DANDOLE A EJEMPLO, new interface, poner siempre InomClase
    //sincronizacion obligatoria porq al ser remoto es concurrente
    //esto es lo q yo quiero q sea remoto, q cualquier otra maquina pueda incrementar
    //poner el jdk8 en fuente pero libreria sigo con el mismo para q e coja remote
    
    //muy importante separar en paquetes el interface, el servidor y el remoto
    //copiar el interfaz en otro proyecto cliente
    int incrementa(String quien, int valor)throws RemoteException;
    
}
