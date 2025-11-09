package Grafica;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JFrame;
import javax.swing.JPanel;

import CapaLogica.SoundManager;
import EntidadesJuego.Personaje.Jugador;
import Grafica.Paneles.PanelGameOver;
import Grafica.Paneles.PanelJugable;
import Grafica.Paneles.PanelMenu;
import Grafica.Paneles.PanelModoClasico;
import Grafica.Paneles.PanelModoContraReloj;
import Grafica.Paneles.PanelModoJuego;
import Grafica.Paneles.PanelModoSupervivencia;
import Grafica.Paneles.PanelRanking;
import Interfaces.ControladorGrafica;
import Interfaces.ControladorVistas;
import Juego.ControladorJuego;
import Juego.EntidadJuego;
import Juego.Juego;
import Juego.Nivel.Nivel;
import Juego.Ranking.Ranking;
import Juego.ModoClasico;
import Juego.ModoContrarreloj;
import Juego.ModoSupervivencia;
import Juego.ModoDeJuego;
import Observers.ObserverGrafico;
import Observers.ObserverMuerte;

public class GUI implements ControladorVistas, ControladorGrafica, ObserverMuerte, KeyListener {
  protected PanelRanking panelRanking;
  protected PanelJugable panelJugable;
  protected PanelModoJuego panelModoJuego;
  protected PanelModoClasico panelModoClasico;
  protected PanelModoContraReloj PanelModoContraReloj;
  protected PanelModoSupervivencia panelModoSupervivencia;
  protected PanelGameOver panelGameOver;
  protected JPanel panelPruebas;
  protected PanelMenu panelMenu;
  protected JFrame pantalla;
  protected ControladorJuego controladorJuego;
  protected Ranking ranking;
  
  public GUI(){
    controladorJuego = new Juego(this);
   
    panelMenu = new PanelMenu(this);
    panelJugable = new PanelJugable(this);
    panelRanking = new PanelRanking(this);
    panelModoJuego = new PanelModoJuego(this);
    panelModoClasico = new PanelModoClasico(this);
    PanelModoContraReloj = new PanelModoContraReloj(this);
    panelModoSupervivencia = new PanelModoSupervivencia(this);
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
    pantalla.setContentPane(panelRanking);
    pantalla.revalidate();
    pantalla.repaint();
  }

  public void mostrarPantallaFinJuego(){
    pantalla.setContentPane(panelGameOver);
    pantalla.revalidate();
    pantalla.repaint();
  }

  @Override
  public void registrarControladorJuego(ControladorJuego controladorJuego) {
    this.controladorJuego = controladorJuego;
    panelJugable.registrarControladorJuego(controladorJuego);
  }
 
  public ObserverGrafico registrarEntidad(EntidadJuego entidadJuego){
    ObserverGrafico obs = panelJugable.agregarElemento(entidadJuego);
    entidadJuego.agregarObserverGrafico(obs);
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
    ObserverGrafico obs = panelJugable.agregarSilueta(entidadLogica);
    obs.actualizar();
    pantalla.revalidate();
    pantalla.repaint();
    return obs;
  }
  protected void registrarOyentesVentana(){}


  public void accionarPantallaMenu() {
    mostrarPantallaMenu();
  }

  @Override
  public void accionarPanelClasico() {
    mostrarPantallaClasico();
  }

  public void accionarPanelContraReloj() {
    mostrarPantallaContraReloj();
  }
  public void accionarPanelSupervivencia() {
    mostrarPantallaSupervivencia();
  }


  public void registrarHUDJugador(Jugador jugador) {
    panelJugable.registrarJugador(jugador);
  }

@Override
  public void registrarHUDNivel(Nivel nivel) {
    panelJugable.registrarNivel(nivel);
  }


 @Override
  public void accionarInicioJuego() {
      SoundManager.playSound("juego", "02 Yukidama-Ondo (Stage 1, 3).wav");
      if(controladorJuego != null) {
          // Obtiene el modo de juego actual (que ya fue seleccionado)
          ModoDeJuego modo = controladorJuego.getModoJuego();
          if (modo != null && modo.getRutaFondo() != null) {
            // Establece el fondo correcto en el panel jugable
            panelJugable.setFondo(modo.getRutaFondo());
          } else {
            // Fallback por si algo falla
            panelJugable.setFondo("src/main/resources/Assets/Sprites/fondo_niveles.png");
          }
          mostrarPantallaJugable();
          registrarHUDJugador(Jugador.getInstance());  // ✅ ESTO LLAMA A registrarJugador()
          controladorJuego.iniciarPartida();
      }
  }

  @Override
  public void accionarPantallaPuntajes() {
    mostrarPantallaRanking();
  }
  @Override
  public void accionarPantallaModoJuego() {
    mostrarPantallaModoJuego();
  }
  @Override
  public void cambiarModoJuego(int modo) {
    ModoDeJuego nuevoModo = null;
        switch (modo) {
            case 1: // 1 = Clasico
                nuevoModo = new ModoClasico();
                break;
            case 2: // 2 = Contrarreloj
                nuevoModo = new ModoContrarreloj();
                break;
            case 3: // 3 = Supervivencia
                nuevoModo = new ModoSupervivencia();
                break;
        }
        
        if (nuevoModo != null && controladorJuego != null) {
            controladorJuego.seleccionarModo(nuevoModo);
        } else {
            System.err.println("Error: No se pudo seleccionar el modo de juego.");
        }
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

  @Override
  public void actualizar() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'actualizar'");
  }
  @Override
  public void repintar() {
    // Solo repinta si estamos en la pantalla jugable
    if (pantalla.getContentPane() == panelJugable) {
        panelJugable.repaint();
    }
  }
}
