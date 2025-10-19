package Juego.nivel;

import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Jugador;
import java.util.HashMap;

import Fabricas.FabricaEntidades;
import Juego.ModoDeJuego;

public class GeneradorNivelClasico extends GeneradorNivel {

  public GeneradorNivelClasico(ModoDeJuego modo, FabricaEntidades fabrica){
    modoJuego=modo;
    nivelActual=modoJuego.getNumeroNivelActual();
    entidad=fabrica;
    mapeoEntidad=new HashMap<>();
    mapeoEntidad.put(0,null);
    mapeoEntidad.put(1,Jugador.class);
    mapeoEntidad.put(2,DemonioRojo.class);
    mapeoEntidad.put(3,TrollAmarillo.class);
    mapeoEntidad.put(4,RanaDeFuego.class);
    mapeoEntidad.put(5,Plataforma.class); //ver como hago con trampas y suelo resbaladizo
    mapeoEntidad.put(6,Pared.class);

  }
  @Override
  public void crearNivel(int nroNivel, ModoDeJuego modo) {
    String ruta=modo.getRutaNivel(nroNivel);
    nivelActual=nroNivel;
    

  }
  
}
