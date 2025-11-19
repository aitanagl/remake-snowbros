package EntidadesJuego.Estructura;

import java.awt.Rectangle;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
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
    public void actualizar(float deltaTime) {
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
        aplicarAjuste(e);
    }

    public void aplicarAjuste(Enemigo e) {
        if(e.isEnSuelo() && !e.isSaltando()) {
            e.setPosY(getPosY() - e.getSpriteActual().getHeight());
        }
    }

    public void cambiarDireccion(Enemigo e) {
        Direccion nuevaDir = (e.getDireccionActual()==Direccion.DERECHA) ? Direccion.IZQUIERDA : Direccion.DERECHA;

        if(nuevaDir==Direccion.DERECHA && getDireccionActual()==Direccion.DERECHA) {
            if(e.getPosX()+e.getAncho() == getPosX()+getAncho()) {
                e.setDireccionActual(nuevaDir);
            }
        }
        else if(nuevaDir==Direccion.IZQUIERDA && getDireccionActual()==Direccion.IZQUIERDA) {
            if(e.getPosX() == getPosX()) {
                e.setDireccionActual(nuevaDir);
            }
        }

        e.setDireccionActual(nuevaDir);
    }    
}