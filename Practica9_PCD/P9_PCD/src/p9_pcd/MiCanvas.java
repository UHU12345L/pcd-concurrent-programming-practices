package p9_pcd;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.util.ArrayList;

/**
 *
 * @author Laura
 */
public class MiCanvas extends Canvas{
    private ArrayList<Integer> colaSimple=new ArrayList<>();
    private ArrayList<Integer> colaCarro=new ArrayList<>();
    private int[]torno={-1,-1,-1};
    private char[] tipo=new char[3];
    
    public MiCanvas(){
        this.setSize(800,450);
        this.setBackground(Color.WHITE);
    }
    
    public synchronized void esperaSimple(int id){
        colaSimple.add(id);
        repaint();
    }
    
    public synchronized void entraSimple(int id, int t){
        colaSimple.remove((Integer)id);
        torno[t]=id;
        tipo[t]='S';
        repaint();
    }
    
    public synchronized void saleSimple(int id,int t){
        torno[t]=-1;
        repaint();
    }
    
    public synchronized void esperaCarro(int id){
        colaCarro.add(id);
        repaint();
    }
    
    public synchronized void entraCarro(int id, int t){
        colaCarro.remove((Integer)id);
        torno[1]=id;
        torno[t]=id;
        tipo[1]='C';
        tipo[t]='C';
        repaint();
    }
    
    public synchronized void saleCarro(int id,int t){
        torno[1]=-1;
        torno[t]=-1;
        repaint();
    }
    
    @Override
    public void update(Graphics g){
        paint(g);
    }
    
    @Override
    public synchronized void paint(Graphics g){
        Image img=createImage(getWidth(),getHeight());
        Graphics og=img.getGraphics();
        og.setColor(Color.white);
        og.fillRect(0,0,getWidth(),getHeight());
        og.setColor(Color.black);
        
        og.drawString("Cola simple "+colaSimple, 20, 40);
        og.drawString("Cola carro "+colaCarro, 20, 70);
        for(int i=0;i<3;i++){
            if(torno[i]==-1){
                og.drawString("Torno "+i+": libre", 20, 110+i*30);
            }else{
                og.drawString("Torno "+i+": "+tipo[i]+torno[i], 20, 110+i*30);
            }
        }
        g.drawImage(img,0,0,null);
    }
}
