package Grafica;

import javax.swing.JFrame;
import javax.swing.JPanel;

import EntidadesJuego.Personaje.Jugador;
import Interfaces.ControladorGrafica;
import Interfaces.ControladorVistas;
import Interfaces.EntidadJugador;
import Interfaces.EntidadLogica;

import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;

import Juego.ControladorJuego;
import Observers.Observer;
import Observers.ObserverMuerte;

public class GUI implements ControladorVistas, ControladorGrafica, ObserverMuerte, KeyListener{
  protected PanelRanking panelRanking;
  protected PanelJugable panelJugable;
  protected JPanel panelPruebas;
  protected PanelMenu panelMenu;
  protected JFrame pantalla;
  protected ControladorJuego controladorJuego;


  public GUI(){
    panelMenu = new PanelMenu(this);
    panelJugable = new PanelJugable(this);
    panelRanking = new PanelRanking(this);
    configurarPantalla();
  }

  protected void configurarPantalla(){
    pantalla = new JFrame("SNOW BROS: Comision 1");
    pantalla.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    pantalla.setResizable(false);
    pantalla.setSize(ConstantesVistas.PANEL_ANCHO,ConstantesVistas.PANEL_ALTO);
    pantalla.setLocationRelativeTo(null);
    pantalla.setVisible(true);
    pantalla.setFocusable(true);
    mostrar_pantalla_menu();
  }

  protected void registrarOyentesVentana(){}

  public void mostrar_pantalla_menu(){
    pantalla.setContentPane(panelMenu);
    pantalla.revalidate();
    pantalla.repaint();
  }

  public void mostrar_pantalla_jugable(){
    pantalla.setContentPane(panelJugable);
    pantalla.revalidate();
    pantalla.repaint();
    panelJugable.requestFocusInWindow();
  }

  public void mostrar_pantalla_ranking(){
    pantalla.setContentPane(panelRanking);
    pantalla.revalidate();
    pantalla.repaint();
  }

  @Override
  public void registrar_controlador_juego(ControladorJuego controlador_juego) {
    this.controladorJuego = controlador_juego;
    panelJugable.registrarControladorJuego(controlador_juego);
  }

 public void mostrar_pantalla_fin_juego() {
    // crear un panel de fin de juego o volver al menú
    mostrar_pantalla_menu();
  }


 @Override
  public Observer registrar_entidad(EntidadLogica entidad_logica){
    Observer obs= panelJugable.agregarElemento(entidad_logica);
    pantalla.revalidate();
    pantalla.repaint();
    return obs;
  }

  @Override
  public Observer registrar_jugador(EntidadJugador entidad_jugador) {
    Observer obs = panelJugable.agregarJugador(entidad_jugador);
    pantalla.revalidate();
    pantalla.repaint();
    return obs;
  }

  @Override
  public Observer registrar_silueta(EntidadLogica silueta) {
    Observer obs = panelJugable.agregarSilueta(silueta);
    pantalla.revalidate();
    pantalla.repaint();
    return obs;
  }

  // Métodos de ControladorVistas
  @Override
  public void accionar_inicio_juego() {
    if(controladorJuego != null) {
      mostrar_pantalla_jugable();
      controladorJuego.iniciarPartida();
    }
  }

  @Override
  public void accionar_pantalla_puntajes() {
    mostrar_pantalla_ranking();
  }

  @Override
  public void accionar_pantalla_modo_juego() {
    // Implementar si tienes un panel de selección de modo
    System.out.println("Accionar pantalla modo de juego");
  }

  @Override
  public void cambiar_modo_juego(int modo) {
    // Implementar cambio de modo si es necesario
    System.out.println("Cambiar modo de juego: " + modo);
  }

  // Métodos auxiliares (mantener compatibilidad con código anterior)
  public void accionarJuego(){
    accionar_inicio_juego();
  }
  
  public void accionarRanking(){
    accionar_pantalla_puntajes();
  }

//Implementacion de KeyListener
  @Override
  public void keyPressed(KeyEvent keyevent) {
    controladorJuego.teclaPresionada(keyevent.getKeyCode());
  }

  @Override
  public void keyTyped(KeyEvent keyevent) {
    //TO DO?
  }

  @Override
  public void keyReleased(KeyEvent keyevent) {
    //TO DO
  }


  @Override
  public void muereJugador(Jugador jugador) {
    // TODO
    //AQUI HAY QUE DETENER LA PARTIDA
  }
}
