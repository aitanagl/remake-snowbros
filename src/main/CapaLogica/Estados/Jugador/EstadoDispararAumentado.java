package CapaLogica.Estados.Jugador;

import CapaLogica.Strategies.StrategiesJugador.CaminarNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.CaminarStrategy;
import CapaLogica.Strategies.StrategiesJugador.DispararNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.DispararStrategy;
import CapaLogica.Strategies.StrategiesJugador.SaltarNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.SaltarStrategy;
public class EstadoDispararAumentado extends EstadoNormalJugador {

    protected CaminarStrategy caminarStrategy;
    protected SaltarStrategy saltarStrategy;
    protected DispararStrategy dispararStrategy;
    protected int tiempoVida;
    protected static final int tiempoInvulnerable=200;
    protected float velocidadExtra, tiempoEfecto;

    protected Thread threadEfectoPocion;

    public EstadoDispararAumentado(float velocidadExtra, float tiempoEfecto) {
        this.velocidadExtra = velocidadExtra;
        this.tiempoEfecto = tiempoEfecto;
    }

    @Override
    public void entrar() {
        caminarStrategy=new CaminarNormalStrategy(getJugador().getDireccionActual());
        saltarStrategy= new SaltarNormalStrategy();
        dispararStrategy=new DispararNormalStrategy();
        tiempoVida=0;
        getJugador().setVelocidadMovimiento(getJugador().getVelocidadMovimientoBase() + velocidadExtra);

        long tiempoEsperaMs = (long) (tiempoEfecto * 1000);
        
        threadEfectoPocion = new Thread(() -> {
            try {
                Thread.sleep(tiempoEsperaMs); 
                
                javax.swing.SwingUtilities.invokeLater(() -> {
                    if (getJugador().getEstadoActual() == this) {
                        getJugador().cambiarEstadoJugador(new EstadoNormalJugador());
                    }
                });
                
            } catch (InterruptedException e) {
                System.out.println("Thread efectoPocion (Fuerza Aumentada) interrumpido.");
            }
        });
        
        threadEfectoPocion.setName("Thread-EfectoFuerzaAumentada");
        threadEfectoPocion.start();
    }

    @Override
    public void salir() {
        getJugador().setVelocidadMovimiento(getJugador().getVelocidadMovimientoBase());
        if (threadEfectoPocion != null && threadEfectoPocion.isAlive()) {
            threadEfectoPocion.interrupt();
        }
    }

}