package EntidadesJuego.Estructura;

import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.BolaDeNieve;
import Juego.EntidadJuego;

public class Trampa extends Estructura {

    public Trampa(float[] posiciones) {
        super(posiciones);
        claveSkinActual = ClaveSkinEntidad.TRAMPA;
        spriteActual = fabricasprites.roperoEstructura(direccionActual, claveSkinActual);
        
        ancho = spriteActual.getWidth();
        alto = spriteActual.getHeight();
        
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
    }

    public void colisionarCon(BolaDeNieve b) {
        b.desaparecer();
    }

    @Override
    public void colisionarCon(Jugador j) {
        j.colisionarCon(this);
    }
    @Override
    public void colisionarCon(EntidadJuego e){
        e.colisionarCon(this);
    }
}
