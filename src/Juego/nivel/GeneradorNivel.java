package Juego.nivel;

import Juego.ModoDeJuego;

public abstract class GeneradorNivel{
  protected int nivelActual;
  protected ModoDeJuego modoJuego;
  //protected FabricaEntidades entidad; //sería una lista?

  public abstract void crearNivel(int nroNivel, ModoDeJuego modo);
}