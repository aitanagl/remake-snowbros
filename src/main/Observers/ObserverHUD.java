package Observers;

import java.awt.*;
import javax.swing.*;

public class ObserverHUD extends JPanel implements ObserverEstadoJugador, ObserverNivel {
    
    private JLabel lblNivel;
    private JLabel lblPuntaje;
    private JLabel lblVidas;
    
    public ObserverHUD() {
        super();
        setLayout(new FlowLayout(FlowLayout.LEFT, 30, 5));
        setBackground(Color.BLACK);
        
        // Crear etiquetas
        lblNivel = crearEtiqueta("Nivel 1");
        lblPuntaje = crearEtiqueta("Puntaje 0000");
        lblVidas = crearEtiqueta("Vidas 3");

        ImageIcon iconoCorazon = new ImageIcon("src/main/resources/Assets/Sprites/Vida/vida.png");
        Image imgEscalada = iconoCorazon.getImage().getScaledInstance(25, 25, Image.SCALE_SMOOTH);
        iconoCorazon = new ImageIcon(imgEscalada);

        lblVidas.setIcon(iconoCorazon);
        lblVidas.setHorizontalTextPosition(SwingConstants.LEFT); // texto a la derecha del icono
        lblVidas.setIconTextGap(10); // espacio entre icono y texto
        
        // Agregar al panel
        add(lblNivel);
        add(lblPuntaje);
        add(lblVidas);
    }
    
    private JLabel crearEtiqueta(String texto) {
        JLabel label = new JLabel(texto);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("ArcadeClassic", Font.BOLD, 30));
        return label;
    }
    
    // Implementación de ObserverEstadoJugador
    @Override
    public void actualizarPuntaje(int puntaje) {
        SwingUtilities.invokeLater(() -> {
            lblPuntaje.setText(String.format("Puntaje %04d", puntaje));
            repaint();
        });
    }
    
    @Override
    public void actualizarVidas(int vidas) {
        SwingUtilities.invokeLater(() -> {
            lblVidas.setText("Vidas " + vidas);
            repaint();
        });
    }
    
    // Implementación de ObserverNivel
    @Override
    public void actualizarNumeroNivel(int numeroNivel) {
        SwingUtilities.invokeLater(() -> {
            lblNivel.setText("Nivel: " + numeroNivel);
            repaint();
        });
    }

    @Override
    public void actualizar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizar'");
    }
}