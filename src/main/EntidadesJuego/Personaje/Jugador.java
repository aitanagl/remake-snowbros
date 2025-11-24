package EntidadesJuego.Personaje;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import CapaLogica.Estados.Jugador.EstadoJugador;
import CapaLogica.Estados.Jugador.EstadoNormalJugador;
import EntidadesJuego.Estructura.Escalera;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Estructura.PlataformaMovil;
import EntidadesJuego.Estructura.PlataformaQuebradiza;
import EntidadesJuego.Estructura.PlataformaResbaladiza;
import EntidadesJuego.Estructura.Trampa;
import EntidadesJuego.Jefe.Jefe;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.Pocion;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.Sprite;
import Juego.EntidadJuego;
import Juego.Nivel.DisparoListener;
import Observers.ObserverEstadoJugador;
import Observers.ObserverMuerte;

public class Jugador extends Personaje {
    
    // ==================== ATRIBUTOS ====================
    protected int fuerza;
    protected int puntaje;
    protected float posXSpawn;
    protected float posYSpawn;
    protected ClaveSkinEntidad claveActual;
    protected EstadoJugador estadoActual;
    protected DisparoListener disparoListener;
    protected List<PowerUp> misPocionesActivas;
    protected List<ObserverEstadoJugador> observadoresEstado;
    protected List<ObserverMuerte> observadoresMuerte;
    protected static Jugador instancia;
    protected boolean disparando;
    protected boolean invulnerabilidad;
    protected boolean empujandoBola;
    protected boolean trepando;
    protected boolean enEscalera;
    protected Enemigo enemigoQueEmpujo;

    private static final float velocidadMovimientoBase = 300.0f;
    private static final int fuerzaBase = 1;
    private static final float velocidadSaltoBase = 35.0f;
    private static final float velocidadCaidaBase = 70.0f;
    private boolean enPlataformaResbaladiza = false;


    // ==================== CONSTRUCTOR ====================
    private Jugador(float[] posiciones) {
        super(posiciones);
        inicializarAtributos();
    }

    
    // ==================== INICIALIZACIÓN ====================
    private void inicializarAtributos() {
        enSuelo = true;
        disparando = false;
        invulnerabilidad = false;
        empujandoBola = false;
        saltando = false;
        enEscalera = false;
        trepando = false;
        enemigoQueEmpujo = null;
        posXSpawn = getPosX();
        posYSpawn = getPosY();
        estadoActual = new EstadoNormalJugador();
        this.vidas = 2;
        this.fuerza = fuerzaBase;
        this.velocidadMovimiento = velocidadMovimientoBase;
        velocidadCaida = velocidadCaidaBase;
        velocidadSalto = velocidadSaltoBase;
        this.puntaje = 0;
        this.direccionActual = Direccion.DERECHA;
        
        spriteActual = fabricasprites.crearJugador();
        ancho = spriteActual.getWidth();
        alto = spriteActual.getHeight();
        posX -= ancho / 2;
        posY -= alto / 2;
        posXInicial = posX;
        posYInicial = posY;
        
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        observadoresGrafico = new ArrayList<>();
        observadoresEstado = new ArrayList<>();
        observadoresMuerte = new ArrayList<>();
        misPocionesActivas = new ArrayList<>();
    }

    
    // ==================== SINGLETON ====================

    public static void resetInstancia() {
        if (instancia != null) {
            for (PowerUp pocion : instancia.misPocionesActivas) {
                if (pocion.getClass().getSimpleName().equals("Pocion")) {
                    ((Pocion)pocion).detenerEfecto();
                }
            }
            
            instancia.observadoresEstado.clear();
            instancia.observadoresMuerte.clear();
            instancia.observadoresGrafico.clear();
            instancia.observadoresMovimiento.clear();
            instancia.misPocionesActivas.clear();

            instancia = null;
        }
    }

    public void limpiarPocionesInactivas() {
        misPocionesActivas.removeIf(pocion -> 
            !((Pocion)pocion).isEfectoActivo()
        );
    }


    public static synchronized Jugador getInstance(float[] pos) {
        if (instancia == null) {
            instancia = new Jugador(pos);
        }
        instancia.setPosX(pos[0]);
        instancia.setPosY(pos[1]);

        instancia.setPosXInicial(pos[0]);
        instancia.setPosYInicial(pos[1]);

        return instancia;
    }

    public static synchronized Jugador getInstance() {
        if (instancia == null) {
            instancia = new Jugador(new float[]{0, 0});
        }
        return instancia;
    }
    public void resetEstadoFisico(){
        this.limpiarObservadores();
        this.saltando = false;
        this.trepando = false;
        this.enEscalera = false;
        this.empujandoBola = false;
        this.enSuelo = true; // Fundamental para que no crea que está cayendo al nacer
        this.disparando = false;
        this.chocandoConPlataforma=null;
        this.velocidadMovimiento = velocidadMovimientoBase;
        if(estadoActual!=null){
            estadoActual.salir();
        }
        this.estadoActual = new EstadoNormalJugador();
        this.estadoActual.entrar(); 
        this.spriteAutomatico(ClaveSkinEntidad.QUIETO);
    }
    public void limpiarObservadores(){
        if(observadoresMovimiento!=null){
            observadoresMovimiento.clear();
        }
        if(observadoresGrafico!=null){
            observadoresGrafico.clear();
        }
    }

