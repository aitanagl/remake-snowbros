package Grafica;

import CapaLogica.SoundManager;
import EntidadesJuego.Personaje.Jugador;
import Interfaces.ControladorGrafica;
import Interfaces.ControladorVistas;
import Interfaces.EntidadJugador;
import Interfaces.EntidadLogica;
import Juego.ControladorJuego;
import Juego.Juego;
import Juego.ModoClasico;
import Juego.ModoDeJuego;
import Juego.Nivel.GeneradorNivelClasico;
import Observers.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class GUI implements ControladorVistas, ControladorGrafica, ObserverMuerte, KeyListener{
  protected PanelRanking panelRanking;
  protected PanelJugable panelJugable;
  protected JPanel panelPruebas;
  protected PanelMenu panelMenu;
  protected JFrame pantalla;
  protected ControladorJuego controladorJuego;
  protected GeneradorNivelClasico controlador;
  protected ModoDeJuego modoDeJuego = new ModoClasico();
  protected Juego juego;
  
  

  public GUI(){
    controlador = new GeneradorNivelClasico();
    controladorJuego = new Juego(this);
    controladorJuego.seleccionarModo(modoDeJuego);
    panelMenu = new PanelMenu(this);
    panelJugable = new PanelJugable(this);
    panelRanking = new PanelRanking(this);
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
    pantalla.addKeyListener(this);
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
    panelJugable.addKeyListener(this);
  }


  public void mostrarPantallaRanking(){
    pantalla.setContentPane(panelRanking);
    pantalla.revalidate();
    pantalla.repaint();
  }
   public void mostrarPantallaFinJuego() {}


  //registros
  @Override
  public void registrarControladorJuego(ControladorJuego controladorJuego) {
    this.controladorJuego = controladorJuego;
    panelJugable.registrarControladorJuego(controladorJuego);
  }
 @Override
  public ObserverGrafico registrarEntidad(EntidadLogica entidadLogica){
    ObserverGrafico obs= panelJugable.agregarElemento(entidadLogica);
    obs.actualizar();
    pantalla.revalidate();
    pantalla.repaint();
    return obs;
  }
  @Override
  public ObserverGrafico registrarJugador(EntidadJugador entidadJugador) {
    ObserverGrafico obs = panelJugable.agregarJugador(entidadJugador);
    obs.actualizar();
    pantalla.revalidate();
    pantalla.repaint();
    return obs;
  }
  @Override
  public ObserverGrafico registrarSilueta(EntidadLogica silueta) {
    ObserverGrafico obs = panelJugable.agregarSilueta(silueta);
    obs.actualizar();
    pantalla.revalidate();
    pantalla.repaint();
    return obs;
  }
  protected void registrarOyentesVentana(){}


  //accionar paneles

  public void accionarPantallaMenu() {
    mostrarPantallaMenu();
  }

  @Override
  public void accionarInicioJuego() {
    SoundManager.playSound("juego", "02 Yukidama-Ondo (Stage 1, 3).wav");
    if(controladorJuego != null) {
      mostrarPantallaJugable();
      controladorJuego.iniciarPartida();
    }
  }
    @Override
  public void accionarPantallaPuntajes() {
    mostrarPantallaRanking();
  }
  @Override
  public void accionarPantallaModoJuego() {
    // Implementar
    System.out.println("Accionar pantalla modo de juego");
  }
  @Override
  public void cambiarModoJuego(int modo) {
    // Implementar cambio de modo
    System.out.println("Cambiar modo de juego: " + modo);
  }

//Implementacion de KeyListener
  @Override
  public void keyPressed(KeyEvent keyevent) {
    controladorJuego.teclaPresionada(keyevent.getKeyCode());
  }

  @Override
  public void keyTyped(KeyEvent keyevent) {
    controladorJuego.teclaTypeada(keyevent.getKeyCode());
  }
  
  @Override
  public void keyReleased(KeyEvent keyevent) {
    controladorJuego.teclaSoltada(keyevent.getKeyCode());
  }


  @Override
  public void muereJugador(Jugador jugador) {
    // TODO
    //AQUI HAY QUE DETENER LA PARTIDA
  }
}
