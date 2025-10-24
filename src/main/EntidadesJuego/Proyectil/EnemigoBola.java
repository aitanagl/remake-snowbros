package EntidadesJuego.Proyectil;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import Juego.EntidadJuego;
import EntidadesJuego.Personaje.Jugador;

public class EnemigoBola extends Proyectil {
    protected Enemigo enemigo;
    protected int enemigosGolpeados;
    //agrego los atributos porque estaban en el diagrama pero no me cierran
    //habria que discutir por que necesito conocer un enemigo,
    //o llevar la cuenta de cuantos enemigos golpee

    public EnemigoBola(float[] posiciones) {
        super(posiciones);
    }

    public void impactarJugador(Jugador jugador) {
        //por ejemplo:
        // jugador.serEmpujado();
    }

    public void impactarEnemigo(Enemigo enemigo) {
        enemigo.morir();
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

    /*
    public void impactarParedDestructible(ParedDestructible paredDestructible) {
        //TODO
    }
    */
}
