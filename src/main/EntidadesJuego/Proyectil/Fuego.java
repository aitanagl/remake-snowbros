package EntidadesJuego.Proyectil;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import CapaLogica.ClaveSkinEntidad;
import EntidadesJuego.Personaje.Jugador;
import Fabricas.Sprite;


public class Fuego extends Proyectil {
    protected float alcance;

    public Fuego(float[] posiciones) {
      super(posiciones);
    }
    
    public void impactarJugador(Jugador jugador) {
      jugador.aceptarImpacto(this);
    }

    
   

    public void spriteAutomatico(ClaveSkinEntidad estado) {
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
   
    @Override
    public void impactarEnemigo(Enemigo enemigo) {
    }
    
}
