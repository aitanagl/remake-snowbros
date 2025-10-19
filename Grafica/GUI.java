package Grafica;

import javax.swing.JFrame;
import javax.swing.JPanel;

import Juego.ControladorJuego;
import Juego.EntidadLogica;

public class GUI implements ControladorVistas, ControladorGrafica{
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
    refresh();
  }

  public void mostrar_pantalla_jugable(){
    pantalla.setContentPane(panelJugable);
  }

  public void mostrar_pantalla_ranking(){
    pantalla.setContentPane(panelRanking);
  }

  public Observer registerGameElement(EntidadLogica entidad){
    Observer observer = panelJugable.agregarElemento(entidad);
    refresh();
    return observer;
  }

  public void accionarJuego(){
    mostrar_pantalla_jugable();
  }
  public void accionarRanking(){
    mostrar_pantalla_ranking();
  }
  
}
