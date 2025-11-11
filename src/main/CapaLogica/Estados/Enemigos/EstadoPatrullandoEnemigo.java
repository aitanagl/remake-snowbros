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

public class EstadoPatrullandoEnemigo extends EstadoEnemigo{
    //manejo de plataformas 
    protected Plataforma plataformaActual;
    protected float limiteIzquierdoPlataforma;
    protected float limiteDerechoPlataforma;
    protected float distanciaRecorrida;
    protected boolean bordeDetectado;

    public EstadoPatrullandoEnemigo() {
        super();
        
        this.plataformaActual = null;
        this.limiteIzquierdoPlataforma = 0;
        this.limiteDerechoPlataforma = 0;
        this.bordeDetectado = false;
    }

    @Override
    public void entrar() {
        System.out.println("estado patrullando");
        getEnemigo().setPosY(getEnemigo().getPosY() + 5);
        getEnemigo().spriteAutomatico(ClaveSkinEntidad.CAMINANDO);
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
        j.notificarCambioVidas();
    }

    @Override
    public void aumentarNieve(int fuerza) {
        getEnemigo().setCantidadNieveActual(getEnemigo().getCantidadNieveActual() + fuerza/getEnemigo().getResistencia());
        if(getEnemigo().getCantidadNieveActual()>=1){
            getEnemigo().setCantidadNieveActual(1);
            getEnemigo().cambiarEstado(new EstadoCongeladoEnemigo(getEnemigo().getCantidadNieveActual()));

            Jugador jugador = Jugador.getInstance();
            System.out.println("sume 150 ptos");
            jugador.aumentarPuntaje(getEnemigo().getPuntosAlCongelar());
        }
    }

    @Override
    public void actualizar() {
        getEnemigo().notificarObserverGrafico();
        getEnemigo().notificarObserverMovimiento();
        
        if(!getEnemigo().isEnSuelo() && plataformaActual==null)
            getEnemigo().setPosY(getEnemigo().getPosY() + 3);

        if(estaCercaDelBorde()){
            cambiarDireccion();
        }

        //System.out.println("limite derecho plataforma: " + limiteDerechoPlataforma + ", limite izquierdo: " + limiteIzquierdoPlataforma);

        getEnemigo().getComportamientoMovimiento().ejecutar(getEnemigo());
        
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
    }


    @Override
    public void colisionarCon(Enemigo otroEnemigo) {}

    @Override
    public void colisionarCon(BolaDeNieve b) {
        aceptarImpacto(b);
    }

   @Override
    public void colisionarCon(Plataforma p) {
        getEnemigo().setPosY(p.getPosY() - getEnemigo().getAlto());
        getEnemigo().setEnSuelo(true);
        registrarPlataforma(p);
        //System.out.println("¡COLISIÓN CON PLATAFORMA DETECTADA!"); 

    }


    @Override
    public void colisionarCon(Pared p) {
        float ajuste = (getEnemigo().getDireccionActual() == Direccion.DERECHA) ? -5 : 5;
        getEnemigo().setPosX(getEnemigo().getPosX() + ajuste);
        
    }

    @Override
    public void colisionarCon(Jugador j) {
        impactarJugador(j);
        j.notificarCambioVidas();
    }

    @Override
    public void colisionarCon(ParedDestructible p) {
        float ajuste = (getEnemigo().getDireccionActual() == Direccion.DERECHA) ? -5 : 5;
        getEnemigo().setPosX(getEnemigo().getPosX() + ajuste);
    }

    public void registrarPlataforma(Plataforma p){
        if(plataformaActual!=p){
            //System.out.println("registrar plataforma");
            plataformaActual=p;
            calcularLimitesPlataforma();
        }
    }

    private void calcularLimitesPlataforma(){
        if(plataformaActual!=null){
            limiteDerechoPlataforma = plataformaActual.getLimiteRealDerecha();
            limiteIzquierdoPlataforma = plataformaActual.getLimiteRealIzquierda();
            //System.out.println("limites plataforma calculados. derecha: " + limiteDerechoPlataforma+", izquierda: "+limiteIzquierdoPlataforma);
        }
    }

    public boolean estaCercaDelBorde(){
        if(plataformaActual==null){
            return false;
        }
        //System.out.println("verificando si estoy cerca del borde");
        /*
        float margen = (getEnemigo().getAncho())/2;
        if(getEnemigo().getDireccionActual()==Direccion.DERECHA){
            return (getEnemigo().getPosX()+getEnemigo().getAncho()) >= (limiteDerechoPlataforma-margen);
        } else{
            return getEnemigo().getPosX() <= (limiteIzquierdoPlataforma+margen);
        }*/

        return (plataformaActual!=null && ((getEnemigo().getPosX() + getEnemigo().getSpriteActual().getWidth()) >= limiteDerechoPlataforma || getEnemigo().getPosX() <= limiteIzquierdoPlataforma));
    }
    
    public void cambiarDireccion(){
        if (getEnemigo().getDireccionActual() == Direccion.DERECHA) {
            getEnemigo().setDireccionActual(Direccion.IZQUIERDA);
        } else {
            getEnemigo().setDireccionActual(Direccion.DERECHA);
        }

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
