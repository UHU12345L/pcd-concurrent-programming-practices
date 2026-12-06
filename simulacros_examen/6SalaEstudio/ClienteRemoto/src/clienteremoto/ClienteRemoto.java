package clienteremoto;

import isala.ISala;
import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.util.Random;

/**
 * Estudiante individual remoto: usa la Sala del servidor (Proyecto3) por RMI.
 * Hay que ejecutarlo mientras el Proyecto3 esta en marcha.
 *
 * @author Laura
 */
public class ClienteRemoto {

    public static void main(String[] args) throws NotBoundException, MalformedURLException, RemoteException, InterruptedException {
        Random r = new Random(System.nanoTime());
        int id = 100;   //identificador que pide el enunciado

        //busco el objeto "sala" en el registro del puerto 2026 del servidor
        //solo conozco la interfaz ISala, nunca la clase Sala
        ISala sala = (ISala) Naming.lookup("rmi://localhost:2026/sala");

        for (int vez = 0; vez < 3; vez++) {
            System.out.println("Individual remoto " + id + " llega");
            sala.entraIndividual(id);           //se ejecuta en el servidor: si no puede entrar, espera alli
            System.out.println("Individual remoto " + id + " esta dentro");
            Thread.sleep(r.nextInt(1000, 3001));    //estudia entre 1 y 3 s
            sala.saleIndividual(id);
            System.out.println("Individual remoto " + id + " sale");
            Thread.sleep(r.nextInt(2000, 3001));    //espera entre 2 y 3 s antes de volver
        }
        System.out.println("Individual remoto " + id + " ha terminado");
    }
}
