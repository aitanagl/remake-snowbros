package CapaLogica.Strategies.StrategiesJugador;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.SoundManager;
import CapaLogica.Estados.Jugador.EstadoCayendoJugador;
import EntidadesJuego.Personaje.Jugador;
import Grafica.ConstantesVistas;

public class SaltarNormalStrategy implements SaltarStrategy {
    private Thread threadSalto;
    private Thread threadTrepar;
    private volatile boolean hiloActivo = false;
    private volatile boolean activo = false;

    public SaltarNormalStrategy() {}

    @Override
    public void ejecutar(Jugador jugador) {
        if(jugador.isEnEscalera()) {
            jugador.spriteAutomatico(ClaveSkinEntidad.TREPANDO);
            trepar(jugador);
        }
        else {
            jugador.spriteAutomatico(ClaveSkinEntidad.SALTANDO);
            saltar(jugador);
        }

    }

    private void saltar(Jugador jugador) {
        if (jugador.isEnSuelo() && !hiloActivo && !jugador.isSaltando() && !jugador.isTrepando() && !jugador.isEnEscalera()) {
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

    public void detenerSalto() {
        hiloActivo = false;
        if (threadSalto != null && threadSalto.isAlive()) {
            threadSalto.interrupt();
        }
    }

    private void trepar(Jugador jugador) {
        if (!activo && !jugador.isTrepando()) {
            SoundManager.playSound("trepando", "squeak_escalera.wav");
            jugador.setTrepando(true);
            jugador.setEnSuelo(false);
            activo = true;
            threadTrepar = new Thread(() -> {
                try {

                    while (activo && jugador.isEnEscalera() && !jugador.isEnSuelo()) {
                        Thread.sleep(20);

                        javax.swing.SwingUtilities.invokeLater(() -> {
                            jugador.setPosY(jugador.getPosY() - 2); // subir
                            jugador.notificarObserverGrafico();
                            jugador.actualizarHitbox();
                            jugador.notificarObserverMovimiento();
                        });

                        if(!jugador.isEnEscalera()) {
                            detenerTrepar();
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

    public void detenerTrepar() {
        activo = false;
        if (threadTrepar != null && threadTrepar.isAlive())
            threadTrepar.interrupt();
    }
}
