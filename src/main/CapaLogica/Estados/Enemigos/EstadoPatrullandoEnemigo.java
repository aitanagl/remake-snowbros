package CapaLogica.Estados.Enemigos;

import CapaLogica.ClaveSkinEntidad;
import CapaLogica.Direccion;
import EntidadesJuego.Estructura.Pared;
import EntidadesJuego.Estructura.ParedDestructible;
import EntidadesJuego.Estructura.Plataforma;
import EntidadesJuego.Personaje.Enemigo.Enemigo;
import EntidadesJuego.Personaje.Jugador;
import EntidadesJuego.Proyectil.BolaDeNieve;
import EntidadesJuego.Proyectil.Proyectil;
import Grafica.ConstantesVistas;

public class EstadoPatrullandoEnemigo extends EstadoEnemigo{
    //manejo de plataformas 
    protected Plataforma plataformaActual;
    protected float limiteIzquierdoPlataforma;
    protected float limiteDerechoPlataforma;
    protected boolean bordeDetectado;
    //cambio a perseguir
    protected static final float rangoDeteccion=200f;

    public EstadoPatrullandoEnemigo() {
        super();
        
        this.plataformaActual = null;
        this.limiteIzquierdoPlataforma = 0;
        this.limiteDerechoPlataforma = 0;
        this.bordeDetectado = false;
    }

    @Override
    public void entrar() {
        getEnemigo().setPosY(getEnemigo().getPosY() + 5);
    }

    @Override
    public void salir() {}

    @Override
    public void saltar() {}

    @Override
    public void morir() {
        getEnemigo().cambiarEstado(new EstadoMuriendoEnemigo());
    }

    @Override
    public void aceptarImpacto(Proyectil p) {
        p.impactarEnemigo(getEnemigo());
    }

    @Override
    public void impactarJugador(Jugador j) {
        j.perderUnaVida();
    }

    @Override
    public void aumentarNieve(int fuerza) {
        getEnemigo().setCantidadNieveActual(getEnemigo().getCantidadNieveActual() + fuerza/getEnemigo().getResistencia());
        if(getEnemigo().getCantidadNieveActual()>=1){
            getEnemigo().setCantidadNieveActual(fuerza);
            getEnemigo().cambiarEstado(new EstadoCongeladoEnemigo(getEnemigo().getCantidadNieveActual()));

            Jugador jugador = Jugador.getInstance();
            System.out.println("sume 150 ptos");
            jugador.aumentarPuntaje(getEnemigo().getPuntosAlCongelar());
        }
    }

    @Override
    public void actualizar(float deltaTime) {
        if(!getEnemigo().isEnSuelo()) {
            getEnemigo().setPosY(getEnemigo().getPosY() + 5 );
        }
        
        patrullar(getEnemigo().getDeltaLimitado(deltaTime));
        verificarJugadorCercano();
        
    }

    public void verificarJugadorCercano(){
        Jugador jugador= Jugador.getInstance();
        if(jugador!=null){
            float distanciaX= Math.abs(jugador.getPosX()-getEnemigo().getPosX());
            float distanciaY=Math.abs(jugador.getPosY()-getEnemigo().getPosY());
            if(distanciaX<rangoDeteccion && distanciaY<100){
                getEnemigo().cambiarAEstadoPerseguir();
            }
        }
    }

    public void patrullar(float deltaTime){
        getEnemigo().spriteAutomatico(ClaveSkinEntidad.CAMINANDO);

    
        if(yaRecorriDistancia()) {
            cambiarDireccion();
        }
        else if(getEnemigo().getPosX() + getEnemigo().getAncho() + 2 >= ConstantesVistas.PANEL_ANCHO || getEnemigo().getPosX() - 2 <= 0) {
            cambiarDireccion();
        }

        getEnemigo().getComportamientoMovimiento().ejecutar(getEnemigo(),deltaTime);
        getEnemigo().notificarObserverGrafico();
        getEnemigo().notificarObserverMovimiento();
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

    @Override
    public void noHayColisiones() {
       getEnemigo().setEnSuelo(false);
       getEnemigo().notificarObserverGrafico();
       getEnemigo().notificarObserverMovimiento();
       plataformaActual = null;
    }


    @Override
    public void colisionarCon(Enemigo otroEnemigo) {}

    @Override
    public void colisionarCon(BolaDeNieve b) {
        aceptarImpacto(b);
    }

   @Override
    public void colisionarCon(Plataforma p) {
        getEnemigo().chequearChocandoConPlataforma(p);
        getEnemigo().chequearEnSuelo(p);

        getEnemigo().setPosY(p.getPosY() - getEnemigo().getAlto());
        registrarPlataforma(p);
    }


    @Override
    public void colisionarCon(Pared p) {
        float ajuste = (getEnemigo().getDireccionActual() == Direccion.DERECHA) ? -5 : 5;
        if(getEnemigo().getDireccionActual()==Direccion.DERECHA){
            getEnemigo().setDireccionActual(Direccion.IZQUIERDA);
        }else{
            getEnemigo().setDireccionActual(Direccion.DERECHA);
        }
        getEnemigo().setPosX(getEnemigo().getPosX() + ajuste);
        
        
    }

    @Override
    public void colisionarCon(Jugador j) {
        impactarJugador(j);
    }

    @Override
    public void colisionarCon(ParedDestructible p) {
        float ajuste = (getEnemigo().getDireccionActual() == Direccion.DERECHA) ? -5 : 5;
        getEnemigo().setPosX(getEnemigo().getPosX() + ajuste);
    }

    public void registrarPlataforma(Plataforma p){
        if(plataformaActual!=p){
            plataformaActual=p;
        }
    }

    public boolean yaRecorriDistancia(){
        return (getEnemigo().getDistanciaRecorrida() >= getEnemigo().getMaximoDistanciaRecorrida());
    }
    
    public void cambiarDireccion(){
        if (getEnemigo().getDireccionActual() == Direccion.DERECHA) {
            getEnemigo().setDireccionActual(Direccion.IZQUIERDA);
        } else {
            getEnemigo().setDireccionActual(Direccion.DERECHA);
        }
        
        getEnemigo().setDistanciaRecorrida(0);

        getEnemigo().spriteAutomatico(ClaveSkinEntidad.CAMINANDO);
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
