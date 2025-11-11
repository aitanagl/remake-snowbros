package EntidadesJuego.Estructura;

import java.awt.Rectangle;

import EntidadesJuego.Personaje.Jugador;
import Juego.EntidadJuego;

public class Plataforma extends Estructura {
    protected int largoReal;

    public Plataforma(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataforma();
        
        ancho = spriteActual.getWidth();
        alto = spriteActual.getHeight();
        
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        solido = true;
        isSolido=true;
    }

    @Override
    public void actualizar() {
    }

    public void aplicarEfecto(Jugador j) {
        j.setPosY(posY - j.getAlto());
        j.actualizarHitbox();  //Actualizar hitbox después de cambiar posición
        j.notificarObserverGrafico();
        soportaEntidades = true;
    }

    public void setLargoReal(int largo) {
        largoReal = largo;
        //System.out.println("largo real!: " + getLargoReal());
    }

    public float getLargoReal() {
        float resultado = (largoReal*(getSpriteActual().getWidth()));
        return resultado;
    }

    @Override
    public void colisionarCon(EntidadJuego e) {
        e.colisionarCon(this);
    }
}