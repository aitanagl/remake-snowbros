package CapaLogica.Strategies.StrategiesJugador;

import CapaLogica.ClaveSkinEntidad;
import EntidadesJuego.Personaje.Jugador;

public class CaerNormalStrategy implements CaerStrategy {
    protected Thread threadCaida;
    private volatile boolean enCaida = false;

    public CaerNormalStrategy(Jugador jugador) {
    }

    public void ejecutar(Jugador jugador) {
        iniciarCaida(jugador);
    }

    private void iniciarCaida(Jugador jugador) {
        if (enCaida) return; // Evitar múltiples threads de caída
        
        enCaida = true;
        jugador.spriteAutomatico(ClaveSkinEntidad.CAYENDO);

        threadCaida = new Thread(() -> {
            try {
                while (!jugador.isEnSuelo() && enCaida) {
                    Thread.sleep(5);
                    javax.swing.SwingUtilities.invokeLater(() -> {
                        if (!jugador.isEnSuelo()) {
                            jugador.setPosY(jugador.getPosY() + 2);
                            jugador.actualizarHitbox();  // ⭐ CRÍTICO: actualizar hitbox
                            jugador.notificarObserverMovimiento();
                            jugador.notificarObserverGrafico();
                        }
                    });
                }
                enCaida = false;
            } catch (InterruptedException e) {
                System.out.println("Thread de caída interrumpido");
                enCaida = false;
            }
        });

        threadCaida.setName("Thread-CaidaJugador");
        threadCaida.start();
    }

    public void detenerCaida() {
        enCaida = false;
    }
}