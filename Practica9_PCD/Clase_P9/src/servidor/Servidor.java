package servidor;

import remoto.Ejemplo;
import java.io.IOException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/**
 *
 * @author Laura
 */
public class Servidor {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws RemoteException, IOException {
        //el invocador pone un mensaje y el objeto pone otro
        //cliente y servidor solo comparten el interface
        
        Ejemplo ejem=new Ejemplo();
        Registry reg=LocateRegistry.createRegistry(2026); //tabla q recoge todos los objetos q son accesibles
        //el 2026 es el puerto de comunicaciones
        //tengo un objeto q representa a la tabla donde voy a tener lo q se puede acceder de forma remota
        reg.rebind("contadorr",ejem); //ejem es instancia del objeto remoto y le pongo un "nombre"
        
        int res=ejem.incrementa("laura desde main ", 3);
        System.out.println("Main: obtiene "+res);
        System.out.println("Pulsa intro para finalizar");
        System.in.read();
        System.exit(0);
    }
    
}
