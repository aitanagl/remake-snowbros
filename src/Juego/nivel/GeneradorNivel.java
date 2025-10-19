package Juego.nivel;

import Fabricas.FabricaEntidades;
import Juego.EntidadJuego;
import Juego.ModoDeJuego;
import java.util.Map;

import EntidadesJuego.Personaje.Jugador;


public abstract class GeneradorNivel{
  protected int nivelActual;
  protected ModoDeJuego modoJuego;
  protected FabricaEntidades entidad; 
  

  public abstract void crearNivel(int nroNivel, ModoDeJuego modo);
  protected EntidadJuego crearEntidad(int tipo, float[] pos){
    switch (tipo) {
        case 0: return null;
        case 1: return new Jugador(pos);
        
            
            break;
        default:
            throw new AssertionError();
    }
  }

}