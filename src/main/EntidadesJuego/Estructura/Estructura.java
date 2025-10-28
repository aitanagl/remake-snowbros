package EntidadesJuego.Estructura;

import Juego.EntidadJuego;
import Observers.ObserverGrafico;
import java.awt.Rectangle;
import java.util.ArrayList;

import CapaLogica.Estados.EstadoEntidad;
import Fabricas.Sprite;

public abstract class Estructura extends EntidadJuego {
    protected boolean solido;
    protected boolean destructible;
    protected boolean soportaEntidades;
    

    public Estructura(float[] posiciones) {
        super(posiciones);
        inicializarAtributos();
    }

//Getters y setters

    private void inicializarAtributos() {
        this.activo = true;
        this.solido = true;
        this.destructible = false;
        this.observadoresGrafico = new ArrayList<>();
        this.sprites = new ArrayList<>();
        this.hitbox = new Rectangle((int)posX,(int)posY,ancho,alto);
        this.soportaEntidades=false;
    }

    public void spriteAutomatico(EstadoEntidad estado) {
        estadoActual = estado;
        Sprite nuevosprite = fabricasprites.roperoEstructura(direccionActual, estadoActual);
        setSpriteActual(nuevosprite);
    }  

//Metodos

    /*public void notificarObservers(){
        for(Observer obser: observadoresGrafico)
            obser.actualizar();
    }
    @Override
    public void agregarObserver(Observer o) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'agregarObserver'");
    }

    @Override
    public void eliminarObserver(Observer o) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'eliminarObserver'");
    } */

    @Override
    public void agregarObserverGrafico(ObserverGrafico o) {
         observadoresGrafico.add(o);
    }

    @Override
    public void eliminarObserverGrafico(ObserverGrafico o) {
        observadoresGrafico.remove(o);
    }

    @Override
    public void notificarObserverGrafico() {
        for (ObserverGrafico o : observadoresGrafico) {
        o.actualizar();
        }
    }


    public boolean isSolido() {
        return solido;
    }
    
    public void setSolido(boolean solido) {
        this.solido = solido;
    }
    
    public boolean isDestructible() {
        return destructible;
    }
    
    public void setDestructible(boolean destructible) {
        this.destructible = destructible;
    }

    public boolean isSoportaEntidades() {
        return soportaEntidades;
    }

    public void setSoportaEntidades(boolean soportaEntidades) {
        this.soportaEntidades = soportaEntidades;
    }
    public void colisionarCon(EntidadJuego j){
        j.colisionarCon(this);
    }
}
