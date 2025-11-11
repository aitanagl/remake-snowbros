package EntidadesJuego.Personaje.Enemigo;

import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.Sprite;
import Juego.EntidadJuego;
import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;
 

public class Fantasma extends Enemigo {
    protected Sprite spriteActual;

    public Fantasma(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearFantasma();
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        posX-=ancho/2;
        posY-=alto/2;
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
         
    }
    
    @Override
    public Sprite getSpriteActual() {
        return spriteActual;
    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoFantasma(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }

//Metodos

    public void convertirEnBola() {}

    @Override
    public void colisionarCon(EntidadJuego j) {
        j.colisionarCon(this);
    }

    @Override
    public void colisionarCon(Proyectil proyectil) {
    }
}