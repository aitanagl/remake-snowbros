package CapaLogica.Estados.Jugador;

import java.security.GuardedObject;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import CapaLogica.SoundManager;
import CapaLogica.Strategies.StrategiesJugador.CaerNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.CaminarNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.CaminarRapidoStrategy;
import CapaLogica.Strategies.StrategiesJugador.CaminarStrategy;
import CapaLogica.Strategies.StrategiesJugador.DispararNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.DispararStrategy;
import CapaLogica.Strategies.StrategiesJugador.SaltarNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.SaltarStrategy;
import EntidadesJuego.Estructura.Escalera;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Estructura.Trampa;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Grafica.ConstantesVistas;
import Juego.EntidadJuego;
import Juego.Nivel.DisparoListener;
import EntidadesJuego.Estructura.PlataformaMovil;
public class EstadoVelocidadAumentadaJugador extends EstadoJugador {
    protected CaminarStrategy caminarStrategy;
    protected SaltarStrategy saltarStrategy;
    protected DispararStrategy dispararStrategy;
    protected int tiempoVida;
    protected static final int tiempoInvulnerable=200;
    protected float velocidadExtra, tiempoEfecto;

    protected Thread threadEfectoPocion;

    public EstadoVelocidadAumentadaJugador(float velocidadExtra, float tiempoEfecto) {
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

    private void mecanismoCaminarNormal(Direccion dire) {

        float resultado = getJugador().getPosX();
        int multiplicadorDireccion = (dire == Direccion.IZQUIERDA) ? -1 : 1;

        if(getJugador().isEmpujandoBola()) {
            float anchoBola = getJugador().getEnemigoQueEmpujo().getSpriteActual().getWidth();

            anchoBola = anchoBola*multiplicadorDireccion;

            resultado += anchoBola;

            if(resultado < ConstantesVistas.PANEL_ANCHO && resultado > 0) {
                getJugador().setDireccionActual(dire);
                caminarStrategy.ejecutar(getJugador(),getJugador().getDireccionActual());
            }
        }
        else {
            getJugador().setDireccionActual(dire);
            caminarStrategy.ejecutar(getJugador(),getJugador().getDireccionActual());
        }

        getJugador().notificarObserverGrafico();
        getJugador().notificarObserverMovimiento();
    }

    @Override
    public void disparar(DisparoListener disparoListener) {
        if(dispararStrategy == null) {
            dispararStrategy = new DispararNormalStrategy();
        }
        if(!getJugador().isDisparando()) {
            getJugador().setDisparando(true);
            if(!getJugador().isEmpujandoBola()){
                getJugador().setDisparando(true);
                dispararBolaDeNieve(disparoListener);
            }
            else {
                dispararEnemigo();
            }
        }
    }

    private void dispararBolaDeNieve(DisparoListener disparoListener) {
        // Calcular posición inicial del proyectil frente al jugador usando getters
        float offsetX = (getJugador().getDireccionActual() == Direccion.DERECHA) ? getJugador().getAncho() : -32; // 32 es el ancho aproximado del proyectil
        float offsetY = getJugador().getAlto() / 2; // Centrar verticalmente

        float[] posProyectil = {getJugador().getPosX() + offsetX, getJugador().getPosY() + offsetY};

        //BolaDeNieve proyectil = new BolaDeNieve(posProyectil, getJugador().getDireccionActual());
        EntidadJuego proyectil= dispararStrategy.ejecutar(getJugador());
        if(disparoListener != null) {
            disparoListener.onDisparoCreado(proyectil);
        } else {
            System.err.println("ERROR: DisparoListener no configurado!");
        }

        // Asegurar que el jugador vuelve a estado normal después de disparar
        if (getJugador().getClaveSkinActual() != ClaveSkinEntidad.SALTANDO && getJugador().getClaveSkinActual() != ClaveSkinEntidad.CAYENDO) {
            getJugador().spriteAutomatico(ClaveSkinEntidad.QUIETO);
        }
    }

    private void dispararEnemigo() {
        getJugador().spriteAutomatico(ClaveSkinEntidad.QUIETO);
        dispararStrategy.ejecutar(getJugador());
    }

    @Override
    public void entrar() {
        caminarStrategy=new CaminarRapidoStrategy(getJugador().getDireccionActual());
        saltarStrategy= new SaltarNormalStrategy();
        dispararStrategy=new DispararNormalStrategy();
        tiempoVida=0;
        getJugador().setVelocidadMovimiento(getJugador().getVelocidadMovimientoBase() + velocidadExtra);

        // --- Inicio del Thread efectoPocion ---
        long tiempoEsperaMs = (long) (tiempoEfecto * 1000); // Convertir segundos (float) a milisegundos (long)
        
        threadEfectoPocion = new Thread(() -> {
            try {
                System.out.println("Efecto de velocidad aumentada iniciado. Duración: " + tiempoEfecto + " segundos.");
                
                // Espera el tiempo definido
                Thread.sleep(tiempoEsperaMs); 
                
                System.out.println("Tiempo de efecto de velocidad aumentada finalizado.");
                
                // Vuelve al estado normal del jugador, asegurando la ejecución en el hilo de Swing/Juego (si aplica)
                javax.swing.SwingUtilities.invokeLater(() -> {
                    // Solo cambiar si el estado actual sigue siendo EstadoVelocidadAumentada
                    if (getJugador().getEstadoActual() == this) {
                        getJugador().cambiarEstadoJugador(new EstadoNormalJugador()); // Debes tener una clase EstadoNormalJugador
                    }
                });
                
            } catch (InterruptedException e) {
                System.out.println("Thread efectoPocion (Velocidad Aumentada) interrumpido.");
                // Opcional: manejar interrupción si el jugador cambia de estado antes de que termine el efecto
            }
        });
        
        threadEfectoPocion.setName("Thread-EfectoVelocidadAumentada");
        threadEfectoPocion.start();
        // --- Fin del Thread efectoPocion ---
    }

    @Override
    public void salir() {
        getJugador().setVelocidadMovimiento(getJugador().getVelocidadMovimientoBase());
        // Opcional: interrumpir el hilo si se sale del estado antes de tiempo (e.g., por otro power-up)
        if (threadEfectoPocion != null && threadEfectoPocion.isAlive()) {
            threadEfectoPocion.interrupt();
        }
    }

    @Override
    public void saltar() {
        if(saltarStrategy == null) {
            saltarStrategy = new SaltarNormalStrategy();
        }
        
        saltarStrategy.ejecutar(getJugador());
    }

    @Override
    public void actualizar() {

        if(tiempoVida>=tiempoInvulnerable){
            getJugador().setInvulnerable(false);

        }else{
            tiempoVida++;
        }
        if(!(getJugador().isSaltando() || getJugador().isTrepando()) && !getJugador().isEnSuelo()) {
            getJugador().setPosY(getJugador().getPosY()+2);
            getJugador().spriteAutomatico(ClaveSkinEntidad.CAYENDO);
            getJugador().notificarObserverGrafico();
            getJugador().notificarObserverMovimiento();
        }
    }

    @Override
    public void recibirDaño() {
        //System.out.println("recibirDaño() invulnerable=" + getJugador().isInvulnerable() + 
        //           " estado=" + getJugador().getEstadoActual().getClass().getSimpleName());
        if(!getJugador().isInvulnerable()) {
            getJugador().setInvulnerable(true);
            getJugador().notificarObserverGrafico();
            getJugador().notificarObserverMovimiento();

             int vidas = getJugador().getVidas();
            
            if(vidas > 0) {
                getJugador().setVidas(vidas - 1);
                
                if(getJugador().getObserverEstadoJugador() != null) {
                    getJugador().notificarCambioVidas();
                }

                System.out.println("Jugador recibió daño estado normal. Vidas restantes: " + (vidas - 1));
                getJugador().cambiarEstadoJugador(new EstadoInvulnerableJugador());
            }
        }
    }

    @Override
    public void bailar(String codigo) {
        switch (codigo) {
            case "Emote1": {
                getJugador().spriteAutomatico(ClaveSkinEntidad.BAILANDO);
                SoundManager.playSound("jetset", "jetSetEmote.wav");

                Thread threadEmote= new Thread(()->{
                    try {
                        Thread.sleep(2000);

                        javax.swing.SwingUtilities.invokeLater(()->{
                            getJugador().spriteAutomatico(ClaveSkinEntidad.QUIETO);
                            
                        });
                    } catch (InterruptedException e) {
                        System.out.println("Thread emote interrumpido");
                    }
                });
                threadEmote.setName("Thread-Emote");
                threadEmote.start();
            }

            case "Guiño": {
                getJugador().spriteAutomatico(ClaveSkinEntidad.GUIÑANDO);
                SoundManager.playSound("wink", "wink.wav");

                Thread threadWink = new Thread(() -> {
                    try {
                        Thread.sleep(850); // 850ms
                        
                        javax.swing.SwingUtilities.invokeLater(() -> {
                            getJugador().spriteAutomatico(ClaveSkinEntidad.QUIETO);
                        });
                    } catch (InterruptedException e) {
                        System.out.println("Thread wink interrumpido");
                    }
                });
                
                threadWink.setName("Thread-Wink");
                threadWink.start();
                break;
            }
        
            default:
                break;
        }    
    }

    public void jugadorQuieto() {
        getJugador().spriteAutomatico(ClaveSkinEntidad.QUIETO);
    }

    @Override
    public void colisionarCon(Enemigo e){
        e.impactarJugador(getJugador());
    }
    @Override
    public void colisionarCon(PowerUp p) {
        getJugador().recogerPowerUp(p);
    }

    @Override
    public void colisionarCon(Pared p) {
        float posJugador = getJugador().getPosX();
        float anchoJugador = getJugador().getAncho();
        float posPared = p.getPosX();
        float anchoPared = p.getAncho();

        if (posJugador + anchoJugador <= posPared + anchoPared / 2f) {
            getJugador().setPosX(posPared - anchoJugador);
        } 
        else {
            getJugador().setPosX(posPared + anchoPared);
        }

    }
    @Override
    public void colisionarCon(Plataforma p){
        if(!getJugador().isSaltando()) {
            getJugador().chequearEnSuelo(p);
            getJugador().chequearChocandoConPlataforma(p);

            if(getJugador().isEnSuelo() && !getJugador().isSaltando() && !getJugador().isTrepando()) {
                getJugador().setEnEscalera(false);
                p.aplicarEfecto(getJugador());
            }
        }
    }

    @Override
    public void colisionarCon(Trampa t) {
        if(getJugador().getPosY()+getJugador().getSpriteActual().getHeight() >= t.getPosY() + 25)
            getJugador().perderUnaVida();
    }
    
    @Override
    public void colisionarCon(Escalera p) {
        getJugador().setEnEscalera(true);
    }
    
    @Override
    public void colisionarCon(BolaDeNieve b) {}
    
    @Override
    public void colisionarCon(Proyectil p){
        if(p.getDuenio() != getJugador());
            getJugador().aceptarImpacto(p);
    }
    @Override
    public void colisionarCon(PlataformaMovil p){
        p.aplicarEfecto(getJugador());
        getJugador().setEnSuelo(true);

    }

    @Override
    public void noHayColisiones() {
        getJugador().setEnSuelo(false);
        getJugador().setEnEscalera(false);
        getJugador().setEmpujandoBola(false);
        getJugador().setEnemigoQueEmpujo(null);
    }
}