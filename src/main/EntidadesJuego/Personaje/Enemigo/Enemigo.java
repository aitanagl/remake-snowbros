package EntidadesJuego.Personaje.Enemigo;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import CapaLogica.Estados.Enemigos.EstadoEnemigo;
import CapaLogica.Estados.Enemigos.EstadoPatrullandoEnemigo;
import CapaLogica.Estados.Enemigos.EstadoPersiguiendoEnemigo;
import CapaLogica.Strategies.StrategiesEnemigo.ComportamientoMovimiento;
import CapaLogica.Strategies.StrategiesEnemigo.MovimientoNormal;
import EntidadesJuego.Estructura.Escalera;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Jefe.Jefe;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Personaje.Personaje;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Helpers.PowerUpManager;
import Juego.EntidadJuego;
 

public abstract class Enemigo extends Personaje {
    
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
    protected final float MAX_DISTANCIA_RECORRER = 300; //distancia default
    protected float maxDistanciaRecorrer;
    protected float distanciaRecorrida;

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
        this.claveSkinActual = ClaveSkinEntidad.CAMINANDO;
        this.cantidadNieveActual = 0;
        this.empujable=false;
        this.direccionActual= Direccion.DERECHA;
        this.estado=new EstadoPatrullandoEnemigo();
        this.enSuelo=true;
        this.relevanteEnPasajeDeNivel=true;
        this.velocidadMovimiento = 10;
        this.maxDistanciaRecorrer = MAX_DISTANCIA_RECORRER;
        this.distanciaRecorrida = 0;
        this.comportamientoMovimiento=new MovimientoNormal();

        entidadEnemigo=true;
    }

    public ClaveSkinEntidad getClaveSkinActual() {
        return claveSkinActual;
    }

    public void setClaveSkinActual(ClaveSkinEntidad estado) {
        this.claveSkinActual = estado;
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
    
    public float getMaximoDistanciaRecorrida() {
        return maxDistanciaRecorrer;
    }

    public void setMaximoDistanciaRecorrida(float maximo) {
        this.maxDistanciaRecorrer = maximo;
    }
    
    public float getDistanciaRecorrida() {
        return distanciaRecorrida;
    }

    public void setDistanciaRecorrida(float distancia) {
        this.distanciaRecorrida = distancia;
    }

    public void aumentarDistanciaRecorrida(float nuevaX) {
        float diferencia = Math.abs(getPosX() - nuevaX);
        this.distanciaRecorrida += diferencia;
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

    public Direccion getDireccionActual(){
        return direccionActual;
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

    public void disparar(){}
    public void cambiarAEstadoPerseguir(){
        cambiarEstado(new EstadoPersiguiendoEnemigo());
    }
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
        
    }

    public void dropearPocion() {
    }
    @Override
    public void actualizar(float deltaTime) {
        if(!isActivo()){
            return;
        }
        estado.actualizar(deltaTime);
    }
    
    @Override
    public void colisionarCon(EntidadJuego e){
        e.colisionarCon(this);
    }
    
    @Override
    public void colisionarCon(Enemigo otroEnemigo){
       estado.colisionarCon(otroEnemigo);
    }

    public void colisionarCon(BolaDeNieve b) {
        estado.colisionarCon(b);
    }

    @Override
    public void colisionarCon(Jefe j) {}

    @Override
    public void colisionarCon(Proyectil p) {}

    @Override
    public void colisionarCon(PowerUp powerup) {}

    @Override
    public void colisionarCon(Plataforma p) {
        estado.colisionarCon(p);
    }

    @Override
    public void colisionarCon(Escalera e) {}
    
    @Override
    public void colisionarCon(Pared p) {
        estado.colisionarCon(p);
    }

    @Override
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

    public float getTiempoDesdeQueDisparo(){
        return 0;
    }

    public float getCoolDownDisparo(){
        return 0;
    }

    public boolean disparando(){
        return false;
    }

    public void setTiempoDesdeQueDisparo(float tiempo){}

    public void setDisparando(boolean b){}

    public void cambiarEstadoPatrullando(){
        cambiarEstado(new EstadoPatrullandoEnemigo());
    }
}