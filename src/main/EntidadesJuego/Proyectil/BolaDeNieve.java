package EntidadesJuego.Proyectil;

import CapaLogica.Direccion;
import CapaLogica.Estados.ClaveSkinsEntidad;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Personaje;
import Fabricas.Sprite;
import Grafica.ConstantesVistas;
import Hilos.HiloProyectil;
import Juego.EntidadJuego;

public class BolaDeNieve extends Proyectil {
  private HiloProyectil hiloProyectil;

  public BolaDeNieve(float[] posiciones, Direccion direccionDuenio) {
    super(posiciones);
    spriteActual = fabricasprites.crearBolaDeNieve(direccionDuenio);
    if (spriteActual != null) {
      this.ancho = spriteActual.getWidth();
      this.alto = spriteActual.getHeight();
      actualizarHitbox();
    }
    
    danio = 1;
    velocidad = 5;
    duenio = Jugador.getInstance();
    activo = true;
    this.direccionActual = duenio.getDireccionActual();
    
    // CREAR EL HILO AQUÍ
    this.hiloProyectil = new HiloProyectil(this);
    
    System.out.println("DEBUG: BolaDeNieve creada en (" + posX + ", " + posY + ") con dirección " + direccionActual);
    notificarObserverGrafico();
  }

  public void impactarEnemigo(Enemigo enemigo) {
    enemigo.aumentarNieve(danio);
    desaparecer();
  }

  @Override
  public void actualizar() {
    if (activo) {
      // Movimiento
      float dx = (direccionActual == Direccion.DERECHA) ? velocidad : -velocidad;
      setPosX(posX + dx);
      actualizarHitbox();
      notificarObserverMovimiento();
      notificarObserverGrafico();
    }
  }

  @Override
  public void desaparecer() {
    activo = false;
    if (hiloProyectil != null) {
      hiloProyectil.detener();
    }
    if (mapeoPosiciones != null) {
      mapeoPosiciones.eliminarEntidad(this);
    }
    notificarObserverGrafico();

    activo = true;
  }

  public void spriteAutomatico(ClaveSkinsEntidad estado) {
    estadoActual = estado;
    Sprite nuevosprite = fabricasprites.roperoBolaDeNieve(direccionActual, estadoActual);
    setSpriteActual(nuevosprite);
  }

  @Override
  public void colisionarCon(Enemigo e) {
    e.colisionarCon(this);
  }

  public void colisionarCon(Pared p) {
    desaparecer();
  }

  @Override
  public void colisionarCon(Jugador j) {
      // Si el jugador es el dueño, ignorar colisión
      if (duenio == j) {
          System.out.println("DEBUG: BolaDeNieve ignorando colisión con su propietario");
          return;
      }
      System.out.println("DEBUG: BolaDeNieve impactando jugador enemigo");
  }

  public int getFuerza() {
    return danio;
  }
  
  public Personaje getDuenio() {
    return duenio;
  }
}