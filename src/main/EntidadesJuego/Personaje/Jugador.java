package EntidadesJuego.Personaje;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import CapaLogica.Estados.Jugador.EstadoJugador;
import CapaLogica.Estados.Jugador.EstadoNormalJugador;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Fabricas.FabricaSprites;
import Fabricas.Sprite;
import Juego.EntidadJuego;
import Juego.Nivel.DisparoListener;
import Observers.*;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

public class Jugador extends Personaje {
    
    // ==================== ATRIBUTOS ====================
    protected int fuerza;
    protected int puntaje;
    protected ClaveSkinEntidad claveSkinActual;
    protected EstadoJugador estadoJugador;
    
    protected static Jugador instancia;
    
    protected List<ObserverMuerte> observadoresMuerte;
    protected List<ObserverEstadoJugador> observadoresEstado;
    protected DisparoListener disparoListener;


    // ==================== CONSTRUCTOR ====================
    private Jugador(float[] posiciones) {
        super(posiciones);
        inicializarAtributos();
    }

    
    // ==================== INICIALIZACIÓN ====================
    private void inicializarAtributos() {
        enSuelo = true;
        estadoJugador = new EstadoNormalJugador();
        fabricasprites = FabricaSprites.getfabricasprites();
        this.vidas = 3;
        this.fuerza = 10;
        this.puntaje = 0;
        this.direccionActual = Direccion.DERECHA;
        
        spriteActual = fabricasprites.crearJugador();
        ancho = spriteActual.getWidth();
        alto = spriteActual.getHeight();
        posX -= ancho / 2;
        posY -= alto / 2;
        
        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
        observadoresGrafico = new ArrayList<>();
        observadoresEstado = new ArrayList<>();
        observadoresMuerte = new ArrayList<>();
    }

    
    // ==================== SINGLETON ====================
    public static void resetInstancia() {
        Jugador.instancia = null;
    }

    public static synchronized Jugador getInstance(float[] pos) {
        if (instancia == null) {
            instancia = new Jugador(pos);
        }
        return instancia;
    }

    public static synchronized Jugador getInstance() {
        if (instancia == null) {
            instancia = new Jugador(new float[]{0, 0});
        }
        return instancia;
    }

    
    // ==================== GETTERS Y SETTERS BÁSICOS ====================
    public ClaveSkinEntidad getEstadoActual() {
        return claveSkinActual;
    }

    public void setEstadoActual(ClaveSkinEntidad nuevoestado) {
        this.claveSkinActual = nuevoestado;
    }

    public ClaveSkinEntidad getClaveSkinActual() {
        return claveSkinActual;
    }

    public int getFuerza() {
        return fuerza;
    }

    public void setFuerza(int fuerza) {
        this.fuerza = fuerza;
    }

    public int getPuntaje() {
        return puntaje;
    }

    public void setPuntaje(int puntaje) {
        this.puntaje = puntaje;
    }

    public boolean isEnSuelo() {
        return enSuelo;
    }

    public void setEnSuelo(boolean valor) {
        enSuelo = valor;
        System.out.println("enSuelo cambiado (" + enSuelo + ")");
    }

    public void setDisparoListener(DisparoListener lis) {
        disparoListener = lis;
    }

    
    // ==================== GESTIÓN DE ESTADOS ====================
    public EstadoJugador getEstadoJugador() {
        return estadoJugador;
    }

    public void cambiarEstadoJugador(EstadoJugador estado) {
        if (estadoJugador != null)
            estadoJugador.salir();   // Limpia efectos del estado anterior
        estadoJugador = estado;
        estadoJugador.entrar();      // Activa el nuevo estado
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
            System.out.println("DEBUG: Observer agregado -> " + obs.getClass().getSimpleName());
        } else {
            System.out.println("DEBUG: NO se agregó observer (ya estaba o era null)");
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
        System.out.println("DEBUG: Notificando cambio de vidas...");
        for (ObserverEstadoJugador obs : observadoresEstado) {
            System.out.println("DEBUG: Notificando a: " + obs.getClass().getSimpleName());
            obs.actualizarVidas(vidas);
        }
    }

    public void notificarMuerte() {
        for (Observer obs : observadoresMuerte) {
            obs.actualizar();
        }
    }

    
    // ==================== ACCIONES DEL JUGADOR ====================
    public void caminar(Direccion direccion) {
        System.out.println("estado actual: " + estadoJugador.getClass().getSimpleName());
        estadoJugador.caminar(direccion);
    }

    public void saltar() {
        estadoJugador.saltar();
    }

    public void disparar() {
        estadoJugador.disparar(disparoListener);
    }

    public void bailar(String codigo) {
        estadoJugador.bailar(codigo);
    }

    public void perderUnaVida() {
        estadoJugador.recibirDaño();
    }

    public void ganarUnaVida() {
        notificarCambioVidas();
        vidas++;
    }

    
    // ==================== ACTUALIZACIÓN Y SPRITE ====================
    public void actualizar(float deltaTime) {
        // Método de actualización por frame si es necesario
    }

    public void spriteAutomatico(ClaveSkinEntidad estado) {
        claveSkinActual = estado;
        Sprite nuevosprite = fabricasprites.roperoJugador(getDireccionActual(), claveSkinActual);
        setSpriteActual(nuevosprite);
    }

    public void actualizarHitbox() {
        hitbox.setLocation((int)posX, (int)posY);
        hitbox.setSize(ancho, alto);
        System.out.println("DEBUG: Hitbox actualizado en (" + (int)posX + ", " + (int)posY + 
                         ") tamaño: " + ancho + "x" + alto);
    }

    
    // ==================== GESTIÓN DE VIDAS Y MUERTE ====================
    private void morir() {
        System.out.println("MORI!");
        for (ObserverMuerte obsmuerte : observadoresMuerte) {
            obsmuerte.muereJugador(this);
        }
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
    
    public void aplicarPocionVerde() {
        // TODO: Detener enemigos en pantalla
    }
    
    public void aplicarPocionRoja(int incrementoFuerza) {
        fuerza += incrementoFuerza;
    }
    
    public void aplicarPocionAzul(float incrementoVelocidad) {
        velocidadMovimiento += incrementoVelocidad;
        // TODO: Agregar tiempo de efecto según la poción
    }

    
    // ==================== COLISIONES ====================
    public void colisionarCon(EntidadJuego e) {
        e.colisionarCon(this);
    }

    public void colisionarCon(Jugador j) {
        // Jugador no colisiona consigo mismo
    }
    
    public void colisionarCon(Enemigo e) {
        estadoJugador.colisionarCon(e);
    }

    public void colisionarCon(PowerUp p) {
        estadoJugador.colisionarCon(p);
    }

    public void colisionarCon(Pared p) {
        estadoJugador.colisionarCon(p);
    }

    public void colisionarCon(Plataforma p) {
        estadoJugador.colisionarCon(p);
    }

    public void colisionarCon(Proyectil p) {
        estadoJugador.colisionarCon(p);
    }
}