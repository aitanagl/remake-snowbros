package Observers;

import java.awt.*;
import java.io.File;
import javax.swing.*;

import Juego.ControladorJuego;

public class ObserverHUD extends JPanel implements ObserverEstadoJugador, ObserverNivel {
    
    private JLabel lblNivel;
    private JLabel lblPuntaje;
    private JLabel lblVidas;
    private JLabel lblTiempo;
    private Font fuenteCustom;
    private boolean mostrarEfectosTimer = false;
    private ControladorJuego controlador;
    
    public ObserverHUD() {
        super();
        cargarFuente();
        setLayout(null);
        setBackground(new Color(20, 20, 30));
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(100, 100, 255)),
            BorderFactory.createEmptyBorder(8, 15, 10, 15)
        ));
        
        JPanel panelNivel = crearPanelInfo("NIVEL", "1", 20);
        JPanel panelPuntaje = crearPanelInfo("PUNTAJE", "000000", 180);
        JPanel panelVidas = crearPanelVidas(380);
        JPanel panelTiempo = crearPanelTiempo(520);
        
        add(panelNivel);
        add(panelPuntaje);
        add(panelVidas);
        add(panelTiempo);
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
                fuenteCustom = new Font("Monospaced", Font.BOLD, 12);
            }
        } catch (Exception e) {
            fuenteCustom = new Font("Monospaced", Font.BOLD, 12);
            System.err.println("No se pudo cargar la fuente custom: " + e.getMessage());
        }
    }
    
    private JPanel crearPanelInfo(String titulo, String valorInicial, int posX) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(20, 20, 30));
        panel.setBounds(posX, 5, 150, 50);
        
        // Etiqueta de título
        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setForeground(new Color(150, 150, 180));
        lblTitulo.setFont(fuenteCustom.deriveFont(Font.PLAIN, 14f));
        lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Etiqueta de valor
        JLabel lblValor = new JLabel(valorInicial);
        lblValor.setForeground(Color.WHITE);
        lblValor.setFont(fuenteCustom.deriveFont(Font.BOLD, 22f));
        lblValor.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        panel.add(lblTitulo);
        panel.add(Box.createVerticalStrut(3));
        panel.add(lblValor);
        
        // Guardar referencia según el tipo
        if (titulo.equals("NIVEL")) {
            lblNivel = lblValor;
        } else if (titulo.equals("PUNTAJE")) {
            lblPuntaje = lblValor;
        }
        
        return panel;
    }
    
    private JPanel crearPanelTiempo(int posX) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(20, 20, 30));
        panel.setBounds(posX, 5, 120, 50);
        
        // Etiqueta de título
        JLabel lblTitulo = new JLabel("TIEMPO");
        lblTitulo.setForeground(new Color(150, 150, 180));
        lblTitulo.setFont(fuenteCustom.deriveFont(Font.PLAIN, 14f));
        lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Etiqueta de tiempo en formato MM:SS
        lblTiempo = new JLabel(" ");
        lblTiempo.setForeground(Color.WHITE);
        lblTiempo.setFont(fuenteCustom.deriveFont(Font.BOLD, 22f));
        lblTiempo.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        panel.add(lblTitulo);
        panel.add(Box.createVerticalStrut(3));
        panel.add(lblTiempo);
        
        return panel;
    }
    
    private JPanel crearPanelVidas(int posX) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(20, 20, 30));
        panel.setBounds(posX, 5, 120, 50);
        
        // Etiqueta de título
        JLabel lblTitulo = new JLabel("VIDAS");
        lblTitulo.setForeground(new Color(150, 150, 180));
        lblTitulo.setFont(fuenteCustom.deriveFont(Font.PLAIN, 14f));
        lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Etiqueta de vidas con icono
        lblVidas = new JLabel("3");
        lblVidas.setForeground(Color.WHITE);
        lblVidas.setFont(fuenteCustom.deriveFont(Font.BOLD, 22f));
        lblVidas.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Cargar y escalar el icono
        try {
            ImageIcon iconoCorazon = new ImageIcon("src/main/resources/Assets/Sprites/Vida/vida.png");
            Image imgEscalada = iconoCorazon.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
            iconoCorazon = new ImageIcon(imgEscalada);
            lblVidas.setIcon(iconoCorazon);
            lblVidas.setHorizontalTextPosition(SwingConstants.RIGHT);
            lblVidas.setIconTextGap(6);
        } catch (Exception e) {
            lblVidas.setText("♥ 3");
        }
        
        panel.add(lblTitulo);
        panel.add(Box.createVerticalStrut(3));
        panel.add(lblVidas);
        
        return panel;
    }
    
    // Implementación de ObserverEstadoJugador
    @Override
    public void actualizarPuntaje(int puntaje) {
        SwingUtilities.invokeLater(() -> {
            lblPuntaje.setText(String.format("%06d", puntaje));
            repaint();
        });
    }
    
    @Override
    public void actualizarVidas(int vidas) {
        SwingUtilities.invokeLater(() -> {
            if (lblVidas.getIcon() != null) {
                lblVidas.setText(String.valueOf(vidas));
            } else {
                lblVidas.setText("♥ " + vidas);
            }
            
            if (vidas <= 1) {
                lblVidas.setForeground(new Color(255, 50, 50));
            } else {
                lblVidas.setForeground(Color.WHITE);
            }
            repaint();
        });
    }
    
    // Implementación de ObserverNivel

    @Override
    public void actualizarNumeroNivel(int ignorar) {
        SwingUtilities.invokeLater(() -> {
            // Mostrar solo el nivel real
            int nivelRealVisible = controlador.getModoDeJuego().getNumeroNivelActual();
            lblNivel.setText(String.valueOf(nivelRealVisible));
            repaint();
        });
    }


    
    public void setControlador(ControladorJuego controlador) {
        this.controlador = controlador;
    }

    public void setMostrarEfectosTimer(boolean mostrar) {
        this.mostrarEfectosTimer = mostrar;
    }
    
    public void actualizarTiempo(int segundos) {
    SwingUtilities.invokeLater(() -> {
        int minutos = segundos / 60;
        int segs = segundos % 60;
        
        // Formatear con HTML para usar diferentes fuentes
        String tiempoHTML = String.format(
            "<html><span style='font-family: %s;'>%02d</span>" +
            "<span style='font-family: Monospaced;'>:</span>" +
            "<span style='font-family: %s;'>%02d</span></html>",
            fuenteCustom.getFamily(), minutos,
            fuenteCustom.getFamily(), segs
        );
        
        lblTiempo.setText(tiempoHTML);
        
        if(mostrarEfectosTimer){
            if (segundos <= 10) {
                lblTiempo.setForeground(new Color(255, 50, 50));
                lblTiempo.setVisible(true); // Sin parpadeo
            } else if (segundos <= 30) {
                lblTiempo.setForeground(new Color(255, 200, 0));
                lblTiempo.setVisible(true);
            } else {
                lblTiempo.setForeground(Color.WHITE);
                lblTiempo.setVisible(true);
            }
        } else {
            lblTiempo.setForeground(Color.WHITE);
            lblTiempo.setVisible(true);
        }
        
        repaint();
    });
}
}