package EntidadesJuego.Personaje;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import CapaLogica.Estados.Jugador.EstadoJugador;
import CapaLogica.Estados.Jugador.EstadoNormalJugador;
import CapaLogica.Estados.Jugador.EstadoVelocidadAumentada;
import EntidadesJuego.Estructura.Escalera;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Estructura.PlataformaMovil;
import EntidadesJuego.Estructura.PlataformaQuebradiza;
import EntidadesJuego.Estructura.PlataformaResbaladiza;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Estructura.Trampa;
import EntidadesJuego.Jefe.Jefe;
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
    protected boolean saltando;
    protected boolean trepando;
    protected boolean enEscalera;
    protected Enemigo enemigoQueEmpujo;
    protected Direccion chocandoConPlataforma;
    private int paddingX = 15; 
    private int paddingY = 5;

    private static final float velocidadMovimientoBase = 160.0f;
    private static final int fuerzaBase = 1;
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
        chocandoConPlataforma = null;
        estadoActual = new EstadoNormalJugador();
        this.vidas = 3;
        this.fuerza = fuerzaBase;
        this.velocidadMovimiento = velocidadMovimientoBase;
        this.puntaje = 0;
        this.direccionActual = Direccion.DERECHA;
        
        spriteActual = fabricasprites.crearJugador();
        ancho = spriteActual.getWidth();
        alto = spriteActual.getHeight();
        posX -= ancho / 2;
        posY -= alto / 2;
        posXInicial = posX;
        posXInicial = posY;
        
        hitbox = new Rectangle(
            (int)posX + paddingX / 2, 
            (int)posY + paddingY, 
            ancho - paddingX, 
            alto - paddingY
        );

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
        return instancia;
    }

    public static synchronized Jugador getInstance() {
        if (instancia == null) {
            instancia = new Jugador(new float[]{0, 0});
        }
        return instancia;
    }

    
    // ==================== GETTERS Y SETTERS BÁSICOS ====================
    public float getPosXInicial() {
        return posXInicial;
    }
    
    public float getPosYInicial() {
        return posYInicial;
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

    public float getFuerzaBase() {
        return fuerzaBase;
    }

    public void setFuerza(int fuerza) {
        this.fuerza = fuerza;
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

    public Direccion isChocandoConPlataforma() {
        return chocandoConPlataforma;
    }

    public void setChocandoConPlataforma(Direccion valor) {
        chocandoConPlataforma = valor;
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

    public float getVelocidadMovimientoBase() {
        return velocidadMovimientoBase;
    }

    public void restaurarVelocidadNormal() {
        if (enPlataformaResbaladiza) {
            this.velocidadMovimiento = velocidadMovimientoBase;
            this.enPlataformaResbaladiza = false;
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
        estadoActual.actualizar();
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
        hitbox.setBounds(
            (int)posX + paddingX / 2,
            (int)posY + paddingY,
            ancho - paddingX, 
            alto - paddingY
        );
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
        fuerza += incrementoFuerza;
        notificarObserverGrafico();
    }
    
    public void aplicarPocionAzul(float incrementoVelocidad, float tiempoEfecto) {
        float velocidadAumentada = getVelocidadMovimiento() + incrementoVelocidad;

        cambiarEstadoJugador(new EstadoVelocidadAumentada(incrementoVelocidad, tiempoEfecto));

    }

    
    // ==================== COLISIONES ====================
    public void colisionarCon(EntidadJuego e) {
        e.colisionarCon(this);
    }

    public void colisionarCon(Jugador j) {}
    
    public void colisionarCon(Enemigo e) {
        e.colisionarCon(this);
    }
    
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

    public void chequearChocandoConPlataforma(Plataforma p) {
        
        float jugadorX = getPosX();
        float jugadorY = getPosY();
        float jugadorAncho = getAncho();
        float jugadorAlto = getAlto();

        float limiteIzqPlataforma = p.getPosX();
        float limiteDerPlataforma = p.getPosX()+p.getAncho();
        float plataformaY = p.getPosY();
        float plataformaAlto = p.getAlto();

        Direccion resultadoDireccion = null;

        // Comprobamos que estén más o menos a la misma altura (solapamiento vertical)
        boolean intersectanVerticalmente =
            (jugadorY < plataformaY + plataformaAlto) &&
            (jugadorY + jugadorAlto > plataformaY);

        if (intersectanVerticalmente) {
            float margen = 6f;

            // Choca lado izquierdo de plataforma → bloquea derecha
            if (jugadorX + jugadorAncho >= limiteIzqPlataforma &&
                jugadorX + jugadorAncho <= limiteIzqPlataforma + margen)
            {
                resultadoDireccion = Direccion.DERECHA;
            }

            // Choca lado derecho de plataforma → bloquea izquierda
            else if (jugadorX <= limiteDerPlataforma &&
                    jugadorX >= limiteDerPlataforma - margen)
            {
                resultadoDireccion = Direccion.IZQUIERDA;
            }

        }

        setChocandoConPlataforma(resultadoDireccion);
    }
}