package Grafica.Paneles;

import java.util.ArrayList;
import java.util.List;

import EntidadesJuego.Personaje.Jugador;
import Fabricas.FabricaSprites;
import Fabricas.FabricaSpritesManager;
import Grafica.ConstantesVistas;
import Helpers.TimerManager;
import Hilos.GameLoopThread;
import Interfaces.ControladorVistas;
import Juego.ControladorJuego;
import Juego.EntidadJuego;
import Juego.Nivel.Nivel;
import Observers.ObserverGrafico;
import Observers.ObserverHUD;
import Observers.Silueta;

public class PanelJugable extends PanelVista {
  
  private ControladorJuego controladorJuego;
  private GameLoopThread gameLoopThread;
  private ObserverHUD panelHUD;
  private FabricaSprites fabricasprites;


  public PanelJugable(ControladorVistas controladorVistas) {
    super(controladorVistas);
    setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
    setLayout(null);
    fabricasprites = FabricaSpritesManager.getfabricasprites();

    agregarImagenFondo(fabricasprites.getFondo());
    inicializarPanelSuperior();
    
    this.setComponentZOrder(imagenFondo, getComponentCount()-1);
    setComponentZOrder(panelHUD, 0);
    panelHUD.repaint();
  }
  
  private void inicializarPanelSuperior() {
    panelHUD = new ObserverHUD();
    panelHUD.setBounds(0, 0, ConstantesVistas.PANEL_ANCHO, 50);
    this.add(panelHUD);
  }

  public void registrarJugador(Jugador jugador) {
    jugador.agregarObserverEstado(panelHUD);
    
    panelHUD.actualizarPuntaje(jugador.getPuntaje());
    panelHUD.actualizarVidas(jugador.getVidas());
  }
  
  public void registrarNivel(Nivel nivel) {
    nivel.agregarObserverNivel(panelHUD);
    int nivelReal = controladorJuego.getModoDeJuego().getNumeroNivelActual();
    panelHUD.actualizarNumeroNivel(nivelReal);
  }
 
  public void registrarControladorJuego(ControladorJuego controlador) {
    this.controladorJuego = controlador;
    panelHUD.setControlador(controlador);
    if(gameLoopThread==null|| !gameLoopThread.isEjecutando()){
      gameLoopThread= new GameLoopThread(controlador);
      gameLoopThread.start();
      System.out.println("GameLoop Thread iniciado");
    }
  }

  public ObserverGrafico agregarElemento(EntidadJuego entidadLogica) {
    ObserverGrafico observer = new Silueta(entidadLogica);
    this.add(observer);
    entidadLogica.agregarObserverGrafico(observer);
    observer.actualizar();
    this.setComponentZOrder(imagenFondo, getComponentCount()-1);
    this.revalidate();
    this.repaint();
    
    return observer;
  }

  public ObserverGrafico agregarJugador(EntidadJuego entidadJugador) {
    ObserverGrafico observer = new Silueta(entidadJugador);
    this.add(observer);
    observer.repaint();
    repaint();
    this.setComponentZOrder(imagenFondo, getComponentCount()-1);
    return observer;
  }

  public ObserverGrafico agregarSilueta(EntidadJuego silueta) {
    return agregarElemento(silueta);
  }

  public void limpiar() {
    this.removeAll();
    repaint();
  }

  public void detenerActualizacion() {
    if(gameLoopThread!=null && gameLoopThread.isEjecutando()){
      gameLoopThread.detener();
      System.out.println("GameLoop thread detenido");
    }
  }

  public void reanudarActualizacion() {
    if(gameLoopThread!=null && !gameLoopThread.isEjecutando()){
      gameLoopThread=new GameLoopThread(controladorJuego);
      gameLoopThread.start();
      System.out.println("GameLoop thread reanudado");
    }
  }
  public void eliminarElemento(EntidadJuego entidad) {
    if (entidad == null || entidad.getObservadoresGrafico() == null) {
      return;
    }
    
    List<ObserverGrafico> observersCopy = 
      new ArrayList<>(entidad.getObservadoresGrafico());
    
    for (ObserverGrafico observer : observersCopy) {
      observer.removerDelContenedor(this);
    }
    
    if (!observersCopy.isEmpty()) {
      this.revalidate();
    }
  }

  public void registrarTimer(TimerManager timerManager) {
    if (timerManager != null) {
      timerManager.setObserverHUD(panelHUD);
    }
  }

}