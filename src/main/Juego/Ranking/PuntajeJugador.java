package Juego.Ranking;

import java.io.Serializable;

public class PuntajeJugador implements Serializable, Comparable<PuntajeJugador> {
  private static final long serialVersionUID = 1L;
  private String nombreJugador;
  private long puntaje;
  private String modoDeJuego;

  public PuntajeJugador(String nombreJugador, long puntaje, String modoDeJuego) {
    this.nombreJugador = nombreJugador;
    this.puntaje = puntaje;
    this.modoDeJuego = modoDeJuego;
  }

  public String getNombreJugador() { 
    return nombreJugador; 
  }

  public long getPuntaje() { 
    return puntaje; 
  }

  public String getModoDeJuego() { 
    return modoDeJuego; 
  }

  public void setNombreJugador(String nombreJugador) { 
    this.nombreJugador = nombreJugador; 
  }

  @Override
public int compareTo(PuntajeJugador otro) {
    return Long.compare(otro.puntaje, this.puntaje);
  }

  @Override
  public String toString() {
    return nombreJugador + " - " + puntaje + " (" + modoDeJuego + ")";
  }
}
