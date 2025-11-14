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
        // Detener efecto anterior si existe
        detenerEfecto();
        
        efectoActivo = true;
        
        threadEfecto = new Thread(() -> {
            try {
                // Aplicar efecto inmediatamente
                SwingUtilities.invokeLater(accionAplicar);
                
                // Esperar duración del efecto
                Thread.sleep(duracionMs);
                
                // Revertir efecto al terminar
                if (efectoActivo) {
                    SwingUtilities.invokeLater(() -> {
                        accionRevertir.run();
                        efectoActivo = false;
                        System.out.println(this.getClass().getSimpleName() + 
                                         " - Efecto terminado");
                    });
                }
                
            } catch (InterruptedException e) {
                System.out.println(this.getClass().getSimpleName() + " - Thread interrumpido");
                // Si se interrumpe, revertir efecto de todos modos
                SwingUtilities.invokeLater(() -> {
                    accionRevertir.run();
                    efectoActivo = false;
                });
            }
        });
        
        threadEfecto.setName("Thread-" + this.getClass().getSimpleName());
        threadEfecto.setDaemon(true); // Se detiene con la aplicación
        threadEfecto.start();
    }
    
    public void detenerEfecto() {
        if (threadEfecto != null && threadEfecto.isAlive()) {
            efectoActivo = false;
            threadEfecto.interrupt();
            try {
                threadEfecto.join(100); // Esperar máximo 100ms
            } catch (InterruptedException e) {
                // Ignorar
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