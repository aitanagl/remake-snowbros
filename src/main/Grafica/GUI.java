package Grafica;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import EntidadesJuego.Personaje.Jugador;
import Fabricas.FabricaSprites;
import Fabricas.FabricaSpritesManager;
import Grafica.Paneles.PanelCongratulations;
import Grafica.Paneles.PanelGameOver;
import Grafica.Paneles.PanelJugable;
import Grafica.Paneles.PanelMenu;
import Grafica.Paneles.PanelModoClasico;
import Grafica.Paneles.PanelModoContraReloj;
import Grafica.Paneles.PanelModoJuego;
import Grafica.Paneles.PanelModoSupervivencia;
import Grafica.Paneles.PanelNombreJugador;
import Grafica.Paneles.PanelRanking;
import Helpers.InputHandler;
import Helpers.SoundManager;
import Helpers.TimerManager;
import Helpers.TransicionManager;
import Interfaces.ControladorGrafica;
import Interfaces.ControladorVistas;
import Juego.ControladorJuego;
import Juego.EntidadJuego;
import Juego.Nivel.Nivel;
import Juego.Ranking.PuntajeJugador;
import Juego.Ranking.Ranking;
import Observers.ObserverGrafico;
import Observers.ObserverMuerte;

public class GUI implements ControladorVistas, ControladorGrafica, ObserverMuerte {
  protected PanelRanking panelRanking;
  protected PanelJugable panelJugable;
  protected PanelModoJuego panelModoJuego;
  protected PanelModoClasico panelModoClasico;
  protected PanelModoContraReloj PanelModoContraReloj;
  protected PanelModoSupervivencia panelModoSupervivencia;
  protected PanelGameOver panelGameOver;
  protected PanelCongratulations panelCongratulations;
  protected PanelNombreJugador panelNombreJugador;
  protected TransicionManager transicionManager;
  protected PanelMenu panelMenu;
  protected JFrame pantalla;
  protected ControladorJuego controladorJuego;
  protected Ranking ranking;
  protected InputHandler inputHandler;
  protected FabricaSprites fabricasprites;

  private String modoActual;
  
  public GUI(){
    panelMenu = new PanelMenu(this);
    panelJugable = new PanelJugable(this);
    panelRanking = new PanelRanking(this);
    panelModoJuego = new PanelModoJuego(this);
    panelModoClasico = new PanelModoClasico(this);
    PanelModoContraReloj = new PanelModoContraReloj(this);
    panelModoSupervivencia = new PanelModoSupervivencia(this);
    panelGameOver = new PanelGameOver(this);
    configurarPantalla();
  }

  protected void configurarPantalla(){
    pantalla = new JFrame("SNOW BROS: Comision 01");
    pantalla.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    pantalla.setResizable(false);
    pantalla.setSize(ConstantesVistas.PANEL_ANCHO,ConstantesVistas.PANEL_ALTO);
    pantalla.setLocationRelativeTo(null);
    pantalla.setVisible(true);
    pantalla.setFocusable(true);
    pantalla.addKeyListener(inputHandler);
    
    transicionManager = new TransicionManager(pantalla.getLayeredPane());

    mostrarPantalla(panelMenu);
  }

  public void mostrarPantalla(JPanel panel){
    pantalla.setContentPane(panel);
    pantalla.revalidate();
    pantalla.repaint();
    if(panel == panelJugable){
    }
  }

  public void mostrarPantallaMenu(){
    pantalla.setContentPane(panelMenu);   
    pantalla.revalidate();
    pantalla.repaint();
  }
  public void mostrarPantallaJugable() {
    pantalla.setContentPane(panelJugable);
    pantalla.revalidate();
    pantalla.repaint();

    panelJugable.setFocusable(true);
    panelJugable.requestFocusInWindow();
    panelJugable.addKeyListener(inputHandler);
  }

  public void mostrarPantallaModoJuego(){
    pantalla.setContentPane(panelModoJuego);
    pantalla.revalidate();
    pantalla.repaint();
  }

  
  private void mostrarPantallaClasico() {
    pantalla.setContentPane(panelModoClasico);
    pantalla.revalidate();
    pantalla.repaint();
  }

  private void mostrarPantallaContraReloj() {
    pantalla.setContentPane(PanelModoContraReloj);
    pantalla.revalidate();
    pantalla.repaint();
  }

  private void mostrarPantallaSupervivencia() {
    pantalla.setContentPane(panelModoSupervivencia);
    pantalla.revalidate();
    pantalla.repaint();
  }

  public void mostrarPantallaRanking(){
    if (modoActual != null) {
        panelRanking.setModoYActualizar(modoActual);
    }
    pantalla.setContentPane(panelRanking);
    pantalla.revalidate();
    pantalla.repaint();
  }

