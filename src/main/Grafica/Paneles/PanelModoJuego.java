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

public class PanelModoJuego extends PanelVista{
  protected ImageIcon botonClasicoImagen;
  protected ImageIcon botonContraRelojImagen;
  protected ImageIcon botonSupervivenciaImagen;
  protected JButton botonClasico;
  protected JButton botonContraReloj;
  protected JButton botonSupervivencia;

  public PanelModoJuego(ControladorVistas controladorVistas) {
    super(controladorVistas);
		setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		setLayout(null);
		agregarImagenFondo("src/main/resources/Assets/Sprites/pantalla_inicio.png");
		botonClasicoImagen = new ImageIcon("src/main/resources/Assets/Sprites/Botones/boton_clasico.png");
    botonContraRelojImagen = new ImageIcon("");
    botonSupervivenciaImagen = new ImageIcon("");
		agregarBotonClasico();
    agregarbotonContraReloj();
    agregarBotonSupervivencia();
		this.setComponentZOrder(imagenFondo, getComponentCount()-1);
  }

  private void agregarBotonSupervivencia() {
    botonSupervivencia = new JButton("SUPERVIVENCIA");
    decorarBotonSupervivencia();
    registrarOyenteBotonSupervivencia();
    this.add(botonSupervivencia);

  }
  
  private void decorarBotonSupervivencia() {
    botonSupervivencia.setOpaque(true);
   	botonSupervivencia.setBackground(Color.BLACK); 
    botonSupervivencia.setIcon(botonSupervivenciaImagen);
    botonSupervivencia.setBorderPainted(getFocusTraversalKeysEnabled());
    botonSupervivencia.setBorder(null);
    botonSupervivencia.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 100 ,ConstantesVistas.PANEL_ALTO - 250, 200 , 50);
  }

  private void agregarbotonContraReloj() {
    botonContraReloj = new JButton("CONTRA RELOJ");
    decorarBotonContraReloj();
    registrarOyenteBotonContraReloj();
    this.add(botonContraReloj);
  }

  private void decorarBotonContraReloj() {
    botonContraReloj.setOpaque(true);
   	botonContraReloj.setBackground(Color.BLACK);
    botonContraReloj.setIcon(botonContraRelojImagen);
    botonContraReloj.setBorderPainted(getFocusTraversalKeysEnabled());
    botonContraReloj.setBorder(null);
    botonContraReloj.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 100 ,ConstantesVistas.PANEL_ALTO - 175, 200 , 50);
  }

  private void agregarBotonClasico() {
    botonClasico = new JButton("CLASICO");
    decorarBotonClasico();
    registrarOyenteBotonClasico();
    this.add(botonClasico);  
  }

  private void decorarBotonClasico() {
    botonClasico.setOpaque(true);
   	botonClasico.setBackground(Color.BLACK); 
    botonClasico.setIcon(botonClasicoImagen);
    botonClasico.setBorderPainted(getFocusTraversalKeysEnabled());
    botonClasico.setBorder(null);
    botonClasico.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 100 ,ConstantesVistas.PANEL_ALTO - 100, 200 , 50);
  }

  //oyentes no crean los modos de juego solo el modo clasico

  private void registrarOyenteBotonSupervivencia() {
    botonSupervivencia.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
      	//Reproduce el sonido de inicio
        Clip startClip = SoundManager.playSound("start", "/01 Start.wav");
       	if (startClip != null) {
        	startClip.addLineListener(event -> {
						if (event.getType() == LineEvent.Type.STOP) {
							controladorVistas.accionarPanelSupervivencia();

						}
        	});
      	}
      }
    });
  }

  private void registrarOyenteBotonContraReloj() {
    botonContraReloj.addActionListener(new ActionListener() {
      @Override
      public void actionPerformed(ActionEvent e) {
      	//Reproduce el sonido de inicio
        Clip startClip = SoundManager.playSound("start", "/01 Start.wav");
       	if (startClip != null) {
        	startClip.addLineListener(event -> {
						if (event.getType() == LineEvent.Type.STOP) {
							controladorVistas.accionarPanelContraReloj();

						}
        	});
      	}
      }
    });
  }
  private void registrarOyenteBotonClasico() {
   botonClasico.addActionListener(new ActionListener() {
    	@Override
      public void actionPerformed(ActionEvent e) {
      	//Reproduce el sonido de inicio
        Clip startClip = SoundManager.playSound("start", "/01 Start.wav");
       	if (startClip != null) {
        	startClip.addLineListener(event -> {
						if (event.getType() == LineEvent.Type.STOP) {
							controladorVistas.accionarPanelClasico();

						}
        	});
      	}
      }
    });
  }
  
}
