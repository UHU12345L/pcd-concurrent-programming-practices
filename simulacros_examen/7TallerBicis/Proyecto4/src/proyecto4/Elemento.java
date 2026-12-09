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
        return id == otro.id;      
    }

    @Override
    public String toString() {
        return tipo + "" + id;
    }
}
