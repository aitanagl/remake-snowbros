package EntidadesJuego.PowerUp;

import Juego.EntidadJuego;
import Observers.Observer;
import EntidadesJuego.Personaje.Jugador;

public abstract class PowerUp extends EntidadJuego{
  
  public PowerUp(float[] posiciones) {
    super(posiciones);
    //TODO Auto-generated constructor stub
  }

//Metodos
  protected float tiempoDesaparicion;

  public abstract void visitarJugador(Jugador jugador);

  @Override
  public void actualizar() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'actualizar'");
  }

  @Override
  public void notificarObservers() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'notificarObservers'");
  }

  @Override
  public void agregarObserver(Observer obs) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'agregarObserver'");
  }
  
}
