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
    botonContraRelojImagen = new ImageIcon("src/main/resources/Assets/Sprites/Botones/boton_contrareloj.png");
    botonSupervivenciaImagen = new ImageIcon("src/main/resources/Assets/Sprites/Botones/boton_supervivencia.png");
		agregarBotonClasico();
    agregarbotonContraReloj();
    agregarBotonSupervivencia();
		this.setComponentZOrder(imagenFondo, getComponentCount()-1);
  }

  private void agregarBotonSupervivencia() {
    botonSupervivencia = new JButton("");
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
    int posX = (ConstantesVistas.PANEL_ANCHO - ConstantesVistas.BOTON_ANCHO) / 2;
    int posY = ConstantesVistas.PANEL_ALTO - ConstantesVistas.MARGEN_INFERIOR + ConstantesVistas.ESPACIADO_VERTICAL;
    botonSupervivencia.setBounds(posX, posY, ConstantesVistas.BOTON_ANCHO, ConstantesVistas.BOTON_ALTO);
  }

  private void agregarbotonContraReloj() {
    botonContraReloj = new JButton("");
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
    int posX = (ConstantesVistas.PANEL_ANCHO - ConstantesVistas.BOTON_ANCHO) / 2;
    int posY = ConstantesVistas.PANEL_ALTO - ConstantesVistas.MARGEN_INFERIOR + ConstantesVistas.ESPACIADO_VERTICAL*2;
    botonContraReloj.setBounds(posX, posY, ConstantesVistas.BOTON_ANCHO, ConstantesVistas.BOTON_ALTO);
  }

  private void agregarBotonClasico() {
    botonClasico = new JButton("");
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
    int posX = (ConstantesVistas.PANEL_ANCHO - ConstantesVistas.BOTON_ANCHO) / 2;
    int posY = ConstantesVistas.PANEL_ALTO - ConstantesVistas.MARGEN_INFERIOR;
    botonClasico.setBounds(posX, posY, ConstantesVistas.BOTON_ANCHO, ConstantesVistas.BOTON_ALTO);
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
              controladorVistas.cambiarModoJuego(3);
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
              controladorVistas.cambiarModoJuego(2);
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
              controladorVistas.cambiarModoJuego(1);
							controladorVistas.accionarPanelClasico();

						}
        	});
      	}
      }
    });
  }
  
}
