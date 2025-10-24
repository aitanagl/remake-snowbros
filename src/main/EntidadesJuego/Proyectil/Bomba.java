package EntidadesJuego.Proyectil;

import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import Juego.EntidadJuego;


public class Bomba extends Proyectil {
    protected int radio;
    protected float tiempoExplosion;

    public Bomba(float[] posiciones) {
        super(posiciones);
    }
    
    @Override
    protected void impactarJugador(Jugador jugador) {
        jugador.perderUnaVida();    
    }

    @Override
    public void impactarEnemigo(Enemigo enemigo) {
        //no afecta a los enemigos    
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
