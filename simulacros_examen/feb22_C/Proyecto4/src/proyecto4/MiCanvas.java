package proyecto4;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.util.ArrayList;

/**
 *
 * @author laura
 */
public class MiCanvas extends Canvas {

    public ArrayList<Elemento> colaCoche = new ArrayList<>();
    public ArrayList<Elemento> colaFurgo = new ArrayList<>();
        private Elemento[] tunel = new Elemento[3];   

    public synchronized void ocupa(int t, int id, char tipo) {
        tunel[t] = new Elemento(id, tipo);
        repaint();
    }

    public synchronized void libera(int t) {
        tunel[t] = null;
        repaint();
    }

    public MiCanvas(int ancho, int alto) {
        setSize(ancho, alto);
        setBackground(Color.white);
    }

    public synchronized void mete(ArrayList lista, int id, char tipo) {
        lista.add(new Elemento(id, tipo));
        repaint();
    }

    public synchronized void saca(ArrayList lista, int id) {
        lista.remove(new Elemento(id, ' '));
        repaint();
    }

    @Override
    public void update(Graphics g) {
        paint(g);
    }

    @Override
    public synchronized void paint(Graphics g) {
        Image img=createImage(getWidth(), getHeight());
        Graphics og=img.getGraphics();
        og.setColor(Color.white);
        og.fillRect(0, 0, getWidth(), getHeight());
        
        og.setColor(Color.black);
        og.drawString("Cola coche "+colaCoche, 20, 40);
        og.drawString("Cola furgo "+colaFurgo, 20, 70);
        String[] nombre = {"izquierdo", "central", "derecho"};
        for (int i = 0; i < 3; i++) {
            String texto = "libre";
            if (tunel[i] != null) {
                texto = tunel[i].toString();
            }
            og.drawString("Tunel " + nombre[i] + ": " + texto, 20, 110 + 30 * i);
        }
        g.drawImage(img, 0, 0, null);
    }
}
