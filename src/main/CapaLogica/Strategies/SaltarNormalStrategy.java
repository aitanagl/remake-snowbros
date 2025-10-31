package CapaLogica.Strategies;

import EntidadesJuego.Personaje.Jugador;
import javax.swing.Timer;

import CapaLogica.Direccion;
import CapaLogica.Estados.ClaveSkinsEntidad;
import CapaLogica.Estados.Jugador.EstadoCayendoJugador;
import CapaLogica.Estados.Jugador.EstadoJugador;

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

                public void actionPerformed(ActionEvent e) {
                        jugador.setPosY(jugador.getPosY() - 5);
                        jugador.setPosX(jugador.getPosX() + movimiento);
                        jugador.notificarObserverMovimiento();
                        paso[0]++;
                        if (paso[0] >= alturaMax) {
                            jugador.cambiarEstadoJugador(new EstadoCayendoJugador());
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