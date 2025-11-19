package CapaLogica.Estados.Jugador;

import CapaLogica.Direccion;
import CapaLogica.Strategies.StrategiesJugador.CaminarRapidoStrategy;
import CapaLogica.Strategies.StrategiesJugador.CaminarStrategy;
import CapaLogica.Strategies.StrategiesJugador.DispararNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.DispararStrategy;
import CapaLogica.Strategies.StrategiesJugador.SaltarNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.SaltarStrategy;
import Juego.Nivel.DisparoListener;

public class EstadoVelocidadAumentada extends EstadoNormalJugador {
    protected CaminarStrategy caminarStrategy;
    protected SaltarStrategy saltarStrategy;
    protected DispararStrategy dispararStrategy;
    protected int tiempoVida;
    protected static final int tiempoInvulnerable=200;
    protected float velocidadExtra, tiempoEfecto;

    protected Thread threadEfectoPocion;

    public EstadoVelocidadAumentada(float velocidadExtra, float tiempoEfecto) {
        this.velocidadExtra = velocidadExtra;
        this.tiempoEfecto = tiempoEfecto;
    }
    
    @Override
    public void caminar(Direccion dire) {
        if(caminarStrategy == null) {
            caminarStrategy = new CaminarRapidoStrategy(getJugador().getDireccionActual());
        }

        if(!getJugador().isTrepando()) {
            mecanismoCaminarNormal(dire);
        }
    }

    protected void mecanismoCaminarNormal(Direccion dire) {
        super.mecanismoCaminarNormal(dire);
    }

    @Override
    public void disparar(DisparoListener disparoListener) {
        super.disparar(disparoListener);
    }

    @Override
    public void entrar() {
        caminarStrategy=new CaminarRapidoStrategy(getJugador().getDireccionActual());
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
                System.out.println("Thread efectoPocion (Velocidad Aumentada) interrumpido.");
            }
        });
        
        threadEfectoPocion.setName("Thread-EfectoVelocidadAumentada");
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