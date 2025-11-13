package EntidadesJuego.Personaje.Enemigo;

import EntidadesJuego.Personaje.Jugador;
import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import CapaLogica.Estados.Enemigos.EstadoJefeEnemigo;

public abstract class Jefe extends Enemigo {
    protected static final int resistencia = 40;
    protected static final int resistenciaFase2 = 15;
    protected static final int tiempoMuerte = 300;
    protected int timeOut;
    protected int contadorNieve;
    protected static final int puntosAlCongelar = 1000;
    protected static final int puntosAlEmpujar = 5000;
    
    // Atributos para movimiento vertical (antiguo sistema, aún disponible)
    protected float velocidadVertical;
    protected float limiteInferior;
    protected float limiteSuperior;
    protected boolean moviendoAbajo;
    protected boolean usarMovimientoPlataformas;

    public Jefe(float[] posiciones) {
        super(posiciones);
        contadorNieve = 0;
        timeOut = 0;
        this.relevanteEnPasajeDeNivel = true;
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
        
        // Solo se mueve si no está congelado o muerto
        if (claveSkinActual != ClaveSkinEntidad.MURIENDO && 
            claveSkinActual != ClaveSkinEntidad.MUERTO) {
            moverVerticalmente();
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
    
    public void setLimitesMovimiento(float inferior, float superior) {
        this.limiteInferior = inferior;
        this.limiteSuperior = superior;
    }
    
    public int getContadorNieve() {
        return contadorNieve;
    }
    
    public void setContadorNieve(int contador) {
        this.contadorNieve = contador;
    }
}
