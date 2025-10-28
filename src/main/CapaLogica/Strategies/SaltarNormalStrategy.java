package CapaLogica.Strategies;

import EntidadesJuego.Personaje.Jugador;
import javax.swing.Timer;

import CapaLogica.Estados.EstadoEntidad;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SaltarNormalStrategy implements SaltarStrategy {
    public SaltarNormalStrategy() {

    }

    public void ejecutar(Jugador jugador) {
        System.out.println("quiero saltar");
        if (!jugador.isEnSuelo()) return;

        final int[] paso = {0}; // contador de frames
        final int alturaMax = 5; // cantidad de pixels por frame
        Timer timer = new Timer(50, null); // 50ms por frame (~20fps)

        timer.addActionListener(new ActionListener() {
            boolean subiendo = true;    
            public void actionPerformed(ActionEvent e) {
                if (subiendo) {
                    jugador.setPosY(jugador.getPosY() - 5); // subir
                    paso[0]++;
                    if (paso[0] >= alturaMax) subiendo = false; // cambio de dirección
                } else {
                    jugador.setPosY(jugador.getPosY() + 5); // bajar
                    paso[0]--;
                    if (paso[0] <= 0) {
                        ((Timer)e.getSource()).stop(); // terminó el salto
                        jugador.toggleEnSuelo();

                        jugador.spriteAutomatico(EstadoEntidad.QUIETO);
                    }
                }
                jugador.notificarObserverGrafico();
            }
        });
        
        jugador.toggleEnSuelo();
        timer.start();
    }
}