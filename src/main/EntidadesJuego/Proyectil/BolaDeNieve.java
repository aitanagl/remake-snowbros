package EntidadesJuego.Proyectil;

import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import Juego.EntidadJuego;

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

    @Override
    public void colisionarCon(EntidadJuego j) {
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
