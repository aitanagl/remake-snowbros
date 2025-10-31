package Grafica.Paneles;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;
import javax.swing.ImageIcon;
import javax.swing.JButton;

import CapaLogica.SoundManager;
import Grafica.ConstantesVistas;
import Interfaces.ControladorVistas;

public class PanelModoClasico extends PanelVista {
  protected ImageIcon botonClasicoImagen;
  protected ImageIcon botonRankingImagen;
  protected JButton botonRankings;
  protected JButton botonInicio;
  

  public PanelModoClasico(ControladorVistas controladorVistas) {
    super(controladorVistas);
		setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		setLayout(null);
		agregarImagenFondo("src/main/resources/Assets/Sprites/pantalla_inicio.png");
		botonClasicoImagen = new ImageIcon("src/main/resources/Assets/Sprites/Botones/boton_clasico.png");
		botonRankingImagen = new ImageIcon("src/main/resources/Assets/Sprites/Botones/boton_ranking.png");
		agregarBotonInicio();
		agregarBotonRanking();
		this.setComponentZOrder(imagenFondo, getComponentCount()-1);
  }


  private void agregarBotonRanking() {
    botonRankings = new JButton("RANKING");
		decorarBotonRanking();
		registrarOyenteBotonRanking();
		this.add(botonRankings);
  }


  private void decorarBotonRanking() {
    botonRankings.setOpaque(true);
   	botonRankings.setBackground(Color.BLACK); 
    botonRankings.setIcon(botonRankingImagen);
    botonRankings.setBorderPainted(getFocusTraversalKeysEnabled());
    botonRankings.setBorder(null);
    botonRankings.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 100 ,ConstantesVistas.PANEL_ALTO - 250, 200 , 50);
  }


  private void agregarBotonInicio() {
    botonInicio = new JButton("INICIO");
    decorarBotonInicio();
    registrarOyenteBotonInicio();
    this.add(botonInicio);
  }


  private void decorarBotonInicio() {
    botonInicio.setOpaque(true);
    botonInicio.setBackground(Color.black);
    botonInicio.setIcon(botonClasicoImagen);
    botonInicio.setBorder(null);  
    botonInicio.setBorderPainted(getFocusTraversalKeysEnabled());
    botonInicio.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 100 ,ConstantesVistas.PANEL_ALTO - 300, 200 , 50);
  }


  private void registrarOyenteBotonRanking() {
    botonRankings.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
        controladorVistas.accionarPantallaPuntajes();
      }
    });
  }


  private void registrarOyenteBotonInicio() {
    botonInicio.addActionListener(new ActionListener() {
    	@Override
      public void actionPerformed(ActionEvent e) {
      	//Reproduce el sonido de inicio
        Clip startClip = SoundManager.playSound("start", "/01 Start.wav");
       	if (startClip != null) {
        	startClip.addLineListener(event -> {
						if (event.getType() == LineEvent.Type.STOP) {
							controladorVistas.accionarInicioJuego();

						}
        	});
      	}
      }
    });
  }
  
}
