package EntidadesJuego.Proyectil;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import Fabricas.Sprite;
import CapaLogica.Estados.EstadoEntidad;
import EntidadesJuego.Personaje.Jugador;


public class Bomba extends Proyectil {
    protected int radio;
    protected float tiempoExplosion;

    public Bomba(float[] posiciones) {
        super(posiciones);
    }
    
   
    public void impactarJugador(Jugador jugador) {
        jugador.perderUnaVida();    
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
    public void impactarEnemigo(Enemigo enemigo) {
      //no hace nada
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
