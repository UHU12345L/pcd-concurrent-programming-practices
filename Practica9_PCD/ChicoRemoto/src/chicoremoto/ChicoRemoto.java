package chicoremoto;

import itornos.ITornos;
import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.util.Random;

/**
 * Chico/a que accede andando a los tornos de forma remota, por RMI.
 * Hay que ejecutarlo mientras P9_PCD (el servidor) esta en marcha.
 *
 * @author Laura
 */
public class ChicoRemoto {

    public static void main(String[] args) throws NotBoundException, MalformedURLException, RemoteException, InterruptedException {
        Random r = new Random(System.nanoTime());
        int id = 100 + r.nextInt(900);   //numero desde el 100, para distinguirlo de los locales en el canvas

        //busco el objeto "tornos" en el registro del puerto 2026 (como en el ejemplo de clase)
        ITornos tornos = (ITornos) Naming.lookup("rmi://localhost:2026/tornos");

        System.out.println("Chico remoto " + id + " llega");
        int torno = tornos.entraSimple(id);   //se ejecuta en el servidor: si no hay torno libre, espera alli
        System.out.println("Chico remoto " + id + " pasa por el torno " + torno);
        Thread.sleep(r.nextInt(3000, 5001));   //entre 3 y 5 segundos, como los Normal
        tornos.saleSimple(id, torno);
        System.out.println("Chico remoto " + id + " ha pasado");
    }
}
