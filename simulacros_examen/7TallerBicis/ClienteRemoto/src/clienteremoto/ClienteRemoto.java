package clienteremoto;

import ITaller.ITaller;
import java.rmi.Naming;
import java.util.Random;

/**
 *
 * @author Laura
 */
public class ClienteRemoto {

    /**
     * @param args the command line arguments
     */
     public static void main(String[] args) throws Exception {
        Random r = new Random(System.currentTimeMillis());
        int id = 100 + r.nextInt(100);     //UNA vez: es la misma bici las dos veces (100-199)

        //busco el taller una vez y lo uso en las dos vueltas
        ITaller taller = (ITaller) Naming.lookup("rmi://localhost:2027/taller");

        for (int i = 0; i < 2; i++) {
            System.out.println("Electrica remota " + id + " llega");
            int puesto = taller.entraElectrica(id);     //se ejecuta en el servidor; el puesto vuelve por la red
            System.out.println("Electrica remota " + id + " entra en el puesto " + puesto);
            Thread.sleep(r.nextInt(3000, 5001));
            taller.saleElectrica(id, puesto);
            System.out.println("Electrica remota " + id + " se va");
            Thread.sleep(r.nextInt(2000, 4001));
        }
    }

}