  public void mostrarPantallaFinJuego(){
    pantalla.setContentPane(panelGameOver);
    pantalla.revalidate();
    pantalla.repaint();
  }

  public void mostrarPantallaGanarJuego(){
    pantalla.setContentPane(panelCongratulations);
    pantalla.revalidate();
    pantalla.repaint();
  }

  public void mostrarPantallaNombreJugador(PuntajeJugador nuevo) {
    panelNombreJugador = new PanelNombreJugador(nuevo, () -> {
      accionarPantallaPuntajes();
    });

    pantalla.setContentPane(panelNombreJugador);
    pantalla.revalidate();
    pantalla.repaint();
  }


  @Override
  public void registrarControladorJuego(ControladorJuego controladorJuego) {
    this.controladorJuego = controladorJuego;
    this.inputHandler = new InputHandler(controladorJuego);
    pantalla.addKeyListener(inputHandler);
    panelJugable.registrarControladorJuego(controladorJuego);
  }

 
  public ObserverGrafico registrarEntidad(EntidadJuego entidadJuego){
    ObserverGrafico obs = panelJugable.agregarElemento(entidadJuego);
   
    obs.actualizar();
    pantalla.revalidate();
    pantalla.repaint();
    return obs;
  }
  @Override
  public ObserverGrafico registrarJugador(Jugador entidadJugador) {
    ObserverGrafico obs = panelJugable.agregarJugador(entidadJugador);
    entidadJugador.agregarObserverMuerte(this);
    obs.actualizar();
    pantalla.revalidate();
    pantalla.repaint();
    return obs;
  }
  @Override
  public ObserverGrafico registrarSilueta(EntidadJuego entidadLogica) {
    return registrarEntidad(entidadLogica);
  }
  protected void registrarOyentesVentana(){}

  private void setModoActual(String modo){
    modoActual = modo;
  }

  public void accionarPantallaMenu() {
    SoundManager.stopAll();
    mostrarPantallaMenu();
  }

  @Override
  public void accionarPanelClasico() {
    setModoActual("Clasico");
    mostrarPantallaClasico();
  }

  public void accionarPanelContraReloj() {
    setModoActual("Contrarreloj");
    mostrarPantallaContraReloj();
  }
  public void accionarPanelSupervivencia() {
    setModoActual("Supervivencia");
    mostrarPantallaSupervivencia();
  }

  public void registrarHUDJugador(Jugador jugador) {
    panelJugable.registrarJugador(jugador);
  }

  public void registrarHUDNivel(Nivel nivel) {
    panelJugable.registrarNivel(nivel);
  }

  @Override
  public void accionarInicioJuego() {
    fabricasprites = FabricaSpritesManager.getfabricasprites();
    SoundManager.stopAll();
    SoundManager.playSound("musicanivel", "musicanivelclasico.wav");
    if (controladorJuego != null) {
      mostrarPantallaJugable();
      Jugador jugador = Jugador.getInstance();
      registrarJugador(jugador);
      registrarHUDJugador(jugador);
      registrarHUDTimer(TimerManager.getInstance());
      //controladorJuego.reiniciarGameLoopThread();
      controladorJuego.iniciarPartida(modoActual);
    } 
  }
  @Override
  public void limpiarPanelJugable() {
    if (panelJugable != null) {
      panelJugable.detenerActualizacion();
      panelJugable.removeAll();
    }
    panelJugable = new PanelJugable(this); 
    panelJugable.registrarControladorJuego(controladorJuego);
    
    panelJugable.addKeyListener(inputHandler);
    panelJugable.setFocusable(true);
    panelJugable.requestFocusInWindow();
  }

  @Override
  public void accionarPantallaPuntajes() {
    SoundManager.stopAll();
    SoundManager.playSound("musicaranking", "musicaranking.wav");
    mostrarPantallaRanking();
  }
  @Override
  public void accionarPantallaModoJuego() {
    SoundManager.stopAll();
    SoundManager.playSound("musicamenu", "musicamenu.wav");
    mostrarPantallaModoJuego();
  }

  @Override
  public void cambiarModoJuego(int modo) {
    System.out.println("Cambiar modo de juego: " + modo); 
  }

