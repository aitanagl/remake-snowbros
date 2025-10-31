package EntidadesJuego.Proyectil;

import CapaLogica.Estados.ClaveSkinsEntidad;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import Fabricas.Sprite;


public class Bomba extends Proyectil {
    protected int radio;
    protected float tiempoExplosion;

    public Bomba(float[] posiciones) {
        super(posiciones);
    }
    
   
    public void impactarJugador(Jugador jugador) {
        jugador.perderUnaVida();    
    }


 

      public void spriteAutomatico(ClaveSkinsEntidad estado) {
        estadoActual = estado;
        Sprite nuevosprite = fabricasprites.roperoBolaDeNieve(direccionActual, estadoActual);
        setSpriteActual(nuevosprite);
    }

    @Override
    public void impactarEnemigo(Enemigo enemigo) {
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
