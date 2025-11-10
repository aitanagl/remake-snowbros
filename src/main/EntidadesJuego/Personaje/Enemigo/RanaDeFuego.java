package EntidadesJuego.Personaje.Enemigo;

import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.Sprite;
import Juego.EntidadJuego;
import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;


public class RanaDeFuego extends Enemigo {

    public RanaDeFuego(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearRanaDeFuego();
        ancho=spriteActual.getWidth();
        alto=spriteActual.getHeight();
        posX-=ancho/2;
        posY-=alto/2;
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        resistencia=1;
    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoRanaDeFuego(direccionActual, claveSkinActual);
        setSpriteActual(nuevosprite);
    }
    
    public void dropearPocion() {
        powerUpManager.dropPocion(posX, posY);
    }

//Metodos

    public void colisionarCon(EntidadJuego ent) {
        if(ent!=this)
            ent.colisionarCon(this);
    }

    public void colisionarConEnemigo(Enemigo otroEnemigo) {

    }

    public void colisionarConProyectil(Proyectil proyectil) {

    }

    public void convertirEnBola() {}

}