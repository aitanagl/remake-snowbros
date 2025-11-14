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
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.PowerUp.PowerUp;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Helpers.PowerUpManager;
import Juego.EntidadJuego;
 

public abstract class Enemigo extends EntidadJuego {
    
    protected EstadoEnemigo estado;
    protected static final int puntosAlEmpujar = 300;
    protected static final int puntosAlCongelar = 150;
    protected float velY = 0;
    protected static final float GRAVEDAD = 2.5f;
    protected static final float VELOCIDAD_CAIDA_MAX = 5f;
    protected int cantidadNieveActual;
    protected int umbralEstadoEnemigo;
    protected float velocidadMovimiento;
    protected float velocidadRodando;
    protected boolean cayendo;
    protected boolean empujable;
    protected int resistencia;
    protected PowerUpManager powerUpManager;
    protected ComportamientoMovimiento comportamientoMovimiento;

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
        this.cayendo = false;
        this.direccionActual= Direccion.DERECHA;
        this.estado=new EstadoPatrullandoEnemigo();
        this.enSuelo=true;
        this.relevanteEnPasajeDeNivel=true;
        this.velocidadMovimiento = 10; //default
        this.comportamientoMovimiento=new MovimientoNormal();

        entidadEnemigo=true;
    }
    //setters y getters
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

    /*public ComportamientoColision getComportamientoColision() {
        return comportamientoColision;
    }

    public void setComportamientoColision(ComportamientoColision comportamientoColision) {
        this.comportamientoColision = comportamientoColision;
    }*/

    public void setCayendo(boolean valor) {
        cayendo = valor;
    }

    public boolean isCayendo() {
        return cayendo;
    }
    

    //metodos 
    public void bajar() {
        if (isEnSuelo()) {
            setCayendo(false);
            velY = 0;
            return;
        }

        setCayendo(true);

        // aplicar gravedad
        velY += GRAVEDAD;
        if (velY > VELOCIDAD_CAIDA_MAX)
            velY = VELOCIDAD_CAIDA_MAX;

        // mover verticalmente
        setPosY(posY += velY);

        actualizarHitbox();
        notificarObserverMovimiento();
        notificarObserverGrafico();
    }

    public void disparar(){}
    
    public void cambiarAEstadoPerseguir(){
        cambiarEstado(new EstadoPersiguiendoEnemigo()); //persecucion default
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
        Jugador jugador = Jugador.getInstance();
        System.out.println("sume 300 ptos");
        jugador.aumentarPuntaje(puntosAlEmpujar);
    }

    public void dropearPocion() {
    }
    
    @Override
    public void actualizar() {
        if (!isActivo()) return;

        // aplicar física vertical
        if (!isEnSuelo()) {
            velY += GRAVEDAD;
            if (velY > VELOCIDAD_CAIDA_MAX)
                velY = VELOCIDAD_CAIDA_MAX;

            posY += velY;
            actualizarHitbox();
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
    //compete a enemigos que disparan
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


}

