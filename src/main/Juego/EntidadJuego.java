package Juego;

import Fabricas.FabricaSprites;
import Fabricas.Sprite;
import Interfaces.EntidadLogica;
import Observers.ObserverGrafico;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;

import CapaLogica.Direccion;
import CapaLogica.Estados.EstadoEntidad;

public abstract class EntidadJuego implements EntidadLogica {
    protected float posX;
    protected float posY;
    protected List<Sprite> sprites;
    protected Sprite spriteActual;
    protected Rectangle hitbox; 
    protected int alto;
    protected int ancho;
    protected List<ObserverGrafico> observadoresGrafico; 
    protected boolean activo;
    protected FabricaSprites fabricasprites;
    protected Direccion direccionActual;
    protected EstadoEntidad estadoActual;

    public EntidadJuego(float[] posiciones) {
        this.posX = posiciones[0];
        this.posY = posiciones[1];
        
        observadoresGrafico = new ArrayList<ObserverGrafico>();
        fabricasprites = FabricaSprites.getfabricasprites();
        this.direccionActual = Direccion.DERECHA;
        this.estadoActual = EstadoEntidad.QUIETO;
        
        System.out.println("EntidadJuego creada con pos (" + posX + "," + posY + "), ancho=" + ancho + ", alto=" + alto);


        hitbox = new Rectangle((int)posX, (int)posY, ancho, alto);
    }
    
    public float getPosX() {
        return posX;
    }
    public void setPosX(float posX) {
        this.posX = posX;
    }

    public float getPosY() {
        return posY;
    }
    public void setPosY(float posY) {
        this.posY = posY;
    }

    public List<Sprite> getSprites() {
        return sprites;
    }
    public void setSprites(List<Sprite> sprites) {
        this.sprites = sprites;
    }

    public Sprite getSpriteActual() {
        return spriteActual;
    }
    public void setSpriteActual(Sprite sprite) {
         this.spriteActual = sprite;

        if (sprite != null && sprite.getIcon() != null) {
            this.ancho = sprite.getWidth();
            this.alto = sprite.getHeight();
            this.hitbox.setSize(ancho, alto);
        }

        notificarObserverGrafico();
    }

    public void spriteAutomatico(EstadoEntidad estado) {
        estadoActual = estado;
        Sprite nuevosprite = fabricasprites.roperoJugador(direccionActual, estadoActual);
        setSpriteActual(nuevosprite);
    }

    public Rectangle getHitbox() {
        return hitbox;
    }
    public void setHitbox(Rectangle hitbox) {
        this.hitbox = hitbox;
    }

    public List<ObserverGrafico> getObs() {
        return observadoresGrafico;
    }
    public void setObs(List<ObserverGrafico> obs) {
        this.observadoresGrafico = obs;
    }

    public boolean isActivo() {
        return activo;
    }
    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public float getAncho(){
        return ancho;
    }

    public float getAlto(){
        return alto;
    }
    
    //abstractos

    /*public abstract void notificarObservers();
    public abstract void agregarObserver(Observer obs);
    */
    
    public void agregarObserverGrafico(ObserverGrafico o) {
        observadoresGrafico.add(o);
    }

    
    public void eliminarObserverGrafico(ObserverGrafico o) {
        observadoresGrafico.remove(o);
    }

    
    public void notificarObserverGrafico() {
        for (ObserverGrafico o : observadoresGrafico) {
        o.actualizar();
        }
    }
    
    public abstract void colisionarCon(EntidadJuego j);

   
}
