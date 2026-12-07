package proyecto4;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.util.ArrayList;

/**
 *
 * @author Laura
 */
public class MiCanvas extends Canvas {

    public ArrayList<Elemento> colaNormal = new ArrayList<>();
    public ArrayList<Elemento> colaElectrica = new ArrayList<>();
    private Elemento[] puesto = new Elemento[3];   //la bici de cada puesto; null = libre

    public MiCanvas(int ancho, int alto) {
        setSize(ancho, alto);
        setBackground(Color.white);
    }

    //colas
    public synchronized void mete(ArrayList<Elemento> lista, int id, char tipo) {
        lista.add(new Elemento(id, tipo));
        repaint();
    }

    public synchronized void saca(ArrayList<Elemento> lista, int id) {
        lista.remove(new Elemento(id, ' '));    //equals compara solo el id
        repaint();
    }

    //puestos
    public synchronized void ocupa(int p, int id, char tipo) {
        puesto[p] = new Elemento(id, tipo);
        repaint();
    }

    public synchronized void libera(int p) {
        puesto[p] = null;
        repaint();
    }

    @Override
    public void update(Graphics g) {
        paint(g);
    }

    @Override
    public synchronized void paint(Graphics g) {
        Image img = createImage(getWidth(), getHeight());   //imagen auxiliar (doble buffer)
        Graphics og = img.getGraphics();
        og.setColor(Color.white);
        og.fillRect(0, 0, getWidth(), getHeight());         //borro todo
        og.setColor(Color.black);
        og.drawString("Cola normales: " + colaNormal, 20, 40);
        og.drawString("Cola electricas: " + colaElectrica, 20, 70);
        String[] nombre = {"izquierdo", "central", "derecho"};
        for (int i = 0; i < 3; i++) {
            String texto = "libre";
            if (puesto[i] != null) {
                texto = puesto[i].toString();               //N3, E5...
            }
            og.drawString("Puesto " + i + " (" + nombre[i] + "): " + texto, 20, 110 + 30 * i);
        }
        g.drawImage(img, 0, 0, null);                       //paso la imagen a la pantalla
    }
}
