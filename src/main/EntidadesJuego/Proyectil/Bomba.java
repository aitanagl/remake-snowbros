package EntidadesJuego.Proyectil;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;


public class Bomba extends Proyectil {
  protected int radio;
  protected float tiempoExplosion;

  public Bomba(float[] posiciones) {
    super(posiciones);
    duenio = null;
  }
  
  
  public void impactarJugador(Jugador jugador) {
    jugador.perderUnaVida();    
  }

  @Override
  public void impactarEnemigo(Enemigo enemigo) {
  }
    
}
