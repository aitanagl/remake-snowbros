package EntidadesJuego.PowerUp;

import Juego.EntidadJuego;
import Observers.Observer;
import Observers.ObserverGrafico;

import java.util.ArrayList;
import java.util.List;

import EntidadesJuego.Personaje.Jugador;

public abstract class PowerUp extends EntidadJuego{
  protected List<ObserverGrafico> observadoresGrafico;
  protected float tiempoDesaparicion;

  public PowerUp(float[] posiciones) {
    super(posiciones);
    inicializarAtributos();
    //TODO Auto-generated constructor stub
  }

//Metodos
  

  private void inicializarAtributos() {
            observadoresGrafico = new ArrayList<>();
    }

  public abstract void visitarJugador(Jugador jugador);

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

  @Override
    public void agregarObserverGrafico(ObserverGrafico o) {
        observadoresGrafico.add(o);
    }

    @Override
    public void eliminarObserverGrafico(ObserverGrafico o) {
        observadoresGrafico.remove(o);
    }

    @Override
    public void notificarObserverGrafico() {
        for (ObserverGrafico o : observadoresGrafico) {
        o.actualizar();
        }
    }

  public void actualizar() {
    //TODO
  }
  
}
