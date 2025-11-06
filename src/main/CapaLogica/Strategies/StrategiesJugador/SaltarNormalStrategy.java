package CapaLogica.Strategies.StrategiesJugador;

import CapaLogica.SoundManager;
import CapaLogica.Estados.Jugador.EstadoCayendoJugador;
import EntidadesJuego.Personaje.Jugador;

public class SaltarNormalStrategy implements SaltarStrategy {
    protected Thread threadSalto;

    public SaltarNormalStrategy() {}

    @Override
    public void ejecutar(Jugador jugador) {
        if (jugador.isEnSuelo()) {
            jugador.setEnSuelo(false);
            jugador.setSaltando(true);
            SoundManager.playSound("jump", "jump.wav");
            
            threadSalto = new Thread(() -> {
                try {
                    final int alturaMax = 21;
                    
                    for (int paso = 0; paso < alturaMax; paso++) {
                        Thread.sleep(15);
                        
                        javax.swing.SwingUtilities.invokeLater(() -> {
                            jugador.setPosY(jugador.getPosY() - 5);
                            jugador.actualizarHitbox();
                            jugador.notificarObserverMovimiento();
                            jugador.notificarObserverGrafico();
                        });
                    }
                    
                    // Después de completar todas las iteraciones
                    javax.swing.SwingUtilities.invokeLater(() -> {
                        System.out.println("Salto completado, cambiando a cayendo");
                        jugador.setSaltando(false);
                    });
                    
                } catch (InterruptedException e) {
                    System.out.println("Thread de salto interrumpido");
                    // Si se interrumpe, también cambiar a cayendo
                    javax.swing.SwingUtilities.invokeLater(() -> {
                        jugador.setSaltando(false);
                        jugador.cambiarEstadoJugador(new EstadoCayendoJugador());
                    });
                }
            });

            threadSalto.setName("Thread-SaltoJugador");
            threadSalto.start();
        }
    }
}