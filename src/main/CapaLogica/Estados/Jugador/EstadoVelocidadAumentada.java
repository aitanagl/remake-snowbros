package CapaLogica.Estados.Jugador;

import CapaLogica.Direccion;
import CapaLogica.Strategies.StrategiesJugador.CaminarRapidoStrategy;
import CapaLogica.Strategies.StrategiesJugador.DispararNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.SaltarNormalStrategy;
public class EstadoVelocidadAumentada extends EstadoNormalJugador {
    protected float velocidadExtra, tiempoEfecto;

    protected Thread threadEfectoPocion;

    public EstadoVelocidadAumentada(float velocidadExtra, float tiempoEfecto) {
        this.velocidadExtra = velocidadExtra;
        this.tiempoEfecto = tiempoEfecto;
    }
    
    @Override
    public void caminar(Direccion dire) {
        float velocidadObjetivo = getJugador().getVelocidadMovimientoBase() + velocidadExtra;
        if(getJugador().getVelocidadMovimiento() != velocidadObjetivo) {
             getJugador().setVelocidadMovimiento(velocidadObjetivo);
        }
        if(caminarStrategy == null) {
            caminarStrategy = new CaminarRapidoStrategy(getJugador().getDireccionActual());
        }
        if(!getJugador().isTrepando()) {
            super.mecanismoCaminarNormal(dire,this.caminarStrategy);
        }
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