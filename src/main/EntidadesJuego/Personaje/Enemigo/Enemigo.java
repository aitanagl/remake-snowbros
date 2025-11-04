package EntidadesJuego.Personaje.Enemigo;

import CapaDatos.MapeoPosiciones;
import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import CapaLogica.Estados.Enemigos.EstadoEnemigo;
import CapaLogica.Estados.Enemigos.EstadoEnemigoPatrullando;
import CapaLogica.Estados.Enemigos.EstadoPersiguiendoEnemigo;
import CapaLogica.Strategies.StrategiesEnemigo.ColisionNormal;
import CapaLogica.Strategies.StrategiesEnemigo.ComportamientoColision;
import CapaLogica.Strategies.StrategiesEnemigo.ComportamientoMovimiento;
import CapaLogica.Strategies.StrategiesEnemigo.MovimientoNormal;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Juego.EntidadJuego;

public abstract class Enemigo extends EntidadJuego {
    
    protected ClaveSkinEntidad clave;
    protected int cantidadNieveActual;
    protected int umbralEstadoEnemigo;
    protected float velocidadMovimiento;
    protected boolean empujable;

    // ✅ YA NO TIENE HILO PROPIO
    // private Hilos.HiloMovimientoEnemigo hiloMovimiento; // ❌ ELIMINADO

    protected EstadoEnemigo estado; 
    protected int resistencia;
    protected ComportamientoMovimiento comportamientoMovimiento;
    protected ComportamientoColision comportamientoColision;
    
    public Enemigo(float[] posiciones) {
        super(posiciones);
        inicializarAtributos();
        comportamientoMovimiento = new MovimientoNormal();
        comportamientoColision = new ColisionNormal();
        
        estado.setEnemigo(this);
        estado.entrar();
    }

    private void inicializarAtributos() {
        this.umbralEstadoEnemigo = 5;
        this.cantidadNieveActual = 0;
        this.empujable = false;
        this.velocidadMovimiento = 2.0f;
        this.direccionActual = Direccion.DERECHA;
        this.activo = true;
        this.resistencia = 1;
        this.estado = new EstadoEnemigoPatrullando();
    }

    // ==================== ESTADO ====================
    
    public void cambiarEstado(EstadoEnemigo nuevoEstado) {
        if (estado != null) {
            estado.salir();
        }
        nuevoEstado.setEnemigo(this);
        estado = nuevoEstado;
        estado.entrar();
    }

    // ✅ ACTUALIZACIÓN SINCRÓNICA (llamada desde GameLoop)
    public void actualizar() {
        if (estado != null && activo) {
            estado.actualizar();
            // ✅ Notificar cambios gráficos directamente
            notificarObserverGrafico();
        }
    }

    // ==================== COMPORTAMIENTO DELEGADO ====================
    
    public void aceptarImpacto(Proyectil p) {
        estado.aceptarImpacto(p);
    }

    public void impactarJugador(Jugador j) {
        estado.impactarJugador(j);
    }

    public void aumentarNieve(int fuerza) {
        estado.aumentarNieve(fuerza);
    }

    // ==================== COLISIONES ====================
    
    public void colisionarCon(EntidadJuego e) {
        estado.colisionarCon(e);
    }
    
    public void colisionarCon(Enemigo otroEnemigo) {
        estado.colisionarCon(otroEnemigo);
    }
    
    public void colisionarCon(BolaDeNieve b) {
        estado.colisionarCon(b);
    }

    public void colisionarCon(PowerUp powerup) {}

    public void colisionarCon(Plataforma p) {
        estado.colisionarCon(p);
    }

    public void colisionarCon(Pared p) {
        estado.colisionarCon(p);
    }

    public void colisionarCon(Jugador j) {
        estado.colisionarCon(j);
    }

    public void colisionarCon(ParedDestructible p) {
        estado.colisionarCon(p);
    }
    
    public void colisionarCon(Proyectil p) {}

    public void noHayColisiones() {
        estado.noHayColisiones();
    }

    // ==================== MUERTE ====================
    
    public void morir() {
        Jugador jugador = Jugador.getInstance();
        this.activo = false;
        
        if (mapeoPosiciones != null) {
            mapeoPosiciones.eliminarEntidad(this);
        }
    }
    
    public void detectoJugador() {
        cambiarEstado(new EstadoPersiguiendoEnemigo());
    }

    // ✅ MÉTODOS DE HILO ELIMINADOS
    // public void iniciarMovimiento() { } // ❌ YA NO NECESARIO
    // public void detenerMovimiento() { } // ❌ YA NO NECESARIO

    // ==================== GETTERS Y SETTERS ====================
    
    public ComportamientoMovimiento getComportamientoMovimiento() {
        return comportamientoMovimiento;
    }
    
    public ComportamientoColision getComportamientoColision() {
        return comportamientoColision;
    }
    
    public void setComportamientoMovimiento(ComportamientoMovimiento c) {
        this.comportamientoMovimiento = c;
    }
    
    public void setComportamientoColision(ComportamientoColision c) {
        this.comportamientoColision = c;
    }
    
    public int getResistencia() {
        return resistencia;
    }
    
    public void setResistencia(int res) {
        resistencia = res;
    }

    public float getVelocidadMovimiento() {
        return velocidadMovimiento;
    }

    public void setVelocidadMovimiento(float velocidadMovimiento) {
        this.velocidadMovimiento = velocidadMovimiento;
    }
    
    public MapeoPosiciones getMapeoPosiciones() {
        return mapeoPosiciones;
    }
    
    public ClaveSkinEntidad getClave() {
        return clave;
    }

    public void setClave(ClaveSkinEntidad estado) {
        this.clave = estado;
    }
    
    public int getCantidadNieveActual() {
        return cantidadNieveActual;
    }

    public void setCantidadNieveActual(int masNieve) {
        this.cantidadNieveActual += masNieve;
    }
    
    public int getUmbralEstadoEnemigo() {
        return umbralEstadoEnemigo;
    }

    public void setUmbralEstadoEnemigo(int umbralEstadoEnemigo) {
        this.umbralEstadoEnemigo = umbralEstadoEnemigo;
    }

    public void spriteAutomaticoEnemigo(Enemigo enemigo, ClaveSkinEntidad clave) {
        enemigo.spriteAutomatico(clave);
    }
}