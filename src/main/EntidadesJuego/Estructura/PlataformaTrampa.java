package EntidadesJuego.Estructura;

import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.BolaDeNieve;

public class PlataformaTrampa extends Plataforma {

    public PlataformaTrampa(float[] posiciones) {
        super(posiciones);
        claveSkinActual = ClaveSkinEntidad.TRAMPA;
        spriteActual = fabricasprites.roperoEstructura(direccionActual, claveSkinActual);
        
        ancho = spriteActual.getWidth();
        alto = spriteActual.getHeight();
        
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        solido = true;
    }

    public void colisionarCon(BolaDeNieve b){
        b.desaparecer();
    }

    @Override
    public void aplicarEfecto(Jugador j) {
        j.setPosY(posY-j.getAlto());
        j.perderUnaVida();
        j.actualizarHitbox();  //por las dudas hago estas dos cosas
        j.notificarObserverGrafico();
    }
}
