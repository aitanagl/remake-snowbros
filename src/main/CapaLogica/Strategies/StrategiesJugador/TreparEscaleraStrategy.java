package CapaLogica.Strategies.StrategiesJugador;

import EntidadesJuego.Personaje.Jugador;

public class TreparEscaleraStrategy implements SaltarStrategy {
    private Thread threadTrepar;
    private volatile boolean activo = false;

    @Override
    public void ejecutar(Jugador jugador) {
        if (!activo) {
            activo = true;
            threadTrepar = new Thread(() -> {
                try {
                    final int alturaMax = 40;  // o algún límite lógico
                    int paso = 0;

                    while (activo && paso < alturaMax) {
                        Thread.sleep(20);

                        javax.swing.SwingUtilities.invokeLater(() -> {
                            jugador.setPosY(jugador.getPosY() - 2); // subir
                            jugador.actualizarHitbox();
                            jugador.notificarObserverMovimiento();
                            jugador.notificarObserverGrafico();
                        });

                        paso++;

                        // si detectás colisión con techo o ya subió todo, cortás
                        if (jugador.isEnSuelo()) { 
                            break;
                        }
                    }

                } catch (InterruptedException e) {
                    System.out.println("Trepar interrumpido");
                } finally {
                    activo = false;
                }
            });

            threadTrepar.setName("Thread-TreparJugador");
            threadTrepar.start();
        }
    }

    public void detener() {
        activo = false;
        if (threadTrepar != null && threadTrepar.isAlive())
            threadTrepar.interrupt();
    }
}
