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
  private int contadorFrames;
  private static final int DURACION_MUERTE = 100; // depende del framerate

  @Override
  public void entrar() {
    SoundManager.playSound(this.toString(), "winddead.wav");
    Jugador jugador = Jugador.getInstance();
    System.out.println("sume 300 ptos");
    jugador.aumentarPuntaje(getEnemigo().getPuntosAlEmpujar());
    getEnemigo().spriteAutomatico(ClaveSkinEntidad.MURIENDO);
    contadorFrames = 0;
  }

  @Override
  public void actualizar() {
    contadorFrames++;

    if(contadorFrames >= DURACION_MUERTE) {
      getEnemigo().spriteAutomatico(ClaveSkinEntidad.MUERTO);
    }

    if(contadorFrames==DURACION_MUERTE+70) {
      getEnemigo().dropearPocion();
    }

    if (contadorFrames >= (DURACION_MUERTE+80)) {
      getEnemigo().setActivo(false); // ahora sí desaparece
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
