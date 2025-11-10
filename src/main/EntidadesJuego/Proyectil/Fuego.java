package EntidadesJuego.Proyectil;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;


public class Fuego extends Proyectil {
  protected float alcance;

  public Fuego(float[] posiciones) {
    super(posiciones);
  }
  
  public void impactarJugador(Jugador jugador) {
    jugador.aceptarImpacto(this);
  }
  
  @Override
  public void impactarEnemigo(Enemigo enemigo) {
  }
    
}
