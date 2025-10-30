package EntidadesJuego.Proyectil;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import Fabricas.Sprite;
import CapaLogica.Estados.ClaveSkinsEntidad;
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

      public void spriteAutomatico(ClaveSkinsEntidad estado) {
        estadoActual = estado;
        Sprite nuevosprite = fabricasprites.roperoBolaDeNieve(direccionActual, estadoActual);
        setSpriteActual(nuevosprite);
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
