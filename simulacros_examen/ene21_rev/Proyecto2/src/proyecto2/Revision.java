package proyecto2;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 *
 * @author laura
 */
public class Revision {
    //3 libres
    //los 3 revisan teoria y practicas
    //dos revisan practicas a la vez
    //estudiantes practicas prioridad si pueden entrar
    
    //repasar: quitar synchronized, notifyAll a despierta, await
    
    ReentrantLock lock=new ReentrantLock();
    Condition colaPracticas=lock.newCondition();
    Condition colaTeoria=lock.newCondition();
    
    public void despierta(){
        if(!(libres==0 ||practicasDentro==2)){
            colaPracticas.signal();
        }
        if(!(libres==0 ||(practicasEsperando>0 && (practicasDentro<2) &&libres>0))){
            colaTeoria.signal();
        }
    }
    private int libres=3;
    private int practicasDentro=0;
    private int practicasEsperando=0;
    
    public void EntraPracticas(int id) throws InterruptedException {
        lock.lock();
        try{
        practicasEsperando++;
        while(libres==0 ||practicasDentro==2){
            colaPracticas.await();
        }
        practicasEsperando--;
        libres--;
        practicasDentro++;
        System.out.println("Alumno revisa practicas "+id+" dentro, hay "+practicasDentro+"/2 revisando practicas");
        }finally{
            lock.unlock();
        }
    }
    
    public void SalePracticas(int id) {
        lock.lock();
        try{
        libres++;
        practicasDentro--;
        System.out.println("Alumno revisa practicas "+id+" se va, hay "+practicasDentro+"/2 revisando practicas");
        despierta();
        }finally{
            lock.unlock();
        }
    }

    public void EntraTeoria(int id) throws InterruptedException {
        lock.lock();
        try{
        while(libres==0 ||(practicasEsperando>0 && (practicasDentro<2) &&libres>0)){
            colaTeoria.await();
        }
        libres--;
        System.out.println("Alumno revisa teoria "+id+" dentro");
        }finally{
            lock.unlock();
        }
    }

    public void SaleTeoria(int id) {
        lock.lock();
        try{
        libres++;
        System.out.println("Alumno revisa teoria "+id+" se va");
        despierta();
        }finally{
            lock.unlock();
        }
    }
}
