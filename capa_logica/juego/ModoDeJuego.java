package capa_logica.juego;

import capa_logica.nivel.GeneradorNivel;

public abstract class ModoDeJuego {

  protected GeneradorNivel nivel;
  //protected Ranking rank;

  public abstract boolean verificarFin();
  public abstract void iniciar(/*n Nivel*/);
  protected abstract void cargarNivel();
}
