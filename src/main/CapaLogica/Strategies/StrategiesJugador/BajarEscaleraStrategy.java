package CapaLogica.Strategies.StrategiesJugador;

import EntidadesJuego.Personaje.Jugador;

public class BajarEscaleraStrategy implements CaerStrategy {
    private Thread threadBajar;
    private volatile boolean activo = false;

    public BajarEscaleraStrategy() {}

    @Override
    public void ejecutar(Jugador jugador) {
        if (!activo) {
            activo = true;
            threadBajar = new Thread(() -> {
                try {
                    final int alturaMax = 40;  // o algún límite lógico
                    int paso = 0;

                    while (activo && paso < alturaMax) {
                        Thread.sleep(20);

                        javax.swing.SwingUtilities.invokeLater(() -> {
                            jugador.setPosY(jugador.getPosY() + 2); // bajar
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

            threadBajar.setName("Thread-TreparJugador");
            threadBajar.start();
        }
    }

    public void detener() {
        activo = false;
        if (threadBajar != null && threadBajar.isAlive())
            threadBajar.interrupt();
    }
    
}
