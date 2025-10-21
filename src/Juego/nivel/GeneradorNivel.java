package Juego.Nivel;

import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.DemonioRojo;
import EntidadesJuego.Personaje.Enemigo.RanaDeFuego;
import EntidadesJuego.Personaje.Enemigo.TrollAmarillo;
import EntidadesJuego.Personaje.Jugador;
import Fabricas.FabricaEntidades;
import Juego.EntidadJuego;
import Juego.ModoDeJuego;


public abstract class GeneradorNivel{
  protected int nivelActual;
  protected ModoDeJuego modoJuego;
  protected FabricaEntidades entidad; 
  
  private float[] nuevaPos(float x, float y) {
        float[] nuevapos = new float[2];
        nuevapos[0] = x;
        nuevapos[1] = y;
        return nuevapos;
    }
  public void setFabricaEntidades(FabricaEntidades e){
    entidad=e;
  }
  public FabricaEntidades getFabricaEntidades(){
    return entidad;
  }
  public abstract Nivel crearNivel(int nroNivel, ModoDeJuego modo);
  protected EntidadJuego crearEntidad(int tipo, float x, float y){
    switch (tipo) {
        case 0: return null;
        case 1: return new Jugador(nuevaPos(x, y));
        case 2: return new Plataforma(nuevaPos(x, y));
        case 3: return new DemonioRojo(nuevaPos(x, y));
        case 4: return new TrollAmarillo(nuevaPos(x, y));
        case 5: return new RanaDeFuego(nuevaPos(x, y));
        default:
            System.err.println("Tipo de entidad desconocido: " + tipo);
            return null;
    }
  }

}