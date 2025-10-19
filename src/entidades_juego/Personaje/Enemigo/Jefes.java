package src.entidades_juego.Personaje.Enemigo;

import src.Fabricas.Sprite;
import src.Grafica.Observer;
import src.entidades_juego.Estructura.Obstaculo;
import src.entidades_juego.Estructura.Plataforma;
import src.entidades_juego.Personaje.Jugador;
import src.entidades_juego.Personaje.Proyectil;
import src.entidades_juego.PowerUp.PowerUp;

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
    public Sprite get_sprites() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'get_sprites'");
    }

    @Override
    public float get_pos_x() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'get_pos_x'");
    }
    
}
