package Juego.Nivel;

import CapaLogica.Estados.EstadoEntidad;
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
    FabricaEntidades fabricaentidades = FabricaEntidades.getfabricaentidades();
    EntidadJuego entidad;

    switch (tipo) {
        case 0:
            entidad=null;
            break;

        case 1: // Jugador
            entidad = fabricaentidades.crearJugador(x,y);
            break;

        case 2: // Plataforma
            entidad = fabricaentidades.crearPlataforma(x,y);
            entidad.spriteAutomatico(EstadoEntidad.QUIETO);
            break;

        case 3: // Pared
            entidad = fabricaentidades.crearPlataforma(x,y);
            entidad.spriteAutomatico(EstadoEntidad.PARED);
            break;

        case 4: // Demonio rojo
            entidad = fabricaentidades.crearDemonioRojo(x,y);
            break;

        case 5: // Troll amarillo
            entidad = fabricaentidades.crearTrollAmarillo(x,y);
            break;

        case 6: // Rana de fuego
            entidad = fabricaentidades.crearRanaDeFuego(x,y);
            break;

        case 7: // Pocion azul
            entidad = fabricaentidades.crearPocionAzul(x,y);
            break;

        default:
            System.err.println("Tipo de entidad desconocido: " + tipo);
            return null;
    }
    return entidad;
 }
}