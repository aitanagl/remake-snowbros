package Grafica.Paneles;

import java.awt.*;
import javax.swing.*;

import Juego.Ranking.PuntajeJugador;
import Juego.Ranking.Ranking;

public class PanelNombreJugador extends JPanel {
    private JTextField campoNombre;
    private JButton botonAceptar;
    private PuntajeJugador puntaje;
    private Runnable callback; // para volver al panel de puntajes o lo que definas

    public PanelNombreJugador(PuntajeJugador puntaje, Runnable callback) {
        this.puntaje = puntaje;
        this.callback = callback;
        configurarPanel();
    }

    private void configurarPanel() {
        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        JLabel titulo = new JLabel("¡Nuevo récord! Ingresá tu nombre:", SwingConstants.CENTER);
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));

        campoNombre = new JTextField(10);
        campoNombre.setFont(new Font("Arial", Font.PLAIN, 20));
        campoNombre.setHorizontalAlignment(JTextField.CENTER);

        botonAceptar = new JButton("Aceptar");
        botonAceptar.setFont(new Font("Arial", Font.BOLD, 18));

        JPanel centro = new JPanel(new GridLayout(3, 1, 10, 10));
        centro.setBackground(Color.BLACK);
        centro.add(titulo);
        centro.add(campoNombre);
        centro.add(botonAceptar);

        add(centro, BorderLayout.CENTER);

        configurarAcciones();
    }

    private void configurarAcciones() {
        botonAceptar.addActionListener(e -> {
            String nombre = campoNombre.getText().trim();

            if (!nombre.isEmpty()) {
                // ✅ Guardar el nombre en el puntaje
                puntaje.setNombreJugador(nombre);

                // ✅ Agregar al ranking y persistirlo
                Ranking ranking = Ranking.getInstancia();
                ranking.agregarPuntaje(puntaje.getModoDeJuego(), puntaje);

                // ✅ Volver al panel correspondiente (ej. Ranking)
                if (callback != null)
                    callback.run();
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Por favor, ingresá un nombre antes de continuar.",
                    "Nombre vacío",
                    JOptionPane.WARNING_MESSAGE
                );
            }
        });
    }
}
