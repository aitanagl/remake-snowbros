package Juego;

import java.util.List;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import Juego.nivel.GeneradorNivel;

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
