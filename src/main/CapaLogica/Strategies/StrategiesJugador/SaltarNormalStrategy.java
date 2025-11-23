package CapaLogica.Strategies.StrategiesJugador;

import java.util.Random;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.SoundManager;
import EntidadesJuego.Personaje.Jugador;

public class SaltarNormalStrategy implements SaltarStrategy {
    private Thread threadSalto;
    private Thread threadTrepar;
    private volatile boolean hiloActivo = false;
    private volatile boolean activo = false;
    private Random randomGenerator;

    public SaltarNormalStrategy() {
        randomGenerator = new Random();
    }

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
        if (!hiloActivo && jugador.isEnSuelo() && !jugador.isTrepando() && !jugador.isEnEscalera()) {
                hiloActivo = true;
                jugador.setEnSuelo(false);
                jugador.setSaltando(true);
                
                int randomint = randomGenerator.nextInt(10);
                String nombreRandom = "" + randomint;
                
                SoundManager.playSound(nombreRandom, "jump.wav");

                threadSalto = new Thread(() -> {
                    try {
                        final int alturaMax = 32;
                        int paso = 0;

                        while (hiloActivo && paso < alturaMax&& jugador.isSaltando()) {
                            Thread.sleep(10);

                            javax.swing.SwingUtilities.invokeLater(() -> {
                                if(hiloActivo&& jugador.isSaltando()){
                                    jugador.setPosY(jugador.getPosY() - 5);
                                    jugador.actualizarHitbox();
                                    jugador.notificarObserverMovimiento();
                                    jugador.notificarObserverGrafico();
                                }
                                
                            });

                            paso++;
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
        javax.swing.SwingUtilities.invokeLater(() -> {
            Jugador.getInstance().setSaltando(false);
        });
    }

    private void trepar(Jugador jugador) {
        if (!activo && !jugador.isTrepando() && jugador.isEnEscalera()) {
            SoundManager.playSound(this.toString(), "squeak_escalera.wav");
            jugador.setTrepando(true);
            jugador.setEnSuelo(false);
            activo = true;
            threadTrepar = new Thread(() -> {
                try {

                    while (activo && jugador.isEnEscalera() && !jugador.isEnSuelo()) {
                        Thread.sleep(20);

                        javax.swing.SwingUtilities.invokeLater(() -> {
                            jugador.setPosY(jugador.getPosY() - 2);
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
        
        javax.swing.SwingUtilities.invokeLater(() -> {
            Jugador.getInstance().setTrepando(false);
        });
    }
}
