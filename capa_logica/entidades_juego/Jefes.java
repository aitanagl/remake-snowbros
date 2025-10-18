package capa_logica.entidades_juego;

import capa_logica.Observer;

public class Jefes extends Enemigo{

    @Override
    public void atacarJugador(Jugador jugador) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void aceptarImpacto(Proyectil p) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void notificarObservers() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void agregarObserver(Observer obs) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void colisionarCon(Jugador j) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void colisionarCon(Enemigo e) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void colisionarCon(PowerUp p) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void colisionarCon(Plataforma p) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void colisionarCon(Obstaculo o) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void colisionarCon(Proyectil p) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void actualizar() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
}
