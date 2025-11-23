package EntidadesJuego.Proyectil;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Jefe.Jefe;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import Fabricas.Sprite;


public class Fuego extends Proyectil {
  protected float alcance;
  private float tiempoTranscurrido;
  private float tiempoVida;

  public Fuego(float[] posiciones, Direccion direccion) {
    super(posiciones);
    direccionActual=direccion;
    spriteActual=fabricasprites.crearFuego(direccionActual);
    tiempoTranscurrido=0.0f;
    tiempoVida=3.0f;
    velocidad=200f;
    activo=true;
    if (spriteActual != null) {
      this.ancho = spriteActual.getWidth();
      this.alto = spriteActual.getHeight();
      actualizarHitbox();
    }

    notificarObserverGrafico();
    
  }
  @Override
  public void actualizar(float deltaTime){

    if(!activo) return;
    tiempoTranscurrido+=deltaTime;
    if(tiempoTranscurrido>= tiempoVida){
      desaparecer();
      return;
    }
    float dx= (direccionActual==Direccion.DERECHA) ? velocidad*deltaTime : -velocidad*deltaTime;
    setPosX(posX+dx);
    notificarObserverGrafico();
    notificarObserverMovimiento();

    if(posX<-100 || posX>900){
      desaparecer();
    }
  }
  
  @Override
  public void impactarEnemigo(Enemigo enemigo) {}

  @Override
  public void impactarJefe(Jefe jefe) {}

  public void spriteAutomatico(ClaveSkinEntidad estado) {
    claveSkinActual = estado;
    Sprite nuevosprite = fabricasprites.roperoProyectil(direccionActual, estado);
    setSpriteActual(nuevosprite);
  }
  @Override
  public void colisionarCon(Jugador j){
    System.out.println("COLISION! fuego.x=" + posX + 
                   " jugador.x=" + j.getPosX() + 
                   " anchoFuego=" + ancho + 
                   " anchoJugador=" + j.getAncho());

    j.colisionarCon(this);
  }
}
