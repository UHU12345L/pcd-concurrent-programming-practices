package proyecto4;

/**
 *
 * @author Laura
 */
public class Elemento {

    int id;
    char tipo;      //'C' coche, 'F' furgo

    public Elemento(int id, char tipo) {
        this.id = id;
        this.tipo = tipo;
    }

    @Override
    public boolean equals(Object o) {
        Elemento otro = (Elemento) o;
        return id == otro.id;       //dos elementos son iguales si tienen el mismo id
    }

    @Override
    public String toString() {
        return tipo + "" + id;      //asi se ve C3, F5... al imprimir la lista
    }
}
