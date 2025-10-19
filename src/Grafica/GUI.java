package Grafica;

import javax.swing.JFrame;
import javax.swing.JPanel;

import java.awt.event.ActionEvent;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;

import Juego.ControladorJuego;
import Juego.EntidadJugador;
import Juego.EntidadLogica;

public class GUI implements ControladorVistas, ControladorGrafica, KeyListener{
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
    pantalla.setLocationRelativeTo(panelJugable);
    pantalla.setVisible(true);
    pantalla.setFocusable(true);
    mostrar_pantalla_menu();
  }

  protected void registrarOyentesVentana(){}
  
  public void registrarControladorJuego(ControladorJuego controladorJuego){
    this.controladorJuego = controladorJuego;
  }

  public void mostrar_pantalla_menu(){
    pantalla.setContentPane(panelMenu);
    //refresh();
  }

  public void mostrar_pantalla_jugable(){
    pantalla.setContentPane(panelJugable);
  }

  public void mostrar_pantalla_ranking(){
    pantalla.setContentPane(panelRanking);
  }

  public Observer registrar_entidad(EntidadLogica entidad_logica){
    Observer observer = panelJugable.agregarElemento(entidad_logica);
    //refresh();
    return observer;
  }

  public void accionarJuego(){
    mostrar_pantalla_jugable();
  }
  public void accionarRanking(){
    mostrar_pantalla_ranking();
  }

  @Override
  public void registrar_controlador_juego(ControladorJuego controlador_juego) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'registrar_controlador_juego'");
  }



  @Override
  public void mostrar_pantalla_fin_juego() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'mostrar_pantalla_fin_juego'");
  }


  @Override
  public Observer registrar_jugador(EntidadJugador entidad_jugador) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'registrar_jugador'");
  }

  @Override
  public Observer registrar_silueta(EntidadLogica silueta) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'registrar_silueta'");
  }

  @Override
  public void accionar_inicio_juego() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'accionar_inicio_juego'");
  }

  @Override
  public void accionar_pantalla_puntajes() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'accionar_pantalla_puntajes'");
  }

  @Override
  public void accionar_pantalla_modo_juego() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'accionar_pantalla_modo_juego'");
  }

  @Override
  public void cambiar_modo_juego(int modo) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'cambiar_modo_juego'");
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
}
