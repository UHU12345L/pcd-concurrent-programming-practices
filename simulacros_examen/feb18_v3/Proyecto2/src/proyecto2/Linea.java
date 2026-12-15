package proyecto2;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 *
 * @author laura
 */
public class Linea {
//2 maquinas corte q se conecta con 1 maquina cosido
    //camisa y pantalon indistintamente maquinas corte
    //al salir de corte van a cosido
    //si maquina cosido ocupada se quedan en maquina de corte hasta q cosido libre
    //pantalones prioridad en cosido cdo salen de cortado

    int corteLibre = 2;
    int cosidoLibre = 1;
    int pantalonEsperando = 0;
    int camisaEsperando = 0;   //camisas cortadas esperando para coser
    int corteEsperando = 0;    //prendas esperando una maquina de corte

    ReentrantLock lock = new ReentrantLock();
    Condition colaCorte = lock.newCondition();
    Condition colaCoserPantalon = lock.newCondition();
    Condition colaCoserCamisa = lock.newCondition();

    //despierta a quien pueda entrar segun como han quedado las maquinas
    //(no depende de quien sale, sino de quien esta esperando)
    private void despierta() {
        //si queda una de corte libre y alguien espera para cortar
        if (corteEsperando > 0 && corteLibre > 0) {
            colaCorte.signal();
        }
        //la de coser: primero los pantalones (prioridad)
        if (pantalonEsperando > 0 && cosidoLibre > 0) {
            colaCoserPantalon.signal();
        } else if (camisaEsperando > 0 && cosidoLibre > 0 && pantalonEsperando == 0) {
            colaCoserCamisa.signal();
        }
    }

    public void EntraCorte(int id, char tipo) throws InterruptedException {
        lock.lock();
        try {
            corteEsperando++;
            while (corteLibre == 0) {
                colaCorte.await();
            }
            corteEsperando--;
            corteLibre--;
            System.out.println(tipo + " " + id + " entra corte, quedan " + corteLibre + " maquinas de corte");
            despierta();
        } finally {
            lock.unlock();
        }
    }

    public void CoserPantalon(int id) throws InterruptedException {
        lock.lock();
        try {
            pantalonEsperando++;
            while (cosidoLibre == 0) {
                colaCoserPantalon.await();
            }
            pantalonEsperando--;
            cosidoLibre--;
            corteLibre++;   //suelta la maquina de corte
            System.out.println("Pantalon " + id + " entra coser, quedan " + cosidoLibre + " maquinas de coser");
            despierta();    //ha quedado libre una de corte
        } finally {
            lock.unlock();
        }
    }

    public void CoserCamisa(int id) throws InterruptedException {
        lock.lock();
        try {
            camisaEsperando++;
            while (cosidoLibre == 0 || pantalonEsperando > 0) {
                colaCoserCamisa.await();
            }
            camisaEsperando--;
            cosidoLibre--;
            corteLibre++;   //suelta la maquina de corte
            System.out.println("Camisa " + id + " entra coser, quedan " + cosidoLibre + " maquinas de coser");
            despierta();    //ha quedado libre una de corte
        } finally {
            lock.unlock();
        }
    }

    public void SaleCoser(int id, char tipo) {
        lock.lock();
        try {
            cosidoLibre++;
            System.out.println(tipo + " " + id + " sale coser");
            despierta();    //despierta a un pantalon si hay, si no a una camisa
        } finally {
            lock.unlock();
        }
    }

}
