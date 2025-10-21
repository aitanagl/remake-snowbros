package Juego;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import Juego.Nivel.GeneradorNivel;
import Juego.Nivel.Nivel;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public abstract class ModoDeJuego {

  protected GeneradorNivel generadorNivel;
  protected int nivelActual;
  protected Map<Integer,String> rutaNiveles;
  //protected Ranking rank;

  public abstract boolean verificarFin();
  public abstract void iniciar(/*n Nivel*/);
  public abstract Nivel cargarNivel(int i) throws IOException;
  public abstract float[] obtenerPosicionInicial();
  public abstract List<Enemigo> obtenerEnemigosNivelActual();
  public abstract int getNumeroNivelActual();

    public void setNivelActual(int nivelActual) {
        this.nivelActual = nivelActual;
    }
  public String getRutaNivel(int nivel){
    return rutaNiveles.get(nivel);
  }
}
