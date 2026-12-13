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
public class MiCanvas extends Canvas{
    int ancho;
    int alto;
    ArrayList<Elemento> colaTeoria=new ArrayList();
    ArrayList<Elemento> colaPracticas=new ArrayList();
    ArrayList<Elemento> colaDentro=new ArrayList();
    
    public MiCanvas(int ancho, int alto){
        setSize(ancho,alto);
        setBackground(Color.white);
    }
    
    public synchronized void mete(ArrayList<Elemento> lista, int id, char tipo){
        lista.add(new Elemento(id, tipo));
        repaint();
    }
    
    public synchronized void saca(ArrayList<Elemento> lista, int id){
        lista.remove(new Elemento(id, ' '));
        repaint();
    }
    
    @Override
    public void paint(Graphics g){
        repaint(g);
    }

    private synchronized void repaint(Graphics g) {
        Image img=createImage(getWidth(), getHeight());
        Graphics og=img.getGraphics();
        
        og.setColor(Color.white);
        og.fillRect(0, 0, getWidth(), getHeight());
        
        og.setColor(Color.black);
        og.drawString("Cola teoria "+colaTeoria, 20, 40);
        og.drawString("Cola practicas "+colaPracticas, 20, 70);
        og.drawString("Cola dentro "+colaDentro, 20, 100);
        g.drawImage(img, 0, 0, null);
    }
}
