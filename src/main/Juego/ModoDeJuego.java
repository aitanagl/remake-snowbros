package Juego;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import Fabricas.FabricaEntidades;
import Juego.Nivel.GeneradorNivel;
import Juego.Nivel.Nivel;
import Juego.Ranking.Ranking;

import java.util.List;
import java.util.Map;

public abstract class ModoDeJuego {

  protected GeneradorNivel generadorNivel;
  protected int nivelActual;
  protected Map<Integer,String> rutaNiveles;
  protected Ranking ranking;
  protected FabricaEntidades fabrica;
  protected String rutaFondo;

  public abstract boolean verificarFin();
  public abstract void iniciar(Nivel Nivel);
  public abstract Nivel cargarNivel(int i);
  public abstract float[] obtenerPosicionInicial();
  public abstract List<Enemigo> obtenerEnemigosNivelActual();
  public abstract int getNumeroNivelActual();

    public void setNivelActual(int nivelActual) {
        this.nivelActual = nivelActual;
    }
  public String getRutaNivel(int nivel){
    return rutaNiveles.get(nivel);
  }
  public String getRutaFondo() { 
    return rutaFondo;
  }
}
