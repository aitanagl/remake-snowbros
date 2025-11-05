package CapaLogica.Strategies;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Timer;

import CapaLogica.Estados.Jugador.EstadoCayendoJugador;
import EntidadesJuego.Personaje.Jugador;

public class SaltarNormalStrategy implements SaltarStrategy {
    public SaltarNormalStrategy() {
        //TO-DO
    }

    public void ejecutar(Jugador jugador) {
        System.out.println("quiero saltar!");
        if (!jugador.isEnSuelo())
            System.out.println("no puedo saltar");
        
        else {

            final int[] paso = {0};
            final int alturaMax = 20;

            Timer timer = new Timer(15, null);

            jugador.setEnSuelo(false); // empieza el salto
            timer.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {
                        jugador.setPosY(jugador.getPosY() - 5);
                        jugador.notificarObserverMovimiento();
                        paso[0]++;
                        if (paso[0] >= alturaMax) {
                            jugador.setEstadoActual(new EstadoCayendoJugador());
                            ((Timer)e.getSource()).stop();
                        }

                    jugador.notificarObserverGrafico();
                }
            });

            timer.start();
            System.out.println("logre saltar");
        }
    }

}