package EntidadesJuego.Jefe;

import EntidadesJuego.Estructura.Escalera;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.Proyectil;
import Helpers.PowerUpManager;
import Juego.EntidadJuego;
import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import CapaLogica.Estados.Enemigos.EstadoEnemigo;
import CapaLogica.Estados.Jefes.EstadoAtaqueJefe;
import CapaLogica.Estados.Jefes.EstadoJefe;
import CapaLogica.Strategies.StrategiesEnemigo.ComportamientoMovimiento;
import CapaLogica.Strategies.StrategiesJefe.ComportamientoMovimientoJefe;

public abstract class Jefe extends EntidadJuego {
    protected EstadoJefe estado;
    protected int resistencia;
    protected static final int resistenciaBase = 40;
    protected static final int tiempoMuerte = 300;
    protected int timeOut;
    protected int cantidadNieveActual;
    protected static final int puntosAlCongelar = 1000;
    protected static final int puntosAlEmpujar = 5000;
    protected ComportamientoMovimientoJefe comportamientoMovimiento;
    
    // Atributos para movimiento vertical (antiguo sistema, aún disponible)
    protected float velocidadVertical;
    protected float limiteInferior;
    protected float limiteSuperior;
    protected boolean moviendoAbajo;
    protected boolean usarMovimientoPlataformas;

    public Jefe(float[] posiciones) {
        super(posiciones);
        resistencia = resistenciaBase;
        cantidadNieveActual = 0;
        timeOut = 0;
        this.relevanteEnPasajeDeNivel = true;
        estado = new EstadoAtaqueJefe();
        estado.setJefe(this);
        this.usarMovimientoPlataformas = false; // Por defecto usa movimiento vertical simple
        inicializarMovimientoVertical(posiciones);
    }
    
    /**
     * Inicializa el sistema de movimiento vertical simple
     */
    private void inicializarMovimientoVertical(float[] posiciones) {
        this.velocidadVertical = 2.0f;
        this.moviendoAbajo = true;
        this.limiteInferior = posiciones[1] + 150;
        this.limiteSuperior = posiciones[1] - 150;
    }
    
    /**
     * Actualización con movimiento vertical automático
     */
    @Override
    public void actualizar() {
        if (!isActivo()) {
            return;
        }
        
        // Llamar al actualizar del estado
        if (estado != null) {
            estado.actualizar();
        }
    }
    
    /**
     * Movimiento vertical continuo (estilo Snow Bros)
     */
    protected void moverVerticalmente() {
        if (moviendoAbajo) {
            posY += velocidadVertical;
            if (posY >= limiteInferior) {
                posY = limiteInferior;
                moviendoAbajo = false;
                cambiarDireccionSprite();
            }
        } else {
            posY -= velocidadVertical;
            if (posY <= limiteSuperior) {
                posY = limiteSuperior;
                moviendoAbajo = true;
                cambiarDireccionSprite();
            }
        }
        
        actualizarHitbox();
        notificarObserverMovimiento();
    }
    
    /**
     * Cambia la dirección del sprite al cambiar de dirección vertical
     */
    protected void cambiarDireccionSprite() {
        // Alterna entre derecha e izquierda al cambiar de dirección vertical
        direccionActual = (direccionActual == Direccion.DERECHA) 
            ? Direccion.IZQUIERDA 
            : Direccion.DERECHA;
        
        if (claveSkinActual != null) {
            spriteAutomatico(claveSkinActual);
        }
    }

    public void cambiarEstado(EstadoJefe estado) {
        if(this.estado!=null){
            this.estado.salir();
        }
        this.estado = estado;
        this.estado.setJefe(this);
        this.estado.entrar();
    }

    public void aumentarNieve(int fuerza) {
       estado.aumentarNieve(fuerza);
    }

    public void desaparecer(){
        if(isActivo()){
            setActivo(false);

            Jugador jugador = Jugador.getInstance();
            if(jugador != null) {
                jugador.aumentarPuntaje(puntosAlEmpujar);
                System.out.println("Jugador recibió " + puntosAlEmpujar + " puntos por derrotar al jefe");
            }
            
            // Limpiar del mapeo
            if (mapeoPosiciones != null) {
                mapeoPosiciones.limpiarEntidad(this);
            }
        }
    }
    
    // Getters y Setters para configurar el movimiento
    public void setVelocidadVertical(float velocidad) {
        this.velocidadVertical = velocidad;
    }
    
    public float getVelocidadVertical() {
        return velocidadVertical;
    }   

    public int getCantidadNieveActual() {
        return cantidadNieveActual;
    }

    public void setCantidadNieveActual(int cantidadNieveActual) {
        this.cantidadNieveActual = cantidadNieveActual;
    }

    public ComportamientoMovimientoJefe getComportamientoMovimiento() {
        return comportamientoMovimiento;
    }

    public void setComportamientoMovimiento(ComportamientoMovimientoJefe comportamientoMovimiento) {
        this.comportamientoMovimiento = comportamientoMovimiento;
    }
    
    public void setLimitesMovimiento(float inferior, float superior) {
        this.limiteInferior = inferior;
        this.limiteSuperior = superior;
    }
    
    public int getContadorNieve() {
        return cantidadNieveActual;
    }
    
    public void setContadorNieve(int contador) {
        this.cantidadNieveActual = contador;
    }
    
     public int getResistencia() {
        return resistencia;
    }

    public void setResistencia(int resistencia) {
        this.resistencia = resistencia;
    }
    
    @Override
    public void colisionarCon(EntidadJuego e) {}

    @Override
    public void colisionarCon(Enemigo enemigo) {}

    @Override
    public void colisionarCon(Proyectil proyectil) {}

    @Override
    public void colisionarCon(PowerUp powerup) {}

    @Override
    public void colisionarCon(Escalera escalera) {}

    @Override
    public void colisionarCon(Plataforma plataforma) {}

    @Override
    public void colisionarCon(Pared pared) {}

    @Override
    public void colisionarCon(Jugador jugador) {}

    @Override
    public void noHayColisiones() {}
}
