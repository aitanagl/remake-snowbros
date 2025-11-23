package CapaLogica.Estados.Enemigos;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.SoundManager;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;

public class EstadoMuriendoEnemigo extends EstadoEnemigo {
  private float contadorTiempo=0;
  private static final float DURACION_MUERTE = 0.5f;

  @Override
  public void entrar() {
    SoundManager.playSound(this.toString(), "winddead.wav");
    Jugador jugador = Jugador.getInstance();
    System.out.println("sume 300 ptos");
    jugador.aumentarPuntaje(getEnemigo().getPuntosAlEmpujar());
    getEnemigo().spriteAutomatico(ClaveSkinEntidad.MURIENDO);
    
  }

  @Override
  public void actualizar(float deltaTime) {
    contadorTiempo+=getEnemigo().getDeltaLimitado(deltaTime);
   

    if(contadorTiempo >= DURACION_MUERTE) {
      getEnemigo().spriteAutomatico(ClaveSkinEntidad.MUERTO);
    }

    if(contadorTiempo>=DURACION_MUERTE+0.6f) {
      getEnemigo().dropearPocion();
    }

    if (contadorTiempo >= (DURACION_MUERTE+0.5f)) {
      getEnemigo().setActivo(false);
    }

    getEnemigo().notificarObserverGrafico();
    getEnemigo().notificarObserverMovimiento();
  }

  @Override
  public void salir() {}

  @Override
  public void saltar() {}

  @Override
  public void morir() {}

  @Override
  public void aceptarImpacto(Proyectil p) {}

  @Override
  public void impactarJugador(Jugador j) {}

  @Override
  public void aumentarNieve(int fuerza) {}

  @Override
  public void colisionarCon(Enemigo otroEnemigo) {}

  @Override
  public void colisionarCon(BolaDeNieve b) {}

  @Override
  public void colisionarCon(Plataforma p) {}

  @Override
  public void colisionarCon(Pared p) {}

  @Override
  public void colisionarCon(Jugador j) {}

  @Override
  public void colisionarCon(ParedDestructible p) {}

  @Override
  public void noHayColisiones() {}
}
