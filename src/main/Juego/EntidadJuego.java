package Juego;

import java.awt.Rectangle;
import java.util.List;

import EntidadesJuego.Proyectil.Proyectil;

import java.util.ArrayList;

import Fabricas.FabricaSprites;
import Fabricas.Sprite;
import Interfaces.EntidadLogica;
import Observers.ObserverGrafico;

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

    public EntidadJuego(float[] posiciones) {
        this.posX = posiciones[0];
        this.posY = posiciones[1];
        
        observadoresGrafico = new ArrayList<ObserverGrafico>();
        fabricasprites = FabricaSprites.getfabricasprites();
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
        this.ancho = sprite.getIcon().getIconWidth();
        this.alto = sprite.getIcon().getIconHeight();
        this.hitbox.setSize(ancho, alto);
    }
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
    
    public abstract void colisionarCon(EntidadJuego j);

   
}
