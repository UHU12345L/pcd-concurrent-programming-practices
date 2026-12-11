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
    public ArrayList<Elemento> colaSocio=new ArrayList<>();
    public ArrayList<Elemento> colaNoSocio=new ArrayList<>();
    public ArrayList<Elemento> colaCine=new ArrayList<>();
    public ArrayList<Elemento> marchados = new ArrayList<>();   //no socios que se han ido sin entrada
    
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
    public void update (Graphics g){
        paint(g);
    }
    
    @Override
    public synchronized void paint(Graphics g){
        Image img=createImage(getWidth(), getHeight());
        Graphics og=img.getGraphics();
        og.setColor(Color.white);
        og.fillRect(0, 0, getWidth(), getHeight());
        
        og.setColor(Color.black);
        og.drawString("Cola socio "+colaSocio, 20, 40);
        og.drawString("Cola no socio "+colaNoSocio, 20, 70);
        og.drawString("Cola cine "+colaCine, 20, 100);
                og.drawString("Se han marchado: " + marchados, 20, 130);
        g.drawImage(img,0,0,null);
    }
}
