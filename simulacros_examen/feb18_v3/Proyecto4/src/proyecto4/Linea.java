package proyecto4;

/**
 *
 * @author laura
 */
public class Linea {
    MiCanvas cv;
    public Linea(MiCanvas cv) {
        this.cv=cv;
    }
//2 maquinas corte q se conecta con 1 maquina cosido
    //camisa y pantalon indistintamente maquinas corte
    //al salir de corte van a cosido
    //si maquina cosido ocupada se quedan en maquina de corte hasta q cosido libre
    //pantalones prioridad en cosido cdo salen de cortado
    
    int corteLibre=2;
    int cosidoLibre=1;
    int pantalonEsperando=0;
    
    
    public synchronized void EntraCorte(int id, char tipo) throws InterruptedException {
        cv.mete(cv.colaCorte, id, tipo);
        while(corteLibre==0){
            wait();
        }
        corteLibre --;
        System.out.println(tipo+ " "+id +" entra corte, quedan "+corteLibre+" maquinas de corte");
    }

     public synchronized void CoserPantalon(int id) throws InterruptedException {
         pantalonEsperando++;
         while(cosidoLibre==0){
             wait();
         }
         pantalonEsperando--;
         cv.saca(cv.colaCorte, id);
         cv.mete(cv.colaCoser, id, 'P');
         cosidoLibre--;
         corteLibre++;
         System.out.println("Pantalon "+ id +" entra coser, quedan "+cosidoLibre+" maquinas de coser");
         notifyAll(); 
    }
     
     public synchronized void CoserCamisa(int id) throws InterruptedException {
         while(cosidoLibre==0|| (pantalonEsperando>0 &&cosidoLibre>0)){
             wait();
         }
         cv.saca(cv.colaCorte, id);
         cv.mete(cv.colaCoser, id, 'C');
         cosidoLibre--;
         corteLibre++;
         System.out.println("Camisa "+ id +" entra coser, quedan "+cosidoLibre+" maquinas de coser");
         notifyAll(); 
    }

     public synchronized void SaleCoser(int id, char tipo) {
         cv.saca(cv.colaCoser, id);
         cv.mete(cv.colaFuera, id, tipo);
         cosidoLibre++;
         System.out.println(tipo+" " + id +" sale coser");
         notifyAll();
    }

    
}
