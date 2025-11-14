package Juego.Nivel;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import Fabricas.FabricaEntidades;
import Juego.EntidadJuego;
import Juego.ModoDeJuego;


public abstract class GeneradorNivel{
  protected int nivelActual;
  protected ModoDeJuego modoJuego;
  protected FabricaEntidades fabricaEntidades; 
  
  public float[] nuevaPos(float x, float y) {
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
        case 2: // Plataforma extremo izquierda
            entidad = fabricaentidades.crearPlataforma(x,y);
            entidad.setDireccionActual(Direccion.IZQUIERDA);
            entidad.spriteAutomatico(ClaveSkinEntidad.PLATAFORMAEXTREMO);
            break;  
        case 3: // Plataforma medio
            entidad = fabricaentidades.crearPlataforma(x,y);
            entidad.spriteAutomatico(ClaveSkinEntidad.PLATAFORMAMEDIO);
            break;
        case 4: // Plataforma extremo derecha
            entidad = fabricaentidades.crearPlataforma(x,y);
            entidad.setDireccionActual(Direccion.DERECHA);
            entidad.spriteAutomatico(ClaveSkinEntidad.PLATAFORMAEXTREMO);
            break;
        case 5: // Pared
            entidad = fabricaentidades.crearPared(x,y);
            entidad.spriteAutomatico(ClaveSkinEntidad.PLATAFORMAMEDIO);
            break;
        case 6: // Demonio rojo
            entidad = fabricaentidades.crearDemonioRojo(x,y);
            marcarComoEnemigoFlotante(entidad);
            break;
        case 7: // Troll amarillo
            entidad = fabricaentidades.crearTrollAmarillo(x,y);
            marcarComoEnemigoFlotante(entidad);
            break;
        case 8: // Rana de fuego
            entidad = fabricaentidades.crearRanaDeFuego(x,y);
            marcarComoEnemigoFlotante(entidad);
            break;
        case 9: // Pocion azul
            entidad = fabricaentidades.crearPocionAzul(x,y);
            break;
        case 10: // Pocion roja
            entidad = fabricaentidades.crearPocionRoja(x,y);
            break;
        case 11: // pocion verde
            entidad = fabricaentidades.crearPocionVerde(x, y);
            break;
        case 12: // vida
            entidad = fabricaentidades.crearVida(x, y);
            break;
        case 13: //fruta
            entidad = fabricaentidades.crearFruta(x, y);
            break;
        case 14: //calabaza
            entidad = fabricaentidades.crearCalabaza(x, y);
            entidad.spriteAutomatico(ClaveSkinEntidad.QUIETO);
            break;
        case 15: //Moghera
            entidad = fabricaentidades.crearMoghera(x, y);  
            break;
        case 16: //Kamakichi
            entidad = fabricaentidades.crearKamakichi(x, y);
            break;
        case 17: //fantasma
            entidad = fabricaentidades.crearFantasma(x, y);
            break;
        case 18: //bomba
            entidad = fabricaentidades.crearBomba(x, y);
            break;
        case 19: //suelo nivel
            entidad = fabricaentidades.crearPlataforma(x,y);
            entidad.spriteAutomatico(ClaveSkinEntidad.SUELO);
            break;
        case 20: //suelo nivel
            entidad = fabricaentidades.crearEscalera(x,y);
            entidad.spriteAutomatico(ClaveSkinEntidad.ESCALERA);
            break;
        case 21: //pared izquierda
            entidad = fabricaentidades.crearPared(x,y);
            entidad.setDireccionActual(Direccion.IZQUIERDA);
            entidad.spriteAutomatico(ClaveSkinEntidad.PARED);
            break;
        case 22: //pared derecha
            entidad = fabricaentidades.crearPared(x,y);
            entidad.setDireccionActual(Direccion.DERECHA);
            entidad.spriteAutomatico(ClaveSkinEntidad.PARED);
            break;
        case 23: //trampa
            entidad = fabricaentidades.crearTrampa(x, y);
            entidad.spriteAutomatico(ClaveSkinEntidad.TRAMPA);
            break;
        case 24: //pared destructible
            entidad = fabricaentidades.crearParedDestructible(x, y);
            entidad.spriteAutomatico(ClaveSkinEntidad.DESTRUCTIBLE);
            break;
        case 25: 
            entidad= fabricaentidades.crearPlataformaResbaladiza(x, y);
            entidad.setDireccionActual(Direccion.IZQUIERDA);
            entidad.spriteAutomatico(ClaveSkinEntidad.RESBALADIZAEXTREMO);
            break;
        case 26:
            entidad= fabricaentidades.crearPlataformaResbaladiza(x,y);
            entidad.spriteAutomatico(ClaveSkinEntidad.RESBALADIZAMEDIO);
            break;
        case 27:
            entidad= fabricaentidades.crearPlataformaResbaladiza(x, y);
            entidad.setDireccionActual(Direccion.DERECHA);
            entidad.spriteAutomatico(ClaveSkinEntidad.RESBALADIZAEXTREMO);
            break;

        case 28:
            entidad= fabricaentidades.crearPlataforma(x, y);
            entidad.setDireccionActual(Direccion.IZQUIERDA);
            entidad.spriteAutomatico(ClaveSkinEntidad.CUSTOM_EXTREMO_ARRIBA);
            break;
        case 29:
            entidad= fabricaentidades.crearPlataforma(x, y);
            entidad.setDireccionActual(Direccion.DERECHA);
            entidad.spriteAutomatico(ClaveSkinEntidad.CUSTOM_EXTREMO_ARRIBA);
            break;

        case 30:
            entidad= fabricaentidades.crearPlataforma(x, y);
            entidad.setDireccionActual(Direccion.IZQUIERDA);
            entidad.spriteAutomatico(ClaveSkinEntidad.CUSTOM_MEDIO);
            break;
        case 31:
            entidad= fabricaentidades.crearPlataforma(x, y);
            entidad.setDireccionActual(Direccion.DERECHA);
            entidad.spriteAutomatico(ClaveSkinEntidad.CUSTOM_MEDIO);
            break;
            
        case 32:
            entidad= fabricaentidades.crearPlataforma(x, y);
            entidad.setDireccionActual(Direccion.IZQUIERDA);
            entidad.spriteAutomatico(ClaveSkinEntidad.CUSTOM_OJO);
            break;
        case 33:
            entidad= fabricaentidades.crearPlataforma(x, y);
            entidad.setDireccionActual(Direccion.DERECHA);
            entidad.spriteAutomatico(ClaveSkinEntidad.CUSTOM_OJO);
            break;
        case 34:
            entidad= fabricaentidades.crearPlataforma(x, y);
            entidad.setDireccionActual(Direccion.IZQUIERDA);
            entidad.spriteAutomatico(ClaveSkinEntidad.CUSTOM_SOL);
            break;
        case 35:
            entidad= fabricaentidades.crearPlataforma(x, y);
            entidad.setDireccionActual(Direccion.DERECHA);
            entidad.spriteAutomatico(ClaveSkinEntidad.CUSTOM_SOL);
            break;
        case 36:
            entidad= fabricaentidades.crearPlataforma(x, y);
            entidad.setDireccionActual(Direccion.IZQUIERDA);
            entidad.spriteAutomatico(ClaveSkinEntidad.CUSTOM_GIRO_ABAJO);
            break;
        case 37:
            entidad= fabricaentidades.crearPlataforma(x, y);
            entidad.setDireccionActual(Direccion.DERECHA);
            entidad.spriteAutomatico(ClaveSkinEntidad.CUSTOM_GIRO_ABAJO);
            break;
        case 38:
            entidad= fabricaentidades.crearPlataforma(x, y);
            entidad.setDireccionActual(Direccion.IZQUIERDA);
            entidad.spriteAutomatico(ClaveSkinEntidad.CUSTOM_GIRO_ARRIBA);
            break;
        case 39:
            entidad= fabricaentidades.crearPlataforma(x, y);
            entidad.setDireccionActual(Direccion.DERECHA);
            entidad.spriteAutomatico(ClaveSkinEntidad.CUSTOM_GIRO_ARRIBA);
            break;
        case 40:
            entidad= fabricaentidades.crearPlataformaMovil(x, y);
            entidad.setDireccionActual(Direccion.IZQUIERDA);
            entidad.spriteAutomatico(ClaveSkinEntidad.PLATAFORMAEXTREMO);
            break;
        case 41:
            entidad= fabricaentidades.crearPlataformaMovil(x, y);
            entidad.spriteAutomatico(ClaveSkinEntidad.PLATAFORMAMEDIO);
            break;
        case 42:
            entidad= fabricaentidades.crearPlataformaMovil(x, y);
            entidad.setDireccionActual(Direccion.DERECHA);
            entidad.spriteAutomatico(ClaveSkinEntidad.PLATAFORMAEXTREMO);
            break;
        case 43:
            entidad= fabricaentidades.crearPlataformaQuebradiza(x, y);
            entidad.spriteAutomatico(ClaveSkinEntidad.QUEBRADIZA);
            break;
        default:
            System.err.println("Tipo de entidad desconocido: " + tipo);
            return null;
    }
    return entidad;
 }
    private void marcarComoEnemigoFlotante(EntidadJuego entidad) {
        if (entidad != null && entidad.isEntidadEnemigo()) {
            entidad.setEnSuelo(false); // Marcarlo como NO en suelo para que caiga
        }
    }
}