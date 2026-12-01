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

    public ArrayList<Elemento> colaCoches = new ArrayList<>();
    public ArrayList<Elemento> colaFurgos = new ArrayList<>();
    public ArrayList<Elemento> tunel = new ArrayList<>();

    public MiCanvas(int ancho, int alto) {
        setSize(ancho, alto);
        setBackground(Color.white);
    }

    public synchronized void mete(ArrayList<Elemento> lista, int id, char tipo) {
        lista.add(new Elemento(id, tipo));
        repaint();
    }

    public synchronized void saca(ArrayList<Elemento> lista, int id) {
        lista.remove(new Elemento(id, ' '));    //equals compara solo el id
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
        og.drawString("Cola coches: " + colaCoches, 20, 40);
        og.drawString("Cola furgos: " + colaFurgos, 20, 70);
        og.drawString("Tunel (" + tunel.size() + "/3): " + tunel, 20, 100);
        g.drawImage(img, 0, 0, null);                       //paso la imagen a la pantalla
    }
}
