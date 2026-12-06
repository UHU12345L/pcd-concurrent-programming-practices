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
    public ArrayList<Elemento> individual=new ArrayList<>();
        public ArrayList<Elemento> grupo=new ArrayList<>();
    public ArrayList<Elemento> sala=new ArrayList<>();

    public MiCanvas(int ancho, int alto){
        setSize(ancho,alto);
        setBackground(Color.white);
    }
    
    public synchronized void mete(ArrayList<Elemento>lista, int id, char tipo){
        lista.add(new Elemento(id, tipo));
        repaint();
    }
    
    public synchronized void saca(ArrayList<Elemento>lista, int id){
        lista.remove(new Elemento(id, ' '));
        repaint();
    }
    
    @Override
    public void update(Graphics g){
        paint(g);
    }
    
    @Override
    public synchronized void paint(Graphics g){
        Image img=createImage(getWidth(), getHeight());
        Graphics og=img.getGraphics();
        og.setColor(Color.white);
        og.fillRect(0, 0, getWidth(), getHeight());
        og.setColor(Color.black);
        og.drawString("Individual: "+individual, 20, 40);
        og.drawString("Grupo: "+grupo, 20, 70);
        og.drawString("Sala (dentro): "+sala, 20, 100);
        g.drawImage(img, 0, 0, null);
    }
}
