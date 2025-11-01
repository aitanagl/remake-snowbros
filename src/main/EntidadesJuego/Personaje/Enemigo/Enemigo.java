package EntidadesJuego.Personaje.Enemigo;

import java.util.ArrayList;
import java.util.List;

import CapaLogica.Direccion;
import EntidadesJuego.Estructura.*;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Juego.EntidadJuego;
import Observers.ObserverGrafico;
import Visitors.CollisionManager;
import CapaLogica.Estados.ClaveSkinsEntidad;
import CapaLogica.Estados.Enemigos.EstadoEnemigo;
import CapaLogica.Estados.Enemigos.EstadoEnemigoClave;
 

public abstract class Enemigo extends EntidadJuego {
    
    protected EstadoEnemigoClave estado;
    protected int puntosAlEliminar;
    protected int cantidadNieveActual;
    protected int puntosAlCongelar;
    protected int umbralEstadoEnemigo;
    protected float velocidadMovimiento;
    protected float velocidadRodando;
    protected boolean empujable;
    private Hilos.HiloMovimientoEnemigo hiloMovimiento;
    //protected List<ObservadorMuerteEnemigo> obsMuerte;
    
    //protected Direccion direccionActual;
    //Falta implementar CaminarStrategy
    //private CaminarStrategy estrategiaCaminar;
    
    public Enemigo(float[] posiciones) {
        super(posiciones);
        inicializarAtributos();
    }

    private void inicializarAtributos() {
        this.umbralEstadoEnemigo = 5;
        this.estado = EstadoEnemigoClave.CAMINANDO;
        this.cantidadNieveActual = 0;
        this.empujable=false;
        this.velocidadMovimiento = 15.0f;
        this.direccionActual=Direccion.DERECHA;
    }

    public void iniciarMovimiento() {
        if (hiloMovimiento == null) {
            hiloMovimiento = new Hilos.HiloMovimientoEnemigo(this);
            hiloMovimiento.start();
        }
    }

    public void detenerMovimiento() {
        if (hiloMovimiento != null) {
            hiloMovimiento.detener();
        }
    }

    public float getVelocidadMovimiento() {
        return velocidadMovimiento;
    }

    public void setVelocidadMovimiento(float velocidadMovimiento) {
        this.velocidadMovimiento = velocidadMovimiento;
    }

    public CapaDatos.MapeoPosiciones getMapeoPosiciones() {
        return mapeoPosiciones;
    }
    
    //setters y getters
    public EstadoEnemigoClave getEstado() {
        return estado;
    }

    public void setEstado(EstadoEnemigoClave estado) {
        this.estado = estado;
    }

    public int getPuntosAlCongelar() {
        return puntosAlCongelar;
    }

    public void setPuntosAlCongelar(int puntosAlCongelar) {
        this.puntosAlCongelar = puntosAlCongelar;
    }

    public int getPuntosAlEliminar() {
        return puntosAlEliminar;
    }

    public void setPuntosAlEliminar(int puntosAlEliminar) {
        this.puntosAlEliminar = puntosAlEliminar;
    }

    public int getCantidadNieveActual() {
        return cantidadNieveActual;
    }

    public void setCantidadNieveActual(int cantidadNieveActual) {
        this.cantidadNieveActual = cantidadNieveActual;
    }
    //metodos 
    public void convertirEnBola(){
         estado = EstadoEnemigoClave.CONGELADO;
    estadoActual = ClaveSkinsEntidad.CONGELADO; 
    setSpriteActual(fabricasprites.roperoBolaDeNieve(direccionActual, estadoActual)); // ← actualiza sprite, hitbox y notifica
    empujable = true;
    velocidadRodando = 0;
    detenerMovimiento(); 
    if (mapeoPosiciones != null) {
        mapeoPosiciones.actualizarEntidad(this);
    }
    System.out.println("DEBUG: Enemigo convertido en bola (estado CONGELADO)");
    }
    public void recibirEmpuje(float velocidad,Direccion dir){
        if(empujable){
            this.velocidadRodando=(dir==Direccion.IZQUIERDA ? -1: 1);
            estado=EstadoEnemigoClave.RODANDO;
        }
    }

    public void aceptarImpacto(Proyectil p) {
        p.impactarEnemigo(this);
    }

    public void impactarJugador(Jugador j) {
        System.out.println("DEBUG: ¡impactarJugador EJECUTADO!");
        j.perderUnaVida();
    }

    public void aumentarNieve(int fuerza) {
        cantidadNieveActual += fuerza;
        //si el jugador tomo una pocion azul, la bola de nieve aumenta mas nieve
        if(cantidadNieveActual>=umbralEstadoEnemigo){
            convertirEnBola();
        }
    }
    
   
    
    public void cambiarEstado(EstadoEnemigoClave nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public void morir() {
        this.estado = EstadoEnemigoClave.RODANDO;
        //notificarObserversMuerte();

        //MUERO CUANDO ME TRANSFORMO EN ENEMIGOBOLA, O CUANDO UNA
        //ENEMIGOBOLA ME GOLPEA
    }
    
    public void actualizar(float deltaTime) {
        
    }
    
    /*private void aplicarGravedad() {
        posY += 2; 
    }*/
    
    public void colisionarCon(EntidadJuego e){
        System.out.println("DEBUG: Enemigo.colisionarCon(EntidadJuego) llamado con " + e.getClass().getSimpleName());
        // Doble dispatch: redirigir al método específico
        e.colisionarCon(this);
        System.out.println("DEBUG: Después de e.colisionarCon(this)"); // ← AGREGAR ESTE DEBUG
    
    }
    public void colisionarCon(Enemigo otroEnemigo){
       if(otroEnemigo.getEstado()==EstadoEnemigoClave.CONGELADO){
            morir();
       }
       if(estado==EstadoEnemigoClave.CONGELADO){
            otroEnemigo.morir();
       }
    }
    

    public void colisionarCon(BolaDeNieve b) {
        b.impactarEnemigo(this);
    }

    public void colisionarCon(PowerUp powerup){
        //nada
    }

    public void colisionarCon(Plataforma p) {
        setPosY(p.getPosY()-alto);
    }

    public void colisionarCon(Pared p) {
        setPosY(p.getPosY()-alto);
    }

   public void colisionarCon(Jugador j) {
        System.out.println("DEBUG: ¡Enemigo.colisionarCon(Jugador) EJECUTADO!"); // ← CAMBIAR MENSAJE
        impactarJugador(j);
    }

    public void colisionarCon(ParedDestructible p){
        if(estado==EstadoEnemigoClave.BOLA1){
             p.desaparecer();
        }
       
    }


    public void noHayColisiones() {}
    
    
   /*  public CaminarStrategy getEstrategiaCaminar() {
        return estrategiaCaminar;
    } */
}

