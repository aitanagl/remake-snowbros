package Grafica.Paneles;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import CapaLogica.SoundManager;
import Fabricas.ClaveFabricaSprites;
import Fabricas.FabricaSpritesManager;
import Grafica.ConstantesVistas;
import Interfaces.ControladorVistas;

public class PanelMenu extends PanelVista {
	
	private static final long serialVersionUID = -3884090044789061650L;
	private JButton botonDominioClasico;
	private JButton botonDominioAlternativo;

	private ImageIcon botonDominioImagenClasico;
	private ImageIcon botonDominioImagenAlternativo;

	public PanelMenu(ControladorVistas controladorVistas) {
		super(controladorVistas);
		setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		setLayout(null);
		agregarImagenFondo("src/main/resources/Assets/Sprites/pantalla_inicio.png");
		botonDominioImagenClasico = new ImageIcon("src/main/resources/Assets/Sprites/Botones/");
		botonDominioImagenAlternativo = new ImageIcon("src/main/resources/Assets/Sprites/Botones/");
		agregarBotonDominioClasico();
		agregarBotonDominioAlternativo();
		this.setComponentZOrder(imagenFondo, getComponentCount()-1);

	}

	protected void agregarBotonDominioClasico(){
		botonDominioClasico = new JButton();
		decorarBotonDominioClasico();
		registrarOyenteBotonDominioClasico();
		this.add(botonDominioClasico);
	}

	protected void agregarBotonDominioAlternativo(){
		botonDominioAlternativo = new JButton();
		decorarBotonDominioAlternativo();
		registrarOyenteBotonDominioAlternativo();
		this.add(botonDominioAlternativo);
	}
	
	protected void decorarBotonDominioClasico() {
		botonDominioClasico.setOpaque(true);
		botonDominioClasico.setBackground(Color.BLACK);
		botonDominioClasico.setIcon(botonDominioImagenClasico);
		botonDominioClasico.setBorder(null);
		botonDominioClasico.setBorderPainted(false);
		int posX = (ConstantesVistas.PANEL_ANCHO - ConstantesVistas.BOTON_ANCHO) / 2;
		int posY = ConstantesVistas.PANEL_ALTO - ConstantesVistas.MARGEN_INFERIOR;
		botonDominioClasico.setBounds(posX, posY, ConstantesVistas.BOTON_ANCHO, ConstantesVistas.BOTON_ALTO);
	}

	protected void decorarBotonDominioAlternativo() {
		botonDominioAlternativo.setOpaque(true);
		botonDominioAlternativo.setBackground(Color.BLACK);
		botonDominioAlternativo.setIcon(botonDominioImagenAlternativo);
		botonDominioAlternativo.setBorder(null);
		botonDominioAlternativo.setBorderPainted(false);
		int posX = (ConstantesVistas.PANEL_ANCHO - ConstantesVistas.BOTON_ANCHO) / 2;
		int posY = ConstantesVistas.PANEL_ALTO - ConstantesVistas.MARGEN_INFERIOR + ConstantesVistas.ESPACIADO_VERTICAL;
		botonDominioAlternativo.setBounds(posX, posY, ConstantesVistas.BOTON_ANCHO, ConstantesVistas.BOTON_ALTO);
	}

	protected void registrarOyenteBotonDominioClasico(){
		botonDominioClasico.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e){
				SoundManager.playSound("start", "/seleccionaropcion.wav", () -> {
					// Este código se ejecuta cuando el sonido termina
					FabricaSpritesManager.setDominioSprites(ClaveFabricaSprites.ORIGINALES);
					controladorVistas.accionarPantallaModoJuego();
				});
			}
		});
	}

	protected void registrarOyenteBotonDominioAlternativo(){
		botonDominioAlternativo.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e){
				SoundManager.playSound("start", "/seleccionaropcion.wav", () -> {
					// Este código se ejecuta cuando el sonido termina
					FabricaSpritesManager.setDominioSprites(ClaveFabricaSprites.ALTERNATIVOS);
					controladorVistas.accionarPantallaModoJuego();
				});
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