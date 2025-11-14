package EntidadesJuego.Proyectil;

import EntidadesJuego.Personaje.Enemigo.Enemigo;
import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Jefe.Jefe;
import EntidadesJuego.Personaje.Jugador;


public class Bomba extends Proyectil {
  protected int radio;
  protected float tiempoExplosion;
  private float velocidadVertical;
  private float gravedad;
  private float posYInicial;
  private float tiempoTranscurrido;
  private static final float tiempoVida = 10; //egundos antes de explotar
  private int fuerza;

  public Bomba(float[] posiciones, Direccion direccionDuenio, int fuerza) {
    super(posiciones);
    spriteActual = fabricasprites.crearBomba(direccionDuenio);
    if (spriteActual != null) {
      this.ancho = spriteActual.getWidth();
      this.alto = spriteActual.getHeight();
      actualizarHitbox();
    }
    
    danio=1;
    velocidad=4;
    this.fuerza = fuerza;
    duenio = Jugador.getInstance();
    activo = true;
    this.direccionActual = duenio.getDireccionActual();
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
  public void actualizar(){
    if (!activo) return;
    
    tiempoTranscurrido += 0.016f;
    
    if (tiempoTranscurrido >= tiempoVida) {
      desaparecer();
      return;
    }
    
    // Movimiento normal
    float dx = (direccionActual == Direccion.DERECHA) ? velocidad : -velocidad;            
    setPosX(posX + dx);
    velocidadVertical += gravedad;
    setPosY(posY + velocidadVertical);
    
    actualizarHitbox();
    notificarObserverMovimiento();
    notificarObserverGrafico();
    
    // Desaparecer si sale de pantalla o cae muy abajo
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
