package CapaLogica.Strategies;

import EntidadesJuego.Personaje.Jugador;
import javax.swing.Timer;

import CapaLogica.Direccion;
import CapaLogica.Estados.EstadoEntidad;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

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
            final int alturaMax = 15;
            int mov = (jugador.getDireccionActual() == Direccion.IZQUIERDA) ? -1 : 1;
            final int movimiento = mov;

            Timer timer = new Timer(15, null);

            jugador.setEnSuelo(false); // empieza el salto
            timer.addActionListener(new ActionListener() {
                boolean subiendo = true;

                public void actionPerformed(ActionEvent e) {
                    if (subiendo) {
                        jugador.setPosY(jugador.getPosY() - 5);
                        jugador.setPosX(jugador.getPosX() + movimiento);
                        paso[0]++;
                        if (paso[0] >= alturaMax) subiendo = false;
                    } else {
                        jugador.setPosY(jugador.getPosY() + 5);
                        jugador.setPosX(jugador.getPosX() + movimiento);
                        paso[0]--;

                        jugador.notificarObserverMovimiento();

                        if (jugador.isEnSuelo()) {
                            jugador.spriteAutomatico(EstadoEntidad.QUIETO);
                            ((Timer)e.getSource()).stop();
                        }

                        if (paso[0] <= 0) {
                            jugador.setEnSuelo(true);
                            jugador.spriteAutomatico(EstadoEntidad.QUIETO);
                            ((Timer)e.getSource()).stop(); // terminó el salto
                        }
                    }

                    jugador.notificarObserverGrafico();
                }
            });

            timer.start();
            System.out.println("logre saltar");
        }
    }

}