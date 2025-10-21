package Fabricas;

import java.awt.Image;
import javax.swing.ImageIcon;
import java.awt.Graphics;

public class Sprite {
    protected String ruta;
    protected Image imagen;

    public Sprite(String path){
        ruta = path;
        imagen = new ImageIcon(ruta).getImage(); // carga la imagen
    }

    public void dibujar(Graphics g, float x, float y) {
        g.drawImage(imagen, (int)x, (int)y, null);
    }

    public String getRuta() {
        return ruta;
    }
}