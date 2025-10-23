package Juego.Nivel;

import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.DemonioRojo;
import EntidadesJuego.Personaje.Enemigo.RanaDeFuego;
import EntidadesJuego.Personaje.Enemigo.TrollAmarillo;
import EntidadesJuego.Personaje.Jugador;
import Fabricas.FabricaEntidades;
import Fabricas.Sprite;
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

  protected EntidadJuego crearEntidad(int tipo, float x, float y) {
    FabricaEntidades fabricaentidades = FabricaEntidades.getfabricaentidades();
    EntidadJuego entidad;
    String rutaSprite;

    switch (tipo) {
        case 0:
            return null;

        case 1: // Jugador
            entidad = fabricaentidades.crearJugador(x,y);
            rutaSprite = "resources/Assets/Sprites/Jugador/nick_quieto.png";
            break;

        case 2: // Plataforma
            entidad = fabricaentidades.crearPlataforma(x,y);
            rutaSprite = "resources/Assets/Sprites/Plataforma/plataforma.png";
            break;

        case 3: // Demonio rojo
            entidad = fabricaentidades.crearDemonioRojo(x,y);
            rutaSprite = "resources/Assets/Sprites/DemonioRojo/demonio_rojo_quieto.png";
            break;

        case 4: // Troll amarillo
            entidad = fabricaentidades.crearTrollAmarillo(x,y);
            rutaSprite = "resources/Assets/Sprites/TrollAmarillo/troll_amarillo_quieto.png";
            break;

        case 5: // Rana de fuego
            entidad = fabricaentidades.crearRanaDeFuego(x,y);
            rutaSprite = "resources/Assets/Sprites/RanaDeFuego/rana_de_fuego_quieta.png";
            break;

        default:
            System.err.println("Tipo de entidad desconocido: " + tipo);
            return null;
    }

    // Si se creó correctamente la entidad, le seteamos su sprite
    if (entidad != null && rutaSprite != null) {
        Sprite sprite = new Sprite(rutaSprite);
        entidad.setSpriteActual(sprite);
    }

    return entidad;
}
}