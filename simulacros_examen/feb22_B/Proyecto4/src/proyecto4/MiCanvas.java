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
    
     public ArrayList<Elemento> colaLava = new ArrayList<>();
    public ArrayList<Elemento> lavado = new ArrayList<>();      //los que estan en la zona de lavado
    public ArrayList<Elemento> secado = new ArrayList<>();      //los que estan en la zona de secado
   
    public MiCanvas(int ancho, int alto){
        setSize(ancho,alto);
        setBackground(Color.white);
    }
    
     public synchronized void mete(ArrayList<Elemento> lista, int id, char tipo) {
        lista.add(new Elemento(id, tipo));
        repaint();
    }

    public synchronized void saca(ArrayList<Elemento> lista, int id) {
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
        og.drawString("Cola lavado: "+colaLava, 20, 40);
        og.drawString("Lavado ("+lavado.size()+"/3): "+lavado, 20, 70);
        og.drawString("Secado ("+secado.size()+"/2): "+secado, 20, 100);
        
        g.drawImage(img, 0, 0, null);
    }
}
