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
		agregar_boton_iniciar();
		agregar_boton_puntaje();
		 this.setComponentZOrder(imagenFondo, this.getComponentCount() - 1);
	}
	
	protected void agregar_boton_iniciar() {
		botonIniciar = new JButton("Iniciar Juego");
		decorar_boton_iniciar();
		registrar_oyente_boton_iniciar();
		this.add(botonIniciar);
	}
	
	protected void agregar_boton_puntaje() {
		botonPuntajes = new JButton("Ranking");
		decorar_boton_puntajes();
		registrar_oyente_boton_puntajes();
		this.add(botonPuntajes);
	}
	
	protected void decorar_boton_iniciar() {
		//transparentar_boton(boton_iniciar);
    botonIniciar.setOpaque(true);
    botonIniciar.setBackground(Color.RED);
		botonIniciar.setBorderPainted(getFocusTraversalKeysEnabled());
		botonIniciar.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 100 ,ConstantesVistas.PANEL_ALTO - 150, 200 , 50);
	}
	
	protected void decorar_boton_puntajes() {
		//transparentar_boton(boton_puntajes);
		botonIniciar.setOpaque(true);
    botonIniciar.setBackground(Color.RED);
		botonIniciar.setBorderPainted(getFocusTraversalKeysEnabled());
		botonPuntajes.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 130 ,ConstantesVistas.PANEL_ALTO - 90, 260 , 50);
	}
	
	protected void registrar_oyente_boton_iniciar() {
		botonIniciar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
				controladorVistas.accionarInicioJuego();
            }
        });
	}
	
	protected void registrar_oyente_boton_puntajes() {
		botonPuntajes.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				controladorVistas.accionar_pantalla_puntajes();
			}
		});
	}
	
	protected void transparentar_boton(JButton boton) {
		boton.setOpaque(false);
		boton.setContentAreaFilled(false);
		boton.setBorderPainted(false);
	}
}