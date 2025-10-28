package EntidadesJuego.Proyectil;

import CapaLogica.Estados.EstadoEntidad;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import Fabricas.Sprite;
import EntidadesJuego.Personaje.Jugador;
import Juego.EntidadJuego;
import Interfaces.EntidadLogica;

public class BolaDeNieve extends Proyectil {

    public BolaDeNieve(float[] posiciones) {
        super(posiciones);
        spriteActual = fabricasprites.crearBolaDeNieve();
        notificarObserverGrafico();
    }

    public void impactarEnemigo(Enemigo enemigo) {
        enemigo.aumentarNieve(danio);
    }
    public void impactarJugador(Jugador j){
      
    }

    @Override
    public void actualizar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizar'");
    }

      public void spriteAutomatico(EstadoEntidad estado) {
        estadoActual = estado;
        Sprite nuevosprite = fabricasprites.roperoBolaDeNieve(direccionActual, estadoActual);
        setSpriteActual(nuevosprite);
    }

    @Override
    public void colisionarCon(EntidadLogica j) {
      j.colisionarCon(this);
    }
    public void colisionarCon(Pared p){
      desaparecer();
    }

    /*@Override
  public void notificarObservers() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'notificarObservers'");
  }

  @Override
  public void agregarObserver(Observer obs) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'agregarObserver'");
  }
    */
    
}
