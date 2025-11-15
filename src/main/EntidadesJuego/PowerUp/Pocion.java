package EntidadesJuego.PowerUp;

import javax.swing.SwingUtilities;

import EntidadesJuego.Personaje.Jugador;

public abstract class Pocion extends PowerUp {
    protected float tiempoEfecto;
    protected static final int puntos = 300;
    protected Thread threadEfecto;
    protected volatile boolean efectoActivo = false;

    public Pocion(float[] posiciones) {
        super(posiciones);
        setRelevanteEnPasajeDeNivel(true);
        System.out.println("pocion relevante en pasaje de nivel: " + relevanteEnPasajeDeNivel);
    }
    
    protected void iniciarEfectoTemporal(long duracionMs, Runnable accionAplicar, Runnable accionRevertir) {
        detenerEfecto();
        
        efectoActivo = true;
        
        threadEfecto = new Thread(() -> {
            try {
                SwingUtilities.invokeLater(accionAplicar);
                
                Thread.sleep(duracionMs);
                
                if (efectoActivo) {
                    SwingUtilities.invokeLater(() -> {
                        accionRevertir.run();
                        efectoActivo = false;
                        System.out.println(this.getClass().getSimpleName() + " - Efecto terminado");
                    });
                }
                
            } catch (InterruptedException e) {
                System.out.println(this.getClass().getSimpleName() + " - Thread interrumpido");
                SwingUtilities.invokeLater(() -> {
                    accionRevertir.run();
                    efectoActivo = false;
                });
            }
        });
        
        threadEfecto.setName("Thread-" + this.getClass().getSimpleName());
        threadEfecto.setDaemon(true); 
        threadEfecto.start();
    }
    
    public void detenerEfecto() {
        if (threadEfecto != null && threadEfecto.isAlive()) {
            efectoActivo = false;
            threadEfecto.interrupt();
            try {
                threadEfecto.join(100);
            } catch (InterruptedException e) {
            }
        }
    }
    
    public boolean isEfectoActivo() {
        return efectoActivo;
    }

    @Override
    public void visitarJugador(Jugador jugador) {
        aplicarEfecto(jugador);
    }

    public abstract void aplicarEfecto(Jugador jugador);
}