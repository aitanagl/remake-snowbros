package Juego.Nivel;

import Fabricas.FabricaEntidades;
import Juego.EntidadJuego;
import Juego.ModoDeJuego;


public abstract class GeneradorNivel{
  protected int nivelActual;
  protected ModoDeJuego modoJuego;
  protected FabricaEntidades fabricaEntidades; 
  
  private float[] nuevaPos(float x, float y) {
        float[] nuevapos = new float[2];
        nuevapos[0] = x;
        nuevapos[1] = y;
        return nuevapos;
    }
  public void setFabricaEntidades(FabricaEntidades e){
    fabricaEntidades=e;
  }
  public FabricaEntidades getFabricaEntidades(){
    return fabricaEntidades;
  }
  public abstract Nivel crearNivel(int nroNivel, ModoDeJuego modo);
 protected EntidadJuego crearEntidad(int tipo, float x, float y) {
    EntidadJuego entidad = null;
  

    switch (tipo) {
        case 0:
            entidad=null;
            break;

        case 1: // Jugador
            entidad = fabricaEntidades.crearJugador(x, y);
            break;

        case 2: // Plataforma
           entidad = fabricaEntidades.crearPlataforma(x, y);
            break;

        case 3: // Demonio rojo
            entidad = fabricaEntidades.crearDemonioRojo(x, y);
            break;

        case 4: // Troll amarillo
            entidad = fabricaEntidades.crearTrollAmarillo(x, y);
            break;

        case 5: // Rana de fuego
            entidad = fabricaEntidades.crearRanaDeFuego(x, y);
            break;

        default:
            System.err.println("Tipo de entidad desconocido: " + tipo);
            return null;
    }
    return entidad;
 }
}