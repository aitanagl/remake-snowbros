package CapaLogica.Estados.Jugador;

import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Juego.Nivel.DisparoListener;
import javax.swing.SwingUtilities;
import CapaLogica.ClaveSkinEntidad;



public class EstadoRespawnJugador extends EstadoJugador {
    private int contadorFrames;
    private Thread threadRespawn;
    private Thread threadParpadeo;
    private volatile boolean parpadeando;

    public EstadoRespawnJugador() {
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
        // ✅ DESACTIVAR INVULNERABILIDAD AL ENTRAR AL RESPAWN
        getJugador().setInvulnerable(false);
        
        threadRespawn = new Thread(() -> {
            try {
                Thread.sleep(1400);
                
                SwingUtilities.invokeLater(() -> {
                    getJugador().setPosX(70);
                    getJugador().setPosY(480);
                    getJugador().notificarObserverMovimiento();
                    System.out.println("DEBUG: Jugador respawneado a (" + 
                                    getJugador().getPosX() + ", " + getJugador().getPosY() + ")");
                    
                    parpadeando = false;
                    
                    // ✅ ACTIVAR INVULNERABILIDAD NUEVAMENTE POR 2 SEGUNDOS
                    getJugador().setInvulnerable(true);
                    
                    getJugador().cambiarEstadoJugador(new EstadoNormalJugador());
                    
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
                });
            } catch (InterruptedException e) {
                System.out.println("Thread respawn interrumpido");
            }
        });
        
        threadRespawn.setName("Thread-Respawn");
        threadRespawn.start();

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

    @Override
    public void recibirDaño() {
        // ✅ NUNCA RECIBIR DAÑO EN RESPAWN
        System.out.println("DEBUG: recibirDaño() llamado en Respawn - IGNORADO");
    }

    @Override
    public void salir() {
        parpadeando=false;
        getJugador().setVisible(true);

        if(threadRespawn!=null && threadRespawn.isAlive()){
            threadRespawn.interrupt();
        }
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

    @Override
    public void noHayColisiones() {}

}
