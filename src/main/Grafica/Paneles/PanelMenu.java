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

public class PanelMenu extends PanelVista {
	
	private static final long serialVersionUID = -3884090044789061650L;
	private JButton botonModoJuego;
	//private JButton botonPuntajes;
	private ImageIcon botonModoJUegoImagen;
	//private ImageIcon botonPuntajesImagen;

	public PanelMenu(ControladorVistas controladorVistas) {
		super(controladorVistas);
		setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		setLayout(null);
		agregarImagenFondo("src/main/resources/Assets/Sprites/pantalla_inicio.png");
		botonModoJUegoImagen = new ImageIcon("src/main/resources/Assets/Sprites/Botones/boton_clasico.png");
		//botonPuntajesImagen = new ImageIcon("src/main/resources/Assets/Sprites/Botones/boton_ranking.png");
		agregarBotonModoJuego();
		//agregarBotonPuntaje();
		this.setComponentZOrder(imagenFondo, getComponentCount()-1);

	}
	
	protected void agregarBotonModoJuego() {
		botonModoJuego = new JButton("MODO JUEGO");
		decorarBotonModoJuego();
		registrarOyenteBotonModoJuego();
		this.add(botonModoJuego);
	}
	
	/*protected void agregarBotonPuntaje() {
		botonPuntajes = new JButton("RANKING");
		decorarBotonPuntajes();
		registrarOyenteBotonPuntajes();
		this.add(botonPuntajes);
	}*/
	
	protected void decorarBotonModoJuego() {
    botonModoJuego.setOpaque(true);
		botonModoJuego.setBackground(Color.black);
		botonModoJuego.setIcon(botonModoJUegoImagen);
		botonModoJuego.setBorder(null);
		botonModoJuego.setBorderPainted(getFocusTraversalKeysEnabled());
		botonModoJuego.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 100 ,ConstantesVistas.PANEL_ALTO - 300, 200 , 50);
	}
	
	/*protected void decorarBotonPuntajes() {
		botonPuntajes.setOpaque(true);
   	botonPuntajes.setBackground(Color.BLACK);
		botonPuntajes.setIcon(botonPuntajesImagen);
		botonPuntajes.setBorderPainted(getFocusTraversalKeysEnabled());
		botonPuntajes.setBorder(null);
		botonPuntajes.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 100 ,ConstantesVistas.PANEL_ALTO - 250, 200 , 50);
	}*/

	protected void registrarOyenteBotonModoJuego() {
    botonModoJuego.addActionListener(new ActionListener() {
    	@Override
      public void actionPerformed(ActionEvent e) {
      	//Reproduce el sonido de inicio
        Clip startClip = SoundManager.playSound("start", "/01 Start.wav");
       	if (startClip != null) {
        	startClip.addLineListener(event -> {
						if (event.getType() == LineEvent.Type.STOP) {
							controladorVistas.accionarPantallaModoJuego();
						}
        	});
      	}
      }
    });
}
	
	/*protected void registrarOyenteBotonPuntajes() {
		botonPuntajes.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				controladorVistas.accionarPantallaPuntajes();
			}
		});
	}*/
	
	protected void transparentarBoton(JButton boton) {
		boton.setOpaque(false);
		boton.setContentAreaFilled(false);
		boton.setBorderPainted(false);
	}

}