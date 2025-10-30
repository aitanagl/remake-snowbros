package Juego.Nivel;

import CapaLogica.Estados.ClaveSkinsEntidad;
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
            entidad.spriteAutomatico(ClaveSkinsEntidad.QUIETO);
            break;

        case 3: // Pared
            entidad = fabricaentidades.crearPared(x,y);
            entidad.spriteAutomatico(ClaveSkinsEntidad.PARED);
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
        case 8: // Pocion roja
            entidad = fabricaentidades.crearPocionRoja(x,y);
            break;
        case 9: // pocion verde
            entidad = fabricaentidades.crearPocionVerde(x, y);
            break;
        case 10: // vida
            entidad = fabricaentidades.crearVida(x, y);
            break;
        case 11: //fruta
            entidad = fabricaentidades.crearFruta(x, y);
            break;
        case 12: //calabaza
            entidad = fabricaentidades.crearCalabaza(x, y);
            break;
        case 13: //Moghera
            entidad = fabricaentidades.crearMoghera(x, y);
            break;
        case 14: //Kamakichi
            entidad = fabricaentidades.crearKamakichi(x, y);
            break;
        case 15: //fantasma
            entidad = fabricaentidades.crearFantasma(x, y);
            break;
        case 16: //crear bomba
            entidad = fabricaentidades.crearBomba(x, y);
            break;

        case 17: //suelo nivel
            entidad = fabricaentidades.crearPlataforma(x,y);
            entidad.spriteAutomatico(ClaveSkinsEntidad.SUELO);
            break;

        default:
            System.err.println("Tipo de entidad desconocido: " + tipo);
            return null;
    }
    return entidad;
 }
}