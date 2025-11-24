package CapaLogica.Estados.Jugador;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import CapaLogica.Strategies.StrategiesJugador.CaminarNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.CaminarStrategy;
import CapaLogica.Strategies.StrategiesJugador.DispararNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.DispararStrategy;
import CapaLogica.Strategies.StrategiesJugador.SaltarNormalStrategy;
import CapaLogica.Strategies.StrategiesJugador.SaltarStrategy;
import EntidadesJuego.Estructura.Escalera;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Estructura.PlataformaMovil;
import EntidadesJuego.Estructura.Trampa;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Grafica.ConstantesVistas;
import Helpers.SoundManager;
import Juego.EntidadJuego;
import Juego.Nivel.DisparoListener;
public class EstadoNormalJugador extends EstadoJugador {
    protected CaminarStrategy caminarStrategy;
    protected SaltarStrategy saltarStrategy;
    protected DispararStrategy dispararStrategy;
    protected int contadorDisparosFuertes;
    protected final int maximoDisparosFuertes = 10;
    protected int tiempoVida;
    protected static final int tiempoInvulnerable=5;

    public EstadoNormalJugador() {}

    private void limpiarEstrategias(){
        if(saltarStrategy!=null) {
            ((SaltarNormalStrategy) saltarStrategy).detenerSalto();
            ((SaltarNormalStrategy) saltarStrategy).detenerTrepar();
        }
    }

    @Override
    public void actualizar(float deltaTime) {

        if(tiempoVida>=tiempoInvulnerable){
            getJugador().setInvulnerable(false);

        }else{
            tiempoVida += deltaTime;
        }
        if(!getJugador().isSaltando() && !getJugador().isTrepando() && !getJugador().isEnSuelo()) {

            getJugador().setPosY(getJugador().getPosY()+ getJugador().getVelocidadCaida()*deltaTime);
            getJugador().spriteAutomatico(ClaveSkinEntidad.CAYENDO);
            getJugador().notificarObserverGrafico();
            getJugador().notificarObserverMovimiento();
        }
    }

    @Override
    public void entrar() {
        limpiarEstrategias();
        caminarStrategy=new CaminarNormalStrategy(getJugador().getDireccionActual());
        saltarStrategy= new SaltarNormalStrategy();
        dispararStrategy=new DispararNormalStrategy();
        tiempoVida=0;
        getJugador().spriteAutomatico(ClaveSkinEntidad.QUIETO);

        volverAVelocidadesBase();
    }

    @Override
    public void salir() {
        limpiarEstrategias();
    }


    @Override
    public void caminar(Direccion dire) {
        if(caminarStrategy == null) {
            caminarStrategy = new CaminarNormalStrategy(getJugador().getDireccionActual());
        }

        if(!getJugador().isTrepando()) {
            mecanismoCaminarNormal(dire,this.caminarStrategy); 
        }
    }

    protected void mecanismoCaminarNormal(Direccion dire, CaminarStrategy caminar) {

        float resultado = getJugador().getPosX();
        int multiplicadorDireccion = (dire == Direccion.IZQUIERDA) ? -1 : 1;

        if(getJugador().isEmpujandoBola()) {
            float anchoBola = getJugador().getEnemigoQueEmpujo().getSpriteActual().getWidth();

            anchoBola = anchoBola*multiplicadorDireccion;

            resultado += anchoBola;

            if(resultado < ConstantesVistas.PANEL_ANCHO && resultado > 0) {
                getJugador().setDireccionActual(dire);
                caminar.ejecutar(getJugador(),getJugador().getDireccionActual());
            }
        }
        else {
            getJugador().setDireccionActual(dire);
            caminar.ejecutar(getJugador(),getJugador().getDireccionActual());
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

        contadorDisparosFuertes++;
        
        if(contadorDisparosFuertes >= maximoDisparosFuertes) {
            getJugador().setFuerza(getJugador().getFuerzaBase());
        }

        EntidadJuego proyectil= dispararStrategy.ejecutar(getJugador());
        if(disparoListener != null) {
            disparoListener.onDisparoCreado(proyectil);
        } else {
            System.err.println("ERROR: DisparoListener no configurado!");
        }

        if (getJugador().getClaveSkinActual() != ClaveSkinEntidad.SALTANDO && getJugador().getClaveSkinActual() != ClaveSkinEntidad.CAYENDO) {
            getJugador().spriteAutomatico(ClaveSkinEntidad.QUIETO);
        }
    }

    private void dispararEnemigo() {
        getJugador().spriteAutomatico(ClaveSkinEntidad.QUIETO);
        dispararStrategy.ejecutar(getJugador());
    }

    @Override
    public void saltar() {
        if(saltarStrategy == null) {
            saltarStrategy = new SaltarNormalStrategy();
        }
        
        saltarStrategy.ejecutar(getJugador());
    }

    @Override
    public void recibirDaño() {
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

                getJugador().cambiarEstadoJugador(new EstadoInvulnerableJugador());
            }
        }
    }

    @Override
    public void aplicarPocionAzul(float incrementoVelocidad, float tiempoEfecto) {
        getJugador().cambiarEstadoJugador(new EstadoVelocidadAumentada(incrementoVelocidad, tiempoEfecto));
    }

    @Override
    public void aplicarPocionRoja(int incrementoFuerza) {
        contadorDisparosFuertes = 0;
        getJugador().setFuerza(getJugador().getFuerza() + incrementoFuerza);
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
                        Thread.sleep(850);
                        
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

    private void volverAVelocidadesBase() {
        getJugador().setVelocidadCaida(getJugador().getVelocidadCaidaBase());
        getJugador().setVelocidadMovimiento(getJugador().getVelocidadMovimientoBase());
        getJugador().setVelocidadSalto(getJugador().getVelocidadSaltoBase());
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
    public void colisionarCon(Plataforma p) {

        if(!getJugador().isSaltando()) {
            getJugador().chequearEnSuelo(p);
            getJugador().chequearChocandoConPlataforma(p);
            //getJugador().setEnSuelo(true);
        }

        if(getJugador().isEnSuelo() && !getJugador().isSaltando() && !getJugador().isTrepando()) {
            getJugador().setEnEscalera(false);
            p.aplicarEfecto(getJugador());
        }
    }

    @Override
    public void colisionarCon(Trampa t) {
        // Obtenemos coordenadas
        float piesJugador = getJugador().getPosY() + getJugador().getAlto();
        float techoTrampa = t.getPosY();
        
        // Condición corregida:
        // Si los pies están POR DEBAJO del borde superior de la trampa (es decir, la está pisando)
        // O si están muy cerca (margen de error)
        if (piesJugador >= techoTrampa + 2) { 
             getJugador().perderUnaVida();
        }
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
    public void colisionarCon(PlataformaMovil p) {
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