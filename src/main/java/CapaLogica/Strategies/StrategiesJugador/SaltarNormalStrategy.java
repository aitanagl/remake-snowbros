package CapaLogica.Strategies.StrategiesJugador;

import CapaLogica.Estados.Jugador.EstadoCayendoJugador;
import EntidadesJuego.Personaje.Jugador;

public class SaltarNormalStrategy implements SaltarStrategy {

    protected Thread threadSalto;

    public SaltarNormalStrategy() {}

    @Override
    public void ejecutar(Jugador jugador) {

        if (jugador.isEnSuelo()) {
            jugador.setEnSuelo(false);
            threadSalto = new Thread(() -> {
                try {
                    final int alturaMax = 21;
                    int paso = 0;

                    while (paso < alturaMax) {
                        Thread.sleep(15);
                        final int pasoFinal = paso;

                        javax.swing.SwingUtilities.invokeLater(() -> {
                            jugador.setPosY(jugador.getPosY() - 5);
                            jugador.notificarObserverMovimiento();
                            jugador.actualizarHitbox();
                            jugador.notificarObserverGrafico();
                        });

                        paso++;
                    }

                    // cuando llega a la altura máxima, cambia a cayendo
                    javax.swing.SwingUtilities.invokeLater(() -> {
                        jugador.cambiarEstadoJugador(new EstadoCayendoJugador());
                    });

                } catch (InterruptedException e) {
                    System.out.println("Thread de salto interrumpido");
                }
            });

            threadSalto.setName("Thread-SaltoJugador");
            threadSalto.start();
        }
    }
}
