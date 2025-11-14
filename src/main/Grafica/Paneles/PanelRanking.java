package Grafica.Paneles;

import java.awt.*;
import java.awt.event.*;
import java.io.File;
import javax.swing.*;

import Grafica.ConstantesVistas;
import Interfaces.ControladorVistas;
import Juego.Ranking.*;

public class PanelRanking extends PanelVista {
	protected JButton botonInicio;
	protected JButton botonClasico;
	protected JButton botonContraReloj;
	protected JButton botonSupervivencia;
	protected Ranking rankingActual;
	protected String modoActual = "Clasico";
	protected JPanel panelPuntajes;
	protected Font fuenteCustom;

	public PanelRanking(ControladorVistas controlador_vistas) {
		super(controlador_vistas);
		setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		setLayout(null);

		cargarFuente();
		agregarImagenFondo("src/main/resources/Assets/Sprites/images.jpeg");

		// Crear panel para los puntajes
		panelPuntajes = new JPanel();
		panelPuntajes.setLayout(null);
		panelPuntajes.setOpaque(false);
		panelPuntajes.setBounds(0, 0, ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		add(panelPuntajes);

		// Botones de modos
		crearBotonesModo();

		// Mostrar ranking inicial
		mostrarRanking();

		// Botón inicio
		botonInicio = new JButton(new ImageIcon("src/main/resources/Assets/Sprites/Botones/boton_inicio.png"));
		decorarBotonInicio();
		registrarOyenteBotonIniciar();
		add(botonInicio);
		
		this.setComponentZOrder(imagenFondo, getComponentCount() - 1);
	}

	private void cargarFuente() {
		try {
			File archivoFuente = new File("src/main/resources/Assets/Fonts/ArcadeClassic.ttf");
			if (!archivoFuente.exists()) {
				archivoFuente = new File("src/main/resources/Assets/Fonts/PressStart2P.ttf");
			}
			if (!archivoFuente.exists()) {
				archivoFuente = new File("src/main/resources/Assets/Fonts/RetroGaming.ttf");
			}
			
			if (archivoFuente.exists()) {
				fuenteCustom = Font.createFont(Font.TRUETYPE_FONT, archivoFuente);
				GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
				ge.registerFont(fuenteCustom);
			} else {
				fuenteCustom = new Font("Arial", Font.BOLD, 24);
			}
		} catch (Exception e) {
			fuenteCustom = new Font("Arial", Font.BOLD, 24);
		}
	}

	private void crearBotonesModo() {
		int btnWidth = 150;
		int btnHeight = 40;
		int totalWidth = btnWidth * 3 + 20; // 3 botones + 2 espacios de 10px
		int startX = (ConstantesVistas.PANEL_ANCHO - totalWidth) / 2;
		int y = 120;

		botonClasico = crearBotonModo("CLASICO", startX, y, btnWidth, btnHeight);
		botonContraReloj = crearBotonModo("CONTRARRELOJ", startX + btnWidth + 10, y, btnWidth, btnHeight);
		botonSupervivencia = crearBotonModo("SUPERVIVENCIA", startX + (btnWidth + 10) * 2, y, btnWidth, btnHeight);

		add(botonClasico);
		add(botonContraReloj);
		add(botonSupervivencia);

		// Marcar el modo actual
		actualizarBotonSeleccionado();
	}

	private JButton crearBotonModo(String texto, int x, int y, int width, int height) {
		JButton btn = new JButton(texto);
		btn.setBounds(x, y, width, height);
		btn.setFont(fuenteCustom.deriveFont(Font.PLAIN, 12f));
		btn.setForeground(Color.WHITE);
		btn.setBackground(new Color(40, 40, 60));
		btn.setBorder(BorderFactory.createLineBorder(new Color(100, 100, 255), 2));
		btn.setFocusPainted(false);

		btn.addActionListener(e -> {
			String modo = texto.charAt(0) + texto.substring(1).toLowerCase();
			if (modo.equals("Contrarreloj")) modo = "Contrarreloj";
			modoActual = modo;
			actualizarBotonSeleccionado();
			mostrarRanking();
		});

		return btn;
	}

	private void actualizarBotonSeleccionado() {
		// Resetear todos los botones
		botonClasico.setBackground(new Color(40, 40, 60));
		botonContraReloj.setBackground(new Color(40, 40, 60));
		botonSupervivencia.setBackground(new Color(40, 40, 60));

		// Marcar el seleccionado
		if (modoActual.equals("Clasico")) {
			botonClasico.setBackground(new Color(100, 100, 255));
		} else if (modoActual.equals("Contrarreloj")) {
			botonContraReloj.setBackground(new Color(100, 100, 255));
		} else if (modoActual.equals("Supervivencia")) {
			botonSupervivencia.setBackground(new Color(100, 100, 255));
		}
	}

	private void mostrarRanking() {
		panelPuntajes.removeAll();

		rankingActual = Ranking.getInstancia();
		java.util.List<PuntajeJugador> top = rankingActual.obtenerRanking(modoActual);

		// Título
		JLabel titulo = new JLabel("TOP 5  " + modoActual.toUpperCase(), SwingConstants.CENTER);
		titulo.setFont(fuenteCustom.deriveFont(Font.BOLD, 28f));
		titulo.setForeground(Color.WHITE);
		titulo.setBounds(0, 50, ConstantesVistas.PANEL_ANCHO, 50);
		panelPuntajes.add(titulo);

		// Mostrar puntajes
		if (!top.isEmpty()) {
			int y = 180;
			int anchoPanel = ConstantesVistas.PANEL_ANCHO;
			
			// Anchos de columnas
			int anchoPosicion = 40;
			int anchoNombre = 200;
			int anchoPuntaje = 120;
			int espacioEntreColumnas = 40;
			
			// Calcular el ancho total de la tabla
			int totalAncho = anchoPosicion + espacioEntreColumnas + anchoNombre + espacioEntreColumnas + anchoPuntaje;
			
			// Centrar la tabla completa
			int margenIzq = (anchoPanel - totalAncho) / 2;
			
			for (int i = 0; i < top.size(); i++) {
				PuntajeJugador pj = top.get(i);
				
				// Número de posición
				JLabel posicion = new JLabel((i + 1) + " ", SwingConstants.RIGHT);
				posicion.setFont(fuenteCustom.deriveFont(Font.BOLD, 24f));
				posicion.setForeground(new Color(255, 215, 0)); // Dorado
				posicion.setBounds(margenIzq, y, anchoPosicion, 40);
				panelPuntajes.add(posicion);

				// Nombre del jugador
				JLabel nombre = new JLabel(pj.getNombreJugador(), SwingConstants.LEFT);
				nombre.setFont(fuenteCustom.deriveFont(Font.PLAIN, 22f));
				nombre.setForeground(Color.WHITE);
				nombre.setBounds(margenIzq + anchoPosicion + espacioEntreColumnas, y, anchoNombre, 40);
				panelPuntajes.add(nombre);

				// Puntaje
				JLabel puntaje = new JLabel(String.format("%06d", pj.getPuntaje()), SwingConstants.RIGHT);
				puntaje.setFont(fuenteCustom.deriveFont(Font.BOLD, 22f));
				puntaje.setForeground(new Color(100, 255, 100)); // Verde claro
				puntaje.setBounds(margenIzq + anchoPosicion + espacioEntreColumnas + anchoNombre + espacioEntreColumnas, y, anchoPuntaje, 40);
				panelPuntajes.add(puntaje);

				y += 55;
			}
		} else {
			JLabel vacio = new JLabel("Aun no hay puntajes guardados", SwingConstants.CENTER);
			vacio.setForeground(new Color(180, 180, 180));
			vacio.setFont(fuenteCustom.deriveFont(Font.ITALIC, 18f));
			vacio.setBounds(0, 250, ConstantesVistas.PANEL_ANCHO, 40);
			panelPuntajes.add(vacio);
		}

		panelPuntajes.revalidate();
		panelPuntajes.repaint();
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
	
	public void setModoYActualizar(String modo) {
		this.modoActual = modo;
		actualizarBotonSeleccionado();
		mostrarRanking();
	}
}