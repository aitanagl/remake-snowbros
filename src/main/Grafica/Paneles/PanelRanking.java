package Grafica.Paneles;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

import Grafica.ConstantesVistas;
import Interfaces.ControladorVistas;
import Juego.Ranking.PuntajeJugador;
import Juego.Ranking.Ranking;

public class PanelRanking extends PanelVista {
  protected JPanel panelRanking;
  protected JButton botonInicio;
  protected ImageIcon botonInicioImagen;
  protected Ranking ranking;
  protected JPanel panelPuntajes;

  public PanelRanking(ControladorVistas controlador_vistas) {
    super(controlador_vistas);
    setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
    setLayout(null);
    agregarImagenFondo("src/main/resources/Assets/Sprites/pantalla_inicio.png");
    botonInicioImagen = new ImageIcon("src/main/resources/Assets/Sprites/Botones/boton_inicio.png");
    ranking = Ranking.getInstance();
    agregarPanelPuntajes();
    agregarBotonInicio();
    this.setComponentZOrder(imagenFondo, getComponentCount() - 1);
  }

  private void agregarPanelPuntajes() {
    panelPuntajes = new JPanel() {
      @Override
      protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        dibujarRanking((Graphics2D) g);
      }
    };
    panelPuntajes.setOpaque(false);
    panelPuntajes.setBounds(100, 100, ConstantesVistas.PANEL_ANCHO - 200, 300);
    this.add(panelPuntajes);
  }

  private void dibujarRanking(Graphics2D g) {
    g.setColor(Color.WHITE);
    g.setFont(new Font("ArcadeClassic", Font.BOLD, 40));
    
    int y = 50;
    g.drawString("TOP 5 RANKING", 50, y);
    
    g.setFont(new Font("ArcadeClassic", Font.BOLD, 25));
    y += 60;
    
    java.util.List<PuntajeJugador> top5 = ranking.getTop5();
    
    if (top5.isEmpty()) {
      g.setColor(new Color(200, 200, 200));
      g.drawString("Sin puntajes aún", 50, y);
    } else {
      for (PuntajeJugador puntaje : top5) {
        String linea = String.format("%d. %s - %d pts", 
          puntaje.getPosicion(), 
          puntaje.getNombre() != null ? puntaje.getNombre() : "Anónimo", 
          puntaje.getPuntaje());
        
        // Color según posición
        if (puntaje.getPosicion() == 1) {
          g.setColor(new Color(255, 215, 0)); // Oro
        } else if (puntaje.getPosicion() == 2) {
          g.setColor(new Color(192, 192, 192)); // Plata
        } else if (puntaje.getPosicion() == 3) {
          g.setColor(new Color(205, 127, 50)); // Bronce
        } else {
          g.setColor(Color.WHITE);
        }
        
        g.drawString(linea, 50, y);
        y += 40;
      }
    }
  }

  protected void agregarBotonInicio() {
    botonInicio = new JButton("Inicio");
    decorarBotonInicio();
    registrarOyenteBotonIniciiar();
    this.add(botonInicio);
  }

  protected void decorarBotonInicio() {
    botonInicio.setOpaque(isOpaque());
    botonInicio.setBackground(Color.black);
    botonInicio.setBorderPainted(getFocusTraversalKeysEnabled());
    botonInicio.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 100, ConstantesVistas.PANEL_ALTO - 100, 200, 50);
  }

  protected void registrarOyenteBotonIniciiar() {
    botonInicio.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
        controladorVistas.accionarPantallaMenu();
      }
    });
  }

  @Override
  public void setVisible(boolean aFlag) {
    super.setVisible(aFlag);
    if (aFlag) {
      panelPuntajes.repaint();
    }
  }
}
