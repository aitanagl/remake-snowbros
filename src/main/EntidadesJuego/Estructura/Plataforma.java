package EntidadesJuego.Estructura;

import java.util.List;

import CapaLogica.ClaveSkinEntidad;

import java.awt.Rectangle;
import java.util.ArrayList;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import Juego.EntidadJuego;

public class Plataforma extends Estructura {

    public Plataforma(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearPlataforma();
        
        ancho = spriteActual.getWidth();
        alto = spriteActual.getHeight();
        
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
    }

    @Override
    public void actualizar() {
    }

    public boolean esResbaladiza() {
        return false;
    }

    public void aplicarEfecto(Jugador j) {
        j.setEnSuelo(true);
        j.setEnPlataformaResbaladiza(false);
        j.setVelocidadMovimiento(j.getVelocidadMovimientoBase());
        
        if(j.getClaveSkinActual().equals(ClaveSkinEntidad.CAYENDO))
        j.spriteAutomatico(ClaveSkinEntidad.QUIETO);
        soportaEntidades = true;
    }

    @Override
    public void colisionarCon(EntidadJuego e) {
        e.colisionarCon(this);
    }

    @Override
    public void colisionarCon(Enemigo e) {
        e.colisionarCon(this);
    }

    @Override
    public void colisionarCon(Jugador j) {
        j.colisionarCon(this);
    }

    public void aplicarEfecto(Enemigo e) {
        if(e.isEnSuelo() && !e.isSaltando()) {
            e.setPosY(getPosY() - e.getSpriteActual().getHeight());
        }
    }
}