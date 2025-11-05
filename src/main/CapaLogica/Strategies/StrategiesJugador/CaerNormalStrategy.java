package CapaLogica.Strategies.StrategiesJugador;

import CapaLogica.ClaveSkinEntidad;
import EntidadesJuego.Personaje.Jugador;

public class CaerNormalStrategy implements CaerStrategy {
    protected Thread threadCaida;

    public CaerNormalStrategy(Jugador jugador) {
    }

    public void ejecutar(Jugador jugador) {
        iniciarCaida(jugador);
        //jugador.setPosY(jugador.getPosY() + 2); // cae 1 píxel
        //jugador.notificarObserverGrafico();
        //jugador.notificarObserverMovimiento();
    }

    private void iniciarCaida(Jugador jugador) {
        jugador.spriteAutomatico(ClaveSkinEntidad.CAYENDO);

        threadCaida = new Thread(() -> {
            try {
                while (!jugador.isEnSuelo()) {
                    // Movimiento hacia abajo: por ejemplo, 1 píxel cada 2 ms
                    Thread.sleep(5);
                    javax.swing.SwingUtilities.invokeLater(() -> {
                        jugador.setPosY(jugador.getPosY() + 2); // cae 1 píxel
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