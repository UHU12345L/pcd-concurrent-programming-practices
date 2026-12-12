package proyecto2;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 *
 * @author laura
 */
public class Tunel {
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
    
    private ReentrantLock lock=new ReentrantLock();
    private Condition colaFurgo=lock.newCondition();
    private Condition colaCoche=lock.newCondition();
    
    private void despierta(){
        if(furgosEsperando!=0 && !(puestos == 0 || (puestoIzq==1 && puestoDer==1))){
            colaFurgo.signal();
        }
        if(cochesEsperando!=0 && !(puestos == 0)){
            colaCoche.signal();
        }
    }

    public int entraCoche(int id) throws InterruptedException {
        lock.lock();
        try{
        cochesEsperando++;  
        while (puestos == 0) {
            colaCoche.await();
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
        }finally{
            lock.unlock();
        }
    }

    public void saleCoche(int id, int puestoOcupado) {
         lock.lock();
        try{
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
        despierta();
        }finally{
            lock.unlock();
        }
    }

    public int entraFurgo(int id) throws InterruptedException {
         lock.lock();
        try{
    
        furgosEsperando++;
        
        while (puestos == 0 || (puestoIzq==1 && puestoDer==1)) {
            colaFurgo.await();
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
        }finally{
            lock.unlock();
        }
    }

    public void saleFurgo(int id, int puestoOcupado) {
         lock.lock();
        try{
    
        puestos++;
        furgosDentro--;
         if(puestoOcupado==0){
            puestoIzq=0;
        } else if(puestoOcupado==2){
            puestoDer=0;
        }
        puestoOcupado=5;
        System.out.println("Furgo " + id + " sale, quedan " + puestos + " puestos libres");
        despierta();
        }finally{
            lock.unlock();
        }
    }
}
