package CapaLogica.Estados.Jugador;

import javax.swing.SwingUtilities;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Juego.Nivel.DisparoListener;

public class EstadoInvulnerableJugador extends EstadoJugador {
    
    private int contadorFrames;
    private Thread threadMuriendo;
    private Thread threadParpadeo;
    private volatile boolean parpadeando;

    public EstadoInvulnerableJugador() {
        getJugador().spriteAutomatico(ClaveSkinEntidad.MURIENDO);
        contadorFrames=0;
        parpadeando = true;
    }

    @Override
    public void caminar(Direccion dire) {}

    @Override
    public void disparar(DisparoListener disparoListener) {}

    @Override
    public void entrar() {
        getJugador().spriteAutomatico(ClaveSkinEntidad.MURIENDO);
        getJugador().setInvulnerable(true);

        threadMuriendo = new Thread(() -> {
            try {
                Thread.sleep(1400);
                
                SwingUtilities.invokeLater(() -> {
                    if(getJugador().getVidas()==0)
                        morir();
                    else
                        if(getJugador().getVidas()>=1)
                        respawnear();
                });
                
            } catch (InterruptedException e) {
                System.out.println("Thread muriendo interrumpido");
            }
        });
        
        threadMuriendo.setName("Thread-Respawn");
        threadMuriendo.start();       
    }

    private void respawnear() {
        threadMuriendo.interrupt();
        getJugador().setPosX(70);
        getJugador().setPosY(480);
        getJugador().notificarObserverGrafico();
        getJugador().notificarObserverMovimiento();
        System.out.println("DEBUG: Jugador respawneado a (" + 
                            getJugador().getPosX() + ", " + getJugador().getPosY() + ")");
                    
        parpadeando = false;
                    
        getJugador().cambiarEstadoJugador(new EstadoNormalJugador());
                    
                    /*
                    // Desactivar invulnerabilidad después de 2 segundos
                    Thread threadDesactivarInv = new Thread(() -> {
                        try {
                            Thread.sleep(2000);
                            getJugador().setInvulnerable(false);
                            System.out.println("DEBUG: Invulnerabilidad desactivada después del respawn");
                        } catch (InterruptedException e) {
                            System.out.println("Thread desactivar invulnerabilidad interrumpido");
                        }
                    });
                    threadDesactivarInv.start();
                    */

        // Thread parpadeo (sin cambios)
        threadParpadeo = new Thread(() -> {
            while (parpadeando) {
                try {
                    Thread.sleep(100);
                    
                    SwingUtilities.invokeLater(() -> {
                        if (parpadeando) {
                            contadorFrames++;
                            if (contadorFrames % 2 == 0) {
                                getJugador().setVisible(!getJugador().isVisible());
                            }
                        }
                    });
                } catch (InterruptedException e) {
                    System.out.println("Thread parpadeo interrumpido");
                    break;
                }
            }
        });
        
        threadParpadeo.setName("Thread-Parpadeo");
        threadParpadeo.start();
    }

    private void morir() {
        threadMuriendo.interrupt();
        getJugador().setPosX(70);
        getJugador().setPosY(480);
        getJugador().notificarObserverGrafico();
        getJugador().notificarObserverMovimiento();
        System.out.println("Jugador MURIÓ. Por ahora lo hacemos respawnear porque falta que el juego refleje la muerte de Nick.");
        getJugador().notificarMuerte();
    }

    @Override
    public void recibirDaño() {
    }

    @Override
    public void salir() {
        parpadeando=false;
        getJugador().setInvulnerable(false);
        getJugador().setVisible(true);

        if(threadParpadeo!=null && threadParpadeo.isAlive()){
            threadParpadeo.interrupt();
        }
    }

    @Override
    public void saltar() {}

    @Override
    public void actualizar() { 
    }

    @Override
    public void bailar(String codigo) {}

    @Override
    public void colisionarCon(Enemigo e) {}

    @Override
    public void colisionarCon(Proyectil p) {}

    @Override
    public void colisionarCon(Plataforma p) {}

    @Override
    public void colisionarCon(PowerUp p) {}

    @Override
    public void colisionarCon(Pared p) {}

    //@Override
    //public void noHayColisiones() {}
}