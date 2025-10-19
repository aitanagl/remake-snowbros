package Juego.nivel;

import Fabricas.FabricaEntidades;
import Juego.ModoDeJuego;

public class GeneradorNivelClasico extends GeneradorNivel {

  public GeneradorNivelClasico(ModoDeJuego modo, FabricaEntidades fabrica){
    modoJuego=modo;
    nivelActual=modoJuego.getNumeroNivelActual();
    entidad=fabrica;

  }
  @Override
  public void crearNivel(int nroNivel, ModoDeJuego modo) {
    String ruta=modo.getRutaNivel(nroNivel);
    nivelActual=nroNivel;

    

  }

  
}
