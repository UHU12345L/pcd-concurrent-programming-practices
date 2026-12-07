package proyecto4;

/**
 *
 * @author Laura
 */
public class Elemento {

    int id;
    char tipo;      //'N' normal, 'E' electrica

    public Elemento(int id, char tipo) {
        this.id = id;
        this.tipo = tipo;
    }

    @Override
    public boolean equals(Object o) {
        Elemento otro = (Elemento) o;
        return id == otro.id;       //dos elementos son iguales si tienen el mismo id (para el remove)
    }

    @Override
    public String toString() {
        return tipo + "" + id;      //asi se ve N3, E5... al imprimir
    }
}
