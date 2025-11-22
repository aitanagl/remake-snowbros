package Observers;

import java.awt.AlphaComposite;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;

import Juego.EntidadJuego;
import Fabricas.Sprite;

public class Silueta extends ObserverGrafico {
    
    private static final long serialVersionUID = 1L;
    private float alpha = 1f; // opacidad 1 = visible, 0 = invisible

    public Silueta(EntidadJuego entidadObservada) {
        super(entidadObservada);
        actualizar();
    }

    @Override
    public void actualizar() {
        if (entidadObservada != null) {
			setAlpha(entidadObservada.getOpacidadSilueta());
            setBounds(
                (int) entidadObservada.getPosX(),
                (int) entidadObservada.getPosY(),
                (int) entidadObservada.getAncho(),
                (int) entidadObservada.getAlto()
            );
            repaint();
        }
    }

    public void setAlpha(float valor) {
        if (valor < 0f) valor = 0f;
        if (valor > 1f) valor = 1f;
        alpha = valor;
        repaint();
    }

    public float getAlpha() {
        return alpha;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (entidadObservada != null && entidadObservada.getSpriteActual() != null) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));

            Sprite sprite = entidadObservada.getSpriteActual();
            Image img = sprite.getIcon().getImage();

            g2d.drawImage(img, 0, 0, getWidth(), getHeight(), null);

            g2d.dispose();
        }

        //comentar/descomentar como ON/OFF para ver las hitbox dibujadas
        if(entidadObservada.isActivo())
            dibujarHitbox(g);
    }

    private void dibujarHitbox(Graphics g) {
        g.setColor(java.awt.Color.RED);
        g.drawRect(0, 0, getWidth() - 1, getHeight() - 1);
    }
}
