package EntidadesJuego.Jefe;

import java.util.ArrayList;
import java.util.List;

import CapaLogica.Estados.Jefes.EstadoAtaqueJefe;
import CapaLogica.Estados.Jefes.EstadoJefe;
import EntidadesJuego.Estructura.Escalera;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Juego.EntidadJuego;

public abstract class Jefe extends EntidadJuego {

    protected EstadoJefe estado;
    protected int resistencia;
    protected static final int resistenciaBase = 20;
    protected static final int tiempoMuerte = 300;
    protected int timeOut;
    protected int cantidadNieveActual;
    protected static final int puntosAlCongelar = 1000;
    protected static final int puntosAlEliminar = 5000;

    protected List<Float> posicionesParaAtacar;
    
    // Atributos para movimiento vertical (antiguo sistema, aún disponible)
    protected float velocidadVertical;
    protected float tiempoEntreMovimientos;
    protected float tiempoEntreAtaques;
    protected final float MAX_tiempoEntreMovimientos = 5;
    protected  float MAX_tiempoEntreAtaques = 5;
    protected boolean moviendoAbajo;

    public Jefe(float[] posiciones) {
        super(posiciones);
        resistencia = resistenciaBase;
        cantidadNieveActual = 0;
        tiempoEntreMovimientos = 0;
        tiempoEntreAtaques = 0;
        timeOut = 0;
        this.relevanteEnPasajeDeNivel = true;
        estado = new EstadoAtaqueJefe();
        estado.setJefe(this);
        posicionesParaAtacar = new ArrayList<>();

    }
    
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
    
    public void disparar(){}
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
                jugador.aumentarPuntaje(puntosAlEliminar);
                System.out.println("Jugador recibió " + puntosAlEliminar + " puntos por derrotar al jefe");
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

   
    public int getContadorNieve() {
        return cantidadNieveActual;
    }
    
    public void setContadorNieve(int contador) {
        this.cantidadNieveActual = contador;
    }

    public List<Float> getListaPosiciones() {
        return posicionesParaAtacar;
    }
    
     public int getResistencia() {
        return resistencia;
    }

    public void setResistencia(int resistencia) {
        this.resistencia = resistencia;
    }
    
    public float getTiempoMaxEntreMovimientos() {
        return MAX_tiempoEntreMovimientos;
    }

    public float getTiempoMaxEntreAtaques() {
        return MAX_tiempoEntreAtaques;
    }

    public int getPuntosAlCongelar() {
        return puntosAlCongelar;
    }

    public int getPuntosAlEliminar() {
        return puntosAlEliminar;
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
    public void colisionarCon(Jugador jugador) {
        estado.colisionarCon(jugador);
    }
    
    public void colisionarCon(BolaDeNieve b){
        estado.colisionarCon(b);
    }

    @Override
    public void noHayColisiones() {}
}
