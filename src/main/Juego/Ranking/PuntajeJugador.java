package Juego.Ranking;

import Juego.ModoDeJuego;

public class PuntajeJugador {
  protected int posicion; //1-5
  protected String nombreJugador;
  protected long puntaje;
  protected ModoDeJuego modoDeJuego;

  public PuntajeJugador(ModoDeJuego modoDeJuego, long puntaje){
    this.puntaje = puntaje;
    this.modoDeJuego = modoDeJuego;
  }
  
  public String setNombre(String nombreJugador) {
    this.nombreJugador = nombreJugador;
    return nombreJugador;
  } 

  public String getNombre() {
    return nombreJugador;
  }

  public long getPuntaje() {
    return puntaje;
  }
  public long getPosicion() {
    return posicion;
  }

  public void setPosicion(int posicion) {
    this.posicion = posicion;
  }

}
