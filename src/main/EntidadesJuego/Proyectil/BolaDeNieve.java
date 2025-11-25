package EntidadesJuego.Proyectil;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Jefe.Jefe;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import Fabricas.Sprite;
import Helpers.SoundManager;
import Juego.EntidadJuego;
 

public class BolaDeNieve extends Proyectil {
  private float velocidadVertical;
  private float gravedad;
  private float posYInicial;
  private float tiempoTranscurrido;
  private float tiempoVida;
  private int fuerza;
  
  public BolaDeNieve(float[] posiciones, Direccion direccionDuenio, int fuerza) {
    super(posiciones);
    spriteActual = fabricasprites.crearBolaDeNieve(direccionDuenio);
    if (spriteActual != null) {
      this.ancho = spriteActual.getWidth();
      this.alto = spriteActual.getHeight();
      actualizarHitbox();
    }
    
    danio=1;
    velocidad=4;
    this.fuerza = fuerza;
    duenio=Jugador.getInstance();
    activo=true;
    this.direccionActual = duenio.getDireccionActual();
    this.posYInicial=posiciones[1];
    this.velocidadVertical=-3f;
    this.gravedad=0.2f;
    tiempoTranscurrido = 0.0f;
    tiempoVida = 3.0f;
    
    notificarObserverGrafico();
  }

  @Override
  public void impactarEnemigo(Enemigo enemigo) {
    if (activo) {
      enemigo.aumentarNieve(fuerza);
      desaparecer();
    }
  }
  
  @Override
  public void impactarJefe(Jefe jefe) {
    if (activo) {
      SoundManager.playSound(this.toString() + "a", "jeferecibedanio.wav");
      jefe.aumentarNieve(fuerza);
      desaparecer();
    }
  }

  @Override
  public void impactarJugador(Jugador j) {}

  public void colisionarCon(BolaDeNieve b) {}

  @Override
  public void colisionarCon(Jugador j) {
    j.colisionarCon(this);
  }

  @Override
  public void colisionarCon(Enemigo enemigo) {
    enemigo.colisionarCon(this);
  }
    

  @Override
  public void actualizar(float deltaTime) {
    if (!activo) return;
    
    tiempoTranscurrido += deltaTime;
    
    if (tiempoTranscurrido >= tiempoVida) {
      desaparecer();
      return;
    }
    
    float dx = (direccionActual == Direccion.DERECHA) ? velocidad : -velocidad;            
    setPosX(posX + dx);
    velocidadVertical += gravedad;
    setPosY(posY + velocidadVertical);
    
    actualizarHitbox();
    notificarObserverMovimiento();
    notificarObserverGrafico();
    
    if (posX < -100 || posX > 900 || posY > posYInicial + 100) {
      desaparecer();
    }
  }

  public void spriteAutomatico(ClaveSkinEntidad estado) {
    claveSkinActual = estado;
    Sprite nuevosprite = fabricasprites.roperoBolaDeNieve(direccionActual, claveSkinActual);
    setSpriteActual(nuevosprite);
  }

  @Override
  public void colisionarCon(EntidadJuego e) {
    e.colisionarCon(this);
  }

  @Override
  public void colisionarCon(Pared p) {
    if (activo) {
      desaparecer();
    }
  }
  public void colisionarCon(Jefe j){
    if(activo)
      j.colisionarCon(this);
  }
  public int getFuerza() {
    return danio;
  }
}
