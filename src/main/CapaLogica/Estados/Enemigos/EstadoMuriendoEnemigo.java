package CapaLogica.Estados.Enemigos;

import java.util.Random;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.SoundManager;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.Pocion;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.FabricaEntidades;

public class EstadoMuriendoEnemigo extends EstadoEnemigo {
  private int contadorFrames;
  private static final int DURACION_MUERTE = 100; // depende del framerate

  @Override
  public void entrar() {
    SoundManager.playSound(this.toString(), "winddead.wav");
    getEnemigo().spriteAutomatico(ClaveSkinEntidad.MURIENDO);
    contadorFrames = 0;
    /*subiendo = true;
    maxAltura =(int) getEnemigo().getPosY() - 16;
    minAltura = (int) getEnemigo().getPosY();*/
  }

  @Override
  public void actualizar() {
    contadorFrames++;

    /*if(getEnemigo().getPosY() <= maxAltura)
      subiendo = false;

    if(subiendo) {
        float nuevoY = getEnemigo().getPosY() - 2;
        getEnemigo().setPosY(nuevoY);
        System.out.println("subiendo true");
    }
    else {
        System.out.println("subiendo false");
      if(getEnemigo().getPosY() > minAltura) {
        float nuevoY = getEnemigo().getPosY() + 2;
        getEnemigo().setPosY(nuevoY);

        if(nuevoY == (minAltura-2))
          getEnemigo().spriteAutomatico(ClaveSkinEntidad.MUERTO);
      }
      else
      System.out.println("posy: "+getEnemigo().getPosY() + "es menor a minaltura " +minAltura);
    }

    System.out.println("subiendo("+subiendo+"), posy("+getEnemigo().getPosY()+")");
    
    if(!subiendo && getEnemigo().getPosY()==minAltura) {
      getEnemigo().setActivo(false);
    }
    */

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
