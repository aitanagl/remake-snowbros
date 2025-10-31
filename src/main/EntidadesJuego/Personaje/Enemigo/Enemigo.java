package EntidadesJuego.Personaje.Enemigo;

import CapaLogica.Direccion;
import CapaLogica.Estados.Enemigos.EstadoEnemigoClave;
import CapaLogica.Estados.Jugador.EstadoJugador;
import EntidadesJuego.Estructura.*;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Juego.EntidadJuego;
import CapaLogica.Estados.Enemigos.EstadoEnemigo;
 

public abstract class Enemigo extends EntidadJuego {
    
    protected EstadoEnemigoClave estadoClaveActual;
    protected EstadoEnemigo estadoEnemigo;
    protected int puntosAlEliminar;
    protected int cantidadNieveActual;
    protected int puntosAlCongelar;
    protected int umbralEstadoEnemigoClave;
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
        this.umbralEstadoEnemigoClave = 5;
        
        this.cantidadNieveActual = 0;
        this.empujable=false;
        this.direccionActual=Direccion.DERECHA;
    }

    //setters y getters
    public EstadoEnemigoClave getEstadoClaveActual() {
        return estadoClaveActual;
    }

    public void setEstadoClaveActual(EstadoEnemigoClave estado) {
        this.estadoClaveActual = estado;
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

    public void cambiarEstadoJugador(EstadoEnemigo estado){
         if (estadoEnemigo != null)
            estadoEnemigo.salir();   // Limpia efectos del estado anterior
        estadoEnemigo = estado;
        estadoEnemigo.entrar();      // Activa el nuevo estado
    }

    public EstadoEnemigo getEstadoEnemigo(){
        return estadoEnemigo;
    }

    //metodos 
    public void convertirEnBola(){
        estadoClaveActual=EstadoEnemigoClave.CONGELADO;
        spriteActual=fabricasprites.roperoBolaDeNieve(direccionActual,skinActual);
        actualizarHitbox();
        empujable=true;
        velocidadRodando=0;
        mapeoPosiciones.actualizarEntidad(this);
    }
    public void recibirEmpuje(float velocidad,Direccion dir){
        if(empujable){
            this.velocidadRodando=(dir==Direccion.IZQUIERDA ? -1: 1);
            estadoClaveActual=EstadoEnemigoClave.RODANDO;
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
        if(cantidadNieveActual>=umbralEstadoEnemigoClave){
            convertirEnBola();
        }
    }
    
   
    
    public void cambiarEstado(EstadoEnemigoClave nuevoEstado) {
        this.estadoClaveActual = nuevoEstado;
    }

    public void morir() {
        this.estadoClaveActual = EstadoEnemigoClave.RODANDO;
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
       if(otroEnemigo.getEstadoClaveActual()==EstadoEnemigoClave.CONGELADO){
            morir();
       }
       if(estadoClaveActual==EstadoEnemigoClave.CONGELADO){
            otroEnemigo.morir();
       }
    }
    

    public void colisionarCon(BolaDeNieve b) {
        b.impactarEnemigo(this);
        if (this.cantidadNieveActual >= this.umbralEstadoEnemigoClave) {
            this.estadoClaveActual = EstadoEnemigoClave.CONGELADO;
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
    }

    public void colisionarCon(ParedDestructible p){
        if(estadoClaveActual==EstadoEnemigoClave.BOLA1){
             p.desaparecer();
        }
       
    }


    public void noHayColisiones() {}
    
    
   /*  public CaminarStrategy getEstrategiaCaminar() {
        return estrategiaCaminar;
    } */
}

