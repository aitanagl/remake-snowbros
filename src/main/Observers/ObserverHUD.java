package Observers;

import java.awt.*;
import javax.swing.*;

public class ObserverHUD extends JPanel implements ObserverEstadoJugador, ObserverNivel {
    
    private JLabel lblNivel;
    private JLabel lblPuntaje;
    private JLabel lblVidas;
    private JLabel lblTiempo;
    
    public ObserverHUD() {
        super();
        setLayout(null); // Usamos posicionamiento absoluto para más control
        setBackground(new Color(20, 20, 30)); // Fondo oscuro elegante
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 3, 0, new Color(100, 100, 255)), // Borde inferior azul
            BorderFactory.createEmptyBorder(5, 10, 5, 10) // Padding interno
        ));
        
        // Crear contenedores para cada elemento
        JPanel panelNivel = crearPanelInfo("NIVEL", "1", 10);
        JPanel panelPuntaje = crearPanelInfo("PUNTAJE", "000000", 180);
        JPanel panelVidas = crearPanelVidas(380);
        JPanel panelTiempo = crearPanelInfo("TIEMPO", "000", 520);
        
        add(panelNivel);
        add(panelPuntaje);
        add(panelVidas);
        add(panelTiempo);
    }
    
    private JPanel crearPanelInfo(String titulo, String valorInicial, int posX) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(20, 20, 30));
        panel.setBounds(posX, 5, 160, 40);
        
        // Etiqueta de título (pequeña, encima)
        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setForeground(new Color(150, 150, 180));
        lblTitulo.setFont(new Font("ArcadeClassic", Font.PLAIN, 16));
        lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Etiqueta de valor (grande, debajo)
        JLabel lblValor = new JLabel(valorInicial);
        lblValor.setForeground(Color.WHITE);
        lblValor.setFont(new Font("ArcadeClassic", Font.BOLD, 28));
        lblValor.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        panel.add(lblTitulo);
        panel.add(lblValor);
        
        // Guardar referencia según el tipo
        if (titulo.equals("NIVEL")) {
            lblNivel = lblValor;
        } else if (titulo.equals("PUNTAJE")) {
            lblPuntaje = lblValor;
        } else if (titulo.equals("TIEMPO")) {
            lblTiempo = lblValor;
        }
        
        return panel;
    }
    
    private JPanel crearPanelVidas(int posX) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(20, 20, 30));
        panel.setBounds(posX, 5, 120, 40);
        
        // Etiqueta de título
        JLabel lblTitulo = new JLabel("VIDAS");
        lblTitulo.setForeground(new Color(150, 150, 180));
        lblTitulo.setFont(new Font("ArcadeClassic", Font.PLAIN, 16));
        lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Etiqueta de vidas con icono
        lblVidas = new JLabel("3");
        lblVidas.setForeground(Color.WHITE);
        lblVidas.setFont(new Font("ArcadeClassic", Font.BOLD, 28));
        lblVidas.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Cargar y escalar el icono
        try {
            ImageIcon iconoCorazon = new ImageIcon("src/main/resources/Assets/Sprites/Vida/vida.png");
            Image imgEscalada = iconoCorazon.getImage().getScaledInstance(22, 22, Image.SCALE_SMOOTH);
            iconoCorazon = new ImageIcon(imgEscalada);
            lblVidas.setIcon(iconoCorazon);
            lblVidas.setHorizontalTextPosition(SwingConstants.RIGHT);
            lblVidas.setIconTextGap(8);
        } catch (Exception e) {
            // Si no se encuentra la imagen, usar emoji
            lblVidas.setText("❤️ 3");
        }
        
        panel.add(lblTitulo);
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
                lblVidas.setText("❤️ " + vidas);
            }
            
            // Efecto visual cuando pierde vidas
            if (vidas <= 1) {
                lblVidas.setForeground(new Color(255, 50, 50)); // Rojo cuando quedan pocas vidas
            } else {
                lblVidas.setForeground(Color.WHITE);
            }
            repaint();
        });
    }
    
    // Implementación de ObserverNivel
    @Override
    public void actualizarNumeroNivel(int numeroNivel) {
        SwingUtilities.invokeLater(() -> {
            lblNivel.setText(String.valueOf(numeroNivel));
            repaint();
        });
    }
    
    public void actualizarTiempo(int segundosTotales) {
        SwingUtilities.invokeLater(() -> {
            int minutos = segundosTotales / 60;
            int segundos = segundosTotales % 60;
            lblTiempo.setText(String.format("%02d:%02d", minutos, segundos));
            
            // Efecto visual cuando queda poco tiempo
            if (segundosTotales <= 10) {
                lblTiempo.setForeground(new Color(255, 50, 50)); // Rojo urgente
            } else if (segundosTotales <= 30) {
                lblTiempo.setForeground(new Color(255, 200, 0)); // Amarillo advertencia
            } else {
                lblTiempo.setForeground(Color.WHITE);
            }
            repaint();
        });
    }
}