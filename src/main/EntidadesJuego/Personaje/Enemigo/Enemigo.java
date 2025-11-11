package EntidadesJuego.Personaje.Enemigo;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import CapaLogica.Estados.Enemigos.EstadoEnemigo;
import CapaLogica.Estados.Enemigos.EstadoPatrullandoEnemigo;
import CapaLogica.Strategies.StrategiesEnemigo.ColisionNormal;
import CapaLogica.Strategies.StrategiesEnemigo.ComportamientoColision;
import CapaLogica.Strategies.StrategiesEnemigo.ComportamientoMovimiento;
import CapaLogica.Strategies.StrategiesEnemigo.MovimientoNormal;
import EntidadesJuego.Estructura.Escalera;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Helpers.PowerUpManager;
import Juego.EntidadJuego;
 

public abstract class Enemigo extends EntidadJuego {
    
    protected ClaveSkinEntidad clave;
    protected EstadoEnemigo estado;
    protected static final int puntosAlEmpujar = 300;
    protected static final int puntosAlCongelar = 150;
    protected int cantidadNieveActual;
    protected int umbralEstadoEnemigo;
    protected float velocidadMovimiento;
    protected float velocidadRodando;
    protected boolean empujable;
    protected int resistencia;
    protected PowerUpManager powerUpManager;
    protected ComportamientoMovimiento comportamientoMovimiento;
    protected ComportamientoColision comportamientoColision;
    //manejo de plataformas 
    protected Plataforma plataformaActual;
    protected float limiteIzquierdoPlataforma;
    protected float limiteDerechoPlataforma;
    protected boolean bordeDetectado;
    
    public Enemigo(float[] posiciones) {
        super(posiciones);
        inicializarAtributos();
        setEntidadEnemigo(true);
        estado.setEnemigo(this);
        estado.entrar();
        setActivo(true);
    }

    private void inicializarAtributos() {
        powerUpManager = PowerUpManager.getPWUPManagerInstance();
        this.umbralEstadoEnemigo = 5;
        this.clave = ClaveSkinEntidad.CAMINANDO;
        this.cantidadNieveActual = 0;
        this.empujable=false;
        this.direccionActual= Direccion.DERECHA;
        this.estado=new EstadoPatrullandoEnemigo();
        this.enSuelo=true;
        this.relevanteEnPasajeDeNivel=true;
        this.velocidadMovimiento=2; //default
        this.comportamientoMovimiento=new MovimientoNormal();
        this.comportamientoColision=new ColisionNormal();

        this.plataformaActual = null;
        this.limiteIzquierdoPlataforma = 0;
        this.limiteDerechoPlataforma = 0;
        this.bordeDetectado = false;
        entidadEnemigo=true;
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

    public int getPuntosAlEmpujar() {
        return puntosAlEmpujar;
    }

    public int getCantidadNieveActual() {
        return cantidadNieveActual;
    }

    public void setCantidadNieveActual(int cantidadNieveActual) {
        this.cantidadNieveActual = cantidadNieveActual;
    }
    public void setPlataformaActual(Plataforma plataforma){
        this.plataformaActual=plataforma;
    }
    public Plataforma getPlataformaActual(){
        return plataformaActual;
    }
    public boolean isBordeDetectado(){
        return bordeDetectado;
    }
    public void setBordeDetectado(boolean bordeDetectado){
        this.bordeDetectado=bordeDetectado;
    }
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

    public float getVelocidadMovimiento() {
        return velocidadMovimiento;
    }

    public void setVelocidadMovimiento(float velocidadMovimiento) {
        this.velocidadMovimiento = velocidadMovimiento;
    }

    public ComportamientoMovimiento getComportamientoMovimiento() {
        return comportamientoMovimiento;
    }

    public void setComportamientoMovimiento(ComportamientoMovimiento comportamientoMovimiento) {
        this.comportamientoMovimiento = comportamientoMovimiento;
    }

    public ComportamientoColision getComportamientoColision() {
        return comportamientoColision;
    }

    public void setComportamientoColision(ComportamientoColision comportamientoColision) {
        this.comportamientoColision = comportamientoColision;
    }
    //metodos 
   
    public void aceptarImpacto(Proyectil p) {
        estado.aceptarImpacto(p);
    }

    public void impactarJugador(Jugador j) {
        estado.impactarJugador(j);
    }

    public void aumentarNieve(int fuerza) {
       estado.aumentarNieve(fuerza);
    }
    

    public void morir() {
        estado.morir();
        Jugador jugador = Jugador.getInstance();
        jugador.aumentarPuntaje(puntosAlEmpujar);//equivalente al puntaje al eliminar :)
    }

    public void dropearPocion() {
    }
    
    public void actualizar() {
        if(!isActivo()){
            return;
        }
        estado.actualizar();
    }
    
    /*private void aplicarGravedad() {
        posY += 2; 
    }*/
    
    public void colisionarCon(EntidadJuego e){
        e.colisionarCon(this);
    
    }
    public void colisionarCon(Enemigo otroEnemigo){
       estado.colisionarCon(otroEnemigo);
    }

    public void colisionarCon(BolaDeNieve b) {
        estado.colisionarCon(b);
    }

    public void colisionarCon(Proyectil p) {

    }

    public void colisionarCon(PowerUp powerup) {}

    public void colisionarCon(Plataforma p) {
        estado.colisionarCon(p);
    }

    public void colisionarCon(Escalera e) {}
    

    public void colisionarCon(Pared p) {
        estado.colisionarCon(p);
    }

   public void colisionarCon(Jugador j) {
        estado.colisionarCon(j);
    }

    public void colisionarCon(ParedDestructible p){
        estado.colisionarCon(p);
       
    }
    @Override
    public void noHayColisiones() {
        estado.noHayColisiones();
    }

   
    public void registrarPlataforma(Plataforma p){
        if(plataformaActual==null){
            calcularLimitesPlataforma();
        }
        if(plataformaActual!=p){
            plataformaActual=p;
        }
    }
    private void calcularLimitesPlataforma(){
        if(plataformaActual!=null){
            float largoTotal=plataformaActual.getLargoReal();
            limiteIzquierdoPlataforma=plataformaActual.getPosX();
            limiteDerechoPlataforma=plataformaActual.getPosX()+largoTotal;
        }
    }
    public boolean estaCercaDelBorde(){
        if(plataformaActual==null){
            return false;
        }
        float margen=ancho/2;
        if(direccionActual==Direccion.DERECHA){
            return (posX+ancho)>=(limiteDerechoPlataforma-margen);
        } else{
            return posX<=(limiteIzquierdoPlataforma+margen);
        }
    }
    public void cambiarDireccion(){
        if (direccionActual == Direccion.DERECHA) {
            direccionActual = Direccion.IZQUIERDA;
        } else {
            direccionActual = Direccion.DERECHA;
        }        
        bordeDetectado=true;
    }

    public void limpiarPlataforma(){
        plataformaActual=null;
        limiteDerechoPlataforma=0;
        limiteIzquierdoPlataforma=0;
    }

    public float getLimiteIzquierdoPlataforma() {
        return limiteIzquierdoPlataforma;
    }

    public void setLimiteIzquierdoPlataforma(float limiteIzquierdoPlataforma) {
        this.limiteIzquierdoPlataforma = limiteIzquierdoPlataforma;
    }

    public float getLimiteDerechoPlataforma() {
        return limiteDerechoPlataforma;
    }

    public void setLimiteDerechoPlataforma(float limiteDerechoPlataforma) {
        this.limiteDerechoPlataforma = limiteDerechoPlataforma;
    }
}

