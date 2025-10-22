package Grafica;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.swing.Timer;

import CapaLogica.SoundManager;
import Interfaces.ControladorVistas;
import Interfaces.EntidadJugador;
import Interfaces.EntidadLogica;
import Juego.ControladorJuego;
import Observers.Observer;
import Observers.ObserverGrafico;

public class PanelJugable extends PanelVista {
  
  private List<ObserverGrafico> observadores;
  private ControladorJuego controladorJuego;
  private Timer timerActualizacion;

  protected PanelJugable(ControladorVistas controladorVistas) {
    super(controladorVistas);
    observadores = new ArrayList<>();
    setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
    setLayout(null); // Layout absoluto para posicionamiento manual
    agregarImagenFondo("Assets/Sprites/fondo_nivel_1.png");
    iniciarTimerActualizacion();
    this.setComponentZOrder(imagenFondo, getComponentCount()-1);
    SoundManager.playSound("02 Yukidama-Ondo (Stage 1, 3).wav");
  }

  private void iniciarTimerActualizacion() {
    timerActualizacion = new Timer(16, e -> { // ~60 FPS
      if(controladorJuego != null) {
        controladorJuego.actualizar(0.016f);
      }
    });
  }

  public void registrarControladorJuego(ControladorJuego controlador) {
    this.controladorJuego = controlador;
    if(!timerActualizacion.isRunning()) {
      timerActualizacion.start();
    }
  }

  public Observer agregarElemento(EntidadLogica entidadLogica) {
    ObserverGrafico observer = new ObserverGrafico(entidadLogica);
    observadores.add(observer);
    add(observer); // Agregar al panel para que sea visible
    observer.repaint();
    repaint();
    entidadLogica.agregarObserver(observer);
    entidadLogica.agregarObserverGrafico(observer);
    this.setComponentZOrder(imagenFondo, getComponentCount()-1);
    return observer;
  }

  public Observer agregarJugador(EntidadJugador entidadJugador) {
    ObserverGrafico observer = new ObserverGrafico(entidadJugador);
    observadores.add(observer);
    add(observer);
    observer.repaint();
    repaint();
    entidadJugador.agregarObserver(observer);
    entidadJugador.agregarObserverGrafico(observer);
    this.setComponentZOrder(imagenFondo, getComponentCount()-1);
    return observer;
  }

  public Observer agregarSilueta(EntidadLogica silueta) {
    ObserverGrafico observer = new ObserverGrafico(silueta);
    observadores.add(observer);
    add(observer);
    observer.repaint();
    repaint();
    silueta.agregarObserver(observer);
    silueta.agregarObserverGrafico(observer);
    this.setComponentZOrder(imagenFondo, getComponentCount()-1);
    return observer;
  }

  public void limpiar() {
    for(ObserverGrafico obs : observadores) {
      remove(obs);
    }
    observadores.clear();
    repaint();
  }

  public void detenerActualizacion() {
    if(timerActualizacion != null && timerActualizacion.isRunning()) {
      timerActualizacion.stop();
    }
  }

  public void reanudarActualizacion() {
    if(timerActualizacion != null && !timerActualizacion.isRunning()) {
      timerActualizacion.start();
    }
  }
}