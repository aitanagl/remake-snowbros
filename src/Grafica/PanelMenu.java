package Grafica;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;

import Interfaces.ControladorVistas;

public class PanelMenu extends PanelVista {
	
	private static final long serialVersionUID = -3884090044789061650L;
	private JButton botonIniciar;
	private JButton botonPuntajes;
	private ImageIcon botonIniciarImagen;
	private ImageIcon botonPuntajesImagen;

	public PanelMenu(ControladorVistas controlador_vistas) {
		super(controlador_vistas);
		setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		setLayout(null);
		agregarImagenFondo("Assets/Sprites/pantalla_inicio.png");
		botonIniciarImagen = new ImageIcon("");
		botonPuntajesImagen = new ImageIcon("");
		agregarBotonIniciar();
		agregarBotonPuntaje();
		this.setComponentZOrder(imagenFondo, this.getComponentCount() - 1);
	}
	
	protected void agregarBotonIniciar() {
		botonIniciar = new JButton("INICIAR JUEGO");
		decorarBotonIniciar();
		registrarOyenteBotonIniciar();
		this.add(botonIniciar);
	}
	
	protected void agregarBotonPuntaje() {
		botonPuntajes = new JButton("RANKING");
		decorarBotonPuntajes();
		registrarOyenteBotonPuntajes();
		this.add(botonPuntajes);
	}
	
	protected void decorarBotonIniciar() {
		//transparentar_boton(boton_iniciar);
    	botonIniciar.setOpaque(true);
		Icon icon = new ImageIcon("Assets/Sprites/Botones/boton_arcade.png");
		botonIniciar.setIcon(icon);
		
    	//botonIniciar.setBackground(Color.BLACK);
		
		
		botonIniciar.setBorderPainted(getFocusTraversalKeysEnabled());
		botonIniciar.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 100 ,ConstantesVistas.PANEL_ALTO - 150, 200 , 50);
	}
	
	protected void decorarBotonPuntajes() {
		//transparentarBoton(botonPuntajes);
		botonIniciar.setOpaque(true);
    botonIniciar.setBackground(Color.MAGENTA);
		botonPuntajes.setIcon(botonPuntajesImagen);
		botonIniciar.setBorderPainted(getFocusTraversalKeysEnabled());
		botonPuntajes.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 100 ,ConstantesVistas.PANEL_ALTO - 100, 200 , 50);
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