  @Override
  public void muereJugador(Jugador jugador) {
    controladorJuego.finalizarPartida();
    
    long puntaje = jugador.getPuntaje();
    String modo = modoActual;
    
    System.out.println("=== PROCESANDO MUERTE DEL JUGADOR ===");

    PuntajeJugador nuevo = new PuntajeJugador("???", puntaje, modo);
    Ranking ranking = Ranking.getInstancia();
    
    SoundManager.stopAll();
    SoundManager.playSound("gameover","gameover.wav");
    
    this.mostrarTransicion(() -> {
      mostrarGifGameOver(() -> {
        accionarPanelGameOver();

        if (ranking.calificaParaTop5(modo, nuevo)) {
          Runnable callback = () -> {
            panelRanking.setModoYActualizar(modo);
            accionarPantallaPuntajes();
          };
          panelNombreJugador = new PanelNombreJugador(nuevo, callback);
          mostrarPantallaNombreJugador(nuevo);
        }
      });
    });
    
    limpiarPanelJugable();
    Jugador.resetInstancia();
  }


  private void mostrarGifGameOver(Runnable callback) {
    JPanel panelGif = new JPanel();
    panelGif.setLayout(null);
    panelGif.setBackground(Color.BLACK);
    panelGif.setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
    ImageIcon gifIcon = new ImageIcon("src/main/resources/Assets/Sprites/fondo_game_over.gif");
    JLabel labelGif = new JLabel(gifIcon);
    int x = (ConstantesVistas.PANEL_ANCHO - gifIcon.getIconWidth()) / 2;
    int y = (ConstantesVistas.PANEL_ALTO - gifIcon.getIconHeight()) / 2;
    labelGif.setBounds(x, y, gifIcon.getIconWidth(), gifIcon.getIconHeight());
    panelGif.add(labelGif);
    pantalla.setContentPane(panelGif);
    pantalla.revalidate();
    pantalla.repaint();
    
    Thread threadEspera = new Thread(() -> {
      try {
        Thread.sleep(5000);
        SwingUtilities.invokeLater(callback);
          
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
    });
    threadEspera.start();
  }

  @Override
  public void juegoTerminado(Jugador jugador) {
    controladorJuego.finalizarPartida();
    
    long puntaje = jugador.getPuntaje();
    String modo = modoActual;

    PuntajeJugador nuevo = new PuntajeJugador("???", puntaje, modo);
    Ranking ranking = Ranking.getInstancia();
    
    
    SoundManager.stopAll();
    SoundManager.playSound("congratulations","wingame.wav");
    
    this.mostrarTransicion(() -> {
      mostrarGifCongratulations(() -> {
        if (ranking.calificaParaTop5(modo, nuevo)) {
          Runnable callback = () -> {
            panelRanking.setModoYActualizar(modo);
            accionarPantallaPuntajes();
          };
          panelNombreJugador = new PanelNombreJugador(nuevo, callback);
          mostrarPantallaNombreJugador(nuevo);
        }
      });
    });
    
    limpiarPanelJugable();
    Jugador.resetInstancia();
  }


  private void mostrarGifCongratulations(Runnable callback) {
    JPanel panelGif = new JPanel();
    panelGif.setLayout(null);
    panelGif.setBackground(Color.BLACK);
    panelGif.setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
    ImageIcon gifIcon = new ImageIcon("src/main/resources/Assets/Sprites/fondo_congratulations.png");
    JLabel labelGif = new JLabel(gifIcon);
    int x = (ConstantesVistas.PANEL_ANCHO - gifIcon.getIconWidth()) / 2;
    int y = (ConstantesVistas.PANEL_ALTO - gifIcon.getIconHeight()) / 2;
    labelGif.setBounds(x, y, gifIcon.getIconWidth(), gifIcon.getIconHeight());
    panelGif.add(labelGif);
    pantalla.setContentPane(panelGif);
    pantalla.revalidate();
    pantalla.repaint();
    
    Thread threadEspera = new Thread(() -> {
      try {
        Thread.sleep(5000);
        SwingUtilities.invokeLater(callback);
          
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
    });
    threadEspera.start();
  }

  private void accionarPanelGameOver() {
    mostrarPantallaFinJuego();
  }

  @Override
  public void repintar() {
    if (pantalla.getContentPane() == panelJugable) {
      panelJugable.repaint();
    }
  }
  
  @Override
  public void eliminarEntidad(EntidadJuego entidad) {
    if (entidad == null) return;
    SwingUtilities.invokeLater(() -> {
      panelJugable.eliminarElemento(entidad);
      
      if (entidad.getObservadoresGrafico() != null) {
        List<ObserverGrafico> observersCopy = new ArrayList<>(entidad.getObservadoresGrafico());
        
        for (ObserverGrafico obs : observersCopy) {
          entidad.eliminarObserverGrafico(obs);
        }
      }
      pantalla.repaint();
    });
  }

  @Override
  public void mostrarTransicion(Runnable cambioDeNivel) {
    if (transicionManager != null) {
      transicionManager.reproducirTransicion(cambioDeNivel);
    }
  }

  @Override
  public void registrarHUDTimer(TimerManager timerManager) {
    panelJugable.registrarTimer(timerManager);
  }
  
}
