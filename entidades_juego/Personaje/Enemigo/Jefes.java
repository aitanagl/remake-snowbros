package entidades_juego.Personaje.Enemigo;

import Grafica.Observer;
import entidades_juego.Estructura.Obstaculo;
import entidades_juego.Estructura.Plataforma;
import entidades_juego.Personaje.Jugador;
import entidades_juego.Personaje.Proyectil;
import entidades_juego.PowerUp.PowerUp;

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

    @Override
    public void agregarObserver(Observer obs) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'agregarObserver'");
    }

    @Override
    public void colisionarCon(Juego.Plataforma p) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }

    @Override
    public void colisionarCon(Juego.Obstaculo o) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
    }
    
}
