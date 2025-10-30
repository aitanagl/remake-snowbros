package EntidadesJuego.Personaje.Enemigo;

import CapaLogica.Direccion;
import EntidadesJuego.Estructura.*;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Juego.EntidadJuego;
 

public abstract class Enemigo extends EntidadJuego {
    
    protected EstadoEnemigo estado;
    protected int puntosAlEliminar;
    protected int cantidadNieveActual;
    protected int puntosAlCongelar;
    protected int umbralEstadoEnemigo;
    protected float velocidadMovimiento;
    protected float velocidadRodando;
    protected boolean empujable;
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
        this.estado = EstadoEnemigo.CAMINANDO;
        this.cantidadNieveActual = 0;
        this.empujable=false;
        this.direccionActual=Direccion.DERECHA;
    }
    //setters y getters
    public EstadoEnemigo getEstado() {
        return estado;
    }

    public void setEstado(EstadoEnemigo estado) {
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
        estado=EstadoEnemigo.CONGELADO;
        spriteActual=fabricasprites.roperoBolaDeNieve(direccionActual, estadoActual);
        actualizarHitbox();
        empujable=true;
        velocidadRodando=0;
        mapeoPosiciones.actualizarEntidad(this);
    }
    public void recibirEmpuje(float velocidad,Direccion dir){
        if(empujable){
            this.velocidadRodando=(dir==Direccion.IZQUIERDA ? -1: 1);
            estado=EstadoEnemigo.RODANDO;
        }
    }

    public void aceptarImpacto(Proyectil p) {
        p.impactarEnemigo(this);
    }

    public void impactarJugador(Jugador j) {
        System.out.println("DEBUG: ¡impactarJugador EJECUTADO!"); // ← AGREGAR DEBUG
        j.perderUnaVida();
    }

    public void aumentarNieve(int fuerza) {
        cantidadNieveActual += fuerza;
        //si el jugador tomo una pocion azul, la bola de nieve aumenta mas nieve
        if(cantidadNieveActual>=umbralEstadoEnemigo){
            convertirEnBola();
        }
    }
    
   
    
    public void cambiarEstado(EstadoEnemigo nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public void morir() {
        this.estado = EstadoEnemigo.RODANDO;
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
       if(otroEnemigo.getEstado()==EstadoEnemigo.CONGELADO){
            morir();
       }
       if(estado==EstadoEnemigo.CONGELADO){
            otroEnemigo.morir();
       }
    }
    

    public void colisionarCon(BolaDeNieve b) {
        b.impactarEnemigo(this);
        if (this.cantidadNieveActual >= this.umbralEstadoEnemigo) {
            this.estado = EstadoEnemigo.CONGELADO;
            convertirEnBola();
        }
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
        j.respawnear();
    }

    public void colisionarCon(ParedDestructible p){
        if(estado==EstadoEnemigo.BOLA1){
             p.desaparecer();
        }
       
    }


    public void noHayColisiones() {}
    
    
   /*  public CaminarStrategy getEstrategiaCaminar() {
        return estrategiaCaminar;
    } */
}

