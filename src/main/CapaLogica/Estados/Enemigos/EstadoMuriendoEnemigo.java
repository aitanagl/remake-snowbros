package CapaLogica.Estados.Enemigos;

import CapaLogica.ClaveSkinEntidad;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;

public class EstadoMuriendoEnemigo extends EstadoEnemigo {
  private int contadorFrames;
  private static final int DURACION_MUERTE = 30; // depende del framerate

  @Override
  public void entrar() {
    getEnemigo().spriteAutomatico(ClaveSkinEntidad.MURIENDO);
    contadorFrames = 0;
  }

  @Override
  public void actualizar() {
    contadorFrames++;
    if (contadorFrames >= DURACION_MUERTE) {
      getEnemigo().setActivo(false); // ahora sí desaparece
    }
  }

  @Override
  public void salir() {}

  @Override
  public void saltar() {}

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
