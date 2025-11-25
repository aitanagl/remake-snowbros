package CapaLogica.Estados.Jugador;

import javax.swing.SwingUtilities;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Escalera;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Estructura.PlataformaMovil;
import EntidadesJuego.Estructura.Trampa;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Helpers.SoundManager;
import Juego.Nivel.DisparoListener;

public class EstadoInvulnerableJugador extends EstadoJugador {
    
    private Thread threadMuriendo;
    private Thread threadTiempoInvulnerable;

    public EstadoInvulnerableJugador() {
        getJugador().spriteAutomatico(ClaveSkinEntidad.MURIENDO);
        
    }

    @Override
    public void caminar(Direccion dire) {}

    @Override
    public void disparar(DisparoListener disparoListener) {}

    @Override
    public void entrar() {
        SoundManager.playSound("muerejugador", "muerejugador.wav");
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

        getJugador().setPosX(getJugador().getPosXInicial());
        getJugador().setPosY(getJugador().getPosYInicial());

        getJugador().notificarObserverGrafico();
        getJugador().notificarObserverMovimiento();
                    
        getJugador().setOpacidadSilueta(0.5f);
        getJugador().cambiarEstadoJugador(new EstadoNormalJugador());

        Thread threadTiempoInvulnerable = new Thread(() -> {
            try {
                int repeticiones = 4;
                for (int i = 0; i < repeticiones; i++) {
                    SwingUtilities.invokeLater(() -> getJugador().setOpacidadSilueta(1f));
                    Thread.sleep(200);

                    SwingUtilities.invokeLater(() -> getJugador().setOpacidadSilueta(0.5f));
                    Thread.sleep(200);
                }
                SwingUtilities.invokeLater(() -> {
                    getJugador().setOpacidadSilueta(1f);
                    getJugador().setInvulnerable(false);
                });

            } catch (InterruptedException e) {
                System.out.println("Thread de invulnerabilidad interrumpido");
            }
        });

        threadTiempoInvulnerable.setName("Thread-FinInvulnerable");
        threadTiempoInvulnerable.start();
    }


    private void morir() {
        threadMuriendo.interrupt();
        getJugador().setPosX(70);
        getJugador().setPosY(480);
        getJugador().spriteAutomatico(ClaveSkinEntidad.INVISIBLE);
        getJugador().notificarObserverMovimiento();

        SwingUtilities.invokeLater(() -> {
            getJugador().notificarMuerte();
            getJugador().morir();
            Jugador.resetInstancia();
        });
    }

    @Override
    public void recibirDaño() {
    }

    @Override
    public void aplicarPocionAzul(float incrementoVelocidad, float tiempoEfecto) {}

    @Override
    public void aplicarPocionRoja(int incrementoFuerza) {}


    @Override
    public void salir() {
        getJugador().setActivo(true);

        if(threadTiempoInvulnerable!=null && threadTiempoInvulnerable.isAlive()){
            threadTiempoInvulnerable.interrupt();
        }
    }

    @Override
    public void saltar() {}

    @Override
    public void actualizar(float deltaTime) {}

    @Override
    public void jugadorQuieto() {}

    @Override
    public void bailar(String codigo) {}

    @Override
    public void colisionarCon(Enemigo e) {}

    @Override
    public void colisionarCon(Proyectil p) {}

    @Override
    public void colisionarCon(BolaDeNieve b) {}

    @Override
    public void colisionarCon(Plataforma p) {}

    @Override
    public void colisionarCon(Trampa t) {}

    @Override
    public void colisionarCon(Escalera e) {}

    @Override
    public void colisionarCon(PowerUp p) {}

    @Override
    public void colisionarCon(Pared p) {}

    @Override
    public void colisionarCon(PlataformaMovil p) {}

    @Override
    public void noHayColisiones() {}
}