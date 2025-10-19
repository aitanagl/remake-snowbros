package Juego.nivel;

import Fabricas.FabricaEntidades;
import Juego.EntidadJuego;
import Juego.ModoDeJuego;
import java.util.Map;

public abstract class GeneradorNivel{
  protected int nivelActual;
  protected ModoDeJuego modoJuego;
  protected FabricaEntidades entidad; 
  protected Map<Integer,Class<? extends EntidadJuego>> mapeoEntidad; //que numero corresponde a que clase para leer el archivo 

  public abstract void crearNivel(int nroNivel, ModoDeJuego modo);
}