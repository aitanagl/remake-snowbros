package EntidadesJuego.Proyectil;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import Juego.EntidadJuego;

public class BolaDeNieve extends Proyectil {

    public BolaDeNieve(float[] posiciones) {
        super(posiciones);
    }

    public void impactarEnemigo(Enemigo enemigo) {
        enemigo.aumentarNieve(danio);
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
