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

import java.util.ArrayList;
import java.util.List;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import CapaLogica.Estados.Enemigos.EstadoEnemigo;
import CapaLogica.Estados.Jefes.EstadoAtaqueJefe;
import CapaLogica.Estados.Jefes.EstadoJefe;
import CapaLogica.Strategies.StrategiesEnemigo.ComportamientoMovimiento;
import CapaLogica.Strategies.StrategiesJefe.ComportamientoAtaqueJefe;

public abstract class Jefe extends EntidadJuego {

    protected EstadoJefe estado;
    protected int resistencia;
    protected static final int resistenciaBase = 40;
    protected static final int tiempoMuerte = 300;
    protected int timeOut;
    protected int cantidadNieveActual;
    protected static final int puntosAlCongelar = 1000;
    protected static final int puntosAlEmpujar = 5000;
    protected ComportamientoAtaqueJefe comportamientoMovimiento;

    protected List<Float> posicionesParaAtacar;
    
    // Atributos para movimiento vertical (antiguo sistema, aún disponible)
    protected float velocidadVertical;
    protected float tiempoEntreMovimientos;
    protected float tiempoEntreAtaques;
    protected final float MAX_tiempoEntreMovimientos = 5;
    protected final float MAX_tiempoEntreAtaques = 15;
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

    public ComportamientoAtaqueJefe getComportamientoMovimiento() {
        return comportamientoMovimiento;
    }

    public void setComportamientoMovimiento(ComportamientoAtaqueJefe comportamientoMovimiento) {
        this.comportamientoMovimiento = comportamientoMovimiento;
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
