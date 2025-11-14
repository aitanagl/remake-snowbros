package Grafica.Paneles;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;
import CapaLogica.SoundManager;

import javax.swing.ImageIcon;
import javax.swing.JButton;

import Grafica.ConstantesVistas;
import Interfaces.ControladorVistas;

public class PanelModoSupervivencia extends PanelVista {
  protected ImageIcon botonSupervivenciaImagen;
  protected ImageIcon botonRankingImagen;
  protected JButton botonIniciar;
  protected JButton botonRankings;

  public PanelModoSupervivencia(ControladorVistas controladorVistas) {
    super(controladorVistas);
		setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		setLayout(null);
		agregarImagenFondo("src/main/resources/Assets/Sprites/pantalla_inicio.png");
    botonSupervivenciaImagen = new ImageIcon("src/main/resources/Assets/Sprites/Botones/boton_iniciar.png");
		botonRankingImagen = new ImageIcon("src/main/resources/Assets/Sprites/Botones/boton_ranking.png");
    agregarBotonIniciar();
		agregarBotonRanking();
		this.setComponentZOrder(imagenFondo, getComponentCount()-1);
  }

  private void agregarBotonIniciar() {
    botonIniciar = new JButton("");
    decorarBotonIniciar();
    registrarOyenteBotonIniciar();
    this.add(botonIniciar);
  }


  private void agregarBotonRanking() {
    botonRankings = new JButton("");
		decorarBotonRanking();
		registrarOyenteBotonRanking();
		this.add(botonRankings);
  }

  private void decorarBotonIniciar() {
    botonIniciar.setOpaque(true);
   	botonIniciar.setBackground(Color.BLACK); 
    botonIniciar.setIcon(botonSupervivenciaImagen);
    botonIniciar.setBorderPainted(false);
    botonIniciar.setBorder(null);
    botonIniciar.setBounds(
      (ConstantesVistas.PANEL_ANCHO - ConstantesVistas.BOTON_ANCHO) / 2,
      ConstantesVistas.PANEL_ALTO - ConstantesVistas.MARGEN_INFERIOR,
      ConstantesVistas.BOTON_ANCHO,
      ConstantesVistas.BOTON_ALTO
    );
  }

  private void decorarBotonRanking() {
    botonRankings.setOpaque(true);
   	botonRankings.setBackground(Color.BLACK); 
    botonRankings.setIcon(botonRankingImagen);
    botonRankings.setBorderPainted(false);
    botonRankings.setBorder(null);
    botonRankings.setBounds(
      (ConstantesVistas.PANEL_ANCHO - ConstantesVistas.BOTON_ANCHO) / 2,
      ConstantesVistas.PANEL_ALTO - ConstantesVistas.MARGEN_INFERIOR + ConstantesVistas.ESPACIADO_VERTICAL,
      ConstantesVistas.BOTON_ANCHO,
      ConstantesVistas.BOTON_ALTO
    );
  }

  private void registrarOyenteBotonIniciar() {
    botonIniciar.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
        controladorVistas.accionarInicioJuego();
      }
    });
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
    botonIncio.addActionListener(new ActionListener() {
    	@Override
      public void actionPerformed(ActionEvent e) {
      	//Reproduce el sonido de inicio
        Clip startClip = SoundManager.playSound("start", "/01 Start.wav");
       	if (startClip != null) {
        	startClip.addLineListener(event -> {
						if (event.getType() == LineEvent.Type.STOP) {
							controladorVistas.accionarInicioJuego(); // Inicia el juego
						}
        	});
      	} else {
          // Fallback por si el sonido falla
          controladorVistas.accionarInicioJuego();
        }
      }
    });
  }
  
}