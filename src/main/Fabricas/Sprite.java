package Fabricas;

import java.net.URL;
import javax.swing.ImageIcon;

public class Sprite {
    protected String ruta;
    protected ImageIcon imagen;

    public Sprite(String path){
        ruta = path;
        
        URL url = getClass().getClassLoader().getResource(path);

        if (url != null) {
            imagen = new ImageIcon(url);
        } else {
            System.out.println("⚠ No se encontró la imagen: " + path);
            imagen = new ImageIcon(); // crea un icono vacío para evitar nulls
        }
        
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