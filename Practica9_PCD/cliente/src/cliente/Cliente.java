package cliente;

import iremoto.IEjemplo;
import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;

/**
 *
 * @author Laura
 */
public class Cliente {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws NotBoundException, MalformedURLException, RemoteException {
        // TODO code application logic here
        
        //poner jdk8 para que me encuentre lo que voy a usar
        IEjemplo contador_remoto=(IEjemplo) Naming.lookup("rmi://localhost:2026/contadorr");
        int res=contador_remoto.incrementa("cliente laura", 5);
        System.out.println("El contador ha quedado en "+res);
    }
    
}