    // ==================== GESTIÓN DE ESTADOS ====================
    public EstadoJugador getEstadoJugador() {
        return estadoActual;
    }

    public void cambiarEstadoJugador(EstadoJugador estado) {
        if (estadoActual != null)
            estadoActual.salir();
        estadoActual = estado;
        estadoActual.entrar();
    }

    
    // ==================== GESTIÓN DE OBSERVERS ====================
    public List<ObserverEstadoJugador> getObserverEstadoJugador() {
        return observadoresEstado;
    }

    public void agregarObserverMuerte(ObserverMuerte obsmuerte) {
        observadoresMuerte.add(obsmuerte);
    }

    public void eliminarObserverMuerte(ObserverMuerte obsmuerte) {
        observadoresMuerte.remove(obsmuerte);
    }

    public void agregarObserverEstado(ObserverEstadoJugador obs) {
        if (obs != null && !observadoresEstado.contains(obs)) {
            observadoresEstado.add(obs);
        }
    }

    public void eliminarObserverEstado(ObserverEstadoJugador obs) {
        observadoresEstado.remove(obs);
    }

    private void notificarCambioPuntaje() {
        for (ObserverEstadoJugador obs : observadoresEstado) {
            obs.actualizarPuntaje(puntaje);
        }
    }

    public void notificarCambioVidas() {
        for (ObserverEstadoJugador obs : observadoresEstado) {
            obs.actualizarVidas(vidas);
        }
    }

    public void notificarMuerte() {
        List<ObserverMuerte> observersCopy = new ArrayList<>(observadoresMuerte);
        
        for (ObserverMuerte obs : observersCopy) {
            obs.muereJugador(this);
        }
    }

    
    // ==================== ACCIONES DEL JUGADOR ====================
    public void caminar(Direccion direccion) {
        estadoActual.caminar(direccion);
    }

    public void saltar() {
        estadoActual.saltar();
    }

    public void disparar() {
        estadoActual.disparar(disparoListener);
    }

    public void bailar(String codigo) {
        estadoActual.bailar(codigo);
    }

    
    // ==================== ACTUALIZACIÓN Y SPRITE ====================
    public void actualizar(float deltaTime) {
        estadoActual.actualizar(deltaTime);
    }

    public void quieto () {
        estadoActual.jugadorQuieto();
    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveActual = estado;
        Sprite nuevosprite = fabricasprites.roperoJugador(direccionActual, claveActual);
        setSpriteActual(nuevosprite);
    }

    public void actualizarHitbox() {
        hitbox.setLocation((int)posX, (int)posY);
        hitbox.setSize(ancho, alto);
    }

    
    // ==================== GESTIÓN DE VIDAS Y MUERTE ====================
    public void morir() {
        List<ObserverMuerte> copiaObservers = new ArrayList<>(observadoresMuerte);
        for (ObserverMuerte obsmuerte : copiaObservers) {
            obsmuerte.muereJugador(this);
        }
    }

    public boolean isMuerto() {
        return vidas <= 0;
    }

    public void perderUnaVida() {
        estadoActual.recibirDaño();
    }

    public void ganarUnaVida() {
        vidas++;
        notificarCambioVidas();
    }
    
    // ==================== VISITOR PATTERN - IMPACTOS ====================
    @Override
    public void aceptarImpacto(Proyectil proyectil) {
        proyectil.impactarJugador(this);
    }

    public void recogerPowerUp(PowerUp powerup) {
        powerup.visitarJugador(this);
    }

    
    // ==================== POWERUPS Y EFECTOS ====================
    public void aumentarPuntaje(int aumento) {
        puntaje += aumento;
        notificarCambioPuntaje();
    }
    
   
    
    public void aplicarPocionRoja(int incrementoFuerza) {
        estadoActual.aplicarPocionRoja(incrementoFuerza);
    }
    
    public void aplicarPocionAzul(float incrementoVelocidad, float tiempoEfecto) {
        estadoActual.aplicarPocionAzul(incrementoVelocidad,tiempoEfecto);
    }

    
    // ==================== COLISIONES ====================
    @Override
    public void colisionarCon(EntidadJuego e) {
        e.colisionarCon(this);
    }

    @Override
    public void colisionarCon(Jugador j) {}
    
    @Override
    public void colisionarCon(Enemigo e) {
        e.colisionarCon(this);
    }
    
    @Override
    public void colisionarCon(Jefe j) {
        j.colisionarCon(this);
    }

