package p9_pcd;

import java.io.IOException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Random;

/**
 * Contiene el main: crea la ventana, el canvas y los Tornos, publica los
 * Tornos por RMI para que ChicoRemoto pueda usarlos, lanza 20 hilos
 * (75% Normal, 25% Especial) cada 1-2 segundos y espera a que terminen.
 *
 * @author Laura
 */
public class Generador {

    public static void main(String[] args) throws IOException, InterruptedException {   //IOException incluye RemoteException
        int numHilos = 20;
        Ventana f = new Ventana();
        f.setSize(800, 450);
        f.setTitle("Practica 9 - Tornos del cartero real");
        MiCanvas cv = new MiCanvas();
        f.add(cv);   //meto el canvas en la ventana
        f.setVisible(true);

        Tornos t = new Tornos(cv);   //un solo objeto, compartido por los hilos locales y los remotos

        //RMI: igual que en el ejemplo de clase
        Registry reg = LocateRegistry.createRegistry(2026);   //tabla de objetos accesibles, en el puerto 2026
        reg.rebind("tornos", t);   //publico los Tornos con el nombre "tornos"
        System.out.println("Tornos publicados por RMI en el puerto 2026");

        Random r = new Random(System.currentTimeMillis());
        Thread[] hilos = new Thread[numHilos];

        for (int i = 0; i < numHilos; i++) {
            if (r.nextInt(100) < 75) {   //75% andando
                hilos[i] = new Normal(t, i);   //Normal hereda de Thread: ya es un hilo
            } else {
                hilos[i] = new Thread(new Especial(t, i));   //Especial es Runnable: va dentro de un Thread
            }
            hilos[i].start();
            Thread.sleep(r.nextInt(1000, 2001));   //entre 1 y 2 segundos hasta el siguiente
        }

        for (int i = 0; i < numHilos; i++) {
            hilos[i].join();
        }

        //no cierro enseguida: asi da tiempo a probar ChicoRemoto
        System.out.println("Todos los hilos locales han terminado. Pulsa intro para finalizar");
        System.in.read();   //espera a que se pulse intro (en la pestaña Output de NetBeans)
        System.exit(0);
    }
}
