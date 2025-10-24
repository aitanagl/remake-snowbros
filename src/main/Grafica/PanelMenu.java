package Grafica;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import CapaLogica.SoundManager;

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
		botonIniciarImagen = new ImageIcon("Assets/Sprites/Botones/boton_clasico.png");
		botonPuntajesImagen = new ImageIcon("Assets/Sprites/Botones/boton_ranking.png");
		agregarBotonIniciar();
		agregarBotonPuntaje();
		this.setComponentZOrder(imagenFondo, getComponentCount()-1);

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
		botonIniciar.setBackground(Color.black);
		botonIniciar.setIcon(botonIniciarImagen);
		botonIniciar.setBorder(null);
		botonIniciar.setBorderPainted(getFocusTraversalKeysEnabled());
		botonIniciar.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 100 ,ConstantesVistas.PANEL_ALTO - 300, 200 , 50);
	}
	
	protected void decorarBotonPuntajes() {
		//transparentarBoton(botonPuntajes);
		botonPuntajes.setOpaque(true);
   		botonPuntajes.setBackground(Color.BLACK);
		botonPuntajes.setIcon(botonPuntajesImagen);
		botonPuntajes.setBorderPainted(getFocusTraversalKeysEnabled());
		botonPuntajes.setBorder(null);
<<<<<<< HEAD:src/Grafica/PanelMenu.java
		botonPuntajes.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 100 ,ConstantesVistas.PANEL_ALTO - 270, 200 , 50);
=======
		botonPuntajes.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 100 ,ConstantesVistas.PANEL_ALTO - 250, 200 , 50);
>>>>>>> origin/rama-SE-VEN-LOS-SPRITES:src/main/Grafica/PanelMenu.java
	}
	
	protected void registrarOyenteBotonIniciar() {
    botonIniciar.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            // Reproduce el sonido de inicio
            Clip startClip = SoundManager.playSound("start", "01 Start.wav");

            // Espera a que termine y luego cambia de pantalla
            if (startClip != null) {
                startClip.addLineListener(event -> {
                    if (event.getType() == LineEvent.Type.STOP) {
                        controladorVistas.accionarInicioJuego();
                    }
                });
            }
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