package Grafica.Paneles;

import java.awt.*;
import java.awt.event.*;
import java.io.File;
import javax.swing.*;

import Juego.Ranking.PuntajeJugador;
import Juego.Ranking.Ranking;

public class PanelNombreJugador extends JPanel {
    private JTextField campoNombre;
    private JButton botonAceptar;
    private PuntajeJugador puntaje;
    private Runnable callback;
    private Font fuenteCustom;
    private JLabel labelPuntaje;

    public PanelNombreJugador(PuntajeJugador puntaje, Runnable callback) {
        this.puntaje = puntaje;
        this.callback = callback;
        cargarFuente();
        configurarPanel();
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

    private void configurarPanel() {
        setLayout(null);
        setBackground(Color.BLACK);
        
        // Ancho del panel (650px según ConstantesVistas.PANEL_ANCHO)
        int anchoPanel = 650;

        // Título principal
        JLabel titulo = new JLabel("NUEVO RECORD", SwingConstants.CENTER);
        titulo.setFont(fuenteCustom.deriveFont(Font.BOLD, 36f));
        titulo.setForeground(new Color(255, 215, 0)); // Dorado
        titulo.setBounds(0, 80, anchoPanel, 60);
        add(titulo);

        // Subtítulo con el modo de juego
        JLabel subtitulo = new JLabel("Modo " + puntaje.getModoDeJuego().toUpperCase(), SwingConstants.CENTER);
        subtitulo.setFont(fuenteCustom.deriveFont(Font.PLAIN, 18f));
        subtitulo.setForeground(new Color(100, 100, 255));
        subtitulo.setBounds(0, 150, anchoPanel, 40);
        add(subtitulo);

        // Mostrar puntaje obtenido
        labelPuntaje = new JLabel(String.format("Puntaje   %06d", puntaje.getPuntaje()), SwingConstants.CENTER);
        labelPuntaje.setFont(fuenteCustom.deriveFont(Font.BOLD, 28f));
        labelPuntaje.setForeground(new Color(100, 255, 100)); // Verde claro
        labelPuntaje.setBounds(0, 200, anchoPanel, 50);
        add(labelPuntaje);

        // Label para "Ingresa tu nombre"
        JLabel labelNombre = new JLabel("INGRESA TU NOMBRE", SwingConstants.CENTER);
        labelNombre.setFont(fuenteCustom.deriveFont(Font.PLAIN, 20f));
        labelNombre.setForeground(Color.WHITE);
        labelNombre.setBounds(0, 280, anchoPanel, 40);
        add(labelNombre);

        // Campo de texto personalizado (centrado)
        int anchoCampo = 300;
        int xCampo = (anchoPanel - anchoCampo) / 2;
        
        campoNombre = new JTextField(15);
        campoNombre.setFont(fuenteCustom.deriveFont(Font.PLAIN, 24f));
        campoNombre.setHorizontalAlignment(JTextField.CENTER);
        campoNombre.setBackground(new Color(30, 30, 50));
        campoNombre.setForeground(Color.WHITE);
        campoNombre.setCaretColor(Color.WHITE);
        campoNombre.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 100, 255), 3),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        campoNombre.setBounds(xCampo, 340, anchoCampo, 60);
        add(campoNombre);

        // Botón Aceptar personalizado (centrado)
        int anchoBoton = 200;
        int xBoton = (anchoPanel - anchoBoton) / 2;
        
        botonAceptar = new JButton("ACEPTAR");
        botonAceptar.setFont(fuenteCustom.deriveFont(Font.BOLD, 20f));
        botonAceptar.setForeground(Color.WHITE);
        botonAceptar.setBackground(new Color(40, 40, 60));
        botonAceptar.setBorder(BorderFactory.createLineBorder(new Color(100, 100, 255), 3));
        botonAceptar.setFocusPainted(false);
        botonAceptar.setBounds(xBoton, 440, anchoBoton, 60);
        
        // Efecto hover para el botón
        botonAceptar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                botonAceptar.setBackground(new Color(100, 100, 255));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                botonAceptar.setBackground(new Color(40, 40, 60));
            }
        });
        
        add(botonAceptar);

        // Límite de caracteres
        JLabel labelLimite = new JLabel("(MAX 10 CARACTERES)", SwingConstants.CENTER);
        labelLimite.setFont(fuenteCustom.deriveFont(Font.PLAIN, 12f));
        labelLimite.setForeground(new Color(150, 150, 150));
        labelLimite.setBounds(0, 405, anchoPanel, 20);
        add(labelLimite);

        configurarAcciones();
        
        // Focus automático en el campo de texto
        SwingUtilities.invokeLater(() -> campoNombre.requestFocusInWindow());
    }

    private void configurarAcciones() {
        // Limitar caracteres del campo de texto
        campoNombre.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (campoNombre.getText().length() >= 10) {
                    e.consume();
                }
            }
            
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    guardarYContinuar();
                }
            }
        });

        botonAceptar.addActionListener(e -> guardarYContinuar());
    }

    private void guardarYContinuar() {
        String nombre = campoNombre.getText().trim();
        int anchoPanel = 650;

        if (!nombre.isEmpty()) {
            // Guardar el nombre en el puntaje
            puntaje.setNombreJugador(nombre);

            // Agregar al ranking y persistirlo
            Ranking ranking = Ranking.getInstancia();
            ranking.agregarPuntaje(puntaje.getModoDeJuego(), puntaje);

            // Volver al panel correspondiente
            if (callback != null)
                callback.run();
        } else {
            // Mensaje de error estilizado
            JLabel error = new JLabel("DEBES INGRESAR UN NOMBRE", SwingConstants.CENTER);
            error.setFont(fuenteCustom.deriveFont(Font.PLAIN, 16f));
            error.setForeground(Color.RED);
            error.setBounds(0, 520, anchoPanel, 30);
            add(error);
            revalidate();
            repaint();

            // Remover el mensaje después de 2 segundos
            Timer timer = new Timer(2000, e -> {
                remove(error);
                revalidate();
                repaint();
            });
            timer.setRepeats(false);
            timer.start();
            
            // Animar el campo de texto
            campoNombre.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.RED, 3),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
            ));
            
            Timer timerBorder = new Timer(1000, e -> {
                campoNombre.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(100, 100, 255), 3),
                    BorderFactory.createEmptyBorder(10, 10, 10, 10)
                ));
            });
            timerBorder.setRepeats(false);
            timerBorder.start();
        }
    }
}