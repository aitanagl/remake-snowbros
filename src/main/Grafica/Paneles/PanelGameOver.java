package Grafica.Paneles;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

import Grafica.ConstantesVistas;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import Interfaces.ControladorVistas;

public class PanelGameOver extends PanelVista{
  protected JPanel panelGameOver;
  protected JButton botonInicio;
	protected ImageIcon botonInicioImagen;
  protected PanelGameOver(ControladorVistas controladorVistas) {
    super(controladorVistas);
    setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		setLayout(null);
		agregarImagenFondo("src/main/resources/Assets/Sprites/pantalla_inicio.png");
		botonInicioImagen = new ImageIcon("");
		agregarBotonInicio();
		this.setComponentZOrder(imagenFondo, getComponentCount()-1);
  }

	protected void agregarBotonInicio(){
		botonInicio =  new JButton("Inicio");
		decorarBotonInicio();
		registrarOyenteBotonIniciiar();
		this.add(botonInicio);
	}


	protected void decorarBotonInicio() {
	//transparentarBoton(botonInicio);
		botonInicio.setOpaque(isOpaque());
		botonInicio.setBackground(Color.black);
		botonInicio.setBorderPainted(getFocusTraversalKeysEnabled());
		botonInicio.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 100 ,ConstantesVistas.PANEL_ALTO - 300, 200 , 50);
	}

	protected void registrarOyenteBotonIniciiar() {
		botonInicio.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) {
		controladorVistas.accionarPantallaMenu();
		}
		});
	}

	protected void transparentarBoton(JButton boton) {
		boton.setOpaque(false);
		boton.setContentAreaFilled(false);
		boton.setBorderPainted(false);
	}
}

