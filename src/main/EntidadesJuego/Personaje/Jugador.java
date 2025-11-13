package EntidadesJuego.Personaje;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import CapaLogica.SoundManager;
import CapaLogica.Estados.Jugador.EstadoJugador;
import CapaLogica.Estados.Jugador.EstadoNormalJugador;
import EntidadesJuego.Estructura.Escalera;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Estructura.PlataformaMovil;
import EntidadesJuego.Estructura.PlataformaQuebradiza;
import EntidadesJuego.Estructura.PlataformaResbaladiza;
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
    protected int fuerza; //para bola de nieve, me la pide SOLO BOLA DE NIEVE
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
    protected boolean chocandoConPlataforma;
    protected Enemigo enemigoQueEmpujo;

    private static final float velocidadMovimientoBase = 3.0f;
    private boolean enPlataformaResbaladiza = false;


    // ==================== CONSTRUCTOR ====================
    private Jugador(float[] posiciones) {
        super(posiciones);
        inicializarAtributos();
    }

    
    // ==================== INICIALIZACIÓN ====================
    private void inicializarAtributos() {
        enSuelo = false;
        disparando = false;
        invulnerabilidad = false;
        empujandoBola = false;
        saltando = false;
        enEscalera = false;
        chocandoConPlataforma = false;
        trepando = false;
        enemigoQueEmpujo = null;
        estadoActual = new EstadoNormalJugador();
        this.vidas = 3;
        this.fuerza = 1;
        this.velocidadMovimiento = velocidadMovimientoBase;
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
        misPocionesActivas = new ArrayList<>();
    }

    
    // ==================== SINGLETON ====================

    public static void resetInstancia() {
        if (instancia != null) {
            // Detener todos los efectos de pociones activas
            for (PowerUp pocion : instancia.misPocionesActivas) {
                if (pocion.getClass().getSimpleName().equals("Pocion")) {
                    ((Pocion)pocion).detenerEfecto();
                }
            }
            
            // Limpiar todas las referencias
            instancia.observadoresEstado.clear();
            instancia.observadoresMuerte.clear();
            instancia.observadoresGrafico.clear();
            instancia.observadoresMovimiento.clear();
            instancia.misPocionesActivas.clear();
            
            // Resetear la instancia a null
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

    public boolean isChocandoConPlataforma() {
        return chocandoConPlataforma;
    }

    public void setChocandoConPlataforma(boolean valor) {
        chocandoConPlataforma = valor;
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
        SoundManager.playSound("disparo bros", "snowshot.wav");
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
            estadoActual.salir();   // Limpia efectos del estado anterior
        estadoActual = estado;
        estadoActual.entrar();      // Activa el nuevo estado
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
        Sprite nuevosprite = fabricasprites.roperoJugador(getDireccionActual(), claveActual);
        setSpriteActual(nuevosprite);
    }

    public void actualizarHitbox() {
        hitbox.setLocation((int)posX, (int)posY);
        hitbox.setSize(ancho, alto);
    }

    
    // ==================== GESTIÓN DE VIDAS Y MUERTE ====================
    public void morir() {
        System.out.println("MORI!");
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
    
    public void aplicarPocionVerde() {
        System.out.println("PocionVerde aplicada - Efecto de congelación activo");
        
        // Aquí puedes implementar la lógica de congelar enemigos
        // Opción 1: A través del nivel (si tienes acceso)
        /*
        if (nivelActual != null) {
            nivelActual.congelarEnemigos();
        }
        */
        
        // Opción 2: A través de observers
        /*
        for (ObserverEstadoJugador obs : observadoresEstado) {
            if (obs instanceof GestorNivel) {
                ((GestorNivel)obs).congelarEnemigos();
            }
        }
        */
        
        // Por ahora, solo un efecto visual en el jugador
        spriteAutomatico(ClaveSkinEntidad.QUIETO);
    }
    
    public void aplicarPocionRoja(int incrementoFuerza) {
        fuerza += incrementoFuerza;
        notificarObserverGrafico();
    }
    
    public void aplicarPocionAzul(float incrementoVelocidad) {
        spriteAutomatico(ClaveSkinEntidad.CORRIENDO);
        System.out.println("incremento velocidad pocion azul: " + incrementoVelocidad);
        this.setVelocidadMovimiento(this.getVelocidadMovimiento()+incrementoVelocidad);
        notificarObserverGrafico();
        notificarObserverMovimiento();
        System.out.println("nueva velocidad jugador: " + this.getVelocidadMovimiento());
    }

    
    // ==================== COLISIONES ====================
    public void colisionarCon(EntidadJuego e) {
        e.colisionarCon(this);
    }

    public void colisionarCon(Jugador j) {
        // Jugador no colisiona consigo mismo
    }
    
    public void colisionarCon(Enemigo e) {
        e.colisionarCon(this);
    }

   @Override
public void colisionarCon(PowerUp p) {
    estadoActual.colisionarCon(p);
    
    // Si es una poción, agregarla a la lista de pociones activas
    if (p.getClass().getSimpleName().equals("Pocion")) {
        // Primero, remover pociones del mismo tipo que ya no están activas
        misPocionesActivas.removeIf(pocion -> 
            pocion.getClass() == p.getClass() && !((Pocion)pocion).isEfectoActivo()
        );
        
        // Detener efecto de pociones del mismo tipo
        for (PowerUp pocion : misPocionesActivas) {
            if (pocion.getClass() == p.getClass() && pocion instanceof Pocion) {
                ((Pocion)pocion).detenerEfecto();
            }
        }
        // Agregar la nueva poción
        misPocionesActivas.add(p);
        System.out.println("Pociones activas: " + misPocionesActivas.size());
    }
}


    public void colisionarCon(Pared p) {
        estadoActual.colisionarCon(p);
    }
    public void colisionarCon(ParedDestructible p){
        estadoActual.colisionarCon(p);
    }
    public void colisionarCon(Plataforma p) {
        estadoActual.colisionarCon(p);
    }

    public void colisionarCon(Proyectil p) {
        estadoActual.colisionarCon(p);
    }

    public void colisionarCon(BolaDeNieve b) {
        estadoActual.colisionarCon(b);
    }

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
       
    // Chequea si el jugador está sobre la plataforma
    // Dentro del jugador
    public void chequearEnSuelo(Plataforma p) {
        float jugadorX = getPosX();
        float jugadorY = getPosY();
        float jugadorAncho = getAncho();
        float jugadorAlto = getAlto();

        float plataformaX = p.getPosX();
        float plataformaY = p.getPosY();
        float plataformaAncho = p.getAncho();

        float tolerancia = 5f; // margen para aterrizar

        boolean sobreHorizontal = (jugadorX + jugadorAncho > plataformaX) && (jugadorX < plataformaX + plataformaAncho);
        boolean sobreVertical = (jugadorY + jugadorAlto >= plataformaY - tolerancia) && (jugadorY + jugadorAlto <= plataformaY + tolerancia);

        setEnSuelo(sobreHorizontal && sobreVertical);

        // Solo ajustar la posición si NO está saltando ni trepando
        if(isEnSuelo() && !isSaltando() && !isTrepando()) {
            setPosY(plataformaY - jugadorAlto);
        }
    }

    public void chequearChocandoConPlataforma(Plataforma p) {
        float jugadorX = getPosX();
        float jugadorY = getPosY();
        float jugadorAncho = getAncho();
        float jugadorAlto = getAlto();

        float plataformaX = p.getPosX();
        float plataformaY = p.getPosY();
        float plataformaAncho = p.getAncho();
        float plataformaAlto = p.getAlto();

        boolean solapamientoVertical = (jugadorY + jugadorAlto > plataformaY) && (jugadorY < plataformaY + plataformaAlto);
        boolean chocando = solapamientoVertical &&
                        ((jugadorX + jugadorAncho <= plataformaX && jugadorX + jugadorAncho + 5 >= plataformaX) ||  // derecha
                            (jugadorX >= plataformaX + plataformaAncho - 5 && jugadorX - 5 <= plataformaX + plataformaAncho)); // izquierda

        setChocandoConPlataforma(chocando);
    }


}