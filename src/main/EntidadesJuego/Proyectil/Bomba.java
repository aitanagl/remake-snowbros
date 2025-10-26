package EntidadesJuego.Proyectil;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import Juego.EntidadJuego;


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

    @Override
    public void colisionarCon(EntidadJuego j) {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'colisionarCon'");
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
