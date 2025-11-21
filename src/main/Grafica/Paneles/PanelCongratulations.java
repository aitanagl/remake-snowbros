package Grafica.Paneles;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

import Grafica.ConstantesVistas;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import Interfaces.ControladorVistas;

public class PanelCongratulations extends PanelVista {
  protected JPanel panelGameOver;
  protected JButton botonInicio;
	protected JButton botonPuntaje;
	protected ImageIcon botonInicioImagen;
	protected ImageIcon botonPuntajeImagen;

  public PanelCongratulations(ControladorVistas controladorVistas) {
    super(controladorVistas);
    setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		setLayout(null);
		agregarImagenFondo("src/main/resources/Assets/Sprites/pantalla_inicio.png");
		botonInicioImagen = new ImageIcon("src/main/resources/Assets/Sprites/Botones/boton_inicio.png");
		botonPuntajeImagen = new ImageIcon("src/main/resources/Assets/Sprites/Botones/boton_ranking.png");
		agregarBotonInicio();
		agregarBotonPuntaje();
		this.setComponentZOrder(imagenFondo, getComponentCount() - 1);
  }

	protected void agregarBotonInicio(){
		botonInicio =  new JButton("");
		decorarBotonInicio();
		registrarOyenteBotonIniciar();
		this.add(botonInicio);
	}

	protected void agregarBotonPuntaje(){
		botonPuntaje =  new JButton("");
		decorarBotonPuntaje();
		registrarOyenteBotonPuntaje();
		this.add(botonPuntaje);
	}


	protected void decorarBotonInicio() {
		botonInicio.setOpaque(isOpaque());
		botonInicio.setBackground(Color.BLACK);
		botonInicio.setIcon(botonInicioImagen);
		botonInicio.setBorder(null);
		botonInicio.setBorderPainted(false);
		botonInicio.setBorderPainted(getFocusTraversalKeysEnabled());
		botonInicio.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 100 ,ConstantesVistas.PANEL_ALTO - 300, 200 , 50);
	}

	protected void decorarBotonPuntaje() {
		botonPuntaje.setOpaque(isOpaque());
		botonPuntaje.setBackground(Color.BLACK);
		botonPuntaje.setIcon(botonPuntajeImagen);
		botonPuntaje.setBorder(null);
		botonPuntaje.setBorderPainted(false);
		botonPuntaje.setBorderPainted(getFocusTraversalKeysEnabled());
		botonPuntaje.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 100 ,ConstantesVistas.PANEL_ALTO - 200, 200 , 50);
	}

	protected void registrarOyenteBotonIniciar() {
		botonInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorVistas.accionarPantallaMenu();
			}
		});
	}

	protected void registrarOyenteBotonPuntaje() {
		botonPuntaje.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorVistas.accionarPantallaPuntajes();
			}
		});
	}

	protected void transparentarBoton(JButton boton) {
		boton.setOpaque(false);
		boton.setContentAreaFilled(false);
		boton.setBorderPainted(false);
	}
}

