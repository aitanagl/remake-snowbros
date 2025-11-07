package EntidadesJuego.Personaje.Enemigo;

import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.Sprite;
import Juego.EntidadJuego;
import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;


public class RanaDeFuego extends Enemigo {
    protected Sprite spriteActual;

    public RanaDeFuego(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearRanaDeFuego();
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        resistencia = 1;
        posX-=ancho/2;
        posY-=alto/2;
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
         
    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoRanaDeFuego(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }

//Metodos
    public void colisionarConEnemigo(Enemigo otroEnemigo) {

    }

    public void colisionarConProyectil(Proyectil proyectil) {

    }

    public void convertirEnBola() {}

}