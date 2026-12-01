package proyecto4;

public class Tunel {

    private boolean prelavadoLibre = true;   //en cada zona cabe un vehiculo
    private boolean lavadoLibre = true;
    private boolean secadoLibre = true;
    private boolean furgoEnSecado = false;   //para la restriccion del Proyecto 1
    private MiCanvas cv;
    
    public Tunel(MiCanvas cv){
        this.cv=cv;
    }

    //paso 1: entrar en Prelavado
    public synchronized void entraPrelavado(int id, char tipo) throws InterruptedException {
        cv.mete(cv.cola,id,tipo);
        while (!prelavadoLibre) {
            wait();
        }
        prelavadoLibre = false;
        cv.saca(cv.cola,id);
        cv.mete(cv.prelavado, id, tipo);
        System.out.println(tipo + "" + id + " entra en PRELAVADO");
    }

    //paso 2: de Prelavado a Lavado
    public synchronized void pasaLavado(int id, char tipo) throws InterruptedException {
        //espero si Lavado esta ocupado, o si soy furgo y hay una furgo en Secado
        while (!lavadoLibre || (tipo == 'F' && furgoEnSecado)) {
            wait();                          //mientras espero, sigo ocupando Prelavado
        }
        lavadoLibre = false;                 //cojo Lavado...
        prelavadoLibre = true;               //...y en ese momento suelto Prelavado
        cv.saca(cv.prelavado, id);
        cv.mete(cv.lavado, id, tipo);
        System.out.println(tipo + "" + id + " pasa a LAVADO");
        notifyAll();                         //he dejado libre Prelavado
    }

    //paso 3: de Lavado a Secado
    public synchronized void pasaSecado(int id, char tipo) throws InterruptedException {
        while (!secadoLibre) {
            wait();
        }
        secadoLibre = false;
        lavadoLibre = true;
        if (tipo == 'F') {
            furgoEnSecado = true;            //ahora ninguna otra furgo puede entrar en Lavado
        }
        cv.saca(cv.lavado, id);
        cv.mete(cv.secado, id, tipo);
        System.out.println(tipo + "" + id + " pasa a SECADO");
        notifyAll();                         //he dejado libre Lavado
    }

    //paso 4: salir de Secado
    public synchronized void sale(int id, char tipo) {
        secadoLibre = true;
        if (tipo == 'F') {
            furgoEnSecado = false;
        }
        cv.saca(cv.secado, id);
        System.out.println(tipo + "" + id + " sale del tunel");
        notifyAll();
    }
}
