package Grafica;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;

import Interfaces.ControladorVistas;

public class PanelRanking  extends PanelVista{
	protected JPanel panelRanking;
	protected JButton botonInicio;

	public PanelRanking(ControladorVistas controlador_vistas){
		super(controlador_vistas);
		setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		setLayout(null);
		agregarImagenFondo("Assets/Sprites/pantalla_inicio.png");
		agregarBotonInicio();
		this.setComponentZOrder(imagenFondo, this.getComponentCount() - 1);
	}

	protected void agregarBotonInicio(){
		botonInicio =  new JButton("Inicio");
		decorarBotonInicio();
		registrarOyenteBotonIniciiar();
		this.add(botonInicio);
	}


	protected void decorarBotonInicio() {
	//transparentarBoton(botonInicio);

		botonInicio.setBackground(Color.RED);
		botonInicio.setBorderPainted(getFocusTraversalKeysEnabled());
		botonInicio.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 100 ,ConstantesVistas.PANEL_ALTO - 150, 200 , 50);
	}

	protected void registrarOyenteBotonIniciiar() {
		botonInicio.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) {
		controladorVistas.accionarInicioJuego();
		}
		});
	}

	protected void transparentarBoton(JButton boton) {
		boton.setOpaque(false);
		boton.setContentAreaFilled(false);
		boton.setBorderPainted(false);
	}
}
