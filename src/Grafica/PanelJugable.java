package Grafica;

import java.util.ArrayList;
import java.util.List;

import javax.swing.Timer;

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

  protected PanelJugable(ControladorVistas controlador_vistas) {
    super(controlador_vistas);
    observadores = new ArrayList<>();
    setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
    setLayout(null); // Layout absoluto para posicionamiento manual
    agregarImagenFondo("Assets/Sprites/fondo_nivel_1.png");
    iniciarTimerActualizacion();
    this.setComponentZOrder(imagenFondo, this.getComponentCount() - 1);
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

  public Observer agregarElemento(EntidadLogica entidad_logica) {
    ObserverGrafico observer = new ObserverGrafico(entidad_logica);
    observadores.add(observer);
    add(observer); // Agregar al panel para que sea visible
    entidad_logica.agregarObserverGrafico(observer);
    return observer;
  }

  public Observer agregarJugador(EntidadJugador entidad_jugador) {
    ObserverGrafico observer = new ObserverGrafico(entidad_jugador);
    observadores.add(observer);
    add(observer);
    entidad_jugador.agregarObserverGrafico(observer);
    return observer;
  }

  public Observer agregarSilueta(EntidadLogica silueta) {
    ObserverGrafico observer = new ObserverGrafico(silueta);
    observadores.add(observer);
    add(observer);
    silueta.agregarObserverGrafico(observer);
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