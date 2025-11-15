package CapaLogica.Strategies.StrategiesJugador;

import CapaLogica.ClaveSkinEntidad;
import EntidadesJuego.Personaje.Jugador;

public class CaerNormalStrategy implements CaerStrategy {
    protected Thread threadCaida;

    public CaerNormalStrategy() {
    }

    public void ejecutar(Jugador jugador) {
        iniciarCaida(jugador);
    }

    private void iniciarCaida(Jugador jugador) {
        jugador.spriteAutomatico(ClaveSkinEntidad.CAYENDO);

        threadCaida = new Thread(() -> {
            try {
                while (!jugador.isEnSuelo()) {
                    Thread.sleep(5);
                    javax.swing.SwingUtilities.invokeLater(() -> {
                        jugador.setPosY(jugador.getPosY() + 8 );
                        jugador.notificarObserverGrafico();
                        jugador.notificarObserverMovimiento();
                    });
                }
            } catch (InterruptedException e) {
                System.out.println("Thread de caída interrumpido");
            }
        });

        threadCaida.setName("Thread-CaidaJugador");
        threadCaida.start();
    }
}