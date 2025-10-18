package capa_logica.juego;

import capa_logica.entidades_juego.Enemigo;
import capa_logica.nivel.GeneradorNivel;
import java.util.List;

public abstract class ModoDeJuego {

  protected GeneradorNivel nivel;
  //protected Ranking rank;

  public abstract boolean verificarFin();
  public abstract void iniciar(/*n Nivel*/);
  protected abstract void cargarNivel(int i);
  protected abstract float[] obtenerPosicionInicial();
  protected abstract List<Enemigo> obtenerEnemigosNivelActual();
  protected abstract int getNumeroNivelActual();
}
