package Grafica;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

import Interfaces.ControladorVistas;

public class PanelMenu extends PanelVista {
	
	private static final long serialVersionUID = -3884090044789061650L;
	private JButton botonIniciar;
	private JButton botonPuntajes;

	public PanelMenu(ControladorVistas controlador_vistas) {
		super(controlador_vistas);
		setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		setLayout(null);
		agregarImagenFondo("Assets/Sprites/pantalla_inicio.jpg");
		agregarBotonIniciar();
		agregarBotonPuntaje();
		this.setComponentZOrder(imagenFondo, this.getComponentCount() - 2);
	}
	
	protected void agregarBotonIniciar() {
		botonIniciar = new JButton("Iniciar Juego");
		decorarBotonIniciar();
		registrarOyenteBotonIniciar();
		this.add(botonIniciar);
	}
	
	protected void agregarBotonPuntaje() {
		botonPuntajes = new JButton("Ranking");
		decorarBotonPuntajes();
		registrarOyenteBotonPuntajes();
		this.add(botonPuntajes);
	}
	
	protected void decorarBotonIniciar() {
		//transparentar_boton(boton_iniciar);
    botonIniciar.setOpaque(true);
    botonIniciar.setBackground(Color.RED);
		botonIniciar.setBorderPainted(getFocusTraversalKeysEnabled());
		botonIniciar.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 100 ,ConstantesVistas.PANEL_ALTO - 150, 200 , 50);
	}
	
	protected void decorarBotonPuntajes() {
		//transparentarBoton(botonPuntajes);
		botonIniciar.setOpaque(true);
    botonIniciar.setBackground(Color.RED);
		botonIniciar.setBorderPainted(getFocusTraversalKeysEnabled());
		botonPuntajes.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 100 ,ConstantesVistas.PANEL_ALTO - 150, 200 , 50);
	}
	
	protected void registrarOyenteBotonIniciar() {
		botonIniciar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
				controladorVistas.accionarInicioJuego();
            }
        });
	}
	
	protected void registrarOyenteBotonPuntajes() {
		botonPuntajes.addActionListener(new ActionListener() {
			@Override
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