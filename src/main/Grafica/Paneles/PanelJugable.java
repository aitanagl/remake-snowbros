package Grafica.Paneles;

import Interfaces.ControladorVistas;
import Interfaces.ControladorGrafica;
import Interfaces.EntidadJugador;
 
import Juego.ControladorJuego;
import Juego.EntidadJuego;
import Juego.Nivel.Nivel;
import Observers.*;
import EntidadesJuego.Personaje.Jugador;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;

import Grafica.ConstantesVistas;

import javax.swing.*;
import java.awt.*;
public class PanelJugable extends PanelVista {
  
  private ControladorJuego controladorJuego;
  private Timer timerActualizacion; 
  private JPanel panelSuperior;
  private JLabel lblNivel;
  private JLabel lblPuntaje;
  private JLabel lblVidas;
  private ObserverHUD panelHUD;


  public PanelJugable(ControladorVistas controladorVistas) {
    super(controladorVistas);
    setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
    setLayout(null);

    agregarImagenFondo("src/main/resources/Assets/Sprites/fondo_niveles.png");
    inicializarPanelSuperior();
    iniciarTimerActualizacion();
    this.setComponentZOrder(imagenFondo, getComponentCount()-1);
    setComponentZOrder(panelHUD, 0);
    panelHUD.repaint();
  }
     private void inicializarPanelSuperior() {
    panelHUD = new ObserverHUD();
    panelHUD.setBounds(0, 0, ConstantesVistas.PANEL_ANCHO, 50);
    this.add(panelHUD);
  }

  // Conectar el jugador con el HUD
  public void registrarJugador(Jugador jugador) {
    jugador.agregarObserverEstado(panelHUD);
    
    // Actualizar valores iniciales
    panelHUD.actualizarPuntaje(jugador.getPuntaje());
    panelHUD.actualizarVidas(jugador.getVidas());
  }
  
  // Conectar el nivel con el HUD
  public void registrarNivel(Nivel nivel) {
    nivel.agregarObserverNivel(panelHUD);
    
    // Actualizar valor inicial
    panelHUD.actualizarNumeroNivel(nivel.getNumeroNivel());
  }
  private void iniciarTimerActualizacion() {
    timerActualizacion = new Timer(16, e -> {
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

  public ObserverGrafico agregarElemento(EntidadJuego entidadLogica) {
    ObserverGrafico observer = new Silueta(entidadLogica);
    this.add(observer); // Agregar al panel para que sea visible
    observer.repaint();
    repaint();
    //entidadLogica.agregarObserver(observer);
    entidadLogica.agregarObserverGrafico(observer);
    this.setComponentZOrder(imagenFondo, getComponentCount()-1);
    return observer;
  }

  public ObserverGrafico agregarJugador(EntidadJuego entidadJugador) {
    ObserverGrafico observer = new Silueta(entidadJugador);
    this.add(observer);
    observer.repaint();
    repaint();
    //entidadJugador.agregarObserver(observer);
    //entidadJugador.agregarObserverGrafico(observer);
    this.setComponentZOrder(imagenFondo, getComponentCount()-1);
    return observer;
  }

  public ObserverGrafico agregarSilueta(EntidadJuego silueta) {
    ObserverGrafico observer = new Silueta(silueta);
    this.add(observer);
    observer.repaint();
    repaint();
    //silueta.agregarObserver(observer);
    silueta.agregarObserverGrafico(observer);
    this.setComponentZOrder(imagenFondo, getComponentCount()-1);
    return observer;
  }

  public void limpiar() {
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