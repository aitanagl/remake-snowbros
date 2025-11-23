package EntidadesJuego.Proyectil;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Jefe.Jefe;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;


public class Bomba extends Proyectil {
  protected int radio;
  protected float tiempoExplosion;
  private float velocidadVertical;
  private float gravedad;
  private float posYInicial;
  private float tiempoTranscurrido;
  private static final float tiempoVida = 7;
  private int fuerza;

  public Bomba(float[] posiciones, Direccion direccionDuenio) {
    super(posiciones);
    spriteActual = fabricasprites.crearBomba(direccionDuenio);
    if (spriteActual != null) {
      this.ancho = spriteActual.getWidth();
      this.alto = spriteActual.getHeight();
      actualizarHitbox();
    }
    
    danio=1;
    velocidad=8;
    duenio=null;
    this.fuerza = fuerza;
    activo = true;
    this.direccionActual = direccionDuenio;
    this.posYInicial = posiciones[1];
    this.velocidadVertical = -4f;
    this.gravedad = 0.2f;
    tiempoTranscurrido = 0.0f;
    tiempoTranscurrido = 0;
    
    notificarObserverGrafico();
  }
  
  public void impactarJugador(Jugador jugador) {
    spriteAutomatico(ClaveSkinEntidad.EXPLOSION);
    jugador.perderUnaVida();    
    desaparecer();
  }

  @Override
  public void actualizar(float deltaTime){
    if (!activo) return;
    
    tiempoTranscurrido += deltaTime;
    
    if (tiempoTranscurrido >= tiempoVida) {
      desaparecer();
      return;
    }
    
    float dx = (direccionActual == Direccion.DERECHA) ? -velocidad : velocidad;            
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
  
  @Override
  public void colisionarCon(Plataforma p){}

  @Override
  public void impactarEnemigo(Enemigo enemigo) {}

  @Override
  public void impactarJefe(Jefe jefe) {}
    
}
