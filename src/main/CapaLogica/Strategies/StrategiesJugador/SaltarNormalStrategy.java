package CapaLogica.Strategies.StrategiesJugador;

import CapaLogica.SoundManager;
import CapaLogica.Estados.Jugador.EstadoCayendoJugador;
import EntidadesJuego.Personaje.Jugador;

public class SaltarNormalStrategy implements SaltarStrategy {
    private Thread threadSalto;
    private volatile boolean hiloActivo = false; // bandera para detener manualmente

    @Override
    public void ejecutar(Jugador jugador) {
        if (jugador.isEnSuelo() && !hiloActivo) {
            hiloActivo = true;
            jugador.setEnSuelo(false);
            jugador.setSaltando(true);
            SoundManager.playSound("jump", "jump.wav");

            threadSalto = new Thread(() -> {
                try {
                    final int alturaMax = 21;
                    int paso = 0;

                    while (hiloActivo && paso < alturaMax) {
                        Thread.sleep(15);

                        javax.swing.SwingUtilities.invokeLater(() -> {
                            jugador.setPosY(jugador.getPosY() - 5);
                            jugador.actualizarHitbox();
                            jugador.notificarObserverMovimiento();
                            jugador.notificarObserverGrafico();
                        });

                        paso++;

                        // si el jugador choca el techo o entra en estado cayendo, detener
                        if (jugador.getEstadoActual().getClass().getSimpleName().equals("EstadoCayendoJugador")) {
                            break;
                        }
                    }

                } catch (InterruptedException e) {
                    System.out.println("Thread de salto interrumpido");
                } finally {
                    javax.swing.SwingUtilities.invokeLater(() -> {
                        jugador.setSaltando(false);
                        hiloActivo = false;
                    });
                }
            });

            threadSalto.setName("Thread-SaltoJugador");
            threadSalto.start();
        }
    }

    public void detener() {
        hiloActivo = false;
        if (threadSalto != null && threadSalto.isAlive()) {
            threadSalto.interrupt();
        }
    }
}
