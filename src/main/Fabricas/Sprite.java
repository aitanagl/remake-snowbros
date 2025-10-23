package Fabricas;

import java.awt.Image;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import java.awt.Graphics;

public class Sprite {
    protected String ruta;
    protected ImageIcon imagen;

    public Sprite(String path){
        ruta = path;
        imagen = new ImageIcon(ruta); // carga la imagen
    }

    /*public void dibujar(Graphics g, float x, float y) {
        g.drawImageIcon(imagen, (int)x, (int)y, null);
    }*/

    public String getRuta() {
        return ruta;
    }

    public ImageIcon getIcon() {
        return imagen;
    }

    public int getWidth() {
        return imagen.getIconWidth();
    }

    public int getHeight() {
        return imagen.getIconHeight();
    }
}