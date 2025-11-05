package EntidadesJuego.Estructura;

import EntidadesJuego.Personaje.Jugador;
import Juego.EntidadJuego;
import java.awt.Rectangle;

public class Plataforma extends Estructura {
    public Plataforma(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataforma();
        
        ancho = spriteActual.getWidth();
        alto = spriteActual.getHeight();
        
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        solido = true;
    }

    @Override
    public void actualizar() {
    }

    public void aplicarEfecto(Jugador j) {
        // Posicionar jugador exactamente encima de la plataforma
        j.setPosY(posY - j.getAlto());
        j.actualizarHitbox();  //Actualizar hitbox después de cambiar posición
        j.notificarObserverMovimiento();
        j.notificarObserverGrafico();
        soportaEntidades = true;
    }

    @Override
    public void colisionarCon(EntidadJuego e) {
        e.colisionarCon(this);
    }
}