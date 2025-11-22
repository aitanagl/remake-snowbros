package Juego;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import Fabricas.FabricaEntidades;
import Interfaces.ControladorGrafica;
import Interfaces.GestorCondicionesNivel;
import Juego.Nivel.GeneradorNivel;
import Juego.Nivel.Nivel;

import java.util.List;
import java.util.Map;

public abstract class ModoDeJuego implements GestorCondicionesNivel {
  protected FabricaEntidades fabrica;
  protected GeneradorNivel generadorNivel;
  protected int nivelActual;
  protected Map<Integer, String> rutaNiveles;
  protected Nivel nivelActualRef; // AGREGAR - referencia al nivel actual
  protected int tiempoLimite;
  protected int nivelReal = 1;        // el que ve el HUD
  protected int nivelInterno = 1;     // el que carga archivos
  
  public abstract boolean verificarFin();
  public abstract void iniciar(Nivel nivel);
  public abstract Nivel cargarNivel(int i);
  public abstract List<Enemigo> obtenerEnemigosNivelActual();
  public abstract int getNivelInterno();

  public boolean permiteCalabaza() {
    return true;
  }
  
  public int getNumeroNivelActual() {
    return nivelActual;
  }
  
  public int getTiempoLimite() {
    return tiempoLimite;
  }

  public String getRutaNivel(int numero){
    return rutaNiveles.get(numero);
  }
  
  public void setNivelActual(Nivel nivel) {
    this.nivelActualRef = nivel;
  }

  public void actualizar(float deltaTime) {
  }
  
  @Override
  public void notificarAvanceNivel() {
     if (nivelActualRef != null) {
      nivelActualRef.setNumeroNivel(nivelInterno);
    }
  }
}