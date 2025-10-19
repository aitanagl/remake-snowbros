package src.entidades_juego.Personaje.Enemigo;

import src.Grafica.Observer;
//import src.entidades_juego.Estructura.Obstaculo;
import src.entidades_juego.Estructura.Plataforma;
import src.entidades_juego.Personaje.Jugador;
import src.entidades_juego.Personaje.Proyectil;
import src.entidades_juego.PowerUp.PowerUp;
import src.capa_logica.Direccion;
import src.entidades_juego.Personaje.Proyectil;
import src.entidades_juego.Personaje.Enemigo.Enemigo;
import src.entidades_juego.Personaje.Enemigo.EstadoEnemigo;

public abstract class Jefes extends Enemigo{

    public Jefes(float x, float y, int vidaMaxima, float velocidad, EstadoEnemigo estado, int puntosCongelar, int umbral, int puntosMuerte, Direccion direccion){
        super(x, y, vidaMaxima, velocidad, estado, puntosCongelar, umbral, puntosMuerte, direccion);
    }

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

    //@Override
    //public void colisionarCon(Obstaculo o) {
      //  throw new UnsupportedOperationException("Not supported yet.");
    //}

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
    public Object get_sprites() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'get_sprites'");
    }

    @Override
    public int get_pos_x() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'get_pos_x'");
    }

}
