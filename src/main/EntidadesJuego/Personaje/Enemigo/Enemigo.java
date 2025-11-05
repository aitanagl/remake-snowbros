package EntidadesJuego.Personaje.Enemigo;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import CapaLogica.Estados.Enemigos.EstadoEnemigo;
import CapaLogica.Estados.Enemigos.EstadoPatrullando;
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
    protected EstadoEnemigo estado;
    protected int puntosAlEliminar;
    protected int cantidadNieveActual;
    protected int puntosAlCongelar;
    protected int umbralEstadoEnemigo;
    protected float velocidadMovimiento;
    protected float velocidadRodando;
    protected boolean empujable;
    protected int resistencia;
    //protected List<ObservadorMuerteEnemigo> obsMuerte;
    
    //protected Direccion direccionActual;
    //Falta implementar CaminarStrategy
    //private CaminarStrategy estrategiaCaminar;
    
    public Enemigo(float[] posiciones) {
        super(posiciones);
        inicializarAtributos();
        estado.setEnemigo(this);
        estado.entrar();
    }

    private void inicializarAtributos() {
        this.umbralEstadoEnemigo = 5;
        this.clave = ClaveSkinEntidad.CAMINANDO;
        this.cantidadNieveActual = 0;
        this.empujable=false;
        this.direccionActual=Direccion.DERECHA;
        this.estado=new EstadoPatrullando();
    }
    //setters y getters
    public ClaveSkinEntidad getClave() {
        return clave;
    }

    public void setClave(ClaveSkinEntidad estado) {
        this.clave = estado;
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
        spriteAutomatico(ClaveSkinEntidad.CONGELADO);
        actualizarHitbox();
        empujable=true;
        velocidadRodando=0;
        mapeoPosiciones.actualizarEntidad(this);
    }
    public void recibirEmpuje(float velocidad,Direccion dir){
        if(empujable){
            this.velocidadRodando=(dir==Direccion.IZQUIERDA ? -1: 1);
            clave=ClaveSkinEntidad.CONGELADO;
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
    

    public void morir() {
        this.clave = ClaveSkinEntidad.CONGELADO;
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
       if(otroEnemigo.getClave()==ClaveSkinEntidad.CONGELADO){
            morir();
       }
       if(clave==ClaveSkinEntidad.CONGELADO){
            otroEnemigo.morir();
       }
    }
    

    public void colisionarCon(BolaDeNieve b) {
        estado.colisionarCon(b);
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
        if(clave==ClaveSkinEntidad.BOLA1){
             p.desaparecer();
        }
       
    }
    public void noHayColisiones() {}

    public int getResistencia() {
        return resistencia;
    }

    public void setResistencia(int resistencia) {
        this.resistencia = resistencia;
    }

    public EstadoEnemigo getEstado() {
        return estado;
    }

    public void cambiarEstado(EstadoEnemigo estado) {
        if(this.estado!=null){
            this.estado.salir();
        }
        this.estado = estado;
        this.estado.setEnemigo(this);
        this.estado.entrar();
    }
}

