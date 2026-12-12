package proyecto3;

import ITunel.ITunel;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 *
 * @author laura
 */
public class Tunel extends UnicastRemoteObject implements ITunel {
    //tres tuneles
    //furgos usan dos laterales, prioridad en derecha
    //turismos usan los 3, prioridad izquierda
    //coche Thread 1-3s
    //furgo runnable, 1-3s
    //lanzar 10 vehiculos a intervalos 1-2s
    
  
    int puestos = 3;          //puestos libres
    int puestoIzq=0; //0 es que esta libre
    int puestoCen=0;
    int puestoDer=0;
    int cochesDentro = 0;     
    int furgosDentro = 0;     
    int cochesEsperando = 0;  
    int furgosEsperando = 0;  
    
    public Tunel () throws RemoteException {
        super();
    }

    @Override
    public synchronized int entraCoche(int id) throws InterruptedException {
        cochesEsperando++;  
        while (puestos == 0) {
            wait();
        }
        cochesEsperando--; 
        int puestoOcupado=5;
        if(puestoIzq==0){
            puestoIzq=1;
            puestoOcupado=0;
        } else if(puestoCen==0){
            puestoCen=1;
            puestoOcupado=1;
        } else if(puestoDer==0){
            puestoDer=1;
            puestoOcupado=2;
        }
        puestos--;
        cochesDentro++;
        
        System.out.println("Coche " + id + " entra, quedan " + puestos + " puestos libres");
        return puestoOcupado;
    }

    @Override
    public synchronized void saleCoche(int id, int puestoOcupado) {
        puestos++;
        cochesDentro--;
        if(puestoOcupado==0){
            puestoIzq=0;
        } else if(puestoOcupado==1){
            puestoCen=0;
        } else if(puestoOcupado==2){
            puestoDer=0;
        }
        puestoOcupado=5;
        System.out.println("Coche " + id + " sale, quedan " + puestos + " puestos libres");
        notifyAll();
    }

    @Override
    public synchronized int entraFurgo(int id) throws InterruptedException {
        furgosEsperando++;
        
        while (puestos == 0 || (puestoIzq==1 && puestoDer==1)) {
            wait();
        }
        int puestoOcupado=5;
         if(puestoDer==0){
            puestoDer=1;
            puestoOcupado=2;
        } else if(puestoIzq==0){
            puestoIzq=1;
            puestoOcupado=0;
        }
         
        furgosEsperando--;
        puestos--;
        furgosDentro++;
        System.out.println("Furgo " + id + " entra, quedan " + puestos + " puestos libres");
        return puestoOcupado;
    }

    @Override
    public synchronized void saleFurgo(int id, int puestoOcupado) {
        puestos++;
        furgosDentro--;
         if(puestoOcupado==0){
            puestoIzq=0;
        } else if(puestoOcupado==2){
            puestoDer=0;
        }
        puestoOcupado=5;
        System.out.println("Furgo " + id + " sale, quedan " + puestos + " puestos libres");
        notifyAll();
    }
}
