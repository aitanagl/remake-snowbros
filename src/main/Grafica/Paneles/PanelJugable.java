package Grafica.Paneles;

import EntidadesJuego.Personaje.Jugador;
import Grafica.ConstantesVistas;
import Hilos.GameLoopThread;
import Interfaces.ControladorVistas;
import Juego.ControladorJuego;
import Juego.EntidadJuego;
import Juego.Nivel.Nivel;
import Observers.*;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class PanelJugable extends PanelVista {
  
  private ControladorJuego controladorJuego;
  private GameLoopThread gameLoopThread; 
  private JPanel panelSuperior;
  private JLabel lblNivel;
  private JLabel lblPuntaje;
  private JLabel lblVidas;
  private ObserverHUD panelHUD;


  public PanelJugable(ControladorVistas controladorVistas) {
    super(controladorVistas);
    setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
    setLayout(null);

    //agregarImagenFondo("src/main/resources/Assets/Sprites/fondo_niveles.png");
    inicializarPanelSuperior();
    
    //this.setComponentZOrder(imagenFondo, getComponentCount()-1);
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
 
  public void registrarControladorJuego(ControladorJuego controlador) {
    this.controladorJuego = controlador;
    
    if(gameLoopThread==null|| !gameLoopThread.isEjecutando()){
      gameLoopThread= new GameLoopThread(controlador);
      gameLoopThread.start();
      System.out.println("GameLoop Thread iniciado");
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
    this.setComponentZOrder(imagenFondo, getComponentCount()-1);
    return observer;
  }

  public ObserverGrafico agregarSilueta(EntidadJuego silueta) {
    ObserverGrafico observer = new Silueta(silueta);
    this.add(observer);
    observer.repaint();
    repaint();
    silueta.agregarObserverGrafico(observer);
    this.setComponentZOrder(imagenFondo, getComponentCount()-1);
    return observer;
  }

  public void limpiar() {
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
  public void setFondo(String ruta) {
    // Si ya hay un fondo, lo quita
    if (imagenFondo != null) {
        this.remove(imagenFondo);
    }
    // Agrega el nuevo fondo
    agregarImagenFondo(ruta);
    // Lo envía atrás de todo
    this.setComponentZOrder(imagenFondo, getComponentCount()-1);
    this.repaint();
  }
}