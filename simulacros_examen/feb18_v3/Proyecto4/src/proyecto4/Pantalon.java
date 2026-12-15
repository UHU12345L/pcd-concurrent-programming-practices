package proyecto4;

/**
 *
 * @author laura
 */
public class Pantalon implements Runnable{
    int id;
    Linea li;
    //2 maquinas corte q se conecta con 1 maquina cosido
    //camisa y pantalon indistintamente maquinas corte
    //al salir de corte van a cosido
    //si maquina cosido ocupada se quedan en maquina de corte hasta q cosido libre
    //pantalones prioridad en cosido cdo salen de cortado
    
    public Pantalon(int id, Linea li){
        this.id=id;
        this.li=li;
    }
    @Override
    public void run() {
        try {
            System.out.println("Pantalon "+id+" llega");
            li.EntraCorte(id, 'P');
            System.out.println("Pantalon "+id+" entra corte");
            Thread.sleep(2000);
            li.CoserPantalon(id);
            System.out.println("Pantalon "+id+" entra coser");
            Thread.sleep(3000);
            li.SaleCoser(id, 'P');
            System.out.println("Pantalon "+id+" se va");
        } catch (InterruptedException ex) {
        }
    }
    
}
