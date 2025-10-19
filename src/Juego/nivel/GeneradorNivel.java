package Juego.nivel;

import EntidadesJuego.Estructura.Plataforma;
import Fabricas.FabricaEntidades;
import Juego.EntidadJuego;
import Juego.ModoDeJuego;

import java.io.IOException;
import java.util.Map;

import EntidadesJuego.Personaje.Jugador;


public abstract class GeneradorNivel{
  protected int nivelActual;
  protected ModoDeJuego modoJuego;
  protected FabricaEntidades entidad; 
  

  public abstract Nivel crearNivel(int nroNivel, ModoDeJuego modo) throws IOException;
  protected EntidadJuego crearEntidad(int tipo, float[] pos){
    switch (tipo) {
        case 0: return null;
        case 1: return new Jugador(pos);
        case 2: return new Plataforma(pos[0], pos[1]);
        case 3: return new DemonioRojo(pos[0], pos[1]);
        case 4: return new TrollAmarillo(pos[0],pos[1]);
        case 5: return new RanaDeFuego(pos[0],pos[1]);
        default:
            System.err.println("Tipo de entidad desconocido: " + tipo);
            return null;
    }
  }

}