package Grafica.Paneles;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import Grafica.ConstantesVistas;
import Interfaces.ControladorVistas;
import Juego.Ranking.*;

public class PanelRanking extends PanelVista {
	protected JButton botonInicio;
	protected Ranking rankingActual;
	protected String modoActual = "Normal"; // o el modo de tu juego

	public PanelRanking(ControladorVistas controlador_vistas) {
		super(controlador_vistas);
		setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		setLayout(null);

		agregarImagenFondo("src/main/resources/Assets/Sprites/pantalla_inicio.png");

		botonInicio = new JButton(new ImageIcon("src/main/resources/Assets/Sprites/Botones/boton_inicio.png"));
		decorarBotonInicio();
		registrarOyenteBotonIniciar();
		add(botonInicio);

		mostrarRanking();
		this.setComponentZOrder(imagenFondo, getComponentCount() - 1);
	}

	private void mostrarRanking() {
		rankingActual = Ranking.getInstancia();
		java.util.List<PuntajeJugador> top = rankingActual.obtenerRanking(modoActual);

		JLabel titulo = new JLabel("TOP 5 - " + modoActual, SwingConstants.CENTER);
		titulo.setFont(new Font("Arial", Font.BOLD, 30));
		titulo.setForeground(Color.WHITE);
		titulo.setBounds(0, 80, ConstantesVistas.PANEL_ANCHO, 50);
		add(titulo);

		int y = 160;
		for (int i = 0; i < top.size(); i++) {
			PuntajeJugador pj = top.get(i);
			JLabel label = new JLabel((i + 1) + ". " + pj.getNombreJugador() + " - " + pj.getPuntaje(), SwingConstants.CENTER);
			label.setFont(new Font("Arial", Font.BOLD, 24));
			label.setForeground(Color.YELLOW);
			label.setBounds(0, y, ConstantesVistas.PANEL_ANCHO, 40);
			y += 50;
			add(label);
		}

		if (top.isEmpty()) {
			JLabel vacio = new JLabel("Aún no hay puntajes guardados.", SwingConstants.CENTER);
			vacio.setForeground(Color.LIGHT_GRAY);
			vacio.setFont(new Font("Arial", Font.ITALIC, 20));
			vacio.setBounds(0, 200, ConstantesVistas.PANEL_ANCHO, 40);
			add(vacio);
		}
	}

	protected void decorarBotonInicio() {
			botonInicio.setOpaque(false);
			botonInicio.setContentAreaFilled(false);
			botonInicio.setBorderPainted(false);
			botonInicio.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 100, ConstantesVistas.PANEL_ALTO - 100, 200, 50);
	}

	protected void registrarOyenteBotonIniciar() {
		botonInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorVistas.accionarPantallaMenu();
			}
		});
	}
}