    @Override
    public void colisionarCon(PowerUp p) {
        if(!p.isRecogido()) {
            p.setRecogido(true);
            estadoActual.colisionarCon(p);
            
            if (p.getClass().getSimpleName().equals("Pocion")) {
                misPocionesActivas.removeIf(pocion -> 
                    pocion.getClass() == p.getClass() && !((Pocion)pocion).isEfectoActivo()
                );
                
                for (PowerUp pocion : misPocionesActivas) {
                    if (pocion.getClass() == p.getClass() && pocion instanceof Pocion) {
                        ((Pocion)pocion).detenerEfecto();
                    }
                }
                misPocionesActivas.add(p);
            }
        }
    }

    @Override
    public void colisionarCon(Pared p) {
        estadoActual.colisionarCon(p);
    }
    @Override
    public void colisionarCon(Trampa t) {
        estadoActual.colisionarCon(t);
    }
    
    @Override
    public void colisionarCon(ParedDestructible p){
        estadoActual.colisionarCon(p);
    }
    
    @Override
    public void colisionarCon(Plataforma p) {
        estadoActual.colisionarCon(p);
    }

    @Override
    public void colisionarCon(Proyectil p) {
        estadoActual.colisionarCon(p);
    }

    public void colisionarCon(BolaDeNieve b) {
        estadoActual.colisionarCon(b);
    }

    @Override
    public void colisionarCon(Escalera e) {
        estadoActual.colisionarCon(e);
    }

    public void colisionarCon(PlataformaMovil p){
        estadoActual.colisionarCon(p);
    }

    public void colisionarCon(PlataformaQuebradiza p){
        estadoActual.colisionarCon(p);
    }

    public void colisionarCon(PlataformaResbaladiza p){
        estadoActual.colisionarCon(p);
    }

    public void noHayColisiones() {
        estadoActual.noHayColisiones();
    }
 
    public boolean isEmpujandoBola() {
        return empujandoBola;
    }

    public void setEmpujandoBola(boolean empujandoBola) {
        this.empujandoBola = empujandoBola;
    }

// ==================== GETTERS Y SETTERS BÁSICOS ====================
    public float getPosXInicial() {
        return posXInicial;
    }
    
    public float getPosYInicial() {
        return posYInicial;
    }
    
    public void setPosXInicial(float x) {
        posXInicial = x;
    }
    
    public void setPosYInicial(float y) {
        posYInicial = y;
    }

    public EstadoJugador getEstadoActual() {
        return estadoActual;
    }

    public void setEstadoActual(ClaveSkinEntidad nuevoestado) {
        this.claveActual = nuevoestado;
    }

    public ClaveSkinEntidad getClaveSkinActual() {
        return claveActual;
    }

    public void setEstadoActual(EstadoJugador nuevoestado) {
        if(estadoActual!=null){
            estadoActual.salir();
        }
        this.estadoActual = nuevoestado;
        estadoActual.entrar();
    }

    public void setOpacidadSprite(boolean opacidad) {
        
    }

    public void cambiarClaveJugador(ClaveSkinEntidad estado){
        claveActual=estado;
    }
    public ClaveSkinEntidad getClaveJugador(){
        return claveActual;
    }

    public int getFuerza() {
        return fuerza;
    }

    public int getFuerzaBase() {
        return fuerzaBase;
    }

    public void setFuerza(int fuerza) {
        this.fuerza = fuerza;
    }

    public float getVelocidadCaidaBase() {
        return velocidadCaidaBase;
    }

    public float getVelocidadSaltoBase() {
        return velocidadSaltoBase;
    }

    public float getVelocidadMovimientoBase() {
        return velocidadMovimientoBase;
    }

    public Enemigo getEnemigoQueEmpujo() {
        return enemigoQueEmpujo;
    }

    public void setEnemigoQueEmpujo(Enemigo e) {
        enemigoQueEmpujo = e;
    }

    public int getPuntaje() {
        return puntaje;
    }

    public void setPuntaje(int puntaje) {
        this.puntaje = puntaje;
    }

    public void setDisparoListener(DisparoListener lis) {
        disparoListener = lis;
    }

    public boolean isInvulnerable() {
        return invulnerabilidad;
    }

    public void setInvulnerable(boolean valor) {
        invulnerabilidad = valor;
    }

    public boolean isSaltando() {
        return saltando;
    }

    public void setSaltando(boolean valor) {
        saltando = valor;
    }

    public boolean isEnEscalera() {
        return enEscalera;
    }

    public void setEnEscalera(boolean valor) {
        this.enEscalera = valor;
    }

    public boolean isTrepando() {
        return trepando;
    }

    public void setTrepando(boolean valor) {
        this.trepando = valor;
    }

    public boolean isDisparando() {
        return disparando;
    }

    public void setDisparando(boolean valor) {
        disparando = valor;
    }
    
    public boolean isEnPlataformaResbaladiza() {
        return enPlataformaResbaladiza;
    }

    public void setEnPlataformaResbaladiza(boolean valor) {
        this.enPlataformaResbaladiza = valor;
    }

    public void restaurarVelocidadNormal() {
        if (enPlataformaResbaladiza) {
            this.velocidadMovimiento = velocidadMovimientoBase;
            this.enPlataformaResbaladiza = false;
        }
    }

}