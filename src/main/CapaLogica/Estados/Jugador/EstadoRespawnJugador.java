package CapaLogica.Estados.Jugador;

import CapaLogica.Direccion;
import CapaLogica.Estados.ClaveSkinsEntidad;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Juego.Nivel.DisparoListener;
import javax.swing.SwingUtilities;



public class EstadoRespawnJugador extends EstadoJugador {
    private int contadorFrames;
    private Thread threadRespawn;
    private Thread threadParpadeo;
    private volatile boolean parpadeando;

    public EstadoRespawnJugador() {
        jugador.spriteAutomatico(ClaveSkinsEntidad.MURIENDO);
        contadorFrames=0;
    }

    @Override
    public void caminar(Direccion dire) {}

    @Override
    public void disparar(DisparoListener disparoListener) {}

    @Override
    public void entrar() {
        //thread respawn
        threadRespawn = new Thread(() -> {
            try {
                Thread.sleep(2000); // Esperar 2 segundos
                
                SwingUtilities.invokeLater(() -> {
                    jugador.setPosX(70);
                    jugador.setPosY(480);
                    jugador.notificarObserverMovimiento();
                    System.out.println("DEBUG: Jugador respawneado a (" + 
                                     jugador.getPosX() + ", " + jugador.getPosY() + ")");
                    
                    parpadeando = false; // Detener parpadeo
                    jugador.cambiarEstadoJugador(new EstadoNormalJugador());
                });
            } catch (InterruptedException e) {
                System.out.println("Thread respawn interrumpido");
            }
        });
        
        threadRespawn.setName("Thread-Respawn");
        threadRespawn.start();

        // Thread para el parpadeo
        threadParpadeo = new Thread(() -> {
            while (parpadeando) {
                try {
                    Thread.sleep(100); // Parpadear cada 100ms
                    
                    SwingUtilities.invokeLater(() -> {
                        if (parpadeando) {
                            contadorFrames++;
                            if (contadorFrames % 2 == 0) {
                                jugador.setVisible(!jugador.isVisible());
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
    public void salir() {
        parpadeando=false;
        jugador.setVisible(true);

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
    public void recibirDaño() {}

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

}
